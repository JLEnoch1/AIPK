package defpackage;

import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class o21 implements s50 {
    public static final boolean d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f24707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f24708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f24709c;

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    static {
        boolean z;
        if ("Amazon".equals(p54.f25126c)) {
            String str = p54.d;
            z = "AFTM".equals(str) || "AFTB".equals(str);
        }
        d = z;
    }

    public o21(UUID uuid, byte[] bArr, boolean z) {
        this.f24707a = uuid;
        this.f24708b = bArr;
        this.f24709c = z;
    }
}
