package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeOperateType;
import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeType;
import com.netease.nimlib.sdk.qchat.model.QChatChannelIdInfo;
import com.netease.nimlib.sdk.qchat.model.QChatUnreadInfo;
import com.netease.nimlib.sdk.qchat.result.QChatSubscribeChannelResult;
import com.netease.nimlib.sdk.qchat.result.QChatSubscribeServerResult;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ci extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        boolean z;
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.qchat.d.c.dc dcVar = (com.netease.nimlib.qchat.d.c.dc) aVar;
        if (dcVar.a() != null) {
            HashSet hashSet = new HashSet();
            Iterator<QChatUnreadInfo> it = dcVar.a().iterator();
            while (it.hasNext()) {
                hashSet.add(Long.valueOf(it.next().getServerId()));
            }
            com.netease.nimlib.qchat.d.a().f(new ArrayList(hashSet));
        }
        if (b(aVar) instanceof com.netease.nimlib.qchat.d.b.cw) {
            List<QChatChannelIdInfo> listB = dcVar.b();
            ArrayList arrayList = new ArrayList(listB.size());
            Iterator<QChatChannelIdInfo> it2 = listB.iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next().getServerId());
            }
            a(aVar, new QChatSubscribeServerResult(arrayList));
            com.netease.nimlib.qchat.d.b.cw cwVar = (com.netease.nimlib.qchat.d.b.cw) b(aVar);
            z = cwVar.f() == QChatSubscribeOperateType.UN_SUB;
            com.netease.nimlib.qchat.d.a().a(cwVar.d(), QChatSubscribeType.typeOfValue(cwVar.e()), z);
            if (z) {
                com.netease.nimlib.qchat.d.a().a(cwVar.d());
            }
            if (cwVar.f() == QChatSubscribeOperateType.SUB) {
                com.netease.nimlib.push.packet.a aVarJ = dcVar.j();
                if (aVarJ != null) {
                    com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "remove failed subscribe service list", arrayList);
                }
                com.netease.nimlib.qchat.d.a().a((List<Long>) arrayList, QChatSubscribeType.typeOfValue(cwVar.e()), true);
                return;
            }
            return;
        }
        if (b(aVar) instanceof com.netease.nimlib.qchat.d.b.ct) {
            a(aVar, new QChatSubscribeChannelResult(dcVar.a(), dcVar.b()));
            com.netease.nimlib.qchat.d.b.ct ctVar = (com.netease.nimlib.qchat.d.b.ct) b(aVar);
            z = ctVar.f() == QChatSubscribeOperateType.UN_SUB;
            QChatSubscribeType qChatSubscribeTypeTypeOfValue = QChatSubscribeType.typeOfValue(ctVar.e());
            com.netease.nimlib.qchat.d.a().b(ctVar.d(), qChatSubscribeTypeTypeOfValue, z);
            if (z) {
                com.netease.nimlib.qchat.d.a().b(ctVar.d());
            }
            if (ctVar.f() == QChatSubscribeOperateType.SUB) {
                com.netease.nimlib.push.packet.a aVarJ2 = dcVar.j();
                if (aVarJ2 != null) {
                    com.netease.nimlib.log.b.a(aVarJ2.j(), aVarJ2.k(), "remove failed subscribe channel list", dcVar.b());
                }
                com.netease.nimlib.qchat.d.a().b(dcVar.b(), qChatSubscribeTypeTypeOfValue, true);
            }
            if (qChatSubscribeTypeTypeOfValue == null || qChatSubscribeTypeTypeOfValue.getValue() >= QChatSubscribeType.CHANNEL_MSG_TYPING.getValue()) {
                return;
            }
            com.netease.nimlib.qchat.d.a().e(dcVar.a());
        }
    }
}
