package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class h64 {
    public static int a(Object obj) {
        return b(obj, 0);
    }

    public static int b(Object obj, int i) {
        if (obj == null) {
            return i;
        }
        try {
            String strTrim = obj.toString().trim();
            return strTrim.contains(".") ? Integer.valueOf(strTrim.substring(0, strTrim.lastIndexOf("."))).intValue() : Integer.valueOf(strTrim).intValue();
        } catch (Exception unused) {
            return i;
        }
    }

    public static long c(Object obj) {
        return d(obj, 0L);
    }

    public static long d(Object obj, long j) {
        if (obj == null) {
            return j;
        }
        try {
            String strTrim = obj.toString().trim();
            return strTrim.contains(".") ? Long.valueOf(strTrim.substring(0, strTrim.lastIndexOf("."))).longValue() : Long.valueOf(strTrim).longValue();
        } catch (Exception unused) {
            return j;
        }
    }

    public static String e(Object obj) {
        try {
            return obj.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
