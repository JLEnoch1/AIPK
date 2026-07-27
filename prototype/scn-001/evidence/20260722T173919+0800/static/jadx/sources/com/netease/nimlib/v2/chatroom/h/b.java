package com.netease.nimlib.v2.chatroom.h;

import android.os.SystemClock;
import android.text.TextUtils;
import com.netease.nim.highavailable.enums.HAvailableFCSErrorCode;
import com.netease.nimlib.chatroom.c.q;
import com.netease.nimlib.net.a.b.c;
import com.netease.nimlib.o.f;
import com.netease.nimlib.o.m;
import com.netease.nimlib.o.w;
import com.netease.nimlib.o.y;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.msg.MsgService;
import com.netease.nimlib.sdk.msg.constant.AttachStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgDirectionEnum;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.msg.model.LocalAntiSpamResult;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.sdk.v2.V2NIMProgressCallback;
import com.netease.nimlib.sdk.v2.chatroom.config.V2NIMChatroomMessageConfig;
import com.netease.nimlib.sdk.v2.chatroom.config.V2NIMUserInfoConfig;
import com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomMessage;
import com.netease.nimlib.sdk.v2.chatroom.model.V2NIMLocationInfo;
import com.netease.nimlib.sdk.v2.chatroom.params.V2NIMSendChatroomMessageParams;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAttachment;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageFileAttachment;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageAntispamConfig;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageRouteConfig;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMClientAntispamOperateType;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageAttachmentUploadState;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageSendingState;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageType;
import com.netease.nimlib.session.ac;
import com.netease.nimlib.v2.chatroom.g.g;
import com.netease.nimlib.v2.chatroom.g.h;
import com.netease.nimlib.v2.g.j;
import com.netease.nimlib.v2.i.b.a.d;
import com.netease.nimlib.v2.q.b;
import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f17031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.v2.chatroom.a f17032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.v2.q.b f17033c;
    private ConcurrentHashMap<String, b.RunnableC0593b> d = new ConcurrentHashMap<>();

    public b(com.netease.nimlib.v2.chatroom.a aVar) {
        this.f17032b = aVar;
        this.f17031a = aVar.h();
        this.f17033c = aVar.i();
    }

    private boolean b(final g gVar, final boolean z, final LocalAntiSpamResult localAntiSpamResult, final com.netease.nimlib.i.a aVar) {
        V2NIMMessageAttachment attachment = gVar.getAttachment();
        if (!(attachment instanceof d)) {
            return false;
        }
        d dVar = (d) attachment;
        if (!TextUtils.isEmpty(dVar.getUrl())) {
            return false;
        }
        File file = new File(dVar.getPath());
        if (!file.exists()) {
            com.netease.nimlib.log.c.b.a.f("core", String.format("the file not exists: %s", dVar.getPath()));
            aVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_FILE_NOT_FOUND).o();
            return true;
        }
        if (dVar.getSize() != 0 && dVar.getSize() != file.length()) {
            com.netease.nimlib.log.c.b.a.f("core", String.format("the size of file attachment is invalid: %s -> %s", Long.valueOf(dVar.getSize()), Long.valueOf(file.length())));
            aVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER).o();
            return true;
        }
        String strB = m.b(dVar.getPath());
        if (!TextUtils.isEmpty(dVar.getMd5()) && !TextUtils.equals(dVar.getMd5(), strB)) {
            com.netease.nimlib.log.c.b.a.f("core", String.format("the md5 of file attachment is invalid: %s -> %s", dVar.getMd5(), strB));
            aVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER).o();
            return true;
        }
        gVar.a(AttachStatusEnum.transferring);
        dVar.a(V2NIMMessageAttachmentUploadState.V2NIM_MESSAGE_ATTACHMENT_UPLOAD_STATE_UPLOADING);
        com.netease.nimlib.v2.i.g.a(dVar);
        a(gVar, dVar, aVar, new c<Object>() { // from class: com.netease.nimlib.v2.chatroom.h.b.1
            private int f = -1;

            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj, long j, long j2) {
                final V2NIMProgressCallback v2NIMProgressCallbackS;
                final int i;
                com.netease.nimlib.i.a aVar2 = aVar;
                if (!(aVar2 instanceof j) || (v2NIMProgressCallbackS = ((j) aVar2).s()) == null || (i = (int) ((j * 100.0f) / j2)) == this.f) {
                    return;
                }
                this.f = i;
                com.netease.nimlib.v2.chatroom.j.a.a(new Runnable() { // from class: com.netease.nimlib.v2.chatroom.h.b.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        v2NIMProgressCallbackS.onProgress(i);
                    }
                }, aVar);
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj, String str) {
                b.this.a(gVar, z, localAntiSpamResult, aVar);
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj, int i, HAvailableFCSErrorCode hAvailableFCSErrorCode, String str) {
                com.netease.nimlib.i.a aVar2 = aVar;
                if (aVar2 != null) {
                    if (i == 5 || hAvailableFCSErrorCode == HAvailableFCSErrorCode.kInvalidTag) {
                        aVar2.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), String.format("scene invalid: %s %s %s %s", obj, Integer.valueOf(i), hAvailableFCSErrorCode, str)).o();
                    } else {
                        aVar2.a(V2NIMErrorCode.V2NIM_ERROR_CODE_FILE_UPLOAD_FAILED.getCode(), String.format("upload onFailure: %s %s %s %s", obj, Integer.valueOf(i), hAvailableFCSErrorCode, str)).o();
                    }
                }
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj) {
                com.netease.nimlib.i.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a(V2NIMErrorCode.V2NIM_ERROR_CODE_CANCELLED.getCode(), "onCanceled: " + obj).o();
                }
            }
        });
        return true;
    }

    public void a(com.netease.nimlib.i.a aVar, V2NIMChatroomMessage v2NIMChatroomMessage, V2NIMSendChatroomMessageParams v2NIMSendChatroomMessageParams) {
        LocalAntiSpamResult localAntiSpamResultCheckLocalAntiSpam;
        if (aVar != null) {
            com.netease.nimlib.v2.chatroom.b.d dVarD = this.f17032b.d();
            if (!this.f17032b.e() && dVarD != null) {
                if (!(v2NIMChatroomMessage instanceof g)) {
                    com.netease.nimlib.log.c.b.a.f("V2ChatroomMessageSender", "sendMessage message is not V2NIMChatroomMessageImpl");
                    aVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER).o();
                    return;
                }
                V2NIMLocationInfo locationInfo = v2NIMSendChatroomMessageParams.getLocationInfo();
                if (locationInfo != null && !locationInfo.isValid()) {
                    aVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER).o();
                    return;
                }
                String senderId = v2NIMChatroomMessage.getSenderId();
                if (senderId != null && !senderId.equals(dVarD.a())) {
                    aVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_MISUSE.getCode(), "message senderId error: " + v2NIMChatroomMessage);
                    aVar.o();
                    return;
                }
                if ((v2NIMChatroomMessage.getAttachment() instanceof V2NIMMessageFileAttachment) && b(v2NIMChatroomMessage.getMessageClientId())) {
                    aVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_RESOURCE_ALREADY_EXIST.getCode(), "message is uploading: " + v2NIMChatroomMessage);
                    aVar.o();
                    return;
                }
                g gVar = (g) v2NIMChatroomMessage;
                if (TextUtils.isEmpty(gVar.getMessageClientId())) {
                    gVar.a(w.b());
                }
                gVar.b(dVarD.a());
                gVar.c(dVarD.c());
                gVar.a(true);
                gVar.a(MsgDirectionEnum.Out);
                gVar.a(MsgStatusEnum.fail);
                gVar.a(V2NIMMessageSendingState.V2NIM_MESSAGE_SENDING_STATE_FAILED);
                boolean zB = this.f17031a.b(gVar);
                this.f17031a.a(gVar);
                if (v2NIMSendChatroomMessageParams.isClientAntispamEnabled() && com.netease.nimlib.v2.i.a.a(gVar.getMessageType())) {
                    localAntiSpamResultCheckLocalAntiSpam = ((MsgService) NIMClient.getService(MsgService.class)).checkLocalAntiSpam(v2NIMChatroomMessage.getText(), v2NIMSendChatroomMessageParams.getClientAntispamReplace());
                    com.netease.nimlib.v2.i.b.b.a aVarA = com.netease.nimlib.v2.i.b.b.a.a(localAntiSpamResultCheckLocalAntiSpam, v2NIMChatroomMessage.getText());
                    if (aVarA != null) {
                        this.f17031a.a(v2NIMChatroomMessage, aVarA);
                        if (aVarA.getOperateType() == V2NIMClientAntispamOperateType.V2NIM_CLIENT_ANTISPAM_OPERATE_REPLACE) {
                            gVar.d(aVarA.getReplacedText());
                        } else if (aVarA.getOperateType() == V2NIMClientAntispamOperateType.V2NIM_CLIENT_ANTISPAM_OPERATE_CLIENT_SHIELD) {
                            aVar.a(new h(v2NIMChatroomMessage, "", aVarA));
                            aVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_CLIENT_ANTISPAM.getCode(), "V2NIM_CLIENT_ANTISPAM_OPERATE_CLIENT_SHIELD: " + v2NIMChatroomMessage.getText());
                            aVar.o();
                            return;
                        }
                    }
                } else {
                    localAntiSpamResultCheckLocalAntiSpam = null;
                }
                if (v2NIMSendChatroomMessageParams.getMessageConfig() != null) {
                    gVar.a(v2NIMSendChatroomMessageParams.getMessageConfig());
                }
                if (v2NIMSendChatroomMessageParams.getAntispamConfig() != null) {
                    gVar.a(v2NIMSendChatroomMessageParams.getAntispamConfig());
                }
                if (v2NIMSendChatroomMessageParams.getRouteConfig() != null) {
                    gVar.a(v2NIMSendChatroomMessageParams.getRouteConfig());
                }
                gVar.a(v2NIMSendChatroomMessageParams.getReceiverIds());
                V2NIMMessageSendingState v2NIMMessageSendingState = V2NIMMessageSendingState.V2NIM_MESSAGE_SENDING_STATE_SENDING;
                gVar.a(v2NIMMessageSendingState);
                gVar.a(locationInfo);
                gVar.g(v2NIMSendChatroomMessageParams.getNotifyTargetTags());
                com.netease.nimlib.v2.chatroom.l.a.a().a(gVar, SystemClock.elapsedRealtime());
                com.netease.nimlib.log.c.b.a.d("V2ChatroomMessageSender", "before send msg, resend=" + zB + ", uuid=" + gVar.getMessageClientId());
                if (b(gVar, zB, localAntiSpamResultCheckLocalAntiSpam, aVar)) {
                    com.netease.nimlib.v2.chatroom.j.a.a(this.f17032b.a(), v2NIMChatroomMessage, v2NIMMessageSendingState, V2NIMMessageAttachmentUploadState.V2NIM_MESSAGE_ATTACHMENT_UPLOAD_STATE_UPLOADING);
                    return;
                } else {
                    com.netease.nimlib.v2.chatroom.j.a.a(this.f17032b.a(), v2NIMChatroomMessage, v2NIMMessageSendingState, null);
                    a(gVar, zB, localAntiSpamResultCheckLocalAntiSpam, aVar);
                    return;
                }
            }
            com.netease.nimlib.log.c.b.a.f("V2ChatroomMessageSender", "sendMessage,but not in chatroom");
            aVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_ILLEGAL_STATE).o();
            return;
        }
        throw new IllegalArgumentException("V2ChatroomMessageSender sendMessage params error");
    }

    public boolean b(String str) {
        return this.d.containsKey(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(g gVar, boolean z, LocalAntiSpamResult localAntiSpamResult, com.netease.nimlib.i.a aVar) {
        q qVar = new q(a(gVar, z, localAntiSpamResult));
        qVar.a(aVar);
        qVar.b(true);
        com.netease.nimlib.v2.chatroom.a aVar2 = this.f17032b;
        aVar2.a(new com.netease.nimlib.v2.chatroom.q.a(aVar2, qVar, com.netease.nimlib.biz.g.a.e));
    }

    private static com.netease.nimlib.push.packet.b.c a(g gVar, boolean z, LocalAntiSpamResult localAntiSpamResult) {
        String text;
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, gVar.getMessageClientId());
        V2NIMMessageType messageType = gVar.getMessageType();
        cVar.a(2, messageType.getValue());
        V2NIMMessageAttachment attachment = gVar.getAttachment();
        if (messageType == V2NIMMessageType.V2NIM_MESSAGE_TYPE_TEXT || messageType == V2NIMMessageType.V2NIM_MESSAGE_TYPE_TIPS) {
            text = gVar.getText();
        } else if (attachment == null) {
            text = "";
        } else if (attachment instanceof d) {
            text = ((d) attachment).a(true);
        } else {
            text = attachment.getRaw();
        }
        cVar.a(3, text);
        if (!TextUtils.isEmpty(gVar.getServerExtension())) {
            cVar.a(4, gVar.getServerExtension());
        }
        if (z) {
            cVar.a(5, 1);
        }
        V2NIMUserInfoConfig userInfoConfig = gVar.getUserInfoConfig();
        if (userInfoConfig != null) {
            if (userInfoConfig.getUserInfoTimestamp().longValue() >= 0) {
                cVar.a(6, userInfoConfig.getUserInfoTimestamp().longValue());
            }
            if (!TextUtils.isEmpty(userInfoConfig.getSenderNick())) {
                cVar.a(7, userInfoConfig.getSenderNick());
            }
            if (!TextUtils.isEmpty(userInfoConfig.getSenderAvatar())) {
                cVar.a(8, userInfoConfig.getSenderAvatar());
            }
            if (userInfoConfig.getSenderExtension() != null) {
                cVar.a(9, userInfoConfig.getSenderExtension());
            }
        }
        V2NIMMessageAntispamConfig antispamConfig = gVar.getAntispamConfig();
        if (antispamConfig != null) {
            if (!antispamConfig.isAntispamEnabled()) {
                cVar.a(16, 0);
            } else {
                cVar.a(16, 1);
                if (!TextUtils.isEmpty(antispamConfig.getAntispamCustomMessage())) {
                    cVar.a(10, 1);
                    cVar.a(11, antispamConfig.getAntispamCustomMessage());
                } else {
                    cVar.a(10, 0);
                }
                if (!TextUtils.isEmpty(antispamConfig.getAntispamBusinessId())) {
                    cVar.a(14, antispamConfig.getAntispamBusinessId());
                }
            }
            if (!TextUtils.isEmpty(antispamConfig.getAntispamCheating())) {
                cVar.a(29, antispamConfig.getAntispamCheating());
            }
            if (!TextUtils.isEmpty(antispamConfig.getAntispamExtension())) {
                cVar.a(32, antispamConfig.getAntispamExtension());
            }
        }
        if (localAntiSpamResult != null && localAntiSpamResult.getOperator() == V2NIMClientAntispamOperateType.V2NIM_CLIENT_ANTISPAM_OPERATE_SERVER_SHIELD.getValue()) {
            cVar.a(15, 1);
        } else {
            cVar.a(15, 0);
        }
        V2NIMChatroomMessageConfig messageConfig = gVar.getMessageConfig();
        if (messageConfig != null) {
            cVar.a(12, !messageConfig.isHistoryEnabled() ? 1 : 0);
            if (messageConfig.isHighPriority()) {
                cVar.a(25, 1);
            }
        }
        if (messageType == V2NIMMessageType.V2NIM_MESSAGE_TYPE_ROBOT) {
            cVar.a(13, gVar.getText());
        }
        Integer subType = gVar.getSubType();
        if (subType != null && subType.intValue() > 0) {
            cVar.a(28, subType.intValue());
        }
        V2NIMMessageRouteConfig routeConfig = gVar.getRouteConfig();
        if (routeConfig != null) {
            cVar.a(30, routeConfig.getRouteEnvironment());
            cVar.a(100, routeConfig.isRouteEnabled() ? 1 : 0);
        }
        if (!TextUtils.isEmpty(gVar.getNotifyTargetTags())) {
            cVar.a(31, gVar.getNotifyTargetTags());
        }
        V2NIMLocationInfo locationInfo = gVar.getLocationInfo();
        if (locationInfo != null) {
            Double x = locationInfo.getX();
            if (x != null) {
                cVar.a(34, x.doubleValue());
            }
            Double y = locationInfo.getY();
            if (y != null) {
                cVar.a(35, y.doubleValue());
            }
            Double z2 = locationInfo.getZ();
            if (z2 != null) {
                cVar.a(36, z2.doubleValue());
            }
        }
        List<String> listA = gVar.a();
        if (f.d((Collection) listA)) {
            cVar.a(37, new JSONArray((Collection) listA).toString());
        }
        ac acVarB = gVar.b();
        if (acVarB != null && acVarB.a() > 0) {
            cVar.a(39, acVarB.d().toString());
        }
        return cVar;
    }

    private void a(final g gVar, final d dVar, Object obj, final c<Object> cVar) {
        final String messageClientId = gVar.getMessageClientId();
        com.netease.nimlib.v2.chatroom.l.a.a().a(gVar);
        b.RunnableC0593b runnableC0593bA = this.f17033c.a(this.f17032b.l(), this.f17032b.a(), dVar, obj, new c<Object>() { // from class: com.netease.nimlib.v2.chatroom.h.b.2
            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj2, long j, long j2) {
                c cVar2 = cVar;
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
                b.this.a(messageClientId);
                dVar.a(string);
                d dVar2 = dVar;
                V2NIMMessageAttachmentUploadState v2NIMMessageAttachmentUploadState = V2NIMMessageAttachmentUploadState.V2NIM_MESSAGE_ATTACHMENT_UPLOAD_STATE_SUCCEEDED;
                dVar2.a(v2NIMMessageAttachmentUploadState);
                gVar.a(AttachStatusEnum.transferred);
                gVar.a(dVar);
                com.netease.nimlib.v2.chatroom.j.a.a(b.this.f17032b.a(), gVar, null, v2NIMMessageAttachmentUploadState);
                c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.a(obj2, string);
                }
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj2, int i, HAvailableFCSErrorCode hAvailableFCSErrorCode, String str) {
                b.this.a(messageClientId);
                com.netease.nimlib.v2.chatroom.l.a.a().b(gVar);
                d dVar2 = dVar;
                V2NIMMessageAttachmentUploadState v2NIMMessageAttachmentUploadState = V2NIMMessageAttachmentUploadState.V2NIM_MESSAGE_ATTACHMENT_UPLOAD_STATE_FAILED;
                dVar2.a(v2NIMMessageAttachmentUploadState);
                gVar.a(MsgStatusEnum.fail);
                g gVar2 = gVar;
                V2NIMMessageSendingState v2NIMMessageSendingState = V2NIMMessageSendingState.V2NIM_MESSAGE_SENDING_STATE_FAILED;
                gVar2.a(v2NIMMessageSendingState);
                com.netease.nimlib.v2.chatroom.j.a.a(b.this.f17032b.a(), gVar, v2NIMMessageSendingState, v2NIMMessageAttachmentUploadState);
                c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.a(obj2, i, hAvailableFCSErrorCode, str);
                }
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(Object obj2) {
                b.this.a(messageClientId);
                com.netease.nimlib.v2.chatroom.l.a.a().b(gVar);
                d dVar2 = dVar;
                V2NIMMessageAttachmentUploadState v2NIMMessageAttachmentUploadState = V2NIMMessageAttachmentUploadState.V2NIM_MESSAGE_ATTACHMENT_UPLOAD_STATE_FAILED;
                dVar2.a(v2NIMMessageAttachmentUploadState);
                gVar.a(MsgStatusEnum.fail);
                g gVar2 = gVar;
                V2NIMMessageSendingState v2NIMMessageSendingState = V2NIMMessageSendingState.V2NIM_MESSAGE_SENDING_STATE_FAILED;
                gVar2.a(v2NIMMessageSendingState);
                com.netease.nimlib.v2.chatroom.j.a.a(b.this.f17032b.a(), gVar, v2NIMMessageSendingState, v2NIMMessageAttachmentUploadState);
                c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.a(obj2);
                }
            }
        });
        if (runnableC0593bA != null) {
            a(gVar.getMessageClientId(), runnableC0593bA);
        }
    }

    public void a(com.netease.nimlib.i.a aVar, V2NIMChatroomMessage v2NIMChatroomMessage) {
        if (v2NIMChatroomMessage.getSendingState() == V2NIMMessageSendingState.V2NIM_MESSAGE_SENDING_STATE_SUCCEEDED) {
            aVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_RESOURCE_NOT_EXIST.getCode(), "message.getSendingState() == V2NIM_MESSAGE_SENDING_STATE_SUCCEEDED: " + v2NIMChatroomMessage).o();
            return;
        }
        if (!(v2NIMChatroomMessage.getAttachment() instanceof d)) {
            aVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_MISUSE.getCode(), "attachment is null: " + v2NIMChatroomMessage).o();
            return;
        }
        if (!TextUtils.isEmpty(((d) v2NIMChatroomMessage.getAttachment()).getUrl())) {
            aVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_RESOURCE_NOT_EXIST.getCode(), "attachment is not V2NIMMessageFileAttachmentImpl: " + v2NIMChatroomMessage).o();
            return;
        }
        b.RunnableC0593b runnableC0593bA = a(v2NIMChatroomMessage.getMessageClientId());
        if (runnableC0593bA == null) {
            aVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_RESOURCE_NOT_EXIST.getCode(), "no UploadRunnable for " + v2NIMChatroomMessage.getMessageClientId()).o();
            return;
        }
        this.f17033c.c(runnableC0593bA);
        aVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_SUCCESS).o();
    }

    public void a(String str, b.RunnableC0593b runnableC0593b) {
        this.d.put(str, runnableC0593b);
    }

    public b.RunnableC0593b a(String str) {
        return this.d.remove(str);
    }
}
