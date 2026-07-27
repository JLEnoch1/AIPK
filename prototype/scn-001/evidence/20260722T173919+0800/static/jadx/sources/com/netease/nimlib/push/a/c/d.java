package com.netease.nimlib.push.a.c;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {2}, b = {"2"})
public class d extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f15919c;
    private ArrayList<com.netease.nimlib.biz.f> d;
    private com.netease.nimlib.push.f e;
    private com.netease.nimlib.push.packet.c.f f;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f = fVar;
        this.f15919c = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ LoginResponse begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "loginRep", this.f15919c);
        }
        this.e = com.netease.nimlib.push.f.a(this.f15919c);
        if (fVar.a() > 0) {
            int iG = fVar.g();
            ArrayList arrayList = new ArrayList();
            if (iG > 0) {
                this.d = new ArrayList<>(iG);
                for (int i = 0; i < iG; i++) {
                    com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
                    arrayList.add(cVarA);
                    this.d.add(com.netease.nimlib.biz.f.a(cVarA));
                }
                if (aVarJ != null) {
                    com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "clients", arrayList);
                }
            }
            if (fVar.a() > 0) {
                com.netease.nimlib.push.packet.b.c cVarA2 = com.netease.nimlib.push.packet.c.d.a(fVar);
                if (aVarJ != null) {
                    com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "push", cVarA2);
                }
                this.e.b(cVarA2.d(110));
                this.e.a(cVarA2.d(111));
            }
        }
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ LoginResponse end ****************");
        return null;
    }

    @Override // com.netease.nimlib.push.a.c.b
    public com.netease.nimlib.push.e b() {
        return this.e;
    }

    public ArrayList<com.netease.nimlib.biz.f> c() {
        return this.d;
    }

    @Override // com.netease.nimlib.push.a.c.b
    public com.netease.nimlib.push.packet.c.f a() {
        return this.f;
    }
}
