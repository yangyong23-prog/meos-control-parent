package com.persagy.validate.utility.util;

/**
 * 字符串工具类, 仅作为框架内部使用
 *
 * <p>完整使用推荐<a href="https://commons.apache.org/proper/commons-lang/">Apache's Commons Lang</a>
 *
 * @author JiYinchuan
 * @since 1.0.0
 */
public class StringUtils {

    /**
     * 检查字符串是否为 {@code null} 并返回字符串或默认字符串
     *
     * <pre>
     * StringUtils.defaultString(null, "NULL")  = "NULL"
     * StringUtils.defaultString("", "NULL")    = ""
     * StringUtils.defaultString("bat", "NULL") = "bat"
     * </pre>
     *
     * @param str        需要检查的字符串, 可以为 {@code null}, 为 {@code null} 时返回 {@code defaultStr}
     * @param defaultStr 默认字符串, 当 {@code str} 为 {@code null} 时返回该值
     * @return 当 {@code str} 为 {@code null} 时返回 {@code defaultStr}, 否则返回 {@code str}
     */
    public static String defaultString(final String str, final String defaultStr) {
        return str == null ? defaultStr : str;
    }

    /**
     * 获取字符串序列的长度
     *
     * @param cs 需要获取的字符串序列, 可以为 {@code null}
     * @return {@code cs} 的长度, 当 {@code cs} 为 {@code null} 时返回 {@code 0}
     * @since 1.0.0
     */
    public static int length(final String cs) {
        return cs == null ? 0 : cs.length();
    }

    /**
     * 检查字符串序列是否为空
     *
     * <pre>
     * StringUtils.isBlank(null)      = true
     * StringUtils.isBlank("")        = true
     * StringUtils.isBlank(" ")       = true
     * StringUtils.isBlank("bob")     = false
     * StringUtils.isBlank("  bob  ") = false
     * </pre>
     *
     * @param cs 需要检查的字符串序列, 可以为 {@code null}
     * @return 当 {@code cs} 为空或 {@code null} 时返回 {@code true}, 否则返回 {@code false}
     * @since 1.0.0
     */
    public static boolean isBlank(final String cs) {
        final int strLen = length(cs);
        if (strLen == 0) {
            return true;
        }
        for (int i = 0; i < strLen; i++) {
            if (!Character.isWhitespace(cs.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /**
     * 检查字符串序列是否不为空
     *
     * <pre>
     * StringUtils.isNotBlank(null)      = false
     * StringUtils.isNotBlank("")        = false
     * StringUtils.isNotBlank(" ")       = false
     * StringUtils.isNotBlank("bob")     = true
     * StringUtils.isNotBlank("  bob  ") = true
     * </pre>
     *
     * @param cs 需要检查的字符串序列, 可以为 {@code null}
     * @return 当 {@code cs} 不为空或不为 {@code null} 时返回 {@code true}, 否则返回 {@code false}
     * @since 1.0.0
     */
    public static boolean isNotBlank(final String cs) {
        return !isBlank(cs);
    }

    /**
     * 清除字符串中前后空白字符并返回
     *
     * <pre>
     * StringUtils.trim(null)          = null
     * StringUtils.trim("")            = ""
     * StringUtils.trim("     ")       = ""
     * StringUtils.trim("abc")         = "abc"
     * StringUtils.trim("    abc    ") = "abc"
     * </pre>
     *
     * @param str 需要处理的字符串, 可以为 {@code null}
     * @return 清除前后空白字符后的字符串, 当 {@code str} 为 {@code null} 时返回 {@code null}
     * @since 1.0.0
     */
    public static String trim(final String str) {
        return str == null ? null : str.trim();
    }

    /**
     * 当 {@code str} 为空字符串时返回 {@code null}
     *
     * <pre>
     * StringUtils.trimToNull(null)          = null
     * StringUtils.trimToNull("")            = null
     * StringUtils.trimToNull("     ")       = null
     * StringUtils.trimToNull("abc")         = "abc"
     * StringUtils.trimToNull("    abc    ") = "abc"
     * </pre>
     *
     * @param str 需要处理的字符串, 可以为 {@code null}
     * @return 当 {@code str} 为空字符串返回 {@code null}, 否则返回 {@code str}
     * @since 1.0.0
     */
    public static String trimToNull(final String str) {
        final String ts = trim(str);
        return isBlank(ts) ? null : ts;
    }
}
