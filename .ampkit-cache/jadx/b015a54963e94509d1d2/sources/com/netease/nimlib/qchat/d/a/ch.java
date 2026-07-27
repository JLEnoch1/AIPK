package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeOperateType;
import com.netease.nimlib.sdk.qchat.model.QChatChannelIdInfo;
import com.netease.nimlib.sdk.qchat.result.QChatSubscribeChannelAsVisitorResult;
import com.netease.nimlib.sdk.qchat.result.QChatSubscribeServerAsVisitorResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ch extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.qchat.d.c.db dbVar = (com.netease.nimlib.qchat.d.c.db) aVar;
        com.netease.nimlib.biz.d.a aVarB = b(aVar);
        if (aVarB instanceof com.netease.nimlib.qchat.d.b.cv) {
            com.netease.nimlib.qchat.d.b.cv cvVar = (com.netease.nimlib.qchat.d.b.cv) aVarB;
            List<Long> listE = cvVar.e();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (listE != null) {
                List<QChatChannelIdInfo> listA = dbVar.a();
                arrayList = new ArrayList(listE);
                arrayList2 = new ArrayList(listA.size());
                Iterator<QChatChannelIdInfo> it = listA.iterator();
                while (it.hasNext()) {
                    Long serverId = it.next().getServerId();
                    arrayList.remove(serverId);
                    arrayList2.add(serverId);
                }
            }
            com.netease.nimlib.qchat.d.a().a(arrayList, cvVar.d() == QChatSubscribeOperateType.UN_SUB);
            a(aVar, new QChatSubscribeServerAsVisitorResult(arrayList2));
            return;
        }
        if (aVarB instanceof com.netease.nimlib.qchat.d.b.cs) {
            com.netease.nimlib.qchat.d.b.cs csVar = (com.netease.nimlib.qchat.d.b.cs) aVarB;
            List<QChatChannelIdInfo> listE2 = csVar.e();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            if (listE2 != null) {
                List<QChatChannelIdInfo> listA2 = dbVar.a();
                arrayList3 = new ArrayList(listE2);
                arrayList4 = new ArrayList(listA2);
                Iterator<QChatChannelIdInfo> it2 = listA2.iterator();
                while (it2.hasNext()) {
                    arrayList3.remove(it2.next());
                }
            }
            com.netease.nimlib.qchat.d.a().b(arrayList3, csVar.d() == QChatSubscribeOperateType.UN_SUB);
            a(aVar, new QChatSubscribeChannelAsVisitorResult(arrayList4));
        }
    }
}
