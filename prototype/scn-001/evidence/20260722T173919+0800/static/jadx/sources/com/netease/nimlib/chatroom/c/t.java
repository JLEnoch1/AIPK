package com.netease.nimlib.chatroom.c;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class t extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14925c;
    private boolean d;
    private String e;
    private String f;

    public t(String str, long j, boolean z, String str2, String str3) {
        this.f14924b = str;
        this.f14925c = j;
        this.d = z;
        this.e = str2;
        this.f = str3;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, this.f14924b);
        cVar.a(2, this.f14925c);
        cVar.a(3, this.d ? 1 : 0);
        if (!TextUtils.isEmpty(this.e)) {
            cVar.a(4, this.e);
        }
        if (!TextUtils.isEmpty(this.f)) {
            cVar.a(5, this.f);
        }
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(cVar);
        com.netease.nimlib.log.b.J("************ TagTemporaryMuteRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", cVar);
        com.netease.nimlib.log.b.J("************ TagTemporaryMuteRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 30;
    }
}
