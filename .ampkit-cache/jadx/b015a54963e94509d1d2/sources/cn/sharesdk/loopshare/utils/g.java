package cn.sharesdk.loopshare.utils;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public static boolean a(String str, String str2) {
        if (str == str2) {
            return true;
        }
        if (str == null || !str.equals(str2)) {
            return str2 != null && str2.equals(str);
        }
        return true;
    }
}
