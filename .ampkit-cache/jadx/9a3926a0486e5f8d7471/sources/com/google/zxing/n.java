package com.google.zxing;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f5970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p[] f5972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f5973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f5974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f5975g;

    public n(String str, byte[] bArr, int i6, p[] pVarArr, a aVar, long j6) {
        this.f5969a = str;
        this.f5970b = bArr;
        this.f5971c = i6;
        this.f5972d = pVarArr;
        this.f5973e = aVar;
        this.f5974f = null;
        this.f5975g = j6;
    }

    public String a() {
        return this.f5969a;
    }

    public void b(o oVar, Object obj) {
        if (this.f5974f == null) {
            this.f5974f = new EnumMap(o.class);
        }
        this.f5974f.put(oVar, obj);
    }

    public String toString() {
        return this.f5969a;
    }

    public n(String str, byte[] bArr, p[] pVarArr, a aVar) {
        this(str, bArr, pVarArr, aVar, System.currentTimeMillis());
    }

    public n(String str, byte[] bArr, p[] pVarArr, a aVar, long j6) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, pVarArr, aVar, j6);
    }
}
