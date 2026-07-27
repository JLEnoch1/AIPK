package com.netease.nimlib.biz.d.d;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class p extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14465b = new com.netease.nimlib.push.packet.b.c();

    public p(com.netease.nimlib.k.b.a aVar) {
        com.netease.nimlib.k.a.a aVarA = aVar.a();
        if (aVarA != null) {
            this.f14465b.a(1, aVarA.a());
        }
        String strB = aVar.b();
        if (!TextUtils.isEmpty(strB)) {
            this.f14465b.a(2, strB);
        }
        String strC = aVar.c();
        if (!TextUtils.isEmpty(strC)) {
            this.f14465b.a(3, strC);
        }
        Long lD = aVar.d();
        if (lD != null) {
            this.f14465b.a(100, lD.longValue());
        }
        Long lE = aVar.e();
        if (lE != null) {
            this.f14465b.a(101, lE.longValue());
        }
        Long lF = aVar.f();
        if (lF != null) {
            this.f14465b.a(102, lF.longValue());
        }
        this.f14465b.a(103, System.currentTimeMillis());
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14465b);
        com.netease.nimlib.log.b.J("************ UploadIMDetectRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f14465b);
        com.netease.nimlib.log.b.J("************ UploadIMDetectRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 6;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 32;
    }
}
