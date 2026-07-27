package com.netease.nimlib.chatroom.c;

/* JADX INFO: loaded from: classes4.dex */
public class h extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14911c;
    private int d;

    public h(String str, long j, int i) {
        this.f14910b = str;
        this.f14911c = j;
        this.d = i;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, this.f14910b);
        cVar.a(2, this.f14911c);
        cVar.a(3, this.d);
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(cVar);
        com.netease.nimlib.log.b.J("************ FetchTagMembersRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", cVar);
        com.netease.nimlib.log.b.J("************ FetchTagMembersRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 31;
    }
}
