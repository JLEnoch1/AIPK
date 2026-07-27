package com.netease.nimlib.qchat.e;

import androidx.annotation.NonNull;
import com.netease.nimlib.i.l;
import com.netease.nimlib.l.h;
import com.netease.nimlib.qchat.cache.QChatMessageDBHelper;
import com.netease.nimlib.qchat.cache.QChatTextCacheDBHelper;
import com.netease.nimlib.qchat.d.b.am;
import com.netease.nimlib.qchat.d.b.av;
import com.netease.nimlib.qchat.d.b.ay;
import com.netease.nimlib.qchat.d.b.az;
import com.netease.nimlib.qchat.d.b.ba;
import com.netease.nimlib.qchat.d.b.bb;
import com.netease.nimlib.qchat.d.b.bc;
import com.netease.nimlib.qchat.d.b.bd;
import com.netease.nimlib.qchat.d.b.bn;
import com.netease.nimlib.qchat.d.b.by;
import com.netease.nimlib.qchat.d.b.bz;
import com.netease.nimlib.qchat.d.b.ca;
import com.netease.nimlib.qchat.d.b.ck;
import com.netease.nimlib.qchat.d.b.co;
import com.netease.nimlib.qchat.d.b.dl;
import com.netease.nimlib.qchat.d.b.du;
import com.netease.nimlib.qchat.i;
import com.netease.nimlib.qchat.j;
import com.netease.nimlib.qchat.model.QChatMessageImpl;
import com.netease.nimlib.qchat.model.QChatSystemNotificationImpl;
import com.netease.nimlib.qchat.model.aa;
import com.netease.nimlib.sdk.AbortableFuture;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.SDKOptions;
import com.netease.nimlib.sdk.qchat.QChatMessageService;
import com.netease.nimlib.sdk.qchat.enums.QChatMessageReferType;
import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import com.netease.nimlib.sdk.qchat.model.QChatMessageCache;
import com.netease.nimlib.sdk.qchat.model.QChatMessageRefer;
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
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class c extends a implements QChatMessageService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.netease.nimlib.qchat.g f16495a = new com.netease.nimlib.qchat.g(200, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.qchat.g f16496b;

    public c() {
        long j = com.netease.nimlib.c.f().qChatTypingEventMinInterval;
        this.f16496b = new com.netease.nimlib.qchat.g(j < SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL ? 3000L : j, 0);
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<Void> addQuickComment(@NonNull QChatAddQuickCommentParam qChatAddQuickCommentParam) {
        a((com.netease.nimlib.biz.d.a) new ca(com.netease.nimlib.qchat.d.a.a(qChatAddQuickCommentParam, true)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<QChatAreMentionedMeMessagesResult> areMentionedMeMessages(@NonNull QChatAreMentionedMeMessagesParam qChatAreMentionedMeMessagesParam) {
        boolean z;
        List<? extends QChatMessage> messages = qChatAreMentionedMeMessagesParam.getMessages();
        if (com.netease.nimlib.o.f.c((Collection) messages)) {
            a(b(), 414);
            return null;
        }
        final long qChatServerId = messages.get(0).getQChatServerId();
        if (com.netease.nimlib.qchat.d.a().a(qChatServerId)) {
            a(b(), 403);
            return null;
        }
        for (int i = 1; i < messages.size(); i++) {
            if (messages.get(i).getQChatServerId() != qChatServerId) {
                a(b(), 414);
                return null;
            }
        }
        final HashMap map = new HashMap();
        final ArrayList arrayList = new ArrayList();
        for (QChatMessage qChatMessage : messages) {
            String strN = com.netease.nimlib.qchat.b.a().n();
            if (strN.equals(qChatMessage.getFromAccount())) {
                map.put(qChatMessage.getUuid(), Boolean.FALSE);
            } else if (qChatMessage.isMentionedAll()) {
                map.put(qChatMessage.getUuid(), Boolean.TRUE);
            } else {
                List<String> mentionedAccidList = qChatMessage.getMentionedAccidList();
                if (mentionedAccidList == null || !mentionedAccidList.contains(strN)) {
                    List<Long> mentionedRoleIdList = qChatMessage.getMentionedRoleIdList();
                    if (mentionedRoleIdList == null || mentionedRoleIdList.size() <= 0) {
                        map.put(qChatMessage.getUuid(), Boolean.FALSE);
                    } else {
                        aa aaVarD = com.netease.nimlib.qchat.d.a().d(qChatServerId);
                        if (aaVarD != null) {
                            Iterator<Long> it = qChatMessage.getMentionedRoleIdList().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z = false;
                                    break;
                                }
                                Long next = it.next();
                                if (next != null && aaVarD.b().contains(next)) {
                                    z = true;
                                    break;
                                }
                            }
                            map.put(qChatMessage.getUuid(), Boolean.valueOf(z));
                        } else {
                            arrayList.add(qChatMessage);
                        }
                    }
                } else {
                    map.put(qChatMessage.getUuid(), Boolean.TRUE);
                }
            }
        }
        final l lVarB = b();
        if (arrayList.size() > 0) {
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add(Long.valueOf(qChatServerId));
            com.netease.nimlib.qchat.e.j().a(new com.netease.nimlib.qchat.f.b(new bc(arrayList2)) { // from class: com.netease.nimlib.qchat.e.c.3
                @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                public void a(com.netease.nimlib.biz.e.a aVar) {
                    boolean z2;
                    super.a(aVar);
                    if (!aVar.n()) {
                        c.this.a(lVarB, aVar.r());
                        return;
                    }
                    aa aaVarD2 = com.netease.nimlib.qchat.d.a().d(qChatServerId);
                    for (QChatMessage qChatMessage2 : arrayList) {
                        if (aaVarD2 != null) {
                            Iterator<Long> it2 = qChatMessage2.getMentionedRoleIdList().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z2 = false;
                                    break;
                                }
                                Long next2 = it2.next();
                                if (next2 != null && aaVarD2.b().contains(next2)) {
                                    z2 = true;
                                    break;
                                }
                            }
                            map.put(qChatMessage2.getUuid(), Boolean.valueOf(z2));
                        } else {
                            map.put(qChatMessage2.getUuid(), Boolean.FALSE);
                        }
                    }
                    c.this.a(lVarB, 200, new QChatAreMentionedMeMessagesResult(map));
                }
            });
        } else {
            a(lVarB, 200, new QChatAreMentionedMeMessagesResult(map));
        }
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public void clearMessageCache() {
        com.netease.nimlib.qchat.cache.c.a().b();
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public void clearMsgNotify() {
        com.netease.nimlib.l.a.a(h.MESSAGE);
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<QChatDeleteMessageResult> deleteMessage(@NonNull QChatDeleteMessageParam qChatDeleteMessageParam) {
        a((com.netease.nimlib.biz.d.a) new dl(com.netease.nimlib.qchat.d.a.a(qChatDeleteMessageParam.getUpdateParam()), com.netease.nimlib.qchat.d.a.a(qChatDeleteMessageParam), 2));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public boolean deleteTextCache(long j, long j2) {
        if (j < 0) {
            com.netease.nimlib.log.c.b.a.e("QChatMessageServiceRemote", "deleteTextCache serverId < 0: " + j);
            return false;
        }
        if (j2 >= 0) {
            return QChatTextCacheDBHelper.deleteTextCache(QChatMessageDBHelper.database(), j, j2);
        }
        com.netease.nimlib.log.c.b.a.e("QChatMessageServiceRemote", "deleteTextCache channelId < 0: " + j2);
        return false;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public AbortableFuture<Void> downloadAttachment(QChatDownloadAttachmentParam qChatDownloadAttachmentParam) {
        com.netease.nimlib.net.a.a.e eVarA = i.a(qChatDownloadAttachmentParam.getMessage(), qChatDownloadAttachmentParam.isThumb(), b());
        if (eVarA == null) {
            return null;
        }
        return new com.netease.nimlib.i.i<com.netease.nimlib.net.a.a.e>(eVarA) { // from class: com.netease.nimlib.qchat.e.c.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.netease.nimlib.sdk.AbortableFuture
            public boolean abort() {
                if (com.netease.nimlib.biz.b.b.a().b()) {
                    com.netease.nimlib.biz.b.b.a().a((com.netease.nimlib.net.a.a.e) this.f15179c);
                    return false;
                }
                com.netease.nimlib.net.a.a.g.a().b((com.netease.nimlib.net.a.a.e) this.f15179c);
                return false;
            }
        };
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<QChatGetCommentatorsResult> getCommentators(@NonNull QChatGetCommentatorsParam qChatGetCommentatorsParam) {
        if (qChatGetCommentatorsParam == null) {
            a(b(), 414);
            return null;
        }
        Integer limit = qChatGetCommentatorsParam.getLimit();
        if (limit != null && limit.intValue() < 0) {
            a(b(), 414);
            return null;
        }
        if (qChatGetCommentatorsParam.getServerId() <= 0 || qChatGetCommentatorsParam.getChannelId() <= 0 || qChatGetCommentatorsParam.getMessageServerId() <= 0) {
            a(b(), 414);
            return null;
        }
        a((com.netease.nimlib.biz.d.a) new am(qChatGetCommentatorsParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<QChatGetLastMessageOfChannelsResult> getLastMessageOfChannels(@NonNull QChatGetLastMessageOfChannelsParam qChatGetLastMessageOfChannelsParam) {
        a((com.netease.nimlib.biz.d.a) new av(com.netease.nimlib.qchat.d.a.a(qChatGetLastMessageOfChannelsParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<QChatGetMentionedMeMessagesResult> getMentionedMeMessages(@NonNull QChatGetMentionedMeMessagesParam qChatGetMentionedMeMessagesParam) {
        if (qChatGetMentionedMeMessagesParam == null || !qChatGetMentionedMeMessagesParam.isValid()) {
            a(b(), 414);
            return null;
        }
        a((com.netease.nimlib.biz.d.a) new ay(com.netease.nimlib.qchat.d.a.a(qChatGetMentionedMeMessagesParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<List<QChatMessageCache>> getMessageCache(long j, long j2) {
        b().b(com.netease.nimlib.qchat.cache.c.a().b(j, j2)).o();
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public List<QChatMessageCache> getMessageCacheBlock(long j, long j2) {
        return com.netease.nimlib.qchat.cache.c.a().b(j, j2);
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<QChatGetMessageHistoryResult> getMessageHistory(@NonNull QChatGetMessageHistoryParam qChatGetMessageHistoryParam) {
        if (qChatGetMessageHistoryParam == null) {
            a(b(), 414);
            return null;
        }
        Integer limit = qChatGetMessageHistoryParam.getLimit();
        if (limit == null || limit.intValue() >= 0) {
            a((com.netease.nimlib.biz.d.a) new ba(com.netease.nimlib.qchat.d.a.a(qChatGetMessageHistoryParam), qChatGetMessageHistoryParam.isIncludeLocalMessages()));
            return null;
        }
        a(b(), 414);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<QChatGetMessageHistoryResult> getMessageHistoryByIds(@NonNull QChatGetMessageHistoryByIdsParam qChatGetMessageHistoryByIdsParam) {
        a((com.netease.nimlib.biz.d.a) new az(qChatGetMessageHistoryByIdsParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<QChatGetMessageThreadInfosResult> getMessageThreadInfos(@NonNull QChatGetMessageThreadInfosParam qChatGetMessageThreadInfosParam) {
        a((com.netease.nimlib.biz.d.a) new bb(qChatGetMessageThreadInfosParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<QChatGetQuickCommentsResult> getQuickComments(@NonNull QChatGetQuickCommentsParam qChatGetQuickCommentsParam) {
        a((com.netease.nimlib.biz.d.a) new bd(qChatGetQuickCommentsParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<QChatGetReferMessagesResult> getReferMessages(@NonNull QChatGetReferMessagesParam qChatGetReferMessagesParam) {
        QChatMessage message = qChatGetReferMessagesParam.getMessage();
        final QChatMessageReferType referType = qChatGetReferMessagesParam.getReferType();
        if (message == null || message.isRootThread() || referType == null) {
            a(b(), 414);
            return null;
        }
        final QChatMessageRefer replyRefer = message.getReplyRefer();
        final QChatMessageRefer threadRefer = message.getThreadRefer();
        ArrayList arrayList = new ArrayList();
        if (referType == QChatMessageReferType.REPLAY) {
            arrayList.add(replyRefer);
        } else if (referType == QChatMessageReferType.THREAD) {
            arrayList.add(threadRefer);
        } else if (referType == QChatMessageReferType.ALL) {
            arrayList.add(replyRefer);
            arrayList.add(threadRefer);
        }
        QChatGetMessageHistoryByIdsParam qChatGetMessageHistoryByIdsParam = new QChatGetMessageHistoryByIdsParam(message.getQChatServerId(), message.getQChatChannelId(), arrayList);
        final l lVarB = b();
        com.netease.nimlib.qchat.e.j().a(new com.netease.nimlib.qchat.f.b(new az(qChatGetMessageHistoryByIdsParam)) { // from class: com.netease.nimlib.qchat.e.c.2
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                if (!aVar.n()) {
                    c.this.a(lVarB, aVar.r());
                    return;
                }
                Iterator<QChatMessage> it = ((com.netease.nimlib.qchat.d.c.bc) aVar).a().iterator();
                QChatMessage qChatMessage = null;
                QChatMessage qChatMessage2 = null;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    QChatMessage next = it.next();
                    QChatMessageReferType qChatMessageReferType = referType;
                    if (qChatMessageReferType == QChatMessageReferType.REPLAY) {
                        if (next.getMsgIdServer() == replyRefer.getMsgIdServer()) {
                            qChatMessage = next;
                            break;
                        }
                    } else if (qChatMessageReferType != QChatMessageReferType.THREAD) {
                        if (next.getMsgIdServer() == replyRefer.getMsgIdServer()) {
                            qChatMessage = next;
                        }
                        if (next.getMsgIdServer() == threadRefer.getMsgIdServer()) {
                            qChatMessage2 = next;
                        }
                    } else if (next.getMsgIdServer() == threadRefer.getMsgIdServer()) {
                        qChatMessage2 = next;
                        break;
                    }
                }
                c.this.a(lVarB, aVar.r(), new QChatGetReferMessagesResult(qChatMessage, qChatMessage2));
            }
        });
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public String getTextCache(long j, long j2) {
        if (j <= 0) {
            com.netease.nimlib.log.c.b.a.e("QChatMessageServiceRemote", "getTextCache serverId <= 0: " + j);
            return null;
        }
        if (j2 > 0) {
            return QChatTextCacheDBHelper.queryTextCache(QChatMessageDBHelper.database(), j, j2);
        }
        com.netease.nimlib.log.c.b.a.e("QChatMessageServiceRemote", "getTextCache channelId <= 0: " + j2);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<QChatGetThreadMessagesResult> getThreadMessages(@NonNull QChatGetThreadMessagesParam qChatGetThreadMessagesParam) {
        a((com.netease.nimlib.biz.d.a) new bn(qChatGetThreadMessagesParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public boolean insertOrReplaceTextCache(long j, long j2, @NonNull String str) {
        if (j <= 0) {
            com.netease.nimlib.log.c.b.a.e("QChatMessageServiceRemote", "insertOrReplaceTextCache serverId <= 0: " + j);
            return false;
        }
        if (j2 <= 0) {
            com.netease.nimlib.log.c.b.a.e("QChatMessageServiceRemote", "insertOrReplaceTextCache channelId <= 0: " + j2);
            return false;
        }
        if (str == null) {
            com.netease.nimlib.log.c.b.a.e("QChatMessageServiceRemote", "insertOrReplaceTextCache value == null");
            return false;
        }
        if (str.length() <= 10000) {
            return QChatTextCacheDBHelper.insertOrReplaceTextCache(QChatMessageDBHelper.database(), j, j2, str);
        }
        com.netease.nimlib.log.c.b.a.e("QChatMessageServiceRemote", String.format("value.length > VALUE_LENGTH_MAX(%s): %s", Integer.valueOf(str.length()), 10000));
        return false;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<Void> markMessageRead(@NonNull QChatMarkMessageReadParam qChatMarkMessageReadParam) {
        by byVar = new by(com.netease.nimlib.qchat.d.a.a(qChatMarkMessageReadParam));
        long jLongValue = qChatMarkMessageReadParam.getChannelId().longValue();
        if (!this.f16495a.b(jLongValue)) {
            b().a(416).o();
            return null;
        }
        this.f16495a.a(jLongValue);
        a((com.netease.nimlib.biz.d.a) byVar);
        com.netease.nimlib.l.a.a(h.MESSAGE);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<Void> markSystemNotificationsRead(@NonNull QChatMarkSystemNotificationsReadParam qChatMarkSystemNotificationsReadParam) {
        a((com.netease.nimlib.biz.d.a) new bz(qChatMarkSystemNotificationsReadParam.getIdTypePairs()));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<Void> removeQuickComment(@NonNull QChatRemoveQuickCommentParam qChatRemoveQuickCommentParam) {
        a((com.netease.nimlib.biz.d.a) new ca(com.netease.nimlib.qchat.d.a.a(qChatRemoveQuickCommentParam, false)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<QChatSendMessageResult> replyMessage(@NonNull QChatReplyMessageParam qChatReplyMessageParam) {
        QChatMessage message = qChatReplyMessageParam.getMessage();
        QChatMessage replyMessage = qChatReplyMessageParam.getReplyMessage();
        if (!(message instanceof QChatMessageImpl) || !(replyMessage instanceof QChatMessageImpl)) {
            a(b(), 414);
            return null;
        }
        if (message.getQChatServerId() != replyMessage.getQChatServerId() || message.getQChatChannelId() != replyMessage.getQChatChannelId()) {
            a(b(), 414);
            return null;
        }
        QChatMessageImpl qChatMessageImpl = (QChatMessageImpl) message;
        qChatMessageImpl.setResend(qChatReplyMessageParam.isResend());
        qChatMessageImpl.setMessageThread(replyMessage);
        j.a(message, b());
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<QChatSendMessageResult> resendMessage(@NonNull QChatResendMessageParam qChatResendMessageParam) {
        if (!(qChatResendMessageParam.getMessage() instanceof QChatMessageImpl)) {
            a(b(), 414);
            return null;
        }
        QChatMessageImpl qChatMessageImpl = (QChatMessageImpl) qChatResendMessageParam.getMessage();
        qChatMessageImpl.setResend(true);
        j.a(qChatMessageImpl, b());
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<QChatSendSystemNotificationResult> resendSystemNotification(@NonNull QChatResendSystemNotificationParam qChatResendSystemNotificationParam) {
        QChatSystemNotificationImpl qChatSystemNotificationImpl = (QChatSystemNotificationImpl) qChatResendSystemNotificationParam.getSystemNotification();
        qChatSystemNotificationImpl.setResend(true);
        a((com.netease.nimlib.biz.d.a) new co(qChatSystemNotificationImpl));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<QChatRevokeMessageResult> revokeMessage(@NonNull QChatRevokeMessageParam qChatRevokeMessageParam) {
        a((com.netease.nimlib.biz.d.a) new dl(com.netease.nimlib.qchat.d.a.a(qChatRevokeMessageParam.getUpdateParam()), com.netease.nimlib.qchat.d.a.a(qChatRevokeMessageParam), 1));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<QChatSearchMsgByPageResult> searchMsgByPage(@NonNull QChatSearchMsgByPageParam qChatSearchMsgByPageParam) {
        if (qChatSearchMsgByPageParam == null) {
            a(b(), 414);
            return null;
        }
        Integer limit = qChatSearchMsgByPageParam.getLimit();
        if (limit == null || limit.intValue() >= 0) {
            a((com.netease.nimlib.biz.d.a) new ck(com.netease.nimlib.qchat.d.a.a(qChatSearchMsgByPageParam)));
            return null;
        }
        a(b(), 414);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<QChatSendMessageResult> sendMessage(@NonNull QChatSendMessageParam qChatSendMessageParam) {
        Integer serverStatus = qChatSendMessageParam.getServerStatus();
        if (serverStatus == null || serverStatus.intValue() >= 10000) {
            j.a(qChatSendMessageParam, b());
            return null;
        }
        a(b(), 414);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<QChatSendSystemNotificationResult> sendSystemNotification(@NonNull QChatSendSystemNotificationParam qChatSendSystemNotificationParam) {
        Integer status = qChatSendSystemNotificationParam.getStatus();
        if (status != null && status.intValue() < 10000) {
            a(b(), 414);
            return null;
        }
        if ((qChatSendSystemNotificationParam.getToAccids() == null || qChatSendSystemNotificationParam.getToAccids().isEmpty()) && qChatSendSystemNotificationParam.isPersistEnable()) {
            a(b(), 414);
            return null;
        }
        a((com.netease.nimlib.biz.d.a) new co(qChatSendSystemNotificationParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<QChatSendTypingEventResult> sendTypingEvent(QChatSendTypingEventParam qChatSendTypingEventParam) {
        long channelId = qChatSendTypingEventParam.getChannelId();
        if (!this.f16496b.b(channelId)) {
            b().a(416).o();
            return null;
        }
        this.f16496b.a(channelId);
        a((com.netease.nimlib.biz.d.a) new co(com.netease.nimlib.qchat.d.a.a(qChatSendTypingEventParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<QChatUpdateMessageResult> updateMessage(@NonNull QChatUpdateMessageParam qChatUpdateMessageParam) {
        Integer serverStatus = qChatUpdateMessageParam.getServerStatus();
        if (serverStatus == null || serverStatus.intValue() >= 10000) {
            a((com.netease.nimlib.biz.d.a) new dl(com.netease.nimlib.qchat.d.a.a(qChatUpdateMessageParam.getUpdateParam()), com.netease.nimlib.qchat.d.a.a(qChatUpdateMessageParam), serverStatus == null ? 0 : serverStatus.intValue()));
            return null;
        }
        a(b(), 414);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatMessageService
    public InvocationFuture<QChatUpdateSystemNotificationResult> updateSystemNotification(@NonNull QChatUpdateSystemNotificationParam qChatUpdateSystemNotificationParam) {
        a((com.netease.nimlib.biz.d.a) new du(com.netease.nimlib.qchat.d.a.a(qChatUpdateSystemNotificationParam.getUpdateParam()), com.netease.nimlib.qchat.d.a.a(qChatUpdateSystemNotificationParam)));
        return null;
    }
}
