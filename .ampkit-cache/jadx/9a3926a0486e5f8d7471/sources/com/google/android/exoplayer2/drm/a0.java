package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.util.s0;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f3748d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f3749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f3750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3751c;

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    static {
        boolean z5;
        if ("Amazon".equals(s0.f4803c)) {
            String str = s0.f4804d;
            z5 = "AFTM".equals(str) || "AFTB".equals(str);
        }
        f3748d = z5;
    }

    public a0(UUID uuid, byte[] bArr, boolean z5) {
        this.f3749a = uuid;
        this.f3750b = bArr;
        this.f3751c = z5;
    }
}
