package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class x25 {
    public static boolean a(String str) {
        return str != null && str.length() > 0;
    }

    public static boolean b(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
