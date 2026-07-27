package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import com.netease.nimlib.sdk.qchat.model.QChatMessageQueryOption;
import com.netease.nimlib.sdk.qchat.model.QChatMessageRefer;
import com.netease.nimlib.sdk.qchat.param.QChatGetThreadMessagesParam;

/* JADX INFO: loaded from: classes4.dex */
public class bn extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f16282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f16283c;
    private final String d;
    private final long e;
    private final long f;
    private final String g;
    private final QChatMessageQueryOption h;

    public bn(QChatGetThreadMessagesParam qChatGetThreadMessagesParam) {
        QChatMessage message = qChatGetThreadMessagesParam.getMessage();
        this.f16282b = message.getQChatServerId();
        this.f16283c = message.getQChatChannelId();
        if (message.isRootThread()) {
            this.d = message.getFromAccount();
            this.e = message.getTime();
            this.f = message.getMsgIdServer();
            this.g = message.getUuid();
        } else {
            QChatMessageRefer threadRefer = message.getThreadRefer();
            this.d = threadRefer.getFromAccount();
            this.e = threadRefer.getTime();
            this.f = threadRefer.getMsgIdServer();
            this.g = threadRefer.getUuid();
        }
        this.h = qChatGetThreadMessagesParam.getMessageQueryOption();
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.log.b.J("************ QChatGetThreadMessagesRequest begin ****************");
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, this.f16282b);
        cVar.a(2, this.f16283c);
        cVar.a(3, this.d);
        cVar.a(7, this.e);
        cVar.a(14, this.f);
        cVar.a(13, this.g);
        bVar.a(cVar);
        com.netease.nimlib.push.packet.b.c cVar2 = new com.netease.nimlib.push.packet.b.c();
        Long fromTime = this.h.getFromTime();
        if (fromTime != null) {
            cVar2.a(1, fromTime.longValue());
        }
        Long toTime = this.h.getToTime();
        if (toTime != null) {
            cVar2.a(2, toTime.longValue());
        }
        Long excludeMessageId = this.h.getExcludeMessageId();
        if (excludeMessageId != null) {
            cVar2.a(3, excludeMessageId.longValue());
        }
        Integer limit = this.h.getLimit();
        if (limit != null) {
            cVar2.a(4, limit.intValue());
        }
        Boolean boolIsReverse = this.h.isReverse();
        if (boolIsReverse != null) {
            cVar2.a(5, boolIsReverse.booleanValue() ? 1 : 0);
        }
        bVar.a(cVar2);
        com.netease.nimlib.log.b.a(b(), c(), "thread", cVar);
        com.netease.nimlib.log.b.a(b(), c(), "QChatQueryThreadMsgHistoryTag", cVar2);
        com.netease.nimlib.log.b.J("************ QChatGetThreadMessagesRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 101;
    }
}
