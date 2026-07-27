package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatGetExistingChannelRolesByServerRoleIdsParam;
import java.util.Iterator;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class ar extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final QChatGetExistingChannelRolesByServerRoleIdsParam f16256b;

    public ar(QChatGetExistingChannelRolesByServerRoleIdsParam qChatGetExistingChannelRolesByServerRoleIdsParam) {
        this.f16256b = qChatGetExistingChannelRolesByServerRoleIdsParam;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16256b.getServerId().longValue());
        bVar.a(this.f16256b.getChannelId().longValue());
        JSONArray jSONArray = new JSONArray();
        Iterator<Long> it = this.f16256b.getRoleIds().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().longValue());
        }
        bVar.a(jSONArray.toString());
        com.netease.nimlib.log.b.J("************ QChatGetExistingChannelRolesByServerRoleIdsRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), this.f16256b.toString());
        com.netease.nimlib.log.b.J("************ QChatGetExistingChannelRolesByServerRoleIdsRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 78;
    }
}
