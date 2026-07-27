package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatGetExistingChannelBlackWhiteRolesParam;
import java.util.Iterator;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class aa extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final QChatGetExistingChannelBlackWhiteRolesParam f16239b;

    public aa(QChatGetExistingChannelBlackWhiteRolesParam qChatGetExistingChannelBlackWhiteRolesParam) {
        this.f16239b = qChatGetExistingChannelBlackWhiteRolesParam;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, this.f16239b.getServerId().longValue());
        cVar.a(2, this.f16239b.getChannelId().longValue());
        cVar.a(3, this.f16239b.getType().getValue());
        JSONArray jSONArray = new JSONArray();
        Iterator<Long> it = this.f16239b.getRoleIds().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().longValue());
        }
        cVar.a(4, jSONArray.toString());
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(cVar);
        com.netease.nimlib.log.b.J("************ QChatGetChannelBlackWhiteRolesRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", cVar);
        com.netease.nimlib.log.b.J("************ QChatGetChannelBlackWhiteRolesRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 58;
    }
}
