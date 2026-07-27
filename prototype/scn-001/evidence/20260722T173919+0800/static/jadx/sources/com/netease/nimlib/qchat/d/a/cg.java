package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeType;
import com.netease.nimlib.sdk.qchat.model.QChatChannelIdInfo;
import com.netease.nimlib.sdk.qchat.model.QChatUnreadInfo;
import com.netease.nimlib.sdk.qchat.result.QChatSubscribeAllChannelResult;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class cg extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        if (b(aVar) instanceof com.netease.nimlib.qchat.d.b.cq) {
            com.netease.nimlib.qchat.d.c.da daVar = (com.netease.nimlib.qchat.d.c.da) aVar;
            com.netease.nimlib.qchat.d.b.cq cqVar = (com.netease.nimlib.qchat.d.b.cq) b(aVar);
            List<QChatUnreadInfo> listA = daVar.a();
            List<Long> listB = daVar.b();
            if (listA != null) {
                HashSet hashSet = new HashSet();
                Iterator<QChatUnreadInfo> it = listA.iterator();
                while (it.hasNext()) {
                    hashSet.add(Long.valueOf(it.next().getServerId()));
                }
                com.netease.nimlib.qchat.d.a().f(new ArrayList(hashSet));
            }
            a(aVar, new QChatSubscribeAllChannelResult(listA, listB));
            ArrayList arrayList = new ArrayList();
            if (listA != null) {
                for (QChatUnreadInfo qChatUnreadInfo : listA) {
                    arrayList.add(new QChatChannelIdInfo(qChatUnreadInfo.getServerId(), qChatUnreadInfo.getChannelId()));
                }
            }
            QChatSubscribeType qChatSubscribeTypeTypeOfValue = QChatSubscribeType.typeOfValue(cqVar.d());
            com.netease.nimlib.qchat.d.a().b((List<QChatChannelIdInfo>) arrayList, qChatSubscribeTypeTypeOfValue, false);
            if (qChatSubscribeTypeTypeOfValue == null || qChatSubscribeTypeTypeOfValue.getValue() >= QChatSubscribeType.CHANNEL_MSG_TYPING.getValue()) {
                return;
            }
            com.netease.nimlib.qchat.d.a().e(listA);
        }
    }
}
