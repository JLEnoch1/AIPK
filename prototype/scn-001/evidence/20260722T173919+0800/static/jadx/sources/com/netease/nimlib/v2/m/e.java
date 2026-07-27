package com.netease.nimlib.v2.m;

import android.text.TextUtils;
import com.netease.nim.highavailable.enums.HAvailableFCSErrorCode;
import com.netease.nimlib.i.l;
import com.netease.nimlib.o.m;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.msg.model.MessageKey;
import com.netease.nimlib.sdk.msg.model.QueryDirectionEnum;
import com.netease.nimlib.sdk.msg.model.QueryThreadTalkHistoryOption;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.sdk.v2.V2NIMFailureCallback;
import com.netease.nimlib.sdk.v2.V2NIMProgressCallback;
import com.netease.nimlib.sdk.v2.V2NIMSuccessCallback;
import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType;
import com.netease.nimlib.sdk.v2.message.V2NIMCollection;
import com.netease.nimlib.sdk.v2.message.V2NIMMessage;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageListener;
import com.netease.nimlib.sdk.v2.message.V2NIMMessagePin;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageQuickComment;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageRefer;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageService;
import com.netease.nimlib.sdk.v2.message.V2NIMP2PMessageReadReceipt;
import com.netease.nimlib.sdk.v2.message.V2NIMTeamMessageReadReceipt;
import com.netease.nimlib.sdk.v2.message.V2NIMTeamMessageReadReceiptDetail;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageQuickCommentPushConfig;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMQueryDirection;
import com.netease.nimlib.sdk.v2.message.option.V2NIMClearHistoryMessageOption;
import com.netease.nimlib.sdk.v2.message.option.V2NIMCollectionOption;
import com.netease.nimlib.sdk.v2.message.option.V2NIMMessageListOption;
import com.netease.nimlib.sdk.v2.message.option.V2NIMThreadMessageListOption;
import com.netease.nimlib.sdk.v2.message.params.V2NIMAddCollectionParams;
import com.netease.nimlib.sdk.v2.message.params.V2NIMMessageRevokeParams;
import com.netease.nimlib.sdk.v2.message.params.V2NIMMessageSearchParams;
import com.netease.nimlib.sdk.v2.message.params.V2NIMSendMessageParams;
import com.netease.nimlib.sdk.v2.message.params.V2NIMVoiceToTextParams;
import com.netease.nimlib.sdk.v2.message.result.V2NIMSendMessageResult;
import com.netease.nimlib.sdk.v2.message.result.V2NIMThreadMessageListResult;
import com.netease.nimlib.sdk.v2.utils.V2NIMConversationIdUtil;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.MsgDBHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class e extends j implements V2NIMMessageService {
    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void addCollection(V2NIMAddCollectionParams v2NIMAddCollectionParams, V2NIMSuccessCallback<V2NIMCollection> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("addCollection")) {
            com.netease.nimlib.v2.i.i.a(b(), v2NIMAddCollectionParams);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void addMessageListener(V2NIMMessageListener v2NIMMessageListener) {
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void addQuickComment(V2NIMMessage v2NIMMessage, long j, String str, V2NIMMessageQuickCommentPushConfig v2NIMMessageQuickCommentPushConfig, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("addQuickComment")) {
            com.netease.nimlib.v2.i.b.a(b(), v2NIMMessage, j, str, v2NIMMessageQuickCommentPushConfig);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void cancelMessageAttachmentUpload(V2NIMMessage v2NIMMessage, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("V2NIMMessageService", "cancelMessageAttachmentUpload")) {
            com.netease.nimlib.v2.i.g.a(b(), v2NIMMessage);
            return;
        }
        com.netease.nimlib.log.c.b.a.f("V2NIMMessageService", "cancelMessageAttachmentUpload checkV2ModeValid failed");
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void clearHistoryMessage(V2NIMClearHistoryMessageOption v2NIMClearHistoryMessageOption, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("clearHistoryMessage")) {
            com.netease.nimlib.v2.i.c.a().a(b(), v2NIMClearHistoryMessageOption);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void deleteMessage(V2NIMMessage v2NIMMessage, String str, boolean z, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (!b("V2NIMMessageService", "deleteMessage")) {
            com.netease.nimlib.log.c.b.a.f("V2NIMMessageService", "deleteMessage checkV2ModeValid failed");
            return;
        }
        if (z) {
            com.netease.nimlib.v2.i.c.a().a(b(), v2NIMMessage, str);
        } else if (v2NIMMessage == null || !TextUtils.isEmpty(v2NIMMessage.getMessageServerId())) {
            com.netease.nimlib.v2.i.c.a().b(b(), v2NIMMessage, str);
        } else {
            com.netease.nimlib.v2.i.c.a().a(b(), v2NIMMessage, str);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void deleteMessages(List<V2NIMMessage> list, String str, boolean z, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (!b("V2NIMMessageService", "deleteMessages")) {
            com.netease.nimlib.log.c.b.a.f("V2NIMMessageService", "deleteMessages checkV2ModeValid failed");
            return;
        }
        if (!com.netease.nimlib.o.f.c((Collection) list)) {
            if (z) {
                com.netease.nimlib.v2.i.c.a().a(b(), list, str);
                return;
            } else {
                com.netease.nimlib.v2.i.c.a().b(b(), list, str);
                return;
            }
        }
        b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "List<V2NIMMessage> messages is empty: " + list).o();
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void getCollectionListByOption(V2NIMCollectionOption v2NIMCollectionOption, V2NIMSuccessCallback<List<V2NIMCollection>> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("getCollectionListByOption")) {
            com.netease.nimlib.v2.i.i.a(b(), v2NIMCollectionOption);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void getLocalThreadMessageList(V2NIMMessageRefer v2NIMMessageRefer, V2NIMSuccessCallback<V2NIMThreadMessageListResult> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        long createTime;
        int i;
        if (b("getLocalThreadMessageList")) {
            if (!com.netease.nimlib.v2.i.b.i.a(v2NIMMessageRefer)) {
                a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "messageRefer is null");
                return;
            }
            V2NIMMessage v2NIMMessageA = com.netease.nimlib.v2.i.a.b.a(MsgDBHelper.queryMessageByUuid(v2NIMMessageRefer.getMessageClientId()));
            ArrayList arrayList = new ArrayList();
            List<IMMessageImpl> listQueryReplyMsgList = MsgDBHelper.queryReplyMsgList(v2NIMMessageRefer.getMessageClientId(), V2NIMConversationIdUtil.conversationTargetId(v2NIMMessageRefer.getConversationId()), V2NIMConversationIdUtil.sessionTypeV1(v2NIMMessageRefer.getConversationType()));
            com.netease.nimlib.v2.i.b.d dVar = null;
            if (listQueryReplyMsgList == null || listQueryReplyMsgList.isEmpty()) {
                createTime = 0;
                i = 0;
            } else {
                Iterator<IMMessageImpl> it = listQueryReplyMsgList.iterator();
                while (it.hasNext()) {
                    com.netease.nimlib.v2.i.b.d dVarA = com.netease.nimlib.v2.i.a.b.a(it.next());
                    arrayList.add(dVarA);
                    if (dVar == null) {
                        dVar = dVarA;
                    }
                }
                int size = listQueryReplyMsgList.size();
                i = size;
                createTime = ((V2NIMMessage) arrayList.get(size - 1)).getCreateTime();
            }
            if (v2NIMMessageA == null) {
                v2NIMMessageA = dVar != null ? com.netease.nimlib.v2.i.b.i.b(dVar.getThreadRoot()) : com.netease.nimlib.v2.i.b.i.b(v2NIMMessageRefer);
            }
            a(new com.netease.nimlib.v2.i.b.b.c(v2NIMMessageA, createTime, i, arrayList));
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void getMessageList(V2NIMMessageListOption v2NIMMessageListOption, V2NIMSuccessCallback<List<V2NIMMessage>> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("V2NIMMessageService", "getMessageList")) {
            com.netease.nimlib.v2.i.d.a().a(b(), v2NIMMessageListOption);
            return;
        }
        com.netease.nimlib.log.c.b.a.f("V2NIMMessageService", "getMessageList checkV2ModeValid failed");
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void getMessageListByIds(List<String> list, V2NIMSuccessCallback<List<V2NIMMessage>> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("V2NIMMessageService", "getMessageListByIds")) {
            com.netease.nimlib.v2.i.f.a(b(), list);
            return;
        }
        com.netease.nimlib.log.c.b.a.f("V2NIMMessageService", "getMessageListByIds checkV2ModeValid failed");
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void getMessageListByRefers(List<V2NIMMessageRefer> list, V2NIMSuccessCallback<List<V2NIMMessage>> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("V2NIMMessageService", "getMessageListByRefers")) {
            com.netease.nimlib.v2.i.f.b(b(), list);
            return;
        }
        com.netease.nimlib.log.c.b.a.f("V2NIMMessageService", "getMessageListByRefers checkV2ModeValid failed");
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void getP2PMessageReceipt(String str, V2NIMSuccessCallback<V2NIMP2PMessageReadReceipt> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("getP2PMessageReceipt")) {
            com.netease.nimlib.v2.i.j.a(b(), str);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void getPinnedMessageList(String str, V2NIMSuccessCallback<List<V2NIMMessagePin>> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("getPinnedMessageList")) {
            com.netease.nimlib.v2.i.e.a().a(b(), str);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void getQuickCommentList(List<V2NIMMessage> list, V2NIMSuccessCallback<Map<String, List<V2NIMMessageQuickComment>>> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("getQuickCommentList")) {
            com.netease.nimlib.v2.i.b.a(b(), list);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void getTeamMessageReceiptDetail(V2NIMMessage v2NIMMessage, Set<String> set, V2NIMSuccessCallback<V2NIMTeamMessageReadReceiptDetail> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("getTeamMessageReceiptDetail")) {
            com.netease.nimlib.v2.i.j.a(b(), v2NIMMessage, set);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void getTeamMessageReceipts(List<V2NIMMessage> list, V2NIMSuccessCallback<List<V2NIMTeamMessageReadReceipt>> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("getTeamMessageReceipts")) {
            com.netease.nimlib.v2.i.j.b(b(), list);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void getThreadMessageList(V2NIMThreadMessageListOption v2NIMThreadMessageListOption, V2NIMSuccessCallback<V2NIMThreadMessageListResult> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("getThreadMessageList")) {
            l lVarB = b();
            if (v2NIMThreadMessageListOption == null) {
                lVarB.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "threadMessageListOption is null").o();
                return;
            }
            if (!v2NIMThreadMessageListOption.isValid()) {
                lVarB.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "threadMessageListOption is invalid").o();
                return;
            }
            V2NIMMessageRefer messageRefer = v2NIMThreadMessageListOption.getMessageRefer();
            MessageKey messageKey = new MessageKey(V2NIMConversationIdUtil.sessionTypeV1(messageRefer.getConversationType()), messageRefer.getSenderId(), messageRefer.getReceiverId(), messageRefer.getCreateTime(), w.a(messageRefer.getMessageServerId(), 0L), messageRefer.getMessageClientId());
            QueryThreadTalkHistoryOption queryThreadTalkHistoryOption = new QueryThreadTalkHistoryOption();
            queryThreadTalkHistoryOption.setFromTime(v2NIMThreadMessageListOption.getBeginTime());
            queryThreadTalkHistoryOption.setToTime(v2NIMThreadMessageListOption.getEndTime());
            queryThreadTalkHistoryOption.setLimit(v2NIMThreadMessageListOption.getLimit().intValue());
            queryThreadTalkHistoryOption.setDirection(v2NIMThreadMessageListOption.getDirection() == V2NIMQueryDirection.V2NIM_QUERY_DIRECTION_DESC ? QueryDirectionEnum.QUERY_OLD : QueryDirectionEnum.QUERY_NEW);
            queryThreadTalkHistoryOption.setExcludeMessageServerId(w.a(v2NIMThreadMessageListOption.getExcludeMessageServerId(), 0L));
            queryThreadTalkHistoryOption.setPersist(true);
            com.netease.nimlib.biz.d.k.j jVar = new com.netease.nimlib.biz.d.k.j(messageKey, queryThreadTalkHistoryOption);
            jVar.b(true);
            jVar.a(b());
            com.netease.nimlib.biz.i.a().a(jVar);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void insertMessageToLocal(V2NIMMessage v2NIMMessage, String str, String str2, long j, V2NIMSuccessCallback<V2NIMMessage> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("V2NIMMessageService", "insertMessageToLocal")) {
            com.netease.nimlib.v2.i.g.a(b(), v2NIMMessage, str, str2, j);
            return;
        }
        com.netease.nimlib.log.c.b.a.f("V2NIMMessageService", "insertMessageToLocal checkV2ModeValid failed");
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public boolean isPeerRead(V2NIMMessage v2NIMMessage) {
        return com.netease.nimlib.v2.i.j.b(b(), v2NIMMessage);
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void pinMessage(V2NIMMessage v2NIMMessage, String str, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("pinMessage")) {
            com.netease.nimlib.v2.i.e.a().a(b(), v2NIMMessage, str);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void removeCollections(List<V2NIMCollection> list, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("removeCollections")) {
            com.netease.nimlib.v2.i.i.a(b(), list);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void removeMessageListener(V2NIMMessageListener v2NIMMessageListener) {
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void removeQuickComment(V2NIMMessageRefer v2NIMMessageRefer, long j, String str, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("removeQuickComment")) {
            com.netease.nimlib.v2.i.b.a(b(), v2NIMMessageRefer, j, str);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void replyMessage(V2NIMMessage v2NIMMessage, V2NIMMessage v2NIMMessage2, V2NIMSendMessageParams v2NIMSendMessageParams, V2NIMSuccessCallback<V2NIMSendMessageResult> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback, V2NIMProgressCallback v2NIMProgressCallback) {
        if (b("replyMessage") && a.a(b(), v2NIMMessage2)) {
            com.netease.nimlib.v2.i.g.a().a(b(), v2NIMMessage, v2NIMMessage2, (V2NIMConversationType) null, (String) null, v2NIMSendMessageParams);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void revokeMessage(V2NIMMessage v2NIMMessage, V2NIMMessageRevokeParams v2NIMMessageRevokeParams, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("revokeMessage")) {
            com.netease.nimlib.v2.i.c.a().a(b(), v2NIMMessage, v2NIMMessageRevokeParams);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void searchCloudMessages(V2NIMMessageSearchParams v2NIMMessageSearchParams, V2NIMSuccessCallback<List<V2NIMMessage>> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("searchCloudMessages")) {
            com.netease.nimlib.v2.i.f.a(b(), v2NIMMessageSearchParams);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void sendMessage(V2NIMMessage v2NIMMessage, String str, V2NIMSendMessageParams v2NIMSendMessageParams, V2NIMSuccessCallback<V2NIMSendMessageResult> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback, V2NIMProgressCallback v2NIMProgressCallback) {
        if (b("sendMessage") && a.a(b(), str)) {
            com.netease.nimlib.v2.i.g.a().a(b(), v2NIMMessage, (V2NIMMessage) null, V2NIMConversationIdUtil.conversationType(str), V2NIMConversationIdUtil.conversationTargetId(str), v2NIMSendMessageParams);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void sendP2PMessageReceipt(V2NIMMessage v2NIMMessage, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("sendP2PMessageReceipt")) {
            com.netease.nimlib.v2.i.j.a(b(), v2NIMMessage);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void sendTeamMessageReceipts(List<V2NIMMessage> list, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("sendTeamMessageReceipts")) {
            com.netease.nimlib.v2.i.j.a(b(), list);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void unpinMessage(V2NIMMessageRefer v2NIMMessageRefer, String str, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("unpinMessage")) {
            com.netease.nimlib.v2.i.e.a().a(b(), v2NIMMessageRefer, str);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void updateCollectionExtension(V2NIMCollection v2NIMCollection, String str, V2NIMSuccessCallback<V2NIMCollection> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("updateCollectionExtension")) {
            com.netease.nimlib.v2.i.i.a(b(), v2NIMCollection, str);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void updateMessageLocalExtension(V2NIMMessage v2NIMMessage, String str, V2NIMSuccessCallback<V2NIMMessage> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (!b("V2NIMMessageService", "updateMessageLocalExtension")) {
            com.netease.nimlib.log.c.b.a.f("V2NIMMessageService", "updateMessageLocalExtension checkV2ModeValid failed");
            return;
        }
        if (a.a(b(), v2NIMMessage)) {
            if (str == null) {
                b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "localExtension is null").o();
                return;
            }
            if (MsgDBHelper.queryMessageByUuid(v2NIMMessage.getMessageClientId()) == null) {
                b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_RESOURCE_NOT_EXIST).o();
                return;
            }
            com.netease.nimlib.v2.i.b.d dVar = (com.netease.nimlib.v2.i.b.d) v2NIMMessage;
            dVar.setLocalExtension(str);
            MsgDBHelper.updateMessageLocalExt(dVar);
            b().a(V2NIMErrorCode.V2NIM_ERROR_CODE_SUCCESS).a(dVar).o();
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void updatePinMessage(V2NIMMessage v2NIMMessage, String str, V2NIMSuccessCallback<Void> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("updatePinMessage")) {
            com.netease.nimlib.v2.i.e.a().b(b(), v2NIMMessage, str);
        }
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageService
    public void voiceToText(final V2NIMVoiceToTextParams v2NIMVoiceToTextParams, V2NIMSuccessCallback<String> v2NIMSuccessCallback, V2NIMFailureCallback v2NIMFailureCallback) {
        if (b("voiceToText")) {
            final l lVarB = b();
            if (v2NIMVoiceToTextParams == null) {
                lVarB.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "params is null").o();
                return;
            }
            if (v2NIMVoiceToTextParams.getDuration() < 0) {
                lVarB.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "duration is invalid: " + v2NIMVoiceToTextParams).o();
                return;
            }
            if (!TextUtils.isEmpty(v2NIMVoiceToTextParams.getVoiceUrl())) {
                com.netease.nimlib.biz.f.g.a(v2NIMVoiceToTextParams.getVoiceUrl(), v2NIMVoiceToTextParams.getDuration(), v2NIMVoiceToTextParams.getSampleRate(), lVarB, true);
                return;
            }
            String voicePath = v2NIMVoiceToTextParams.getVoicePath();
            if (TextUtils.isEmpty(voicePath)) {
                lVarB.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "voicePath is empty: " + voicePath).o();
                return;
            }
            if (new File(voicePath).exists()) {
                final int iB = com.netease.share.media.b.a(voicePath) ? com.netease.share.media.b.b(voicePath) : 16000;
                com.netease.nimlib.net.a.b.a.a().a(voicePath, m.b(voicePath), lVarB, v2NIMVoiceToTextParams.getSceneName(), false, new com.netease.nimlib.net.a.b.c<Object>() { // from class: com.netease.nimlib.v2.m.e.1
                    @Override // com.netease.nimlib.net.a.b.c
                    public void a(Object obj, long j, long j2) {
                    }

                    @Override // com.netease.nimlib.net.a.b.c
                    public void a(Object obj, String str) {
                        com.netease.nimlib.biz.f.g.a(str, v2NIMVoiceToTextParams.getDuration(), iB, lVarB, true);
                    }

                    @Override // com.netease.nimlib.net.a.b.c
                    public void a(Object obj, int i, HAvailableFCSErrorCode hAvailableFCSErrorCode, String str) {
                        l lVar = lVarB;
                        if (lVar != null) {
                            if (i == 5 || hAvailableFCSErrorCode == HAvailableFCSErrorCode.kInvalidTag) {
                                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), String.format("scene invalid: %s %s %s %s", obj, Integer.valueOf(i), hAvailableFCSErrorCode, str)).o();
                            } else {
                                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_FILE_UPLOAD_FAILED.getCode(), String.format("upload onFailure: %s %s %s %s", obj, Integer.valueOf(i), hAvailableFCSErrorCode, str)).o();
                            }
                        }
                    }

                    @Override // com.netease.nimlib.net.a.b.c
                    public void a(Object obj) {
                        a(obj, 400, null, null);
                    }
                });
                return;
            }
            lVarB.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "voicePath is not exist: " + voicePath).o();
        }
    }
}
