package com.example.auth.common.constant;

/**
 * API 文档（Knife4j / OpenAPI）鉴权展示配置。
 * <p>
 * 与 {@code application.yml} 中 sa-token 配置需保持一致：
 * <ul>
 *   <li>{@link #SCHEME_NAME} → Authorize 弹窗中的「参数 key」</li>
 *   <li>{@link #HEADER_NAME} → Authorize 弹窗中的「参数名称」（实际请求头名）</li>
 *   <li>须与 sa-token.token-name 一致（当前为 Authorization）</li>
 * </ul>
 */
public final class ApiDocConstants {

    /** Authorize 参数 key */
    public static final String SCHEME_NAME = "用户凭证";

    /** Authorize 参数名称（HTTP Header 名） */
    public static final String HEADER_NAME = "Authorization";

    /** Authorize 输入框说明 */
    public static final String SCHEME_DESCRIPTION =
            "登录后获取的 Token，填写格式：Bearer {token}（与 sa-token.token-prefix 一致）";

    private ApiDocConstants() {
    }
}
