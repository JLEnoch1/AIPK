package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatGetExistingAccidsOfMemberRolesParam;
import java.util.Iterator;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class ao extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final QChatGetExistingAccidsOfMemberRolesParam f16253b;

    public ao(QChatGetExistingAccidsOfMemberRolesParam qChatGetExistingAccidsOfMemberRolesParam) {
        this.f16253b = qChatGetExistingAccidsOfMemberRolesParam;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16253b.getServerId().longValue());
        bVar.a(this.f16253b.getChannelId().longValue());
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = this.f16253b.getAccids().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        bVar.a(jSONArray.toString());
        com.netease.nimlib.log.b.J("************ QChatGetExistingAccidsOfMemberRolesRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), this.f16253b.toString());
        com.netease.nimlib.log.b.J("************ QChatGetExistingAccidsOfMemberRolesRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 79;
    }
}
