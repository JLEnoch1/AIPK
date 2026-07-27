package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatUpdateServerRolePrioritiesParam;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ds extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final QChatUpdateServerRolePrioritiesParam f16357b;

    public ds(QChatUpdateServerRolePrioritiesParam qChatUpdateServerRolePrioritiesParam) {
        this.f16357b = qChatUpdateServerRolePrioritiesParam;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16357b.getServerId().longValue());
        bVar.b(this.f16357b.getRoleIdPriorityMap().size());
        for (Map.Entry<Long, Long> entry : this.f16357b.getRoleIdPriorityMap().entrySet()) {
            com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
            cVar.a(2, entry.getKey().longValue());
            cVar.a(7, entry.getValue().longValue());
            bVar.a(cVar);
        }
        com.netease.nimlib.log.b.J("************ QChatUpdateServerRolePrioritiesRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), this.f16357b.toString());
        com.netease.nimlib.log.b.J("************ QChatUpdateServerRolePrioritiesRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 80;
    }
}
