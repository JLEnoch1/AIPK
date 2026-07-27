package com.netease.nimlib.biz.e.b;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {12, 35}, b = {"101"})
public class c extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14613c;
    private byte d;
    private String e;
    private com.netease.nimlib.push.packet.b.c f;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14613c = fVar.e();
        this.d = fVar.c();
        this.e = fVar.e();
        this.f = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ SyncAddFriendResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "account = " + this.f14613c);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "verifyType = " + ((int) this.d));
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "msg = " + this.e);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "serverExt", this.f);
        com.netease.nimlib.log.b.J("************ SyncAddFriendResponse end ****************");
        return null;
    }

    public byte b() {
        return this.d;
    }

    public String c() {
        return this.e;
    }

    public com.netease.nimlib.push.packet.b.c d() {
        return this.f;
    }

    public String a() {
        return this.f14613c;
    }
}
