package com.netease.nimlib.biz.c.j;

import android.text.TextUtils;
import com.netease.nimlib.biz.c.i;
import com.netease.nimlib.biz.d.k.m;
import com.netease.nimlib.biz.e.k.f;
import com.netease.nimlib.biz.e.k.j;
import com.netease.nimlib.biz.e.k.o;
import com.netease.nimlib.biz.e.k.p;
import com.netease.nimlib.i.l;
import com.netease.nimlib.sdk.msg.model.HandleQuickCommentOption;
import com.netease.nimlib.sdk.msg.model.MessageKey;
import com.netease.nimlib.sdk.msg.model.QuickCommentOption;
import com.netease.nimlib.sdk.msg.model.QuickCommentOptionWrapper;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageQuickCommentType;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.v2.g.k;
import com.netease.nimlib.v2.i.b.g;
import com.netease.nimlib.v2.i.b.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class c extends i {
    private List<com.netease.nimlib.v2.i.a.a> b(j jVar) {
        List<com.netease.nimlib.v2.i.a.a> listD;
        com.netease.nimlib.biz.d.k.i iVar = (com.netease.nimlib.biz.d.k.i) b((com.netease.nimlib.biz.e.a) jVar);
        return (iVar == null || (listD = iVar.d()) == null) ? new ArrayList(0) : listD;
    }

    private HashMap<String, QuickCommentOptionWrapper> c(j jVar) {
        List<com.netease.nimlib.push.packet.b.c> listA = jVar.a();
        if (listA == null) {
            listA = new ArrayList<>(0);
        }
        HashMap<String, QuickCommentOptionWrapper> map = new HashMap<>(listA.size() << 1);
        Iterator<com.netease.nimlib.push.packet.b.c> it = listA.iterator();
        while (it.hasNext()) {
            QuickCommentOptionWrapper quickCommentOptionWrapperFromProperty = QuickCommentOptionWrapper.fromProperty(it.next());
            MessageKey key = quickCommentOptionWrapperFromProperty.getKey();
            if (key != null) {
                String uuid = key.getUuid();
                if (!TextUtils.isEmpty(uuid)) {
                    map.put(uuid, quickCommentOptionWrapperFromProperty);
                }
            }
        }
        return map;
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, (Object) null);
            return;
        }
        if (aVar instanceof f) {
            a((f) aVar);
            return;
        }
        if (aVar instanceof p) {
            a((p) aVar);
            return;
        }
        if (aVar instanceof com.netease.nimlib.biz.e.k.e) {
            a((com.netease.nimlib.biz.e.k.e) aVar);
        } else if (aVar instanceof o) {
            a((o) aVar);
        } else if (aVar instanceof j) {
            a((j) aVar);
        }
    }

    private void a(f fVar) {
        com.netease.nimlib.biz.d.k.c cVar = (com.netease.nimlib.biz.d.k.c) b(fVar);
        if (cVar == null) {
            com.netease.nimlib.log.c.b.a.d("QuickCommentResponseHandler", "retrieveRequest failed");
            a(fVar, (Object) null);
            return;
        }
        long jA = fVar.a();
        IMMessageImpl iMMessageImplA = a(cVar.d());
        if (iMMessageImplA == null) {
            com.netease.nimlib.log.c.b.a.d("QuickCommentResponseHandler", "add: msg not in db");
            a(fVar, (Object) null);
        } else if (!iMMessageImplA.hasPulledQuickComment()) {
            com.netease.nimlib.log.c.b.a.d("QuickCommentResponseHandler", "add: sync quick comment to enable the table");
            a(fVar, cVar, jA, iMMessageImplA);
        } else {
            a(iMMessageImplA, jA);
            a(iMMessageImplA.getUuid(), new QuickCommentOption(a(), cVar.e(), jA, cVar.f()));
            a(fVar, cVar, jA, iMMessageImplA);
        }
    }

    private void a(f fVar, com.netease.nimlib.biz.d.k.c cVar, long j, IMMessageImpl iMMessageImpl) {
        a(fVar, (Object) null);
        if (cVar == null || !(cVar.j() instanceof k)) {
            return;
        }
        com.netease.nimlib.i.c.a(new g(com.netease.nimlib.v2.i.b.i.a(iMMessageImpl.getMessageKey()), a(), cVar.e(), j, cVar.f()));
    }

    private void a(p pVar) {
        m mVar = (m) b(pVar);
        IMMessageImpl iMMessageImplA = a(mVar.d());
        if (iMMessageImplA == null) {
            com.netease.nimlib.log.c.b.a.d("QuickCommentResponseHandler", "remove: msg not in db");
            a(pVar, (Object) null);
            return;
        }
        long jA = pVar.a();
        if (!iMMessageImplA.hasPulledQuickComment()) {
            com.netease.nimlib.log.c.b.a.d("QuickCommentResponseHandler", "remove: sync quick comment to enable the table");
            a(pVar, mVar, jA, iMMessageImplA);
        } else {
            a(iMMessageImplA, jA);
            MsgDBHelper.deleteQuickComment(iMMessageImplA.getUuid(), a(), mVar.e());
            a(pVar, mVar, jA, iMMessageImplA);
        }
    }

    private void a(p pVar, m mVar, long j, IMMessageImpl iMMessageImpl) {
        a(pVar, (Object) null);
        if (mVar == null || !(mVar.j() instanceof k)) {
            return;
        }
        com.netease.nimlib.i.c.a(new h(V2NIMMessageQuickCommentType.V2NIM_MESSAGE_QUICK_COMMENT_TYPE_REMOVE, new g(com.netease.nimlib.v2.i.b.i.a(iMMessageImpl.getMessageKey()), com.netease.nimlib.e.b(), mVar.e(), j, mVar.f())));
    }

    private void a(com.netease.nimlib.biz.e.k.e eVar) {
        String uuid;
        IMMessageImpl iMMessageImplQueryMessageByUuid;
        HandleQuickCommentOption handleQuickCommentOption = new HandleQuickCommentOption(eVar.a(), eVar.b());
        MessageKey key = handleQuickCommentOption.getKey();
        QuickCommentOption commentOption = handleQuickCommentOption.getCommentOption();
        if (key != null && commentOption != null && (iMMessageImplQueryMessageByUuid = MsgDBHelper.queryMessageByUuid((uuid = key.getUuid()))) != null && iMMessageImplQueryMessageByUuid.hasPulledQuickComment()) {
            com.netease.nimlib.log.c.b.a.d("QuickCommentResponseHandler", "notify add: msg not exist or has not sync yet");
            a(uuid, commentOption);
            a(iMMessageImplQueryMessageByUuid, commentOption.getTime());
        }
        com.netease.nimlib.i.c.a(handleQuickCommentOption);
    }

    private void a(o oVar) {
        String uuid;
        IMMessageImpl iMMessageImplQueryMessageByUuid;
        HandleQuickCommentOption handleQuickCommentOption = new HandleQuickCommentOption(oVar.a(), oVar.b());
        MessageKey key = handleQuickCommentOption.getKey();
        QuickCommentOption commentOption = handleQuickCommentOption.getCommentOption();
        if (key != null && commentOption != null && (iMMessageImplQueryMessageByUuid = MsgDBHelper.queryMessageByUuid((uuid = key.getUuid()))) != null && iMMessageImplQueryMessageByUuid.hasPulledQuickComment()) {
            com.netease.nimlib.log.c.b.a.d("QuickCommentResponseHandler", "notify remove: msg not exist or has not sync yet");
            MsgDBHelper.deleteQuickComment(uuid, commentOption.getFromAccount(), commentOption.getReplyType());
            a(iMMessageImplQueryMessageByUuid, commentOption.getTime());
        }
        com.netease.nimlib.i.c.b(handleQuickCommentOption);
    }

    private void a(j jVar) {
        List<com.netease.nimlib.v2.i.a.a> listB = b(jVar);
        int size = listB.size();
        HashMap<String, QuickCommentOptionWrapper> mapC = c(jVar);
        com.netease.nimlib.biz.d.a aVarB = b((com.netease.nimlib.biz.e.a) jVar);
        boolean z = aVarB != null && aVarB.m();
        ArrayList<QuickCommentOptionWrapper> arrayList = new ArrayList(size);
        for (com.netease.nimlib.v2.i.a.a aVar : listB) {
            IMMessageImpl iMMessageImplA = a(aVar);
            if (z || iMMessageImplA != null) {
                String messageClientId = aVar.getMessageClientId();
                QuickCommentOptionWrapper quickCommentOptionWrapper = mapC.get(messageClientId);
                if (quickCommentOptionWrapper != null && quickCommentOptionWrapper.isModify()) {
                    MsgDBHelper.deleteQuickComment(messageClientId);
                    MsgDBHelper.saveQuickComment(messageClientId, quickCommentOptionWrapper.getQuickCommentList());
                } else {
                    quickCommentOptionWrapper = new QuickCommentOptionWrapper(aVar.getMessageKey(), MsgDBHelper.queryQuickCommentByUuid(messageClientId), false, quickCommentOptionWrapper == null ? aVar.getQuickCommentUpdateTime() : quickCommentOptionWrapper.getTime());
                }
                if (iMMessageImplA != null) {
                    a(iMMessageImplA, quickCommentOptionWrapper.getTime());
                }
                arrayList.add(quickCommentOptionWrapper);
            }
        }
        if (aVarB == null || !(aVarB.j() instanceof l)) {
            return;
        }
        l lVar = (l) aVarB.j();
        if (aVarB.j() instanceof k) {
            HashMap map = new HashMap();
            Iterator<com.netease.nimlib.v2.i.a.a> it = listB.iterator();
            while (it.hasNext()) {
                map.put(it.next().getMessageClientId(), new ArrayList(0));
            }
            for (QuickCommentOptionWrapper quickCommentOptionWrapper2 : arrayList) {
                ArrayList arrayList2 = new ArrayList();
                Iterator<QuickCommentOption> it2 = quickCommentOptionWrapper2.getQuickCommentList().iterator();
                while (it2.hasNext()) {
                    arrayList2.add(com.netease.nimlib.v2.i.a.b.a(quickCommentOptionWrapper2, it2.next()));
                }
                map.put(quickCommentOptionWrapper2.getKey().getUuid(), arrayList2);
            }
            lVar.a(jVar.r()).a(map).o();
            return;
        }
        lVar.a(jVar.r()).a(arrayList).o();
    }

    private void a(IMMessageImpl iMMessageImpl, long j) {
        com.netease.nimlib.log.c.b.a.d("QuickCommentResponseHandler", "do update time tag, time=" + j);
        iMMessageImpl.setQuickCommentUpdateTime(j);
        MsgDBHelper.updateMessage(iMMessageImpl);
    }

    private void a(String str, QuickCommentOption quickCommentOption) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(quickCommentOption);
        MsgDBHelper.saveQuickComment(str, arrayList);
    }

    private IMMessageImpl a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return MsgDBHelper.queryMessageByUuid(str);
    }

    private IMMessageImpl a(com.netease.nimlib.v2.i.a.a aVar) {
        if (aVar == null) {
            return null;
        }
        return a(aVar.getMessageClientId());
    }
}
