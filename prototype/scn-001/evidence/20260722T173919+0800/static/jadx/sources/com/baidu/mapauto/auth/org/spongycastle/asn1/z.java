package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class z implements d, p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f5301b;

    public z(int i, v vVar) {
        this.f5300a = i;
        this.f5301b = vVar;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.p1
    public final r a() throws IOException {
        return new y(this.f5300a, this.f5301b.b());
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.d
    public final r c() {
        try {
            return a();
        } catch (IOException e) {
            throw new q(e.getMessage(), e);
        }
    }
}
