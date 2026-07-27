package com.netease.nimlib.chatroom.c;

/* JADX INFO: loaded from: classes4.dex */
public class u extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14927c;
    private boolean d;
    private String e;

    public u(String str, long j, boolean z, String str2) {
        this.f14926b = str;
        this.f14927c = j;
        this.d = z;
        this.e = str2;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14926b);
        bVar.a(this.f14927c);
        bVar.a(this.d);
        bVar.a(this.e);
        com.netease.nimlib.log.b.J("************ TemporaryMuteRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "account = " + this.f14926b);
        com.netease.nimlib.log.b.a(b(), c(), "muteDuration = " + this.f14927c);
        com.netease.nimlib.log.b.a(b(), c(), "needNotify = " + this.d);
        com.netease.nimlib.log.b.a(b(), c(), "notifyExt = " + this.e);
        com.netease.nimlib.log.b.J("************ TemporaryMuteRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 19;
    }
}
