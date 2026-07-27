package defpackage;

import androidx.annotation.Nullable;
import defpackage.cz3;

/* JADX INFO: loaded from: classes3.dex */
public final class uy3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f26933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f26934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final cz3.a f26935c;
    public final int d;

    @Nullable
    public final byte[] e;

    public uy3(boolean z, @Nullable String str, int i, byte[] bArr, int i2, int i3, @Nullable byte[] bArr2) {
        mf.a((bArr2 == null) ^ (i == 0));
        this.f26933a = z;
        this.f26934b = str;
        this.d = i;
        this.e = bArr2;
        this.f26935c = new cz3.a(a(str), bArr, i2, i3);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static int a(@Nullable String str) {
        if (str == null) {
            return 1;
        }
        byte b2 = -1;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals("cbc1")) {
                    b2 = 0;
                }
                break;
            case 3046671:
                if (str.equals("cbcs")) {
                    b2 = 1;
                }
                break;
            case 3049879:
                if (str.equals("cenc")) {
                    b2 = 2;
                }
                break;
            case 3049895:
                if (str.equals("cens")) {
                    b2 = 3;
                }
                break;
        }
        switch (b2) {
            case 0:
            case 1:
                return 2;
            default:
                yy1.i("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
            case 2:
            case 3:
                return 1;
        }
    }
}
