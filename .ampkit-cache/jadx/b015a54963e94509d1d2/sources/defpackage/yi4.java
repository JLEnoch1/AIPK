package defpackage;

import com.xiaomi.mipush.sdk.Constants;
import freemarker.core.BugException;

/* JADX INFO: loaded from: classes5.dex */
public final class yi4 {
    private static String a(String str) {
        return iq3.R(iq3.R(iq3.R(str, Constants.ACCEPT_TIME_SEPARATOR_SERVER, "\\-"), ".", "\\."), Constants.COLON_SEPARATOR, "\\:");
    }

    public static int b(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '_') {
                return 11;
            }
            if (c(cCharAt)) {
                return 12;
            }
        }
        return 10;
    }

    public static boolean c(char c2) {
        return c2 >= 'A' && c2 <= 'Z';
    }

    public static String d(String str) {
        return a(str);
    }

    public static String e(String str) {
        return a(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String f(String str) {
        char c2 = 0;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (i == 0) {
                if (iq3.A(cCharAt)) {
                    continue;
                } else if (cCharAt != '@') {
                    if ((c2 != 0 && c2 != '\\') || (cCharAt != '-' && cCharAt != '.' && cCharAt != ':')) {
                        c2 = '\"';
                        break;
                    }
                    c2 = '\\';
                } else {
                    continue;
                }
            } else {
                if (iq3.z(cCharAt)) {
                    continue;
                }
            }
        }
        if (c2 == 0) {
            return str;
        }
        if (c2 == '\"') {
            return iq3.x(str);
        }
        if (c2 == '\\') {
            return a(str);
        }
        throw new BugException();
    }
}
