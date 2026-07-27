package com.netease.nimlib.sdk.qchat;

import androidx.annotation.NonNull;
import com.netease.nimlib.apt.annotation.NIMService;
import com.netease.nimlib.sdk.AbortableFuture;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.qchat.model.QChatMessageCache;
import com.netease.nimlib.sdk.qchat.param.QChatAddQuickCommentParam;
import com.netease.nimlib.sdk.qchat.param.QChatAreMentionedMeMessagesParam;
import com.netease.nimlib.sdk.qchat.param.QChatDeleteMessageParam;
import com.netease.nimlib.sdk.qchat.param.QChatDownloadAttachmentParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetCommentatorsParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetLastMessageOfChannelsParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetMentionedMeMessagesParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetMessageHistoryByIdsParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetMessageHistoryParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetMessageThreadInfosParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetQuickCommentsParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetReferMessagesParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetThreadMessagesParam;
import com.netease.nimlib.sdk.qchat.param.QChatMarkMessageReadParam;
import com.netease.nimlib.sdk.qchat.param.QChatMarkSystemNotificationsReadParam;
import com.netease.nimlib.sdk.qchat.param.QChatRemoveQuickCommentParam;
import com.netease.nimlib.sdk.qchat.param.QChatReplyMessageParam;
import com.netease.nimlib.sdk.qchat.param.QChatResendMessageParam;
import com.netease.nimlib.sdk.qchat.param.QChatResendSystemNotificationParam;
import com.netease.nimlib.sdk.qchat.param.QChatRevokeMessageParam;
import com.netease.nimlib.sdk.qchat.param.QChatSearchMsgByPageParam;
import com.netease.nimlib.sdk.qchat.param.QChatSendMessageParam;
import com.netease.nimlib.sdk.qchat.param.QChatSendSystemNotificationParam;
import com.netease.nimlib.sdk.qchat.param.QChatSendTypingEventParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateMessageParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateSystemNotificationParam;
import com.netease.nimlib.sdk.qchat.result.QChatAreMentionedMeMessagesResult;
import com.netease.nimlib.sdk.qchat.result.QChatDeleteMessageResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetCommentatorsResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetLastMessageOfChannelsResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetMentionedMeMessagesResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetMessageHistoryResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetMessageThreadInfosResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetQuickCommentsResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetReferMessagesResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetThreadMessagesResult;
import com.netease.nimlib.sdk.qchat.result.QChatRevokeMessageResult;
import com.netease.nimlib.sdk.qchat.result.QChatSearchMsgByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatSendMessageResult;
import com.netease.nimlib.sdk.qchat.result.QChatSendSystemNotificationResult;
import com.netease.nimlib.sdk.qchat.result.QChatSendTypingEventResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateMessageResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateSystemNotificationResult;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@NIMService("圈组消息服务")
public interface QChatMessageService {
    InvocationFuture<Void> addQuickComment(@NonNull QChatAddQuickCommentParam qChatAddQuickCommentParam);

    InvocationFuture<QChatAreMentionedMeMessagesResult> areMentionedMeMessages(@NonNull QChatAreMentionedMeMessagesParam qChatAreMentionedMeMessagesParam);

    void clearMessageCache();

    void clearMsgNotify();

    InvocationFuture<QChatDeleteMessageResult> deleteMessage(@NonNull QChatDeleteMessageParam qChatDeleteMessageParam);

    boolean deleteTextCache(long j, long j2);

    AbortableFuture<Void> downloadAttachment(QChatDownloadAttachmentParam qChatDownloadAttachmentParam);

    InvocationFuture<QChatGetCommentatorsResult> getCommentators(@NonNull QChatGetCommentatorsParam qChatGetCommentatorsParam);

    InvocationFuture<QChatGetLastMessageOfChannelsResult> getLastMessageOfChannels(@NonNull QChatGetLastMessageOfChannelsParam qChatGetLastMessageOfChannelsParam);

    InvocationFuture<QChatGetMentionedMeMessagesResult> getMentionedMeMessages(@NonNull QChatGetMentionedMeMessagesParam qChatGetMentionedMeMessagesParam);

    InvocationFuture<List<QChatMessageCache>> getMessageCache(long j, long j2);

    List<QChatMessageCache> getMessageCacheBlock(long j, long j2);

    InvocationFuture<QChatGetMessageHistoryResult> getMessageHistory(@NonNull QChatGetMessageHistoryParam qChatGetMessageHistoryParam);

    InvocationFuture<QChatGetMessageHistoryResult> getMessageHistoryByIds(@NonNull QChatGetMessageHistoryByIdsParam qChatGetMessageHistoryByIdsParam);

    InvocationFuture<QChatGetMessageThreadInfosResult> getMessageThreadInfos(@NonNull QChatGetMessageThreadInfosParam qChatGetMessageThreadInfosParam);

    InvocationFuture<QChatGetQuickCommentsResult> getQuickComments(@NonNull QChatGetQuickCommentsParam qChatGetQuickCommentsParam);

    InvocationFuture<QChatGetReferMessagesResult> getReferMessages(@NonNull QChatGetReferMessagesParam qChatGetReferMessagesParam);

    String getTextCache(long j, long j2);

    InvocationFuture<QChatGetThreadMessagesResult> getThreadMessages(@NonNull QChatGetThreadMessagesParam qChatGetThreadMessagesParam);

    boolean insertOrReplaceTextCache(long j, long j2, @NonNull String str);

    InvocationFuture<Void> markMessageRead(@NonNull QChatMarkMessageReadParam qChatMarkMessageReadParam);

    InvocationFuture<Void> markSystemNotificationsRead(@NonNull QChatMarkSystemNotificationsReadParam qChatMarkSystemNotificationsReadParam);

    InvocationFuture<Void> removeQuickComment(@NonNull QChatRemoveQuickCommentParam qChatRemoveQuickCommentParam);

    InvocationFuture<QChatSendMessageResult> replyMessage(@NonNull QChatReplyMessageParam qChatReplyMessageParam);

    InvocationFuture<QChatSendMessageResult> resendMessage(@NonNull QChatResendMessageParam qChatResendMessageParam);

    InvocationFuture<QChatSendSystemNotificationResult> resendSystemNotification(@NonNull QChatResendSystemNotificationParam qChatResendSystemNotificationParam);

    InvocationFuture<QChatRevokeMessageResult> revokeMessage(@NonNull QChatRevokeMessageParam qChatRevokeMessageParam);

    InvocationFuture<QChatSearchMsgByPageResult> searchMsgByPage(@NonNull QChatSearchMsgByPageParam qChatSearchMsgByPageParam);

    InvocationFuture<QChatSendMessageResult> sendMessage(@NonNull QChatSendMessageParam qChatSendMessageParam);

    InvocationFuture<QChatSendSystemNotificationResult> sendSystemNotification(@NonNull QChatSendSystemNotificationParam qChatSendSystemNotificationParam);

    InvocationFuture<QChatSendTypingEventResult> sendTypingEvent(QChatSendTypingEventParam qChatSendTypingEventParam);

    InvocationFuture<QChatUpdateMessageResult> updateMessage(@NonNull QChatUpdateMessageParam qChatUpdateMessageParam);

    InvocationFuture<QChatUpdateSystemNotificationResult> updateSystemNotification(@NonNull QChatUpdateSystemNotificationParam qChatUpdateSystemNotificationParam);
}
