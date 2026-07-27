package i1;

import c1.a0;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f11203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a0.a f11205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f11207e;

    public p(boolean z5, String str, int i6, byte[] bArr, int i7, int i8, byte[] bArr2) {
        com.google.android.exoplayer2.util.a.a((bArr2 == null) ^ (i6 == 0));
        this.f11203a = z5;
        this.f11204b = str;
        this.f11206d = i6;
        this.f11207e = bArr2;
        this.f11205c = new a0.a(a(str), bArr, i7, i8);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static int a(String str) {
        if (str == null) {
            return 1;
        }
        byte b6 = -1;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals("cbc1")) {
                    b6 = 0;
                }
                break;
            case 3046671:
                if (str.equals("cbcs")) {
                    b6 = 1;
                }
                break;
            case 3049879:
                if (str.equals("cenc")) {
                    b6 = 2;
                }
                break;
            case 3049895:
                if (str.equals("cens")) {
                    b6 = 3;
                }
                break;
        }
        switch (b6) {
            case 0:
            case 1:
                return 2;
            default:
                StringBuilder sb = new StringBuilder(str.length() + 68);
                sb.append("Unsupported protection scheme type '");
                sb.append(str);
                sb.append("'. Assuming AES-CTR crypto mode.");
                com.google.android.exoplayer2.util.n.h("TrackEncryptionBox", sb.toString());
            case 2:
            case 3:
                return 1;
        }
    }
}
