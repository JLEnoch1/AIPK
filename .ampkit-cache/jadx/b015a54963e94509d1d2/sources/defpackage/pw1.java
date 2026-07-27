package defpackage;

import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.Locale;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes2.dex */
public class pw1 {
    public static Locale a(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, HXBridgeUtil.UNDERLINE_STR, false);
        String strNextToken = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : null;
        String strNextToken2 = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : null;
        String strNextToken3 = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : null;
        if (strNextToken != null && strNextToken2 != null && strNextToken3 != null) {
            return new Locale(strNextToken, strNextToken2, strNextToken3);
        }
        if (strNextToken != null && strNextToken2 != null) {
            return new Locale(strNextToken, strNextToken2);
        }
        if (strNextToken != null) {
            return new Locale(strNextToken);
        }
        return null;
    }
}
