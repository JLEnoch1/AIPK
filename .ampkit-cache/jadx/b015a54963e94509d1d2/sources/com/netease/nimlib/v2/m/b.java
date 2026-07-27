package com.netease.nimlib.v2.m;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.sdk.v2.V2NIMFailureCallback;
import com.netease.nimlib.sdk.v2.V2NIMSuccessCallback;
import com.netease.nimlib.sdk.v2.conversation.V2NIMConversationGroupListener;
import com.netease.nimlib.sdk.v2.conversation.V2NIMConversationGroupResult;
import com.netease.nimlib.sdk.v2.conversation.V2NIMConversationGroupService;
import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversationGroup;
import com.netease.nimlib.sdk.v2.conversation.result.V2NIMConversationOperationResult;
import com.netease.nimlib.v2.l.b.l;
import com.netease.nimlib.v2.l.b.m;
import com.netease.nimlib.v2.l.b.r;
import com.netease.nimlib.v2.l.b.y;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class b extends j implements V2NIMConversationGroupService {
    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationGroupService
    public void addConversationGroupListener(@NonNull V2NIMConversationGroupListener v2NIMConversationGroupListener) {
        if (!b("V2NIMConversationGroupService", "addConversationGroupListener")) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationGroupService", "addConversationGroupListener checkV2ModeValid failed");
            return;
        }
        if (v2NIMConversationGroupListener == null) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationGroupService", "addConversationGroupListener listener is null");
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationGroupService", "addConversationGroupListener listener:" + v2NIMConversationGroupListener + " result:" + com.netease.nimlib.v2.k.a.a(v2NIMConversationGroupListener));
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationGroupService
    public void addConversationsToGroup(@NonNull String str, @NonNull List<String> list, V2NIMSuccessCallback<List<V2NIMConversationOperationResult>> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("addConversationsToGroup")) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationGroupService", "addConversationsToGroup failed, groupId is empty");
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
            return;
        }
        if (list == null || list.isEmpty()) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationGroupService", "addConversationsToGroup failed, conversationIds is empty");
            V2NIMErrorCode v2NIMErrorCode2 = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode2.getCode(), v2NIMErrorCode2.getDescription());
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationGroupService", "addConversationsToGroup groupId:" + str + " conversationIds:" + list);
        com.netease.nimlib.v2.l.b.a aVar = new com.netease.nimlib.v2.l.b.a(str, list);
        aVar.a(b());
        com.netease.nimlib.biz.i.a().a(aVar);
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationGroupService
    public void createConversationGroup(@NonNull String str, String str2, List<String> list, V2NIMSuccessCallback<V2NIMConversationGroupResult> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("createConversationGroup")) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationGroupService", "createConversationGroup failed, name is empty");
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationGroupService", "createConversationGroup name:" + str + " serverExtension:" + str2 + " conversationIds:" + list);
        com.netease.nimlib.v2.l.b.f fVar = new com.netease.nimlib.v2.l.b.f(str, str2, list);
        fVar.a(b());
        com.netease.nimlib.biz.i.a().a(fVar);
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationGroupService
    public void deleteConversationGroup(@NonNull String str, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("deleteConversationGroup")) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationGroupService", "deleteConversationGroup failed, groupId is empty");
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationGroupService", "deleteConversationGroup groupId:" + str);
        com.netease.nimlib.v2.l.b.h hVar = new com.netease.nimlib.v2.l.b.h(str);
        hVar.a(b());
        com.netease.nimlib.biz.i.a().a(hVar);
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationGroupService
    public void getConversationGroup(@NonNull String str, V2NIMSuccessCallback<V2NIMConversationGroup> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("getConversationGroup")) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationGroupService", "getConversationGroup failed, groupId is empty");
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationGroupService", "getConversationGroup groupId:" + str);
        m mVar = new m(str);
        mVar.a(b());
        com.netease.nimlib.biz.i.a().a(mVar);
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationGroupService
    public void getConversationGroupList(V2NIMSuccessCallback<List<V2NIMConversationGroup>> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("getConversationGroupList")) {
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationGroupService", "getConversationGroupList");
        l lVar = new l();
        lVar.a(b());
        com.netease.nimlib.biz.i.a().a(lVar);
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationGroupService
    public void getConversationGroupListByIds(@NonNull List<String> list, V2NIMSuccessCallback<List<V2NIMConversationGroup>> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("getConversationGroupListByIds")) {
            return;
        }
        if (list == null || list.isEmpty()) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationGroupService", "getConversationGroupListByIds failed, groupIds is empty");
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationGroupService", "getConversationGroupListByIds groupIds:" + list);
        com.netease.nimlib.v2.l.b.k kVar = new com.netease.nimlib.v2.l.b.k(list);
        kVar.a(b());
        com.netease.nimlib.biz.i.a().a(kVar);
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationGroupService
    public void removeConversationGroupListener(@NonNull V2NIMConversationGroupListener v2NIMConversationGroupListener) {
        if (!b("V2NIMConversationGroupService", "removeConversationGroupListener")) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationGroupService", "removeConversationGroupListener checkV2ModeValid failed");
            return;
        }
        if (v2NIMConversationGroupListener == null) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationGroupService", "removeConversationGroupListener listener is null");
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationGroupService", "removeConversationGroupListener listener:" + v2NIMConversationGroupListener + " result:" + com.netease.nimlib.v2.k.a.b(v2NIMConversationGroupListener));
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationGroupService
    public void removeConversationsFromGroup(@NonNull String str, @NonNull List<String> list, V2NIMSuccessCallback<List<V2NIMConversationOperationResult>> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("removeConversationsFromGroup")) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationGroupService", "removeConversationsFromGroup failed, groupId is empty");
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
            return;
        }
        if (list == null || list.isEmpty()) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationGroupService", "removeConversationsFromGroup failed, conversationIds is empty");
            V2NIMErrorCode v2NIMErrorCode2 = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode2.getCode(), v2NIMErrorCode2.getDescription());
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationGroupService", "removeConversationsFromGroup groupId:" + str + " conversationIds:" + list);
        r rVar = new r(str, list);
        rVar.a(b());
        com.netease.nimlib.biz.i.a().a(rVar);
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.V2NIMConversationGroupService
    public void updateConversationGroup(@NonNull String str, String str2, String str3, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (a("updateConversationGroup")) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationGroupService", "updateConversationGroup failed, groupId is empty");
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
            return;
        }
        if (str2 == null && str3 == null) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationGroupService", "updateConversationGroup failed, name and serverExtension are null");
            V2NIMErrorCode v2NIMErrorCode2 = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode2.getCode(), v2NIMErrorCode2.getDescription());
            return;
        }
        if (str2 != null && str2.isEmpty()) {
            com.netease.nimlib.log.c.b.a.f("V2NIMConversationGroupService", "updateConversationGroup failed, name cannot be empty");
            V2NIMErrorCode v2NIMErrorCode3 = V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER;
            a(v2NIMErrorCode3.getCode(), v2NIMErrorCode3.getDescription());
            return;
        }
        com.netease.nimlib.log.c.b.a.d("V2NIMConversationGroupService", "updateConversationGroup groupId:" + str + " name:" + str2 + " serverExtension:" + str3);
        y yVar = new y(str, str2, str3);
        yVar.a(b());
        com.netease.nimlib.biz.i.a().a(yVar);
    }
}
