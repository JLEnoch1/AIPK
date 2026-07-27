package com.netease.nimlib.push.packet.symmetry;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: com.netease.nimlib.push.packet.symmetry.d$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16166a;

        static {
            int[] iArr = new int[SymmetryType.values().length];
            f16166a = iArr;
            try {
                iArr[SymmetryType.SM4.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16166a[SymmetryType.RC4.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static byte[] a(SymmetryType symmetryType) {
        return AnonymousClass1.f16166a[symmetryType.ordinal()] != 1 ? a.a() : b.a();
    }

    public static c b(SymmetryType symmetryType, byte[] bArr) {
        return AnonymousClass1.f16166a[symmetryType.ordinal()] != 1 ? new a(bArr) : new b(bArr);
    }

    public static c a(SymmetryType symmetryType, byte[] bArr) {
        if (AnonymousClass1.f16166a[symmetryType.ordinal()] != 1) {
            return new a(bArr);
        }
        return new b(bArr);
    }
}
