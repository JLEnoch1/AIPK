package com.netease.nimlib.biz.d.l;

/* JADX INFO: loaded from: classes4.dex */
public class s extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f14574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14575c;
    private String d;
    private String e;

    public s(String str, String str2, String str3, boolean z) {
        this.f14575c = str;
        this.d = str2;
        this.e = str3;
        this.f14574b = z;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.b(this.f14575c);
        bVar.a(this.d);
        if (!this.f14574b) {
            bVar.a(this.e);
        }
        com.netease.nimlib.log.b.J("************ProcessInviteRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "tid = " + this.f14575c);
        com.netease.nimlib.log.b.a(b(), c(), "account = " + this.d);
        com.netease.nimlib.log.b.a(b(), c(), "accept = " + this.f14574b);
        com.netease.nimlib.log.b.a(b(), c(), "reason = " + this.e);
        com.netease.nimlib.log.b.J("************ ProcessInviteRequest end ******************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.b(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return this.f14574b ? (byte) 21 : (byte) 22;
    }
}
