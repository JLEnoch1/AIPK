package com.netease.nimlib.chatroom.c;

import android.text.TextUtils;
import com.netease.nimlib.sdk.antispam.model.AntiSpamConfig;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomMemberUpdate;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
public class x extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f14931c;
    private String d;
    private boolean e;
    private com.netease.nimlib.push.packet.b.c f;

    public x(com.netease.nimlib.push.packet.b.c cVar, boolean z, String str, boolean z2, com.netease.nimlib.push.packet.b.c cVar2) {
        this.f14930b = cVar;
        this.f14931c = z;
        this.d = str;
        this.e = z2;
        this.f = cVar2;
    }

    private com.netease.nimlib.push.packet.b.c a(ChatRoomMemberUpdate chatRoomMemberUpdate) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(5, chatRoomMemberUpdate.getNick());
        cVar.a(6, chatRoomMemberUpdate.getAvatar());
        cVar.a(7, com.netease.nimlib.session.j.a(chatRoomMemberUpdate.getExtension()));
        return cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return ei.m;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14930b);
        bVar.a(this.f14931c);
        bVar.a(this.d);
        bVar.a(this.e);
        com.netease.nimlib.push.packet.b.c cVar = this.f;
        if (cVar != null) {
            bVar.a(cVar);
        }
        com.netease.nimlib.log.b.J("************ UpdateMyRoomRoleRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "chatRoomMemberUpdate", this.f14930b);
        com.netease.nimlib.log.b.a(b(), c(), "needNotify = " + this.f14931c);
        com.netease.nimlib.log.b.a(b(), c(), "notifyExt = " + this.d);
        com.netease.nimlib.log.b.a(b(), c(), "needSave = " + this.e);
        com.netease.nimlib.log.b.a(b(), c(), "antispamTag", this.f);
        com.netease.nimlib.log.b.J("************ UpdateMyRoomRoleRequest end ****************");
        return bVar;
    }

    public x(ChatRoomMemberUpdate chatRoomMemberUpdate, boolean z, String str) {
        this.f14930b = a(chatRoomMemberUpdate);
        this.f14931c = z;
        this.d = str;
        this.e = chatRoomMemberUpdate.isNeedSave();
    }

    public x(ChatRoomMemberUpdate chatRoomMemberUpdate, boolean z, String str, AntiSpamConfig antiSpamConfig) {
        this.f14930b = a(chatRoomMemberUpdate);
        this.f14931c = z;
        this.d = str;
        this.e = chatRoomMemberUpdate.isNeedSave();
        if (antiSpamConfig != null) {
            this.f = new com.netease.nimlib.push.packet.b.c();
            String antiSpamBusinessId = antiSpamConfig.getAntiSpamBusinessId();
            if (TextUtils.isEmpty(antiSpamBusinessId)) {
                return;
            }
            this.f.a(1, antiSpamBusinessId);
        }
    }
}
