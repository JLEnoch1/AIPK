package com.netease.nimlib.qchat.d.c;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"5"})
public class k extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16467c;
    private int d;
    private String e;
    private int f;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ QChatBeKickedNotify begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "property", cVarA);
            com.netease.nimlib.log.b.J("************ QChatBeKickedNotify end ****************");
        }
        this.f16467c = cVarA.d(1);
        this.d = cVarA.d(2);
        this.e = cVarA.c(3);
        this.f = cVarA.d(4);
        return null;
    }

    public int b() {
        return this.f16467c;
    }

    public String c() {
        return this.e;
    }

    public int d() {
        return this.f;
    }

    public int a() {
        return this.d;
    }
}
