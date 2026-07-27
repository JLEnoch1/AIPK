package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.model.QChatChannelIdInfo;
import com.netease.nimlib.sdk.team.model.MemberChangeAttachment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class bo extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<QChatChannelIdInfo> f16284b;

    public bo(List<QChatChannelIdInfo> list) {
        this.f16284b = list;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        List<QChatChannelIdInfo> list = this.f16284b;
        if (list != null && list.size() > 0) {
            ArrayList arrayList = new ArrayList(this.f16284b.size());
            for (QChatChannelIdInfo qChatChannelIdInfo : this.f16284b) {
                com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
                cVar.a(1, qChatChannelIdInfo.getServerId().longValue());
                cVar.a(2, qChatChannelIdInfo.getChannelId().longValue());
                arrayList.add(cVar);
            }
            com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) arrayList);
        }
        com.netease.nimlib.log.b.J("************ QChatGetUnreadInfosRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), MemberChangeAttachment.TAG_ACCOUNTS, this.f16284b);
        com.netease.nimlib.log.b.J("************ QChatGetUnreadInfosRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 27;
    }

    public List<QChatChannelIdInfo> d() {
        return this.f16284b;
    }
}
