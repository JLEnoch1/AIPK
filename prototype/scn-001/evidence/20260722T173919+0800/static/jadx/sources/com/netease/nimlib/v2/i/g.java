package com.netease.nimlib.v2.i;

import android.os.SystemClock;
import android.text.TextUtils;
import com.netease.nim.highavailable.enums.HAvailableFCSErrorCode;
import com.netease.nimlib.biz.d.j.r;
import com.netease.nimlib.biz.d.j.s;
import com.netease.nimlib.biz.d.j.t;
import com.netease.nimlib.biz.d.j.u;
import com.netease.nimlib.i.l;
import com.netease.nimlib.net.a.b.a;
import com.netease.nimlib.o.m;
import com.netease.nimlib.o.w;
import com.netease.nimlib.o.y;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.msg.MsgService;
import com.netease.nimlib.sdk.msg.constant.AttachStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgDirectionEnum;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.LocalAntiSpamResult;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.sdk.v2.V2NIMProgressCallback;
import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType;
import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMLastMessageState;
import com.netease.nimlib.sdk.v2.message.V2NIMMessage;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageRefer;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAttachment;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAudioAttachment;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageFileAttachment;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageImageAttachment;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageVideoAttachment;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageRobotConfig;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMClientAntispamOperateType;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageAttachmentUploadState;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageSendingState;
import com.netease.nimlib.sdk.v2.message.params.V2NIMSendMessageParams;
import com.netease.nimlib.sdk.v2.utils.V2NIMConversationIdUtil;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.session.MsgDBHelperUtils;
import com.netease.nimlib.session.ac;
import com.netease.nimlib.session.q;
import com.netease.nimlib.v2.g.k;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile g f17350a;

    private g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(com.netease.nimlib.v2.i.b.d dVar, com.netease.nimlib.v2.i.b.d dVar2, V2NIMConversationType v2NIMConversationType, String str, boolean z, LocalAntiSpamResult localAntiSpamResult, l lVar) {
        t sVar;
        com.netease.nimlib.push.packet.b.c cVarA = a(dVar, dVar2, v2NIMConversationType, str, z, localAntiSpamResult);
        if (v2NIMConversationType == V2NIMConversationType.V2NIM_CONVERSATION_TYPE_P2P) {
            sVar = new t();
        } else if (v2NIMConversationType == V2NIMConversationType.V2NIM_CONVERSATION_TYPE_TEAM) {
            sVar = new u();
        } else {
            if (v2NIMConversationType != V2NIMConversationType.V2NIM_CONVERSATION_TYPE_SUPER_TEAM) {
                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "invalid conversation type:" + v2NIMConversationType).o();
                return;
            }
            sVar = new s();
        }
        sVar.a(lVar);
        sVar.a(cVarA);
        sVar.b(true);
        com.netease.nimlib.biz.i.a().a(new r(sVar, com.netease.nimlib.biz.g.a.e));
    }

    private static boolean c(final com.netease.nimlib.v2.i.b.d dVar, final com.netease.nimlib.v2.i.b.d dVar2, final V2NIMConversationType v2NIMConversationType, final String str, final boolean z, final LocalAntiSpamResult localAntiSpamResult, final l lVar) {
        V2NIMMessageAttachment attachment = dVar.getAttachment();
        if (!(attachment instanceof com.netease.nimlib.v2.i.b.a.d)) {
            return false;
        }
        com.netease.nimlib.v2.i.b.a.d dVar3 = (com.netease.nimlib.v2.i.b.a.d) attachment;
        if (!TextUtils.isEmpty(dVar3.getUrl())) {
            return false;
        }
        File file = new File(dVar3.getPath());
        if (!file.exists()) {
            String str2 = String.format("the file not exists: %s", dVar3.getPath());
            com.netease.nimlib.log.c.b.a.f("core", str2);
            throw new IllegalArgumentException(str2);
        }
        if (dVar3.getSize() != 0 && dVar3.getSize() != file.length()) {
            String str3 = String.format("the size of file attachment is invalid: %s -> %s", Long.valueOf(dVar3.getSize()), Long.valueOf(file.length()));
            com.netease.nimlib.log.c.b.a.f("core", str3);
            throw new IllegalArgumentException(str3);
        }
        String strB = m.b(dVar3.getPath());
        if (!TextUtils.isEmpty(dVar3.getMd5()) && !TextUtils.equals(dVar3.getMd5(), strB)) {
            String str4 = String.format("the md5 of file attachment is invalid: %s -> %s", dVar3.getMd5(), strB);
            com.netease.nimlib.log.c.b.a.f("core", str4);
            throw new IllegalArgumentException(str4);
        }
        dVar.a(AttachStatusEnum.transferring);
        dVar3.a(V2NIMMessageAttachmentUploadState.V2NIM_MESSAGE_ATTACHMENT_UPLOAD_STATE_UPLOADING);
        a(dVar3);
        a(dVar, dVar3, lVar, new com.netease.nimlib.net.a.b.c<Object>() { // from class: com.netease.nimlib.v2.i.g.1
            private int h = -1;

            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj, long j, long j2) {
                final V2NIMProgressCallback v2NIMProgressCallbackU;
                final int i;
                l lVar2 = lVar;
                if (!(lVar2 instanceof k) || (v2NIMProgressCallbackU = ((k) lVar2).u()) == null || (i = (int) ((j * 100.0f) / j2)) == this.h) {
                    return;
                }
                this.h = i;
                com.netease.nimlib.i.b.a(new Runnable() { // from class: com.netease.nimlib.v2.i.g.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        v2NIMProgressCallbackU.onProgress(i);
                    }
                }, lVar);
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj, String str5) {
                g.b(dVar, dVar2, v2NIMConversationType, str, z, localAntiSpamResult, lVar);
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj, int i, HAvailableFCSErrorCode hAvailableFCSErrorCode, String str5) {
                l lVar2 = lVar;
                if (lVar2 != null) {
                    if (i == 5 || hAvailableFCSErrorCode == HAvailableFCSErrorCode.kInvalidTag) {
                        lVar2.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), String.format("scene invalid: %s %s %s %s", obj, Integer.valueOf(i), hAvailableFCSErrorCode, str5)).o();
                    } else {
                        lVar2.a(V2NIMErrorCode.V2NIM_ERROR_CODE_FILE_UPLOAD_FAILED.getCode(), String.format("upload onFailure: %s %s %s %s", obj, Integer.valueOf(i), hAvailableFCSErrorCode, str5)).o();
                    }
                }
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj) {
                l lVar2 = lVar;
                if (lVar2 != null) {
                    lVar2.a(V2NIMErrorCode.V2NIM_ERROR_CODE_CANCELLED.getCode(), "onCanceled: " + obj).o();
                }
            }
        });
        return true;
    }

    public static g a() {
        if (f17350a == null) {
            synchronized (g.class) {
                if (f17350a == null) {
                    f17350a = new g();
                }
            }
        }
        return f17350a;
    }

    public void a(l lVar, V2NIMMessage v2NIMMessage, V2NIMMessage v2NIMMessage2, V2NIMConversationType v2NIMConversationType, String str, V2NIMSendMessageParams v2NIMSendMessageParams) {
        V2NIMConversationType v2NIMConversationType2;
        String str2;
        LocalAntiSpamResult localAntiSpamResult;
        V2NIMConversationType conversationType;
        String sessionId;
        com.netease.nimlib.v2.i.b.d dVar;
        if (v2NIMMessage2 == null) {
            v2NIMConversationType2 = v2NIMConversationType;
            str2 = str;
            if (!a(lVar, v2NIMMessage, v2NIMConversationType2, str2)) {
                return;
            }
        } else {
            v2NIMConversationType2 = v2NIMConversationType;
            str2 = str;
            if (!a(lVar, v2NIMMessage, v2NIMMessage2)) {
                return;
            }
        }
        if (!TextUtils.isEmpty(v2NIMMessage.getMessageServerId())) {
            lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_MISUSE.getCode(), "messageServerId is not empty: " + v2NIMMessage);
            lVar.o();
            return;
        }
        if (!TextUtils.isEmpty(MsgDBHelper.queryServerIdByUuid(v2NIMMessage.getMessageClientId()))) {
            lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_MISUSE.getCode(), "messageServerId in db is not empty: " + v2NIMMessage);
            lVar.o();
            return;
        }
        if ((v2NIMMessage.getAttachment() instanceof V2NIMMessageFileAttachment) && com.netease.nimlib.session.d.a().h(v2NIMMessage.getMessageClientId())) {
            lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_RESOURCE_ALREADY_EXIST.getCode(), "message is uploading: " + v2NIMMessage);
            lVar.o();
            return;
        }
        com.netease.nimlib.v2.i.b.d dVar2 = (com.netease.nimlib.v2.i.b.d) v2NIMMessage;
        if (v2NIMSendMessageParams.isClientAntispamEnabled() && a.a(dVar2.getMessageType())) {
            LocalAntiSpamResult localAntiSpamResultCheckLocalAntiSpam = ((MsgService) NIMClient.getService(MsgService.class)).checkLocalAntiSpam(v2NIMMessage.getText(), v2NIMSendMessageParams.getClientAntispamReplace());
            com.netease.nimlib.v2.i.b.b.a aVarA = com.netease.nimlib.v2.i.b.b.a.a(localAntiSpamResultCheckLocalAntiSpam, v2NIMMessage.getText());
            if (aVarA != null) {
                h.a().a(v2NIMMessage, aVarA);
                if (aVarA.getOperateType() == V2NIMClientAntispamOperateType.V2NIM_CLIENT_ANTISPAM_OPERATE_REPLACE) {
                    dVar2.setText(aVarA.getReplacedText());
                } else if (aVarA.getOperateType() == V2NIMClientAntispamOperateType.V2NIM_CLIENT_ANTISPAM_OPERATE_CLIENT_SHIELD) {
                    lVar.a(new com.netease.nimlib.v2.i.b.b.b(v2NIMMessage, "", aVarA));
                    lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_CLIENT_ANTISPAM.getCode(), "V2NIM_CLIENT_ANTISPAM_OPERATE_CLIENT_SHIELD: " + v2NIMMessage.getText());
                    lVar.o();
                    return;
                }
            }
            localAntiSpamResult = localAntiSpamResultCheckLocalAntiSpam;
        } else {
            localAntiSpamResult = null;
        }
        if (v2NIMMessage2 instanceof com.netease.nimlib.v2.i.b.d) {
            com.netease.nimlib.v2.i.b.d dVar3 = (com.netease.nimlib.v2.i.b.d) v2NIMMessage2;
            dVar = dVar3;
            conversationType = dVar3.getConversationType();
            sessionId = dVar3.getSessionId();
        } else {
            conversationType = v2NIMConversationType2;
            sessionId = str2;
            dVar = null;
        }
        if (dVar != null) {
            dVar2.b(com.netease.nimlib.v2.i.b.i.a((com.netease.nimlib.v2.i.a.a) dVar));
            if (dVar.getThreadRoot() == null) {
                dVar2.a(com.netease.nimlib.v2.i.b.i.a((com.netease.nimlib.v2.i.a.a) dVar));
            } else {
                dVar2.a(dVar.getThreadRoot());
            }
        }
        if (v2NIMSendMessageParams.getMessageConfig() != null) {
            dVar2.a(v2NIMSendMessageParams.getMessageConfig());
        }
        if (v2NIMSendMessageParams.getAntispamConfig() != null) {
            dVar2.a(v2NIMSendMessageParams.getAntispamConfig());
        }
        if (v2NIMSendMessageParams.getPushConfig() != null) {
            dVar2.a(v2NIMSendMessageParams.getPushConfig());
        }
        if (v2NIMSendMessageParams.getRobotConfig() != null) {
            dVar2.a(v2NIMSendMessageParams.getRobotConfig());
        }
        if (v2NIMSendMessageParams.getRouteConfig() != null) {
            dVar2.a(v2NIMSendMessageParams.getRouteConfig());
        }
        dVar2.d(com.netease.nimlib.e.b());
        boolean zA = a(conversationType, sessionId, sessionId, dVar2);
        dVar2.setStatus(MsgStatusEnum.fail);
        com.netease.nimlib.v2.b.d.a(dVar2, zA);
        String messageClientId = dVar2.getMessageClientId();
        V2NIMMessageSendingState v2NIMMessageSendingState = V2NIMMessageSendingState.V2NIM_MESSAGE_SENDING_STATE_SENDING;
        com.netease.nimlib.v2.b.f.a(messageClientId, v2NIMMessageSendingState);
        com.netease.nimlib.log.c.b.a.d("V2MessageSender", "before send msg, uuid=" + dVar2.getMessageClientId());
        q qVarA = com.netease.nimlib.session.j.a(dVar2);
        com.netease.nimlib.session.d.a().a(v2NIMMessage.getMessageClientId());
        qVarA.setMsgStatus(MsgStatusEnum.sending);
        com.netease.nimlib.i.c.a(qVarA);
        com.netease.nimlib.v2.conversation.cache.a.a().a(dVar2, V2NIMLastMessageState.V2NIM_LAST_MESSAGE_STATE_CLIENT_FILL, true);
        com.netease.nimlib.n.g.a().a(dVar2, SystemClock.elapsedRealtime());
        if (c(dVar2, dVar, conversationType, sessionId, zA, localAntiSpamResult, lVar)) {
            com.netease.nimlib.i.c.a(dVar2, v2NIMMessageSendingState, V2NIMMessageAttachmentUploadState.V2NIM_MESSAGE_ATTACHMENT_UPLOAD_STATE_UPLOADING);
        } else {
            com.netease.nimlib.i.c.a(dVar2, v2NIMMessageSendingState, (V2NIMMessageAttachmentUploadState) null);
            b(dVar2, dVar, conversationType, sessionId, zA, localAntiSpamResult, lVar);
        }
    }

    public static void a(l lVar, V2NIMMessage v2NIMMessage, String str, String str2, long j) {
        String strB;
        if (com.netease.nimlib.v2.m.a.a(lVar, v2NIMMessage) && com.netease.nimlib.v2.m.a.a(lVar, str)) {
            V2NIMConversationType v2NIMConversationTypeConversationType = V2NIMConversationIdUtil.conversationType(str);
            String strConversationTargetId = V2NIMConversationIdUtil.conversationTargetId(str);
            if (TextUtils.isEmpty(str2)) {
                str2 = com.netease.nimlib.e.b();
            }
            if (v2NIMConversationTypeConversationType != V2NIMConversationType.V2NIM_CONVERSATION_TYPE_P2P || TextUtils.equals(com.netease.nimlib.e.b(), str2)) {
                strB = strConversationTargetId;
            } else if (TextUtils.equals(strConversationTargetId, str2)) {
                strB = com.netease.nimlib.e.b();
            } else {
                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "sender is invalid: " + str2).o();
                return;
            }
            com.netease.nimlib.v2.i.b.d dVar = (com.netease.nimlib.v2.i.b.d) v2NIMMessage;
            dVar.d(str2);
            if (j > 0) {
                dVar.d(j);
            } else if (dVar.getCreateTime() <= 0) {
                dVar.d(com.netease.nimlib.n.f.a.b());
            }
            if (TextUtils.isEmpty(v2NIMMessage.getMessageClientId())) {
                dVar.c(w.b());
            }
            boolean zA = a(v2NIMConversationTypeConversationType, strB, strConversationTargetId, dVar);
            dVar.setStatus(MsgStatusEnum.success);
            if (zA) {
                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_RESOURCE_ALREADY_EXIST).o();
                return;
            }
            String sessionId = dVar.getSessionId();
            SessionTypeEnum conversationTypeV1 = dVar.getConversationTypeV1();
            String senderId = dVar.getSenderId();
            String strB2 = com.netease.nimlib.friend.c.b(senderId);
            if (TextUtils.isEmpty(strB2)) {
                strB2 = com.netease.nimlib.session.u.c().b(sessionId, conversationTypeV1, senderId);
            }
            if (TextUtils.isEmpty(strB2) && senderId != null && !senderId.equals(com.netease.nimlib.e.b())) {
                String strA = com.netease.nimlib.session.u.c().a(sessionId, conversationTypeV1, senderId);
                if (!TextUtils.isEmpty(strA)) {
                    com.netease.nimlib.session.u.c().a(sessionId, conversationTypeV1, senderId, strA, true);
                }
            }
            if (com.netease.nimlib.v2.b.d.a(dVar, zA)) {
                com.netease.nimlib.i.c.a(com.netease.nimlib.session.j.b(dVar));
                com.netease.nimlib.v2.conversation.cache.a.a().a(dVar, V2NIMLastMessageState.V2NIM_LAST_MESSAGE_STATE_CLIENT_FILL);
                com.netease.nimlib.i.c.a(dVar, V2NIMMessageSendingState.V2NIM_MESSAGE_SENDING_STATE_SUCCEEDED, (V2NIMMessageAttachmentUploadState) null);
                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_SUCCESS).a(dVar).o();
                return;
            }
            dVar.setStatus(MsgStatusEnum.fail);
            com.netease.nimlib.i.c.a(dVar, V2NIMMessageSendingState.V2NIM_MESSAGE_SENDING_STATE_FAILED, (V2NIMMessageAttachmentUploadState) null);
            lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_DATABASE_WRITE_FAILED).o();
        }
    }

    private static boolean a(V2NIMConversationType v2NIMConversationType, String str, String str2, com.netease.nimlib.v2.i.b.d dVar) {
        dVar.a(MsgDirectionEnum.Out);
        dVar.e(str);
        dVar.a(str2);
        dVar.a(v2NIMConversationType);
        long jQueryMessageIdByUuid = MsgDBHelper.queryMessageIdByUuid(dVar.getMessageClientId());
        dVar.b(jQueryMessageIdByUuid);
        return jQueryMessageIdByUuid > 0;
    }

    private boolean a(l lVar, V2NIMMessage v2NIMMessage, V2NIMConversationType v2NIMConversationType, String str) {
        if (!com.netease.nimlib.v2.m.a.a(lVar, v2NIMMessage)) {
            return false;
        }
        if (v2NIMConversationType != null && v2NIMConversationType != V2NIMConversationType.V2NIM_CONVERSATION_TYPE_UNKNOWN) {
            if (!TextUtils.isEmpty(str)) {
                return true;
            }
            lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "invalid receiverId: " + str).o();
            return false;
        }
        lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "invalid conversationType: " + v2NIMConversationType).o();
        return false;
    }

    private boolean a(l lVar, V2NIMMessage v2NIMMessage, V2NIMMessage v2NIMMessage2) {
        return com.netease.nimlib.v2.m.a.a(lVar, v2NIMMessage, false, true) && com.netease.nimlib.v2.m.a.a(lVar, v2NIMMessage2, true, true);
    }

    private static com.netease.nimlib.push.packet.b.c a(com.netease.nimlib.v2.i.b.d dVar, com.netease.nimlib.v2.i.b.d dVar2, V2NIMConversationType v2NIMConversationType, String str, boolean z, LocalAntiSpamResult localAntiSpamResult) {
        String raw;
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, str);
        cVar.a(9, dVar.getText());
        cVar.a(11, dVar.getMessageClientId());
        cVar.a(8, dVar.getMessageType().getValue());
        if (dVar.getSubType() > 0) {
            cVar.a(41, dVar.getSubType());
        }
        if (dVar.getReceiverId().equals(com.netease.nimlib.e.b())) {
            cVar.a(5, com.netease.nimlib.push.c.c());
        }
        cVar.a(13, z ? 1 : 0);
        if (com.netease.nimlib.e.h()) {
            long jB = com.netease.nimlib.session.t.c().b();
            if (jB >= 0) {
                cVar.a(14, jB);
            }
        }
        if (dVar.getMessageConfig().isReadReceiptEnabled()) {
            cVar.a(26, 1);
        }
        if (!TextUtils.isEmpty(dVar.getServerExtension())) {
            cVar.a(15, dVar.getServerExtension());
        }
        cVar.a(40, dVar.getCallbackExtension());
        V2NIMMessageAttachment attachment = dVar.getAttachment();
        if (attachment != null) {
            if (attachment instanceof com.netease.nimlib.v2.i.b.a.d) {
                raw = ((com.netease.nimlib.v2.i.b.a.d) attachment).a(true);
            } else {
                raw = attachment.getRaw();
            }
            cVar.a(10, raw);
        }
        if (dVar.getPushConfig().isPushEnabled()) {
            cVar.a(107, 1);
            if (!TextUtils.isEmpty(dVar.getPushConfig().getPushContent())) {
                cVar.a(17, dVar.getPushConfig().getPushContent());
            }
            if (!TextUtils.isEmpty(dVar.getPushConfig().getPushPayload())) {
                cVar.a(16, dVar.getPushConfig().getPushPayload());
            }
            cVar.a(110, dVar.getPushConfig().isPushNickEnabled() ? 1 : 0);
            cVar.a(20, dVar.getPushConfig().isForcePush() ? 1 : 0);
            if (!TextUtils.isEmpty(dVar.getPushConfig().getForcePushContent())) {
                cVar.a(19, dVar.getPushConfig().getForcePushContent());
            }
            List<String> forcePushAccountIds = dVar.getPushConfig().getForcePushAccountIds();
            cVar.a(18, forcePushAccountIds == null ? "#%@all@%#" : com.netease.nimlib.session.j.e(forcePushAccountIds));
        } else {
            cVar.a(107, 0);
            cVar.a(110, 0);
            cVar.a(20, 0);
        }
        cVar.a(100, dVar.getMessageConfig().isHistoryEnabled() ? 1 : 0);
        cVar.a(101, dVar.getMessageConfig().isRoamingEnabled() ? 1 : 0);
        cVar.a(102, dVar.getMessageConfig().isOnlineSyncEnabled() ? 1 : 0);
        cVar.a(108, dVar.getMessageConfig().isOfflineEnabled() ? 1 : 0);
        cVar.a(109, dVar.getMessageConfig().isUnreadEnabled() ? 1 : 0);
        cVar.a(28, dVar.getMessageConfig().isLastMessageUpdateEnabled() ? 1 : 0);
        if (dVar.getRouteConfig() != null) {
            if (dVar.getRouteConfig().isRouteEnabled()) {
                cVar.a(105, 1);
            } else {
                cVar.a(105, 0);
            }
            cVar.a(43, dVar.getRouteConfig().getRouteEnvironment());
        }
        if (dVar.getAntispamConfig() != null) {
            if (dVar.getAntispamConfig().isAntispamEnabled()) {
                cVar.a(25, 1);
                if (!TextUtils.isEmpty(dVar.getAntispamConfig().getAntispamCustomMessage())) {
                    cVar.a(21, 1);
                    cVar.a(22, dVar.getAntispamConfig().getAntispamCustomMessage());
                } else {
                    cVar.a(21, 0);
                }
                if (!TextUtils.isEmpty(dVar.getAntispamConfig().getAntispamBusinessId())) {
                    cVar.a(23, dVar.getAntispamConfig().getAntispamBusinessId());
                }
            } else {
                cVar.a(25, 0);
            }
            cVar.a(42, dVar.getAntispamConfig().getAntispamCheating());
            cVar.a(44, dVar.getAntispamConfig().getAntispamExtension());
        }
        if (localAntiSpamResult != null && localAntiSpamResult.getOperator() == V2NIMClientAntispamOperateType.V2NIM_CLIENT_ANTISPAM_OPERATE_SERVER_SHIELD.getValue()) {
            cVar.a(24, 1);
        } else {
            cVar.a(24, 0);
        }
        V2NIMMessageRobotConfig robotConfig = dVar.getRobotConfig();
        if (robotConfig != null) {
            cVar.a(47, robotConfig.getFunction());
            cVar.a(48, robotConfig.getTopic());
            cVar.a(49, robotConfig.getCustomContent());
            cVar.a(50, robotConfig.getAccountId());
        }
        ac timeConsumingStatistics = dVar.getTimeConsumingStatistics();
        if (timeConsumingStatistics != null && timeConsumingStatistics.a() > 0) {
            cVar.a(46, timeConsumingStatistics.d().toString());
        }
        if (dVar2 != null) {
            cVar.a(29, dVar2.getSenderId());
            cVar.a(30, dVar2.getReceiverId());
            cVar.a(31, dVar2.getCreateTime());
            cVar.a(32, dVar2.getMessageServerId());
            cVar.a(33, dVar2.getMessageClientId());
            if (dVar2.getThreadRoot() != null && !TextUtils.isEmpty(dVar2.getThreadRoot().getReceiverId())) {
                V2NIMMessageRefer threadRoot = dVar2.getThreadRoot();
                cVar.a(34, threadRoot.getSenderId());
                cVar.a(35, threadRoot.getReceiverId());
                cVar.a(36, threadRoot.getCreateTime());
                cVar.a(37, threadRoot.getMessageServerId());
                cVar.a(38, threadRoot.getMessageClientId());
            } else {
                cVar.a(34, dVar2.getSenderId());
                cVar.a(35, dVar2.getReceiverId());
                cVar.a(36, dVar2.getCreateTime());
                cVar.a(37, dVar2.getMessageServerId());
                cVar.a(38, dVar2.getMessageClientId());
            }
        }
        return cVar;
    }

    private static void a(final com.netease.nimlib.v2.i.b.d dVar, final com.netease.nimlib.v2.i.b.a.d dVar2, Object obj, final com.netease.nimlib.net.a.b.c<Object> cVar) {
        final com.netease.nimlib.session.d dVarA = com.netease.nimlib.session.d.a();
        final String messageClientId = dVar.getMessageClientId();
        com.netease.nimlib.n.g.a().a(dVar);
        a.c cVarA = com.netease.nimlib.net.a.b.a.a().a(dVar2, obj, new com.netease.nimlib.net.a.b.c<Object>() { // from class: com.netease.nimlib.v2.i.g.2
            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj2, long j, long j2) {
                com.netease.nimlib.net.a.b.c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.a(obj2, j, j2);
                }
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj2, String str) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(str.contains("?") ? "&" : "?");
                sb.append("createTime=");
                sb.append(y.a());
                String string = sb.toString();
                dVarA.g(messageClientId);
                com.netease.nimlib.n.g.a().b(dVar);
                dVar2.a(string);
                com.netease.nimlib.v2.i.b.a.d dVar3 = dVar2;
                V2NIMMessageAttachmentUploadState v2NIMMessageAttachmentUploadState = V2NIMMessageAttachmentUploadState.V2NIM_MESSAGE_ATTACHMENT_UPLOAD_STATE_SUCCEEDED;
                dVar3.a(v2NIMMessageAttachmentUploadState);
                com.netease.nimlib.v2.i.b.d dVar4 = dVar;
                AttachStatusEnum attachStatusEnum = AttachStatusEnum.transferred;
                dVar4.a(attachStatusEnum);
                dVar.setAttachment(dVar2);
                MsgDBHelperUtils.database().f();
                try {
                    com.netease.nimlib.v2.b.d.a(dVar.getMessageClientId(), dVar2);
                    MsgDBHelper.updateAttachStatus(dVar.getMessageClientId(), attachStatusEnum.getValue());
                    MsgDBHelperUtils.database().h();
                    MsgDBHelperUtils.database().g();
                    com.netease.nimlib.i.c.a(dVar, (V2NIMMessageSendingState) null, v2NIMMessageAttachmentUploadState);
                    com.netease.nimlib.net.a.b.c cVar2 = cVar;
                    if (cVar2 != null) {
                        cVar2.a(obj2, string);
                    }
                } catch (Throwable th) {
                    MsgDBHelperUtils.database().g();
                    throw th;
                }
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj2, int i, HAvailableFCSErrorCode hAvailableFCSErrorCode, String str) {
                dVarA.g(messageClientId);
                com.netease.nimlib.n.g.a().b(dVar);
                dVarA.b(messageClientId);
                com.netease.nimlib.v2.i.b.d dVar3 = dVar;
                MsgStatusEnum msgStatusEnum = MsgStatusEnum.fail;
                dVar3.setStatus(msgStatusEnum);
                com.netease.nimlib.v2.i.b.a.d dVar4 = dVar2;
                V2NIMMessageAttachmentUploadState v2NIMMessageAttachmentUploadState = V2NIMMessageAttachmentUploadState.V2NIM_MESSAGE_ATTACHMENT_UPLOAD_STATE_FAILED;
                dVar4.a(v2NIMMessageAttachmentUploadState);
                MsgDBHelperUtils.database().f();
                try {
                    String messageClientId2 = dVar.getMessageClientId();
                    V2NIMMessageSendingState v2NIMMessageSendingState = V2NIMMessageSendingState.V2NIM_MESSAGE_SENDING_STATE_FAILED;
                    com.netease.nimlib.v2.b.f.a(messageClientId2, v2NIMMessageSendingState);
                    MsgDBHelper.updateAttachStatus(dVar.getMessageClientId(), AttachStatusEnum.fail.getValue());
                    com.netease.nimlib.v2.b.d.a(dVar.getMessageClientId(), msgStatusEnum);
                    com.netease.nimlib.v2.b.d.a(dVar.getMessageClientId(), dVar2);
                    MsgDBHelperUtils.database().h();
                    MsgDBHelperUtils.database().g();
                    com.netease.nimlib.i.c.a(dVar, v2NIMMessageSendingState, v2NIMMessageAttachmentUploadState);
                    com.netease.nimlib.v2.conversation.cache.a.a().a(dVar, V2NIMLastMessageState.V2NIM_LAST_MESSAGE_STATE_CLIENT_FILL, true);
                    com.netease.nimlib.net.a.b.c cVar2 = cVar;
                    if (cVar2 != null) {
                        cVar2.a(obj2, i, hAvailableFCSErrorCode, str);
                    }
                } catch (Throwable th) {
                    MsgDBHelperUtils.database().g();
                    throw th;
                }
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj2) {
                dVarA.g(messageClientId);
                com.netease.nimlib.n.g.a().b(dVar);
                dVarA.b(messageClientId);
                com.netease.nimlib.v2.i.b.d dVar3 = dVar;
                MsgStatusEnum msgStatusEnum = MsgStatusEnum.fail;
                dVar3.setStatus(msgStatusEnum);
                com.netease.nimlib.v2.i.b.a.d dVar4 = dVar2;
                V2NIMMessageAttachmentUploadState v2NIMMessageAttachmentUploadState = V2NIMMessageAttachmentUploadState.V2NIM_MESSAGE_ATTACHMENT_UPLOAD_STATE_FAILED;
                dVar4.a(v2NIMMessageAttachmentUploadState);
                MsgDBHelperUtils.database().f();
                try {
                    String messageClientId2 = dVar.getMessageClientId();
                    V2NIMMessageSendingState v2NIMMessageSendingState = V2NIMMessageSendingState.V2NIM_MESSAGE_SENDING_STATE_FAILED;
                    com.netease.nimlib.v2.b.f.a(messageClientId2, v2NIMMessageSendingState);
                    MsgDBHelper.updateAttachStatus(dVar.getMessageClientId(), AttachStatusEnum.cancel.getValue());
                    com.netease.nimlib.v2.b.d.a(dVar.getMessageClientId(), msgStatusEnum);
                    com.netease.nimlib.v2.b.d.a(dVar.getMessageClientId(), dVar2);
                    MsgDBHelperUtils.database().h();
                    MsgDBHelperUtils.database().g();
                    com.netease.nimlib.i.c.a(dVar, v2NIMMessageSendingState, v2NIMMessageAttachmentUploadState);
                    com.netease.nimlib.v2.conversation.cache.a.a().a(dVar, V2NIMLastMessageState.V2NIM_LAST_MESSAGE_STATE_CLIENT_FILL, true);
                    com.netease.nimlib.net.a.b.c cVar2 = cVar;
                    if (cVar2 != null) {
                        cVar2.a(obj2);
                    }
                } catch (Throwable th) {
                    MsgDBHelperUtils.database().g();
                    throw th;
                }
            }
        });
        if (cVarA != null) {
            dVarA.a(dVar.getMessageClientId(), cVarA);
        }
    }

    public static void a(com.netease.nimlib.v2.i.b.a.d dVar) {
        if (dVar == null) {
            com.netease.nimlib.log.c.b.a.d("V2MessageSender", "calculateMd5 FileAttachment == null");
            return;
        }
        String md5 = dVar.getMd5();
        String ext = dVar.getExt();
        com.netease.nimlib.o.b.b bVar = com.netease.nimlib.o.b.b.TYPE_FILE;
        if (dVar instanceof V2NIMMessageAudioAttachment) {
            bVar = com.netease.nimlib.o.b.b.TYPE_AUDIO;
        } else if (dVar instanceof V2NIMMessageImageAttachment) {
            bVar = com.netease.nimlib.o.b.b.TYPE_IMAGE;
        } else if (dVar instanceof V2NIMMessageVideoAttachment) {
            bVar = com.netease.nimlib.o.b.b.TYPE_VIDEO;
        }
        String str = String.format("%s%s", com.netease.nimlib.o.b.c.a(md5, bVar), ext);
        if (!com.netease.nimlib.net.a.c.a.d(str)) {
            com.netease.nimlib.net.a.c.a.a(dVar.getPath(), str);
            dVar.b(str);
            dVar.a(new File(str).length());
        } else {
            dVar.b(str);
            dVar.a(new File(str).length());
        }
    }

    public static void a(l lVar, V2NIMMessage v2NIMMessage) {
        if (com.netease.nimlib.v2.m.a.a(lVar, v2NIMMessage)) {
            if (!(v2NIMMessage.getAttachment() instanceof com.netease.nimlib.v2.i.b.a.d)) {
                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_MISUSE.getCode(), "attachment is null: " + v2NIMMessage).o();
                return;
            }
            if (v2NIMMessage.getSendingState() == V2NIMMessageSendingState.V2NIM_MESSAGE_SENDING_STATE_SUCCEEDED) {
                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_RESOURCE_NOT_EXIST.getCode(), "message.getSendingState() == V2NIM_MESSAGE_SENDING_STATE_SUCCEEDED: " + v2NIMMessage).o();
                return;
            }
            if (!TextUtils.isEmpty(((com.netease.nimlib.v2.i.b.a.d) v2NIMMessage.getAttachment()).getUrl())) {
                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_RESOURCE_NOT_EXIST.getCode(), "attachment has url: " + v2NIMMessage).o();
                return;
            }
            a.c cVarG = com.netease.nimlib.session.d.a().g(v2NIMMessage.getMessageClientId());
            if (cVarG == null) {
                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_RESOURCE_NOT_EXIST.getCode(), "no UploadRunnable for " + v2NIMMessage.getMessageClientId()).o();
                return;
            }
            com.netease.nimlib.net.a.b.a.a().c(cVarG);
            lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_SUCCESS).o();
        }
    }
}
