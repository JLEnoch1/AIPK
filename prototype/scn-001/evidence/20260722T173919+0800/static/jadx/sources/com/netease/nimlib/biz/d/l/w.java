package com.netease.nimlib.biz.d.l;

import com.netease.nimlib.sdk.team.model.UpdateTeamAttachment;

/* JADX INFO: loaded from: classes4.dex */
public class w extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14583c;
    private com.netease.nimlib.push.packet.b.c d;

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14583c);
        com.netease.nimlib.push.packet.b.c cVar = this.d;
        if (cVar != null) {
            bVar.a(cVar);
        }
        com.netease.nimlib.log.b.J("************ UpdateTeamRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), UpdateTeamAttachment.TAG_TINFO, this.f14583c);
        com.netease.nimlib.log.b.a(b(), c(), "antispamTag", this.d);
        com.netease.nimlib.log.b.J("************ UpdateTeamRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.b(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 7;
    }

    public com.netease.nimlib.push.packet.b.c d() {
        return this.f14583c;
    }

    public String e() {
        return this.f14582b;
    }

    public void b(com.netease.nimlib.push.packet.b.c cVar) {
        this.d = cVar;
    }

    public void a(com.netease.nimlib.push.packet.b.c cVar) {
        this.f14583c = cVar;
    }

    public void a(String str) {
        this.f14582b = str;
    }
}
