package com.netease.nimlib.sdk.v2.conversation;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.v2.V2NIMError;
import com.netease.nimlib.sdk.v2.V2NIMFailureCallback;
import com.netease.nimlib.sdk.v2.V2NIMSuccessCallback;
import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType;
import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation;
import com.netease.nimlib.sdk.v2.conversation.option.V2NIMConversationOption;
import com.netease.nimlib.sdk.v2.conversation.params.V2NIMConversationFilter;
import com.netease.nimlib.sdk.v2.conversation.params.V2NIMConversationUpdate;
import com.netease.nimlib.sdk.v2.conversation.result.V2NIMConversationOperationResult;
import com.netease.nimlib.sdk.v2.conversation.result.V2NIMConversationResult;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface V2NIMConversationService {
    void addConversationListener(@NonNull V2NIMConversationListener v2NIMConversationListener);

    void clearTotalUnreadCount(V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback);

    void clearUnreadCountByGroupId(@NonNull String str, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback);

    void clearUnreadCountByIds(@NonNull List<String> list, V2NIMSuccessCallback<List<V2NIMConversationOperationResult>> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback);

    void clearUnreadCountByTypes(@NonNull List<V2NIMConversationType> list, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback);

    void createConversation(@NonNull String str, V2NIMSuccessCallback<V2NIMConversation> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback);

    void deleteConversation(@NonNull String str, boolean z, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback);

    void deleteConversationListByIds(@NonNull List<String> list, boolean z, V2NIMSuccessCallback<List<V2NIMConversationOperationResult>> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback);

    void getConversation(@NonNull String str, V2NIMSuccessCallback<V2NIMConversation> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback);

    void getConversationList(long j, int i, V2NIMSuccessCallback<V2NIMConversationResult> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback);

    void getConversationListByIds(@NonNull List<String> list, V2NIMSuccessCallback<List<V2NIMConversation>> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback);

    void getConversationListByOption(long j, int i, V2NIMConversationOption v2NIMConversationOption, V2NIMSuccessCallback<V2NIMConversationResult> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback);

    int getTotalUnreadCount();

    void getUnreadCountByFilter(V2NIMConversationFilter v2NIMConversationFilter, V2NIMSuccessCallback<Integer> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback);

    void getUnreadCountByIds(@NonNull List<String> list, V2NIMSuccessCallback<Integer> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback);

    void removeConversationListener(@NonNull V2NIMConversationListener v2NIMConversationListener);

    void stickTopConversation(@NonNull String str, boolean z, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback);

    V2NIMError subscribeUnreadCountByFilter(@NonNull V2NIMConversationFilter v2NIMConversationFilter);

    V2NIMError unsubscribeUnreadCountByFilter(@NonNull V2NIMConversationFilter v2NIMConversationFilter);

    void updateConversation(@NonNull String str, V2NIMConversationUpdate v2NIMConversationUpdate, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback);

    void updateConversationLocalExtension(@NonNull String str, String str2, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback);
}
