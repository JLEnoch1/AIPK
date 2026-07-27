package com.netease.nimlib.chatroom.c;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class a extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.e f14903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f14904c;
    private String d;

    public a(com.netease.nimlib.push.packet.b.e eVar, boolean z, String str) {
        this.f14903b = eVar;
        this.f14904c = z;
        this.d = str;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14903b);
        bVar.a(this.f14904c);
        if (!TextUtils.isEmpty(this.d)) {
            bVar.a(this.d);
        }
        com.netease.nimlib.log.b.J("************ BatchUpdateQueueRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "strStrMap = " + this.f14903b);
        com.netease.nimlib.log.b.a(b(), c(), "needNotify = " + this.f14904c);
        com.netease.nimlib.log.b.a(b(), c(), "notifyExt = " + this.d);
        com.netease.nimlib.log.b.J("************ BatchUpdateQueueRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 26;
    }
}
