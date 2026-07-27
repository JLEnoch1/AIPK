package com.netease.nimlib.v2.l.c;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {26}, b = {"2"})
public class u extends com.netease.nimlib.push.a.c.b implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient com.netease.nimlib.push.packet.c.f f17430c;
    private com.netease.nimlib.push.e d;
    private com.netease.nimlib.v2.a.b.d e;
    private List<com.netease.nimlib.v2.a.b.d> f;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f17430c = fVar;
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        fVar.a(cVar);
        com.netease.nimlib.v2.a.b.d dVarA = com.netease.nimlib.v2.a.b.d.a(cVar);
        this.e = dVarA;
        this.d = dVarA;
        int iG = fVar.g();
        ArrayList arrayList = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVar2 = new com.netease.nimlib.push.packet.b.c();
            fVar.a(cVar2);
            arrayList.add(com.netease.nimlib.v2.a.b.d.a(cVar2));
        }
        this.f = arrayList;
        return null;
    }

    @Override // com.netease.nimlib.push.a.c.b
    public com.netease.nimlib.push.e b() {
        return this.d;
    }

    public com.netease.nimlib.v2.a.b.d c() {
        return this.e;
    }

    public List<com.netease.nimlib.v2.a.b.d> d() {
        return this.f;
    }

    @Override // com.netease.nimlib.push.a.c.b
    public com.netease.nimlib.push.packet.c.f a() {
        return this.f17430c;
    }
}
