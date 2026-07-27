package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.model.QChatChannelIdInfo;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelUnreadInfosResult;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class bl extends cn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16233a = 3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<QChatChannelIdInfo, Integer> f16234b = new ConcurrentHashMap();

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            if (b(aVar) instanceof com.netease.nimlib.qchat.d.b.bo) {
                com.netease.nimlib.qchat.d.b.bo boVar = (com.netease.nimlib.qchat.d.b.bo) b(aVar);
                if (boVar.d() != null) {
                    for (QChatChannelIdInfo qChatChannelIdInfo : boVar.d()) {
                        this.f16234b.put(new QChatChannelIdInfo(qChatChannelIdInfo.getServerId().longValue(), qChatChannelIdInfo.getChannelId().longValue()), 0);
                    }
                }
            }
            com.netease.nimlib.qchat.d.c.br brVar = (com.netease.nimlib.qchat.d.c.br) aVar;
            a(aVar, new QChatGetChannelUnreadInfosResult(brVar.a()));
            com.netease.nimlib.qchat.d.a().e(brVar.a());
            return;
        }
        a(aVar, null);
        if (aVar.r() == 408 && (b(aVar) instanceof com.netease.nimlib.qchat.d.b.bo)) {
            com.netease.nimlib.qchat.d.b.bo boVar2 = (com.netease.nimlib.qchat.d.b.bo) b(aVar);
            if (boVar2.d() != null) {
                ArrayList arrayList = new ArrayList();
                for (QChatChannelIdInfo qChatChannelIdInfo2 : boVar2.d()) {
                    QChatChannelIdInfo qChatChannelIdInfo3 = new QChatChannelIdInfo(qChatChannelIdInfo2.getServerId().longValue(), qChatChannelIdInfo2.getChannelId().longValue());
                    if (com.netease.nimlib.qchat.d.a().c(qChatChannelIdInfo3)) {
                        if (!this.f16234b.containsKey(qChatChannelIdInfo3)) {
                            this.f16234b.put(qChatChannelIdInfo3, 0);
                        }
                        Map<QChatChannelIdInfo, Integer> map = this.f16234b;
                        map.put(qChatChannelIdInfo3, Integer.valueOf(map.get(qChatChannelIdInfo3).intValue() + 1));
                        arrayList.add(new QChatChannelIdInfo(qChatChannelIdInfo2.getServerId().longValue(), qChatChannelIdInfo2.getChannelId().longValue()));
                    }
                }
                if (arrayList.size() > 0) {
                    com.netease.nimlib.qchat.e.j().b(new com.netease.nimlib.qchat.d.b.bo(arrayList));
                }
            }
        }
    }
}
