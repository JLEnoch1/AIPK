package defpackage;

import java.util.Hashtable;

/* JADX INFO: loaded from: classes4.dex */
public class tx4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hashtable f26620a;

    static {
        Hashtable hashtable = new Hashtable();
        f26620a = hashtable;
        hashtable.put("SHA-1", 128);
        hashtable.put("SHA-224", 192);
        hashtable.put("SHA-256", 256);
        hashtable.put("SHA-384", 256);
        hashtable.put("SHA-512", 256);
        hashtable.put("SHA-512/224", 192);
        hashtable.put("SHA-512/256", 256);
    }

    public static int a(up4 up4Var) {
        Hashtable hashtable = f26620a;
        up4Var.getClass();
        return ((Integer) hashtable.get("SHA-512")).intValue();
    }

    public static byte[] b(up4 up4Var, byte[] bArr, int i) {
        int i2 = (i + 7) / 8;
        byte[] bArr2 = new byte[i2];
        up4Var.getClass();
        int i3 = i2 / 64;
        byte[] bArr3 = new byte[64];
        int i4 = 1;
        int i5 = 0;
        for (int i6 = 0; i6 <= i3; i6++) {
            xp4 xp4Var = (xp4) up4Var;
            xp4Var.e((byte) i4);
            xp4Var.e((byte) (i >> 24));
            xp4Var.e((byte) (i >> 16));
            xp4Var.e((byte) (i >> 8));
            xp4Var.e((byte) i);
            xp4Var.f(bArr, 0, bArr.length);
            xp4Var.a(bArr3, 0);
            int i7 = i6 * 64;
            int i8 = i2 - i7;
            if (i8 > 64) {
                i8 = 64;
            }
            System.arraycopy(bArr3, 0, bArr2, i7, i8);
            i4++;
        }
        int i9 = i % 8;
        if (i9 != 0) {
            int i10 = 8 - i9;
            int i11 = 0;
            while (i5 != i2) {
                int i12 = bArr2[i5] & 255;
                bArr2[i5] = (byte) ((i11 << (8 - i10)) | (i12 >>> i10));
                i5++;
                i11 = i12;
            }
        }
        return bArr2;
    }
}
