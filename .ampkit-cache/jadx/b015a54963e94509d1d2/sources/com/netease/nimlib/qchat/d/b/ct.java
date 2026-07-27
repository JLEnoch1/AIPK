package com.netease.nimlib.qchat.d.b;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeOperateType;
import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeType;
import com.netease.nimlib.sdk.qchat.model.QChatChannelIdInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ct extends cu {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<QChatChannelIdInfo> f16325b;

    public ct(QChatSubscribeType qChatSubscribeType, QChatSubscribeOperateType qChatSubscribeOperateType, List<QChatChannelIdInfo> list) {
        super(qChatSubscribeType.getValue(), qChatSubscribeOperateType);
        this.f16325b = list;
    }

    @Override // com.netease.nimlib.qchat.d.b.cu, com.netease.nimlib.biz.d.a
    @NonNull
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.log.b.J("************ QChatSubscribeChannelRequest begin ****************");
        com.netease.nimlib.push.packet.c.b bVarA = super.a();
        List<QChatChannelIdInfo> list = this.f16325b;
        if (list != null && list.size() > 0) {
            ArrayList arrayList = new ArrayList(this.f16325b.size());
            for (QChatChannelIdInfo qChatChannelIdInfo : this.f16325b) {
                com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
                if (qChatChannelIdInfo.getServerId() != null) {
                    cVar.a(1, qChatChannelIdInfo.getServerId().longValue());
                }
                if (qChatChannelIdInfo.getChannelId() != null) {
                    cVar.a(2, qChatChannelIdInfo.getChannelId().longValue());
                }
                arrayList.add(cVar);
            }
            com.netease.nimlib.push.packet.c.d.a(bVarA, (Collection<?>) arrayList);
        }
        com.netease.nimlib.log.b.a(b(), c(), "channelIds", this.f16325b);
        com.netease.nimlib.log.b.J("************ QChatSubscribeChannelRequest end ****************");
        return bVarA;
    }

    public List<QChatChannelIdInfo> d() {
        return this.f16325b;
    }
}
