package com.netease.nimlib.v2.m;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.netease.nimlib.i.l;
import com.netease.nimlib.sdk.v2.V2NIMError;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.sdk.v2.V2NIMFailureCallback;
import com.netease.nimlib.sdk.v2.V2NIMSuccessCallback;
import com.netease.nimlib.sdk.v2.conversation.V2NIMConversationListener;
import com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService;
import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType;
import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation;
import com.netease.nimlib.sdk.v2.conversation.option.V2NIMConversationOption;
import com.netease.nimlib.sdk.v2.conversation.params.V2NIMConversationFilter;
import com.netease.nimlib.sdk.v2.conversation.params.V2NIMConversationUpdate;
import com.netease.nimlib.sdk.v2.conversation.result.V2NIMConversationOperationResult;
import com.netease.nimlib.sdk.v2.conversation.result.V2NIMConversationResult;
import com.netease.nimlib.sdk.v2.utils.V2NIMConversationIdUtil;
import com.netease.nimlib.v2.l.b.s;
import com.netease.nimlib.v2.l.b.z;
import com.netease.nimlib.v2.l.c.ag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class c extends j implements V2NIMConversationService {
    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService
    public void addConversationListener(@NonNull V2NIMConversationListener v2NIMConversationListener) {
        if (!b("V2NIMConversationService", "addConversationListener")) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", "addConversationListener checkV2ModeValid failed");
            return;
        }
        if (v2NIMConversationListener == null) {
            com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "addConversationListener listener is null");
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "addConversationListener listener =" + v2NIMConversationListener + " result =" + com.netease.nimlib.v2.k.b.a(v2NIMConversationListener));
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService
    public void clearTotalUnreadCount(V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("clearTotalUnreadCount")) {
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "clearTotalUnreadCount");
        com.netease.nimlib.v2.l.b.b bVar = new com.netease.nimlib.v2.l.b.b();
        bVar.a(b());
        com.netease.nimlib.biz.i.a().a(bVar);
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService
    public void clearUnreadCountByGroupId(@NonNull String str, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("clearUnreadCountByGroupId")) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", "clearUnreadCountByGroupId groupId is empty");
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "clearUnreadCountByGroupId groupId =" + str);
        com.netease.nimlib.v2.l.b.c cVar = new com.netease.nimlib.v2.l.b.c(str);
        cVar.a(b());
        com.netease.nimlib.biz.i.a().a(cVar);
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService
    public void clearUnreadCountByIds(@NonNull List<String> list, V2NIMSuccessCallback<List<V2NIMConversationOperationResult>> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("clearUnreadCountByIds")) {
            return;
        }
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", "clearUnreadCountByIds conversationIds is empty");
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "clearUnreadCountByIds conversationIds =" + list);
        com.netease.nimlib.v2.l.b.d dVar = new com.netease.nimlib.v2.l.b.d(list);
        dVar.a(b());
        com.netease.nimlib.biz.i.a().a(dVar);
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService
    public void clearUnreadCountByTypes(@NonNull List<V2NIMConversationType> list, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("clearUnreadCountByTypes")) {
            return;
        }
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", "clearUnreadCountByTypes conversationTypes is empty");
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "clearUnreadCountByTypes conversationTypes =" + list);
        com.netease.nimlib.v2.l.b.e eVar = new com.netease.nimlib.v2.l.b.e(new HashSet(list));
        eVar.a(b());
        com.netease.nimlib.biz.i.a().a(eVar);
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService
    public void createConversation(@NonNull String str, V2NIMSuccessCallback<V2NIMConversation> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("createConversation") || c(str, "createConversation")) {
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "createConversation conversationId =" + str);
        com.netease.nimlib.v2.l.b.g gVar = new com.netease.nimlib.v2.l.b.g(str);
        gVar.a(b());
        com.netease.nimlib.biz.i.a().a(gVar);
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService
    public void deleteConversation(@NonNull String str, boolean z, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("deleteConversation") || c(str, "deleteConversation")) {
            return;
        }
        com.netease.nimlib.v2.conversation.b.c cVar = (com.netease.nimlib.v2.conversation.b.c) com.netease.nimlib.v2.conversation.cache.a.a().a(str);
        if (cVar != null && cVar.d()) {
            com.netease.nimlib.v2.conversation.cache.a.a().b(str, z);
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            com.netease.nimlib.v2.k.b.a(arrayList);
            com.netease.nimlib.v2.conversation.cache.a.a().i();
            a((Object) null);
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "deleteConversation conversationId =" + str);
        com.netease.nimlib.v2.l.b.j jVar = new com.netease.nimlib.v2.l.b.j(str, z);
        jVar.a(b());
        com.netease.nimlib.biz.i.a().a(jVar);
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService
    public void deleteConversationListByIds(@NonNull List<String> list, boolean z, V2NIMSuccessCallback<List<V2NIMConversationOperationResult>> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("deleteConversationListByIds")) {
            return;
        }
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", "deleteConversationListByIds conversationIds is empty");
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
            return;
        }
        List<V2NIMConversation> listD = com.netease.nimlib.v2.conversation.cache.a.a().d(list);
        ArrayList arrayList = new ArrayList(list);
        final ArrayList arrayList2 = new ArrayList();
        Iterator<V2NIMConversation> it = listD.iterator();
        while (it.hasNext()) {
            com.netease.nimlib.v2.conversation.b.c cVar = (com.netease.nimlib.v2.conversation.b.c) it.next();
            if (cVar.d()) {
                arrayList2.add(cVar.getConversationId());
                arrayList.remove(cVar.getConversationId());
            }
        }
        if (arrayList.isEmpty()) {
            com.netease.nimlib.v2.conversation.cache.a.a().b(arrayList2, z);
            com.netease.nimlib.v2.k.b.a(arrayList2);
            com.netease.nimlib.v2.conversation.cache.a.a().i();
            a(new ArrayList());
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "deleteConversationListByIds conversationIds =" + list);
        com.netease.nimlib.v2.l.b.i iVar = new com.netease.nimlib.v2.l.b.i(arrayList, z);
        final l lVarB = b();
        com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(iVar) { // from class: com.netease.nimlib.v2.m.c.1
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                super.a(aVar);
                com.netease.nimlib.v2.l.b.i iVar2 = (com.netease.nimlib.v2.l.b.i) com.netease.nimlib.biz.i.a().c(aVar);
                if (aVar.n()) {
                    List<String> listD2 = iVar2.d();
                    List<V2NIMConversationOperationResult> listA = ((com.netease.nimlib.v2.l.c.l) aVar).a();
                    List<String> listB = com.netease.nimlib.v2.conversation.cache.a.a().b(listD2, listA);
                    listB.addAll(arrayList2);
                    com.netease.nimlib.v2.conversation.cache.a.a().b(listB, iVar2.e());
                    com.netease.nimlib.v2.k.b.a(listB);
                    com.netease.nimlib.v2.conversation.cache.a.a().i();
                    c.this.a(lVarB, listA);
                    return;
                }
                int iR = aVar.r();
                if (!com.netease.nimlib.o.f.d((Collection) arrayList2)) {
                    c.this.a(lVarB, iR, "deleteConversationListByIds failed");
                    return;
                }
                com.netease.nimlib.v2.conversation.cache.a.a().b(arrayList2, iVar2.e());
                com.netease.nimlib.v2.k.b.a((List<String>) arrayList2);
                com.netease.nimlib.v2.conversation.cache.a.a().i();
                ArrayList arrayList3 = new ArrayList();
                Iterator<String> it2 = iVar2.d().iterator();
                while (it2.hasNext()) {
                    arrayList3.add(new com.netease.nimlib.v2.conversation.b.d(it2.next(), iR));
                }
                c.this.a(lVarB, arrayList3);
            }
        });
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService
    public void getConversation(@NonNull String str, V2NIMSuccessCallback<V2NIMConversation> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("getConversation") || c(str, "getConversation")) {
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "getConversation conversationId =" + str);
        V2NIMConversation v2NIMConversationA = com.netease.nimlib.v2.conversation.cache.a.a().a(str);
        if (v2NIMConversationA != null) {
            com.netease.nimlib.log.c.b.a.c("V2NIMConversationService", "getConversation result = true");
            a(v2NIMConversationA);
            return;
        }
        com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", "getConversation conversation is null");
        V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_RESOURCE_NOT_EXIST;
        a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService
    public void getConversationList(long j, int i, V2NIMSuccessCallback<V2NIMConversationResult> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("getConversationList")) {
            return;
        }
        if (j < 0) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", "getConversationList offset < 0");
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
            return;
        }
        if (i <= 0) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", "getConversationList limit <= 0");
            V2NIMErrorCode v2NIMErrorCode2 = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode2.getCode(), v2NIMErrorCode2.getDescription());
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "getConversationList offset:" + j + " limit:" + i);
        V2NIMConversationResult v2NIMConversationResultA = com.netease.nimlib.v2.conversation.cache.a.a().a(j, i);
        StringBuilder sb = new StringBuilder();
        sb.append("getConversationList");
        sb.append(" result:");
        sb.append(v2NIMConversationResultA);
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", sb.toString());
        a(v2NIMConversationResultA);
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService
    public void getConversationListByIds(@NonNull List<String> list, V2NIMSuccessCallback<List<V2NIMConversation>> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("getConversationListByIds")) {
            return;
        }
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", "getConversationListByIds conversationIds is empty");
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "getConversationListByIds conversationIds =" + list);
        List<V2NIMConversation> listD = com.netease.nimlib.v2.conversation.cache.a.a().d(list);
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "getConversationListByIds result.size =" + listD.size());
        a(listD);
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService
    public void getConversationListByOption(long j, int i, V2NIMConversationOption v2NIMConversationOption, V2NIMSuccessCallback<V2NIMConversationResult> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("getConversationListByOption")) {
            return;
        }
        if (j < 0) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", "getConversationListByOption offset < 0");
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
            return;
        }
        if (i <= 0) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", "getConversationListByOption limit <= 0");
            V2NIMErrorCode v2NIMErrorCode2 = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode2.getCode(), v2NIMErrorCode2.getDescription());
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "getConversationListByOption offset:" + j + " limit:" + i + " option:" + v2NIMConversationOption);
        V2NIMConversationResult v2NIMConversationResultA = com.netease.nimlib.v2.conversation.cache.a.a().a(j, i, v2NIMConversationOption);
        StringBuilder sb = new StringBuilder();
        sb.append("getConversationListByOption");
        sb.append(" result:");
        sb.append(v2NIMConversationResultA);
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", sb.toString());
        a(v2NIMConversationResultA);
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService
    public int getTotalUnreadCount() {
        if (!b("V2NIMConversationService", "getTotalUnreadCount")) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", "getTotalUnreadCount failed, v2 mode invalid");
            return 0;
        }
        int iH = com.netease.nimlib.v2.conversation.cache.a.a().h();
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "getTotalUnreadCount totalUnreadCount =" + iH);
        return iH;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService
    public void getUnreadCountByFilter(V2NIMConversationFilter v2NIMConversationFilter, V2NIMSuccessCallback<Integer> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("getUnreadCountByFilter")) {
            return;
        }
        if (v2NIMConversationFilter == null || !v2NIMConversationFilter.isValid()) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", "getUnreadCountByFilter filter is invalid");
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "getUnreadCountByFilter filter =" + v2NIMConversationFilter);
        a(Integer.valueOf(com.netease.nimlib.v2.conversation.cache.a.a().c(v2NIMConversationFilter)));
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService
    public void getUnreadCountByIds(@NonNull List<String> list, V2NIMSuccessCallback<Integer> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("getUnreadCountByIds")) {
            return;
        }
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", "getUnreadCountByIds conversationIds is empty");
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "getUnreadCountByIds conversationIds =" + list);
        a(Integer.valueOf(com.netease.nimlib.v2.conversation.cache.a.a().c(list)));
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService
    public void removeConversationListener(@NonNull V2NIMConversationListener v2NIMConversationListener) {
        if (!b("V2NIMConversationService", "removeConversationListener")) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", "removeConversationListener checkV2ModeValid failed");
            return;
        }
        if (v2NIMConversationListener == null) {
            com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "removeConversationListener listener is null");
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "removeConversationListener listener =" + v2NIMConversationListener + " result =" + com.netease.nimlib.v2.k.b.b(v2NIMConversationListener));
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService
    public void stickTopConversation(@NonNull String str, boolean z, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("stickTopConversation") || c(str, "stickTopConversation")) {
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "stickTopConversation conversationId =" + str + ", stickTop = " + z);
        s sVar = new s(str, z);
        sVar.a(b());
        com.netease.nimlib.biz.i.a().a(sVar);
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService
    public V2NIMError subscribeUnreadCountByFilter(@NonNull V2NIMConversationFilter v2NIMConversationFilter) {
        if (!b("V2NIMConversationService", "subscribeUnreadCountByFilter")) {
            return new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_MISUSE.getCode());
        }
        if (!com.netease.nimlib.v2.conversation.cache.a.a().m()) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", "subscribeUnreadCountByFilter isDataReady failed");
            return new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_ILLEGAL_STATE.getCode());
        }
        if (v2NIMConversationFilter == null || !v2NIMConversationFilter.isValid()) {
            return new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode());
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "subscribeUnreadCountByFilter filter =" + v2NIMConversationFilter);
        return com.netease.nimlib.v2.conversation.cache.a.a().a(v2NIMConversationFilter);
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService
    public V2NIMError unsubscribeUnreadCountByFilter(@NonNull V2NIMConversationFilter v2NIMConversationFilter) {
        if (!b("V2NIMConversationService", "unsubscribeUnreadCountByFilter")) {
            return new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_MISUSE.getCode());
        }
        if (!com.netease.nimlib.v2.conversation.cache.a.a().m()) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", "unsubscribeUnreadCountByFilter isDataReady failed");
            return new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_ILLEGAL_STATE.getCode());
        }
        if (v2NIMConversationFilter == null || !v2NIMConversationFilter.isValid()) {
            return new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode());
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "unsubscribeUnreadCountByFilter filter =" + v2NIMConversationFilter);
        return com.netease.nimlib.v2.conversation.cache.a.a().b(v2NIMConversationFilter);
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService
    public void updateConversation(@NonNull String str, V2NIMConversationUpdate v2NIMConversationUpdate, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("updateConversation") || c(str, "updateConversation")) {
            return;
        }
        if (v2NIMConversationUpdate == null) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", "updateConversation updateInfo is null");
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationService", "updateConversation conversationId = " + str + " updateInfo = " + v2NIMConversationUpdate);
        if (v2NIMConversationUpdate.getServerExtension() == null) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", "updateConversation updateInfo severExtension is null");
            V2NIMErrorCode v2NIMErrorCode2 = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode2.getCode(), v2NIMErrorCode2.getDescription());
        }
        final l lVarB = b();
        com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(new z(str, v2NIMConversationUpdate.getServerExtension())) { // from class: com.netease.nimlib.v2.m.c.2
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                super.a(aVar);
                if (!aVar.n()) {
                    c.this.a(lVarB, aVar.r(), "update conversation failed");
                    return;
                }
                com.netease.nimlib.v2.conversation.b.c cVarB = com.netease.nimlib.v2.conversation.cache.a.a().b(((ag) aVar).a());
                if (cVarB != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(cVarB);
                    com.netease.nimlib.v2.k.b.b(arrayList);
                    com.netease.nimlib.v2.conversation.cache.a.a().i();
                }
                c.this.a(lVarB, (Object) null);
            }
        });
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationService
    public void updateConversationLocalExtension(@NonNull String str, String str2, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("updateConversationLocalExtension") || c(str, "updateConversationLocalExtension")) {
            return;
        }
        if (str2 == null) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", "updateConversationLocalExtension localExtension is null");
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
            return;
        }
        V2NIMConversation v2NIMConversationA = com.netease.nimlib.v2.conversation.cache.a.a().a(str, str2);
        if (v2NIMConversationA != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(v2NIMConversationA);
            com.netease.nimlib.v2.k.b.b(arrayList);
            a((Object) null);
            return;
        }
        com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", "updateConversationLocalExtension updateConversation is null");
        V2NIMErrorCode v2NIMErrorCode2 = V2NIMErrorCode.V2NIM_ERROR_CODE_RESOURCE_NOT_EXIST;
        a(v2NIMErrorCode2.getCode(), v2NIMErrorCode2.getDescription());
    }

    private boolean c(@NonNull String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", str2 + " conversationId is empty");
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
            return true;
        }
        if (V2NIMConversationIdUtil.isConversationIdValid(str)) {
            return false;
        }
        com.netease.nimlib.log.c.b.a.f("V2NIMConversationService", str2 + " conversationId is invalid");
        V2NIMErrorCode v2NIMErrorCode2 = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
        a(v2NIMErrorCode2.getCode(), v2NIMErrorCode2.getDescription());
        return true;
    }
}
