package c1;

/* JADX INFO: loaded from: classes.dex */
abstract class l {
    public static int a(j jVar, byte[] bArr, int i6, int i7) {
        int i8 = 0;
        while (i8 < i7) {
            int iE = jVar.e(bArr, i6 + i8, i7 - i8);
            if (iE == -1) {
                break;
            }
            i8 += iE;
        }
        return i8;
    }
}
