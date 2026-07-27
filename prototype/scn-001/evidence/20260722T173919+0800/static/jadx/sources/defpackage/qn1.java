package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class qn1 {
    public static int a(int... iArr) {
        kz2.b(iArr.length > 0);
        int i = iArr[0];
        for (int i2 = 1; i2 < iArr.length; i2++) {
            int i3 = iArr[i2];
            if (i3 > i) {
                i = i3;
            }
        }
        return i;
    }
}
