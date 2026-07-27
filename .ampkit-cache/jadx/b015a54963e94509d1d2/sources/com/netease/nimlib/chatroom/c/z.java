package com.netease.nimlib.chatroom.c;

import android.text.TextUtils;
import com.netease.nimlib.sdk.antispam.model.AntiSpamConfig;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomUpdateInfo;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
public class z extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f14935c;
    private String d;
    private com.netease.nimlib.push.packet.b.c e;

    public z(com.netease.nimlib.push.packet.b.c cVar, boolean z, String str, com.netease.nimlib.push.packet.b.c cVar2) {
        this.f14934b = cVar;
        this.f14935c = z;
        this.d = str;
        this.e = cVar2;
    }

    private com.netease.nimlib.push.packet.b.c a(ChatRoomUpdateInfo chatRoomUpdateInfo) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(3, chatRoomUpdateInfo.getName());
        cVar.a(4, chatRoomUpdateInfo.getAnnouncement());
        cVar.a(5, chatRoomUpdateInfo.getBroadcastUrl());
        cVar.a(16, chatRoomUpdateInfo.getQueueLevel());
        if (chatRoomUpdateInfo.getExtension() != null) {
            cVar.a(12, com.netease.nimlib.session.j.a(chatRoomUpdateInfo.getExtension()));
        }
        return cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return ei.l;
    }

    public z(ChatRoomUpdateInfo chatRoomUpdateInfo, boolean z, String str) {
        this.f14934b = a(chatRoomUpdateInfo);
        this.f14935c = z;
        this.d = str;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14934b);
        bVar.a(this.f14935c);
        bVar.a(this.d);
        com.netease.nimlib.push.packet.b.c cVar = this.e;
        if (cVar != null) {
            bVar.a(cVar);
        }
        com.netease.nimlib.log.b.J("************ UpdateRoomInfoRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "chatRoomUpdateInfo", this.f14934b);
        com.netease.nimlib.log.b.a(b(), c(), "needNotify = " + this.f14935c);
        com.netease.nimlib.log.b.a(b(), c(), "notifyExt = " + this.d);
        com.netease.nimlib.log.b.a(b(), c(), "antispamTag", this.e);
        com.netease.nimlib.log.b.J("************ UpdateRoomInfoRequest end ****************");
        return bVar;
    }

    public z(ChatRoomUpdateInfo chatRoomUpdateInfo, boolean z, String str, AntiSpamConfig antiSpamConfig) {
        this.f14934b = a(chatRoomUpdateInfo);
        this.f14935c = z;
        this.d = str;
        if (antiSpamConfig != null) {
            this.e = new com.netease.nimlib.push.packet.b.c();
            String antiSpamBusinessId = antiSpamConfig.getAntiSpamBusinessId();
            if (TextUtils.isEmpty(antiSpamBusinessId)) {
                return;
            }
            this.e.a(1, antiSpamBusinessId);
        }
    }
}
