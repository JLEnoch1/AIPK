package freemarker.ext.dom;

import com.xiaomi.mipush.sdk.Constants;
import freemarker.core.Environment;

/* JADX INFO: loaded from: classes5.dex */
final class e {
    static boolean a(String str) {
        return b(str, 0);
    }

    static boolean b(String str, int i) {
        int i2;
        int length = str.length();
        for (int i3 = i; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (i3 == i && (cCharAt == '-' || cCharAt == '.' || Character.isDigit(cCharAt))) {
                return false;
            }
            if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '_' && cCharAt != '-' && cCharAt != '.' && (cCharAt != ':' || ((i2 = i3 + 1) < length && str.charAt(i2) == ':'))) {
                return false;
            }
        }
        return true;
    }

    static boolean c(String str, String str2, String str3, Environment environment) {
        String strN2 = environment.n2();
        if (strN2 != null && strN2.equals(str3)) {
            if (str.equals(str2)) {
                return true;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("D:");
            sb.append(str2);
            return str.equals(sb.toString());
        }
        if (!"".equals(str3)) {
            String strL2 = environment.L2(str3);
            if (strL2 == null) {
                return false;
            }
            return str.equals(strL2 + Constants.COLON_SEPARATOR + str2);
        }
        if (strN2 != null) {
            return str.equals("N:" + str2);
        }
        if (str.equals(str2)) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("N:");
        sb2.append(str2);
        return str.equals(sb2.toString());
    }
}
