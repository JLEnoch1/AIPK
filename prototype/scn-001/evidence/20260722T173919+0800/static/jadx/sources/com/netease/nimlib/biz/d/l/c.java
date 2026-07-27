package com.netease.nimlib.biz.d.l;

import com.netease.nimlib.sdk.team.model.UpdateTeamAttachment;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class c extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f14549c;
    private String d;
    private com.netease.nimlib.push.packet.b.c e;

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14548b);
        com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) this.f14549c);
        bVar.a(this.d);
        com.netease.nimlib.push.packet.b.c cVar = this.e;
        if (cVar != null) {
            bVar.a(cVar);
        }
        com.netease.nimlib.log.b.J("************ CreateTeamRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), UpdateTeamAttachment.TAG_TINFO, this.f14548b);
        com.netease.nimlib.log.b.a(b(), c(), "members = " + this.f14549c);
        com.netease.nimlib.log.b.a(b(), c(), "postscript = " + this.d);
        com.netease.nimlib.log.b.a(b(), c(), "antispamTag", this.e);
        com.netease.nimlib.log.b.J("************ CreateTeamRequest end ******************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.b(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 1;
    }

    public List<String> d() {
        return this.f14549c;
    }

    public void b(com.netease.nimlib.push.packet.b.c cVar) {
        this.e = cVar;
    }

    public void a(com.netease.nimlib.push.packet.b.c cVar) {
        this.f14548b = cVar;
    }

    public void a(List<String> list) {
        this.f14549c = list;
    }

    public void a(String str) {
        this.d = str;
    }
}
