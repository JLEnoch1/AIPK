package com.netease.nimlib.chatroom.c;

/* JADX INFO: loaded from: classes4.dex */
public class y extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f14932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f14933c;
    private final boolean d;
    private final String e;

    public y(String str, String str2, boolean z, String str3) {
        this.f14932b = str;
        this.f14933c = str2;
        this.d = z;
        this.e = str3;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14932b);
        bVar.a(this.f14933c);
        bVar.a(this.d);
        if (com.netease.nimlib.o.w.b((CharSequence) this.e)) {
            bVar.a(this.e);
        }
        com.netease.nimlib.log.b.J("************ UpdateQueueRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "key = " + this.f14932b);
        com.netease.nimlib.log.b.a(b(), c(), "value = " + this.f14933c);
        com.netease.nimlib.log.b.a(b(), c(), "isTransient = " + this.d);
        com.netease.nimlib.log.b.a(b(), c(), "elementAccid = " + this.e);
        com.netease.nimlib.log.b.J("************ UpdateQueueRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 20;
    }
}
