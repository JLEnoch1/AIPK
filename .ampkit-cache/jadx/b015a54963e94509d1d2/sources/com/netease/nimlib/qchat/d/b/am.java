package com.netease.nimlib.qchat.d.b;

import android.text.TextUtils;
import com.netease.nimlib.sdk.qchat.param.QChatGetCommentatorsParam;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
public class am extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f16251b;

    public am(QChatGetCommentatorsParam qChatGetCommentatorsParam) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f16251b = cVar;
        cVar.a(1, qChatGetCommentatorsParam.getServerId());
        cVar.a(2, qChatGetCommentatorsParam.getChannelId());
        cVar.a(3, qChatGetCommentatorsParam.getMessageServerId());
        cVar.a(5, qChatGetCommentatorsParam.getType());
        Integer limit = qChatGetCommentatorsParam.getLimit();
        if (limit != null) {
            cVar.a(4, limit.intValue());
        }
        String pageToken = qChatGetCommentatorsParam.getPageToken();
        if (TextUtils.isEmpty(pageToken)) {
            return;
        }
        cVar.a(6, pageToken);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16251b);
        com.netease.nimlib.log.b.J("************ QChatGetCommentatorsRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16251b);
        com.netease.nimlib.log.b.J("************ QChatGetCommentatorsRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 25;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return ei.l;
    }
}
