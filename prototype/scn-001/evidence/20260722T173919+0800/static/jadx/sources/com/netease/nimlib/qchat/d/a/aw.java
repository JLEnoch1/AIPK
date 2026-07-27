package com.netease.nimlib.qchat.d.a;

import android.text.TextUtils;
import com.netease.nimlib.qchat.cache.QChatLocalMessageCacheDBHelper;
import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import com.netease.nimlib.sdk.qchat.param.QChatGetMessageHistoryParam;
import com.netease.nimlib.sdk.qchat.result.QChatGetMessageHistoryResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class aw extends cn {
    private boolean b(QChatGetMessageHistoryParam qChatGetMessageHistoryParam) {
        Boolean boolIsIncludeLocalMessages;
        return (qChatGetMessageHistoryParam == null || (boolIsIncludeLocalMessages = qChatGetMessageHistoryParam.isIncludeLocalMessages()) == null || !boolIsIncludeLocalMessages.booleanValue()) ? false : true;
    }

    private QChatGetMessageHistoryParam d(com.netease.nimlib.biz.e.a aVar) {
        try {
            com.netease.nimlib.biz.d.a aVarB = super.b(aVar);
            if (!(aVarB instanceof com.netease.nimlib.qchat.d.b.ba)) {
                return null;
            }
            com.netease.nimlib.qchat.d.b.ba baVar = (com.netease.nimlib.qchat.d.b.ba) aVarB;
            QChatGetMessageHistoryParam qChatGetMessageHistoryParamA = com.netease.nimlib.qchat.d.a.a(baVar.d());
            if (qChatGetMessageHistoryParamA != null) {
                qChatGetMessageHistoryParamA.setIncludeLocalMessages(baVar.e());
            }
            return qChatGetMessageHistoryParamA;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, (Object) null);
            return;
        }
        com.netease.nimlib.qchat.d.c.bd bdVar = (com.netease.nimlib.qchat.d.c.bd) aVar;
        QChatGetMessageHistoryParam qChatGetMessageHistoryParamD = d(aVar);
        if (b(qChatGetMessageHistoryParamD)) {
            a(aVar, new QChatGetMessageHistoryResult(a(a(a(qChatGetMessageHistoryParamD), bdVar.a(), qChatGetMessageHistoryParamD.isReverse()), qChatGetMessageHistoryParamD.getLimit())));
        } else {
            a(aVar, new QChatGetMessageHistoryResult(bdVar.a()));
        }
    }

    private List<QChatMessage> a(QChatGetMessageHistoryParam qChatGetMessageHistoryParam) {
        return QChatLocalMessageCacheDBHelper.rawQuery(qChatGetMessageHistoryParam);
    }

    private void a(QChatMessage qChatMessage) {
        QChatLocalMessageCacheDBHelper.deleteMessage(qChatMessage);
    }

    protected List<QChatMessage> a(List<QChatMessage> list, List<QChatMessage> list2, Boolean bool) {
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return list2;
        }
        if (com.netease.nimlib.o.f.c((Collection) list2)) {
            return list;
        }
        Set<String> setA = a(list2);
        int i = 0;
        boolean z = bool != null && bool.booleanValue();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i < list.size() && i2 < list2.size()) {
            QChatMessage qChatMessage = list.get(i);
            QChatMessage qChatMessage2 = list2.get(i2);
            if (setA.contains(qChatMessage.getUuid())) {
                a(qChatMessage);
            } else if (z) {
                if (qChatMessage.getTime() <= qChatMessage2.getTime()) {
                    arrayList.add(qChatMessage);
                } else if (qChatMessage.getTime() > qChatMessage2.getTime()) {
                    arrayList.add(qChatMessage2);
                    i2++;
                }
            } else if (qChatMessage.getTime() >= qChatMessage2.getTime()) {
                arrayList.add(qChatMessage);
            } else if (qChatMessage.getTime() < qChatMessage2.getTime()) {
                arrayList.add(qChatMessage2);
                i2++;
            }
            i++;
        }
        while (i < list.size()) {
            arrayList.add(list.get(i));
            i++;
        }
        while (i2 < list2.size()) {
            arrayList.add(list2.get(i2));
            i2++;
        }
        return arrayList;
    }

    private Set<String> a(List<QChatMessage> list) {
        HashSet hashSet = new HashSet();
        Iterator<QChatMessage> it = list.iterator();
        while (it.hasNext()) {
            String uuid = it.next().getUuid();
            if (!TextUtils.isEmpty(uuid)) {
                hashSet.add(uuid);
            }
        }
        return hashSet;
    }

    private List<QChatMessage> a(List<QChatMessage> list, Integer num) {
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return Collections.emptyList();
        }
        if (num == null || num.intValue() <= 0) {
            num = 100;
        }
        return list.size() > num.intValue() ? list.subList(0, num.intValue()) : list;
    }
}
