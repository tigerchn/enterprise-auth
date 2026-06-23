package com.example.auth.config;

import com.github.xiaoymin.knife4j.annotations.ApiSupport;
import com.github.xiaoymin.knife4j.core.conf.ExtensionsConstants;
import com.github.xiaoymin.knife4j.core.conf.GlobalConstants;
import com.github.xiaoymin.knife4j.spring.configuration.Knife4jProperties;
import com.github.xiaoymin.knife4j.spring.configuration.Knife4jSetting;
import com.github.xiaoymin.knife4j.spring.extension.Knife4jOpenApiCustomizer;
import com.github.xiaoymin.knife4j.spring.extension.OpenApiExtensionResolver;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.models.OpenAPI;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ArrayUtils;
import org.springdoc.core.properties.SpringDocConfigProperties;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.core.type.filter.AnnotationTypeFilter;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 兼容 springdoc 2.4+（getGroupConfigs 返回 Set）的 Knife4j 定制器。
 * 官方 knife4j 4.5.0 仍按 List 编译，Spring Boot 3.4 需配合 springdoc 2.8.x 使用。
 */
@Slf4j
public class CompatibleKnife4jOpenApiCustomizer extends Knife4jOpenApiCustomizer {

    private final Knife4jProperties knife4jProperties;
    private final SpringDocConfigProperties properties;

    public CompatibleKnife4jOpenApiCustomizer(Knife4jProperties knife4jProperties,
                                              SpringDocConfigProperties properties) {
        super(knife4jProperties, properties);
        this.knife4jProperties = knife4jProperties;
        this.properties = properties;
    }

    @Override
    public void customise(OpenAPI openApi) {
        log.debug("Compatible Knife4j OpenApiCustomizer");
        if (!knife4jProperties.isEnable()) {
            return;
        }
        Knife4jSetting setting = knife4jProperties.getSetting();
        OpenApiExtensionResolver openApiExtensionResolver = new OpenApiExtensionResolver(setting, knife4jProperties.getDocuments());
        openApiExtensionResolver.start();
        Map<String, Object> objectMap = new HashMap<>();
        objectMap.put(GlobalConstants.EXTENSION_OPEN_SETTING_NAME, setting);
        objectMap.put(GlobalConstants.EXTENSION_OPEN_MARKDOWN_NAME, openApiExtensionResolver.getMarkdownFiles());
        openApi.addExtension(GlobalConstants.EXTENSION_OPEN_API_NAME, objectMap);
        addOrderExtension(openApi);
    }

    private void addOrderExtension(OpenAPI openApi) {
        if (Objects.isNull(properties.getGroupConfigs()) || properties.getGroupConfigs().isEmpty()) {
            return;
        }
        Set<String> packagesToScan = properties.getGroupConfigs().stream()
                .map(SpringDocConfigProperties.GroupConfig::getPackagesToScan)
                .filter(toScan -> !CollectionUtils.isEmpty(toScan))
                .flatMap(java.util.List::stream)
                .collect(Collectors.toSet());
        if (CollectionUtils.isEmpty(packagesToScan)) {
            return;
        }
        Set<Class<?>> classes = packagesToScan.stream()
                .map(packageToScan -> scanPackageByAnnotation(packageToScan, RestController.class))
                .flatMap(Set::stream)
                .filter(clazz -> clazz.isAnnotationPresent(ApiSupport.class))
                .collect(Collectors.toSet());
        if (CollectionUtils.isEmpty(classes)) {
            return;
        }
        Map<String, Integer> tagOrderMap = new HashMap<>();
        classes.forEach(clazz -> {
            Tag tag = getTag(clazz);
            if (Objects.nonNull(tag)) {
                ApiSupport apiSupport = clazz.getAnnotation(ApiSupport.class);
                tagOrderMap.putIfAbsent(tag.name(), apiSupport.order());
            }
        });
        if (openApi.getTags() != null) {
            openApi.getTags().forEach(tag -> {
                if (tagOrderMap.containsKey(tag.getName())) {
                    tag.addExtension(ExtensionsConstants.EXTENSION_ORDER, tagOrderMap.get(tag.getName()));
                }
            });
        }
    }

    private Tag getTag(Class<?> clazz) {
        Tag tag = clazz.getAnnotation(Tag.class);
        if (Objects.isNull(tag)) {
            Class<?>[] interfaces = clazz.getInterfaces();
            if (ArrayUtils.isNotEmpty(interfaces)) {
                for (Class<?> interfaceClazz : interfaces) {
                    Tag anno = interfaceClazz.getAnnotation(Tag.class);
                    if (Objects.nonNull(anno)) {
                        return anno;
                    }
                }
            }
        }
        return tag;
    }

    private Set<Class<?>> scanPackageByAnnotation(String packageName, Class<? extends java.lang.annotation.Annotation> annotationClass) {
        ClassPathScanningCandidateComponentProvider scanner =
                new ClassPathScanningCandidateComponentProvider(false);
        scanner.addIncludeFilter(new AnnotationTypeFilter(annotationClass));
        Set<Class<?>> classes = new HashSet<>();
        for (BeanDefinition beanDefinition : scanner.findCandidateComponents(packageName)) {
            try {
                classes.add(Class.forName(beanDefinition.getBeanClassName()));
            } catch (ClassNotFoundException ignored) {
                // ignore
            }
        }
        return classes;
    }
}
