package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class i0 implements d, p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f5244c;

    public i0(boolean z, int i, v vVar) {
        this.f5242a = z;
        this.f5243b = i;
        this.f5244c = vVar;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.p1
    public final r a() throws IOException {
        return this.f5244c.a(this.f5242a, this.f5243b);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.d
    public final r c() {
        try {
            return a();
        } catch (IOException e) {
            throw new q(e.getMessage());
        }
    }
}
