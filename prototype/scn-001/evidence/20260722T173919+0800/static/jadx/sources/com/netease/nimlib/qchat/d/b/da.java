package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatUpdateChannelBlackWhiteMembersParam;
import java.util.Iterator;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class da extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final QChatUpdateChannelBlackWhiteMembersParam f16336b;

    public da(QChatUpdateChannelBlackWhiteMembersParam qChatUpdateChannelBlackWhiteMembersParam) {
        this.f16336b = qChatUpdateChannelBlackWhiteMembersParam;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, this.f16336b.getServerId().longValue());
        cVar.a(2, this.f16336b.getChannelId().longValue());
        cVar.a(3, this.f16336b.getType().getValue());
        cVar.a(4, this.f16336b.getOperateType().getValue());
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = this.f16336b.getToAccids().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        cVar.a(5, jSONArray.toString());
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(cVar);
        com.netease.nimlib.log.b.J("************ QChatUpdateChannelBlackWhiteMembersRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", cVar);
        com.netease.nimlib.log.b.J("************ QChatUpdateChannelBlackWhiteMembersRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 56;
    }
}
