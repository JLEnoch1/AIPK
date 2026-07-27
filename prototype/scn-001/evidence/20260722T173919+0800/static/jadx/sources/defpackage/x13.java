package defpackage;

import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class x13 {
    public static Boolean a(y13 y13Var, String str) {
        String property = y13Var.getProperty(str);
        if (property != null) {
            return Boolean.valueOf(property);
        }
        return null;
    }

    public static Double b(y13 y13Var, String str) {
        String property = y13Var.getProperty(str);
        if (property != null) {
            try {
                return Double.valueOf(property);
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public static List c(y13 y13Var, String str) {
        String property = y13Var.getProperty(str);
        return property != null ? Arrays.asList(property.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) : Collections.emptyList();
    }

    public static Long d(y13 y13Var, String str) {
        String property = y13Var.getProperty(str);
        if (property != null) {
            try {
                return Long.valueOf(property);
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public static String e(y13 y13Var, String str, String str2) {
        String property = y13Var.getProperty(str);
        return property != null ? property : str2;
    }
}
