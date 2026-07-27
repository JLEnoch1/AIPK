package xyz.adscope.common.v2.tool.str;

import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public class RegexUtil {
    public static final String REGEX_API_KEY = "[\\W\\s]+";
    private static final String REGEX_MACROS = "__[A-Z_^\\d]+__";
    public static final String REGEX_RGB = "#[a-fA-F\\d]{6}";
    public static final String REGEX_RGBA = "#[a-fA-F\\d]{8}";

    private RegexUtil() {
    }

    public static boolean match(String str, String str2) {
        return Pattern.compile(str2).matcher(str).matches();
    }

    public static String replaceAllChar(String str, String str2, String str3) {
        return !TextUtils.isEmpty(str) ? Pattern.compile(str2).matcher(str).replaceAll(str3) : "";
    }

    public static String replaceMacros(String str, Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            Pattern patternCompile = Pattern.compile(REGEX_MACROS);
            Matcher matcher = patternCompile.matcher(str);
            while (matcher.find()) {
                String strGroup = matcher.group();
                if (!map.containsKey(strGroup) || TextUtils.isEmpty(map.get(strGroup))) {
                    str = matcher.replaceFirst(strGroup.replace(HXBridgeUtil.UNDERLINE_STR, Constants.WAVE_SEPARATOR));
                } else {
                    String strReplaceAll = map.get(strGroup);
                    if (strReplaceAll != null && strReplaceAll.contains("\"")) {
                        strReplaceAll = strReplaceAll.replaceAll("\"", "\\\\\"");
                    }
                    String strQuoteReplacement = Matcher.quoteReplacement(strReplaceAll);
                    if (strQuoteReplacement.contains("\\\"")) {
                        strQuoteReplacement = strQuoteReplacement.replaceAll("\\\"", "\\\\\"");
                    }
                    str = matcher.replaceFirst(strQuoteReplacement);
                }
                matcher = patternCompile.matcher(str);
            }
        }
        return str.replace(Constants.WAVE_SEPARATOR, HXBridgeUtil.UNDERLINE_STR);
    }
}
