package com.netease.nimlib.qchat.d.b;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeOperateType;
import com.netease.nimlib.sdk.qchat.model.QChatChannelIdInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class cs extends cr {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<QChatChannelIdInfo> f16324b;

    public cs(QChatSubscribeOperateType qChatSubscribeOperateType, List<QChatChannelIdInfo> list) {
        super(6, qChatSubscribeOperateType);
        this.f16324b = list;
    }

    @Override // com.netease.nimlib.qchat.d.b.cr, com.netease.nimlib.biz.d.a
    @NonNull
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.log.b.J("************ QChatSubscribeChannelAsVisitorRequest begin ****************");
        com.netease.nimlib.push.packet.c.b bVarA = super.a();
        com.netease.nimlib.log.b.J("************ QChatSubscribeChannelAsVisitorRequest end ****************");
        return bVarA;
    }

    public List<QChatChannelIdInfo> e() {
        return this.f16324b;
    }

    @Override // com.netease.nimlib.qchat.d.b.cr
    public com.netease.nimlib.push.packet.c.b a(com.netease.nimlib.push.packet.c.b bVar) {
        ArrayList arrayList = new ArrayList();
        List<QChatChannelIdInfo> list = this.f16324b;
        if (list != null && list.size() > 0) {
            for (QChatChannelIdInfo qChatChannelIdInfo : this.f16324b) {
                com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
                if (qChatChannelIdInfo != null) {
                    if (qChatChannelIdInfo.getServerId() != null) {
                        cVar.a(1, qChatChannelIdInfo.getServerId().longValue());
                    }
                    if (qChatChannelIdInfo.getChannelId() != null) {
                        cVar.a(2, qChatChannelIdInfo.getChannelId().longValue());
                    }
                    arrayList.add(cVar);
                }
            }
            com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) arrayList);
        }
        com.netease.nimlib.log.b.a(b(), c(), "channelIds", arrayList);
        return bVar;
    }
}
