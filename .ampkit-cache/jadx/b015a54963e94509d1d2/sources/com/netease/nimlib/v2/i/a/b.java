package com.netease.nimlib.v2.i.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.e;
import com.netease.nimlib.o.l;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.netease.nimlib.sdk.msg.attachment.NotificationAttachmentWithExtension;
import com.netease.nimlib.sdk.msg.constant.AttachStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.msg.constant.RevokeType;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.BroadcastMessage;
import com.netease.nimlib.sdk.msg.model.CustomMessageConfig;
import com.netease.nimlib.sdk.msg.model.CustomNotification;
import com.netease.nimlib.sdk.msg.model.HandleQuickCommentOption;
import com.netease.nimlib.sdk.msg.model.MemberPushOption;
import com.netease.nimlib.sdk.msg.model.MessageRobotInfo;
import com.netease.nimlib.sdk.msg.model.MsgThreadOption;
import com.netease.nimlib.sdk.msg.model.NIMAntiSpamOption;
import com.netease.nimlib.sdk.msg.model.QuickCommentOption;
import com.netease.nimlib.sdk.msg.model.QuickCommentOptionWrapper;
import com.netease.nimlib.sdk.msg.model.TeamMsgAckInfo;
import com.netease.nimlib.sdk.team.model.MemberChangeAttachment;
import com.netease.nimlib.sdk.team.model.MuteMemberAttachment;
import com.netease.nimlib.sdk.team.model.UpdateTeamAttachment;
import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType;
import com.netease.nimlib.sdk.v2.message.V2NIMTeamMessageReadReceipt;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAttachment;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAudioAttachment;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageFileAttachment;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageImageAttachment;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageLocationAttachment;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageNotificationAttachment;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageVideoAttachment;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageAntispamConfig;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageConfig;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessagePushConfig;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageRobotConfig;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageRouteConfig;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageAttachmentUploadState;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageNotificationType;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageRevokeType;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageType;
import com.netease.nimlib.sdk.v2.notification.V2NIMBroadcastNotification;
import com.netease.nimlib.sdk.v2.notification.V2NIMCustomNotification;
import com.netease.nimlib.sdk.v2.notification.config.V2NIMNotificationAntispamConfig;
import com.netease.nimlib.sdk.v2.notification.config.V2NIMNotificationConfig;
import com.netease.nimlib.sdk.v2.notification.config.V2NIMNotificationPushConfig;
import com.netease.nimlib.sdk.v2.notification.config.V2NIMNotificationRouteConfig;
import com.netease.nimlib.sdk.v2.storage.V2NIMStorageSceneConfig;
import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamAgreeMode;
import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamChatBannedMode;
import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamInviteMode;
import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamJoinMode;
import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamUpdateExtensionMode;
import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamUpdateInfoMode;
import com.netease.nimlib.sdk.v2.utils.V2NIMConversationIdUtil;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.g;
import com.netease.nimlib.v2.i.b.a.b;
import com.netease.nimlib.v2.i.b.a.d;
import com.netease.nimlib.v2.i.b.a.e;
import com.netease.nimlib.v2.i.b.a.f;
import com.netease.nimlib.v2.i.b.a.h;
import com.netease.nimlib.v2.i.b.d;
import com.netease.nimlib.v2.i.b.i;
import com.netease.nimlib.v2.i.b.j;
import com.netease.nimlib.v2.i.b.n;
import com.qq.e.comm.managers.setting.GlobalSetting;
import java.util.ArrayList;
import java.util.List;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: com.netease.nimlib.v2.i.a.b$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17261a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f17262b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f17263c;
        static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[SessionTypeEnum.values().length];
            d = iArr;
            try {
                iArr[SessionTypeEnum.P2P.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[SessionTypeEnum.Team.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                d[SessionTypeEnum.SUPER_TEAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[V2NIMConversationType.values().length];
            f17263c = iArr2;
            try {
                iArr2[V2NIMConversationType.V2NIM_CONVERSATION_TYPE_P2P.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17263c[V2NIMConversationType.V2NIM_CONVERSATION_TYPE_TEAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f17263c[V2NIMConversationType.V2NIM_CONVERSATION_TYPE_SUPER_TEAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[V2NIMMessageType.values().length];
            f17262b = iArr3;
            try {
                iArr3[V2NIMMessageType.V2NIM_MESSAGE_TYPE_FILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f17262b[V2NIMMessageType.V2NIM_MESSAGE_TYPE_IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f17262b[V2NIMMessageType.V2NIM_MESSAGE_TYPE_AUDIO.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f17262b[V2NIMMessageType.V2NIM_MESSAGE_TYPE_VIDEO.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f17262b[V2NIMMessageType.V2NIM_MESSAGE_TYPE_LOCATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f17262b[V2NIMMessageType.V2NIM_MESSAGE_TYPE_NOTIFICATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f17262b[V2NIMMessageType.V2NIM_MESSAGE_TYPE_CALL.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            int[] iArr4 = new int[RevokeType.values().length];
            f17261a = iArr4;
            try {
                iArr4[RevokeType.P2P_DELETE_MSG.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f17261a[RevokeType.P2P_ONE_WAY_DELETE_MSG.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f17261a[RevokeType.TEAM_DELETE_MSG.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f17261a[RevokeType.TEAM_ONE_WAY_DELETE_MSG.ordinal()] = 4;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f17261a[RevokeType.SUPER_TEAM_DELETE_MSG.ordinal()] = 5;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    public static V2NIMMessageRevokeType a(RevokeType revokeType) {
        int i = AnonymousClass1.f17261a[revokeType.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? V2NIMMessageRevokeType.V2NIM_MESSAGE_REVOKE_TYPE_UNDEFINED : V2NIMMessageRevokeType.V2NIM_MESSAGE_REVOKE_TYPE_SUPER_TEAM_BOTHWAY : V2NIMMessageRevokeType.V2NIM_MESSAGE_REVOKE_TYPE_TEAM_ONEWAY : V2NIMMessageRevokeType.V2NIM_MESSAGE_REVOKE_TYPE_TEAM_BOTHWAY : V2NIMMessageRevokeType.V2NIM_MESSAGE_REVOKE_TYPE_P2P_ONEWAY : V2NIMMessageRevokeType.V2NIM_MESSAGE_REVOKE_TYPE_P2P_BOTHWAY;
    }

    public static CustomMessageConfig b(d dVar) {
        CustomMessageConfig customMessageConfig = new CustomMessageConfig();
        customMessageConfig.enableHistory = dVar.getMessageConfig().isHistoryEnabled();
        customMessageConfig.enableRoaming = dVar.getMessageConfig().isRoamingEnabled();
        customMessageConfig.enableSelfSync = dVar.getMessageConfig().isOnlineSyncEnabled();
        customMessageConfig.enablePersist = dVar.getMessageConfig().isOfflineEnabled();
        customMessageConfig.enableUnreadCount = dVar.getMessageConfig().isUnreadEnabled();
        customMessageConfig.enablePush = dVar.getPushConfig().isPushEnabled();
        customMessageConfig.enablePushNick = dVar.getPushConfig().isPushNickEnabled();
        if (dVar.getRouteConfig() != null) {
            customMessageConfig.enableRoute = dVar.getRouteConfig().isRouteEnabled();
        }
        return customMessageConfig;
    }

    public static MemberPushOption c(d dVar) {
        MemberPushOption memberPushOption = new MemberPushOption();
        memberPushOption.setForcePush(dVar.getPushConfig().isForcePush());
        memberPushOption.setForcePushContent(dVar.getPushConfig().getForcePushContent());
        memberPushOption.setForcePushList(dVar.getPushConfig().getForcePushAccountIds());
        return memberPushOption;
    }

    public static NIMAntiSpamOption d(d dVar) {
        NIMAntiSpamOption nIMAntiSpamOption = new NIMAntiSpamOption();
        if (dVar.getAntispamConfig() != null) {
            nIMAntiSpamOption.enable = dVar.getAntispamConfig().isAntispamEnabled();
            nIMAntiSpamOption.content = dVar.getAntispamConfig().getAntispamCustomMessage();
            nIMAntiSpamOption.antiSpamConfigId = dVar.getAntispamConfig().getAntispamBusinessId();
        }
        return nIMAntiSpamOption;
    }

    private static MsgThreadOption e(d dVar) {
        j jVar;
        if (dVar == null || (jVar = (j) dVar.getThreadRoot()) == null) {
            return null;
        }
        j jVar2 = (j) dVar.getThreadReply();
        MsgThreadOption msgThreadOption = new MsgThreadOption();
        msgThreadOption.setReplyMsgFromAccount(jVar2.getSenderId());
        msgThreadOption.setReplyMsgToAccount(jVar2.getReceiverId());
        msgThreadOption.setReplyMsgTime(jVar2.getCreateTime());
        msgThreadOption.setReplyMsgIdServer(jVar2.g());
        msgThreadOption.setReplyMsgIdClient(jVar2.getMessageClientId());
        msgThreadOption.setThreadMsgFromAccount(jVar.getSenderId());
        msgThreadOption.setThreadMsgToAccount(jVar.getReceiverId());
        msgThreadOption.setThreadMsgTime(jVar.getCreateTime());
        msgThreadOption.setThreadMsgIdServer(jVar.g());
        msgThreadOption.setThreadMsgIdClient(jVar.getMessageClientId());
        return msgThreadOption;
    }

    public static V2NIMMessageRobotConfig a(MessageRobotInfo messageRobotInfo) {
        if (messageRobotInfo == null) {
            return null;
        }
        return V2NIMMessageRobotConfig.V2NIMMessageRobotConfigBuilder.builder().withAccountId(messageRobotInfo.getAccount()).withCustomContent(messageRobotInfo.getCustomContent()).withFunction(messageRobotInfo.getFunction()).withTopic(messageRobotInfo.getTopic()).build();
    }

    public static String b(V2NIMMessageFileAttachment v2NIMMessageFileAttachment, boolean z) {
        return a(v2NIMMessageFileAttachment, z).toString();
    }

    public static d a(IMMessageImpl iMMessageImpl) {
        if (iMMessageImpl == null) {
            return null;
        }
        d dVar = new d();
        V2NIMMessageAntispamConfig.V2NIMMessageAntispamConfigBuilder v2NIMMessageAntispamConfigBuilderBuilder = V2NIMMessageAntispamConfig.V2NIMMessageAntispamConfigBuilder.builder();
        v2NIMMessageAntispamConfigBuilderBuilder.withAntispamCheating(iMMessageImpl.getYidunAntiCheating());
        v2NIMMessageAntispamConfigBuilderBuilder.withAntispamExtension(iMMessageImpl.getYidunAntiSpamExt());
        if (iMMessageImpl.getNIMAntiSpamOption() != null) {
            v2NIMMessageAntispamConfigBuilderBuilder.withAntispamBusinessId(iMMessageImpl.getNIMAntiSpamOption().antiSpamConfigId);
            v2NIMMessageAntispamConfigBuilderBuilder.withAntispamCustomMessage(iMMessageImpl.getNIMAntiSpamOption().content);
            v2NIMMessageAntispamConfigBuilderBuilder.withAntispamEnabled(iMMessageImpl.getNIMAntiSpamOption().enable);
        }
        dVar.a(v2NIMMessageAntispamConfigBuilderBuilder.build());
        if (!TextUtils.isEmpty(iMMessageImpl.getAttachStr())) {
            dVar.setAttachment(a(V2NIMMessageType.typeOfValue(iMMessageImpl.getMsgType().getValue()), iMMessageImpl.getAttachStr()));
        }
        dVar.a(iMMessageImpl.getAttachStatus());
        dVar.setText(iMMessageImpl.getText());
        dVar.setCallbackExtension(iMMessageImpl.getCallbackExtension());
        dVar.c(iMMessageImpl.getMessageClientId());
        dVar.d(iMMessageImpl.getTime());
        dVar.b(iMMessageImpl.isDeleted());
        dVar.a(iMMessageImpl.getDirect());
        dVar.a(iMMessageImpl.getFromClientType());
        dVar.a(iMMessageImpl.hasSendAck());
        dVar.setInBlackList(iMMessageImpl.isInBlackList());
        dVar.setLocalExtension(iMMessageImpl.getLocalExtensionStr());
        dVar.a(a(iMMessageImpl.getSessionType()));
        V2NIMMessageConfig.V2NIMMessageConfigBuilder v2NIMMessageConfigBuilderBuilder = V2NIMMessageConfig.V2NIMMessageConfigBuilder.builder();
        v2NIMMessageConfigBuilderBuilder.withLastMessageUpdateEnabled(iMMessageImpl.isSessionUpdate());
        v2NIMMessageConfigBuilderBuilder.withReadReceiptEnabled(iMMessageImpl.needMsgAck());
        if (iMMessageImpl.getConfig() != null) {
            v2NIMMessageConfigBuilderBuilder.withHistoryEnabled(iMMessageImpl.getConfig().enableHistory);
            v2NIMMessageConfigBuilderBuilder.withOfflineEnabled(iMMessageImpl.getConfig().enablePersist);
            v2NIMMessageConfigBuilderBuilder.withRoamingEnabled(iMMessageImpl.getConfig().enableRoaming);
            v2NIMMessageConfigBuilderBuilder.withUnreadEnabled(iMMessageImpl.getConfig().enableUnreadCount);
            v2NIMMessageConfigBuilderBuilder.withOnlineSyncEnabled(iMMessageImpl.getConfig().enableSelfSync);
        }
        if (iMMessageImpl.getLastMessageUpdateEnabled() != null) {
            v2NIMMessageConfigBuilderBuilder.withLastMessageUpdateEnabled(iMMessageImpl.getLastMessageUpdateEnabled().booleanValue());
        }
        dVar.a(v2NIMMessageConfigBuilderBuilder.build());
        dVar.b(iMMessageImpl.getMessageId());
        dVar.b(iMMessageImpl.getMsgFromNick());
        V2NIMMessagePushConfig.V2NIMMessagePushConfigBuilder v2NIMMessagePushConfigBuilderBuilder = V2NIMMessagePushConfig.V2NIMMessagePushConfigBuilder.builder();
        v2NIMMessagePushConfigBuilderBuilder.withPushEnabled(iMMessageImpl.isPushEnabled());
        v2NIMMessagePushConfigBuilderBuilder.withContent(iMMessageImpl.getPushContent());
        v2NIMMessagePushConfigBuilderBuilder.withPayload(iMMessageImpl.getPushPayloadStr());
        v2NIMMessagePushConfigBuilderBuilder.withForcePush(iMMessageImpl.isForcePushEnabled());
        if (iMMessageImpl.getMemberPushOption() != null) {
            v2NIMMessagePushConfigBuilderBuilder.withForcePushAccountIds(iMMessageImpl.getMemberPushOption().getForcePushList());
            v2NIMMessagePushConfigBuilderBuilder.withForcePushContent(iMMessageImpl.getMemberPushOption().getForcePushContent());
        }
        if (iMMessageImpl.getConfig() != null) {
            v2NIMMessagePushConfigBuilderBuilder.withPushNickEnabled(iMMessageImpl.getConfig().enablePushNick);
        }
        dVar.a(v2NIMMessagePushConfigBuilderBuilder.build());
        dVar.a(iMMessageImpl.getQuickCommentUpdateTime());
        dVar.e(g.a(iMMessageImpl, e.b()));
        if (iMMessageImpl.getRobotInfo() != null) {
            dVar.a(a(iMMessageImpl.getRobotInfo()));
        }
        V2NIMMessageRouteConfig.V2NIMMessageRouteConfigBuilder v2NIMMessageRouteConfigBuilderBuilder = V2NIMMessageRouteConfig.V2NIMMessageRouteConfigBuilder.builder();
        if (iMMessageImpl.getConfig() != null) {
            v2NIMMessageRouteConfigBuilderBuilder.withRouteEnabled(iMMessageImpl.getConfig().enableRoute);
        }
        v2NIMMessageRouteConfigBuilderBuilder.withRouteEnvironment(iMMessageImpl.getEnv());
        dVar.a(v2NIMMessageRouteConfigBuilderBuilder.build());
        dVar.d(iMMessageImpl.getFromAccount());
        dVar.setServerExtension(iMMessageImpl.getRemoteExtensionStr());
        dVar.c(iMMessageImpl.getServerId());
        dVar.a(iMMessageImpl.getSessionId());
        dVar.setStatus(iMMessageImpl.getStatus());
        dVar.setSubType(iMMessageImpl.getSubtype());
        if (!iMMessageImpl.isThread()) {
            dVar.b(new i(iMMessageImpl.getThreadOption().getReplyMsgFromAccount(), iMMessageImpl.getThreadOption().getReplyMsgToAccount(), iMMessageImpl.getThreadOption().getReplyMsgIdClient(), iMMessageImpl.getThreadOption().getReplyMsgIdServer(), a(iMMessageImpl.getSessionType()), iMMessageImpl.getSessionId(), iMMessageImpl.getThreadOption().getReplyMsgTime()));
            dVar.a(new i(iMMessageImpl.getThreadOption().getThreadMsgFromAccount(), iMMessageImpl.getThreadOption().getThreadMsgToAccount(), iMMessageImpl.getThreadOption().getThreadMsgIdClient(), iMMessageImpl.getThreadOption().getThreadMsgIdServer(), a(iMMessageImpl.getSessionType()), iMMessageImpl.getSessionId(), iMMessageImpl.getThreadOption().getThreadMsgTime()));
        }
        dVar.setTimeConsumingStatistics(iMMessageImpl.getTimeConsumingStatistics());
        dVar.a(V2NIMMessageType.typeOfValue(iMMessageImpl.getMsgType().getValue()));
        dVar.b(iMMessageImpl.getMessageId());
        return dVar;
    }

    public static IMMessageImpl a(d dVar) {
        if (dVar == null) {
            return null;
        }
        IMMessageImpl iMMessageImpl = new IMMessageImpl();
        iMMessageImpl.setUuid(dVar.getMessageClientId());
        iMMessageImpl.setServerId(dVar.getServerIdV1());
        iMMessageImpl.setFromAccount(dVar.getSenderId());
        iMMessageImpl.setSessionId(dVar.getSessionId());
        iMMessageImpl.setTime(dVar.getCreateTime());
        iMMessageImpl.setSessionType(dVar.getConversationTypeV1());
        iMMessageImpl.setMsgType(dVar.getMessageTypeV1().getValue());
        iMMessageImpl.setContent(dVar.getText());
        iMMessageImpl.setAttachStr(dVar.getAttachmentText());
        iMMessageImpl.setRemoteExtensionStr(dVar.getServerExtension());
        iMMessageImpl.setPushContent(dVar.getPushConfig().getPushContent());
        iMMessageImpl.setPushPayloadStr(dVar.getPushConfig().getPushPayload());
        iMMessageImpl.setFromClientType(dVar.a());
        iMMessageImpl.setInBlackList(dVar.isInBlackList());
        iMMessageImpl.setSessionUpdate(dVar.getMessageConfig().isLastMessageUpdateEnabled());
        iMMessageImpl.setMsgAck(dVar.needMsgAck());
        iMMessageImpl.setMsgFromNick(dVar.b());
        iMMessageImpl.setConfig(b(dVar));
        iMMessageImpl.setMemberPushOption(c(dVar));
        iMMessageImpl.setNIMAntiSpamOption(d(dVar));
        iMMessageImpl.setThreadOption(e(dVar));
        iMMessageImpl.setDeleted(dVar.e());
        iMMessageImpl.setCallbackExtension(dVar.getCallbackExtension());
        iMMessageImpl.setSubtype(dVar.getSubType());
        iMMessageImpl.setEnv(dVar.getEnv());
        V2NIMMessageAntispamConfig antispamConfig = dVar.getAntispamConfig();
        iMMessageImpl.setYidunAntiCheating(antispamConfig.getAntispamCheating());
        iMMessageImpl.setYidunAntiSpamExt(antispamConfig.getAntispamExtension());
        iMMessageImpl.setTimeConsumingStatistics(dVar.getTimeConsumingStatistics());
        V2NIMMessageRobotConfig robotConfig = dVar.getRobotConfig();
        if (robotConfig != null) {
            iMMessageImpl.setRobotInfo(new MessageRobotInfo(robotConfig.getFunction(), robotConfig.getTopic(), robotConfig.getCustomContent(), robotConfig.getAccountId()));
        }
        MsgStatusEnum msgStatusEnum = MsgStatusEnum.success;
        if (com.netease.nimlib.c.f().fixMsgStatusByBlackList && dVar.isInBlackList()) {
            msgStatusEnum = MsgStatusEnum.fail;
        }
        iMMessageImpl.setStatus(msgStatusEnum);
        iMMessageImpl.setAttachStatus(AttachStatusEnum.def);
        iMMessageImpl.setDirect(dVar.getDirect());
        return iMMessageImpl;
    }

    public static JSONObject a(V2NIMMessageFileAttachment v2NIMMessageFileAttachment, boolean z) {
        JSONObject jSONObject = new JSONObject();
        if (!z) {
            try {
                if (!TextUtils.isEmpty(v2NIMMessageFileAttachment.getPath())) {
                    jSONObject.put(FileAttachment.KEY_PATH, v2NIMMessageFileAttachment.getPath());
                }
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("V2MessageModelConverter", "getAttachmentJsonString JSONException " + th, th);
            }
        }
        if (!TextUtils.isEmpty(v2NIMMessageFileAttachment.getName())) {
            jSONObject.put("name", v2NIMMessageFileAttachment.getName());
        }
        jSONObject.put("size", v2NIMMessageFileAttachment.getSize());
        if (!TextUtils.isEmpty(v2NIMMessageFileAttachment.getMd5())) {
            jSONObject.put(FileAttachment.KEY_MD5, v2NIMMessageFileAttachment.getMd5());
        }
        if (!TextUtils.isEmpty(v2NIMMessageFileAttachment.getUrl())) {
            jSONObject.put("url", v2NIMMessageFileAttachment.getUrl());
        }
        if (!TextUtils.isEmpty(v2NIMMessageFileAttachment.getExt())) {
            jSONObject.put("ext", v2NIMMessageFileAttachment.getExt());
        }
        if (!TextUtils.isEmpty(v2NIMMessageFileAttachment.getSceneName())) {
            jSONObject.put(FileAttachment.KEY_SCENE, v2NIMMessageFileAttachment.getSceneName());
            Long l = e.q().getNosTokenScene().get(v2NIMMessageFileAttachment.getSceneName());
            if (l != null) {
                jSONObject.put(FileAttachment.KEY_EXPIRE, l);
            }
        }
        jSONObject.put(FileAttachment.KEY_FORCE_UPLOAD, true);
        if (v2NIMMessageFileAttachment instanceof com.netease.nimlib.v2.i.b.a.d) {
            jSONObject.put(FileAttachment.KEY_V2_INTERNAL_UPLOAD_STATE, v2NIMMessageFileAttachment.getUploadState().getValue());
        }
        return jSONObject;
    }

    public static String a(V2NIMMessageAudioAttachment v2NIMMessageAudioAttachment, boolean z) {
        JSONObject jSONObjectA = a((V2NIMMessageFileAttachment) v2NIMMessageAudioAttachment, z);
        try {
            jSONObjectA.put("dur", v2NIMMessageAudioAttachment.getDuration());
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("V2MessageModelConverter", "getAttachmentJsonString JSONException:" + v2NIMMessageAudioAttachment, th);
        }
        return jSONObjectA.toString();
    }

    public static String a(V2NIMMessageImageAttachment v2NIMMessageImageAttachment, boolean z) {
        JSONObject jSONObjectA = a((V2NIMMessageFileAttachment) v2NIMMessageImageAttachment, z);
        try {
            jSONObjectA.put("w", v2NIMMessageImageAttachment.getWidth());
            jSONObjectA.put("h", v2NIMMessageImageAttachment.getHeight());
        } catch (JSONException e) {
            com.netease.nimlib.log.c.b.a.d("V2MessageModelConverter", "getAttachmentJsonString JSONException:" + v2NIMMessageImageAttachment, e);
        }
        return jSONObjectA.toString();
    }

    public static String a(V2NIMMessageVideoAttachment v2NIMMessageVideoAttachment, boolean z) {
        JSONObject jSONObjectA = a((V2NIMMessageFileAttachment) v2NIMMessageVideoAttachment, z);
        try {
            jSONObjectA.put("w", v2NIMMessageVideoAttachment.getWidth());
            jSONObjectA.put("h", v2NIMMessageVideoAttachment.getHeight());
            jSONObjectA.put("dur", v2NIMMessageVideoAttachment.getDuration());
        } catch (JSONException e) {
            com.netease.nimlib.log.c.b.a.d("V2MessageModelConverter", "getAttachmentJsonString JSONException:" + v2NIMMessageVideoAttachment, e);
        }
        return jSONObjectA.toString();
    }

    public static String a(V2NIMMessageLocationAttachment v2NIMMessageLocationAttachment) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("lat", v2NIMMessageLocationAttachment.getLatitude());
            jSONObject.put("lng", v2NIMMessageLocationAttachment.getLongitude());
            jSONObject.put("title", v2NIMMessageLocationAttachment.getAddress());
        } catch (JSONException e) {
            com.netease.nimlib.log.c.b.a.d("V2MessageModelConverter", "getAttachmentJsonString JSONException:" + v2NIMMessageLocationAttachment, e);
        }
        return jSONObject.toString();
    }

    public static String a(V2NIMMessageNotificationAttachment v2NIMMessageNotificationAttachment) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (v2NIMMessageNotificationAttachment.getType() != null) {
                jSONObject.put("id", v2NIMMessageNotificationAttachment.getType().getValue());
            }
            jSONObject.put(MemberChangeAttachment.TAG_ACCOUNTS, v2NIMMessageNotificationAttachment.getTargetIds());
            jSONObject.put(NotificationAttachmentWithExtension.TAG_ATTACH, v2NIMMessageNotificationAttachment.getServerExtension());
            jSONObject.put(MuteMemberAttachment.TAG_MUTE, v2NIMMessageNotificationAttachment.isChatBanned());
        } catch (JSONException e) {
            com.netease.nimlib.log.c.b.a.d("V2MessageModelConverter", "getAttachmentJsonString JSONException:" + v2NIMMessageNotificationAttachment, e);
        }
        return jSONObject.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b3  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static V2NIMMessageAttachment a(@Nullable V2NIMMessageType v2NIMMessageType, String str) {
        V2NIMMessageAttachment v2NIMMessageAttachmentB;
        V2NIMMessageAttachmentUploadState v2NIMMessageAttachmentUploadStateTypeOfValue;
        ArrayList arrayList;
        com.netease.nimlib.v2.p.a.g gVar;
        com.netease.nimlib.v2.p.a.g gVar2;
        String str2;
        boolean z;
        String str3;
        boolean z2;
        JSONObject jSONObjectOptJSONObject;
        String str4 = str;
        if (v2NIMMessageType == null) {
            return new com.netease.nimlib.v2.i.b.a.a(str4);
        }
        try {
            com.netease.nimlib.v2.p.a.g gVar3 = null;
            try {
                switch (AnonymousClass1.f17262b[v2NIMMessageType.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        JSONObject jSONObject = new JSONObject(str4);
                        String string = jSONObject.has(FileAttachment.KEY_PATH) ? jSONObject.getString(FileAttachment.KEY_PATH) : null;
                        String string2 = jSONObject.has("name") ? jSONObject.getString("name") : null;
                        int i = jSONObject.has("size") ? jSONObject.getInt("size") : 0;
                        String string3 = jSONObject.has(FileAttachment.KEY_MD5) ? jSONObject.getString(FileAttachment.KEY_MD5) : null;
                        String string4 = jSONObject.has("ext") ? jSONObject.getString("ext") : null;
                        String string5 = jSONObject.has("url") ? jSONObject.getString("url") : null;
                        String string6 = jSONObject.has(FileAttachment.KEY_SCENE) ? jSONObject.getString(FileAttachment.KEY_SCENE) : null;
                        if (TextUtils.isEmpty(string6)) {
                            string6 = V2NIMStorageSceneConfig.DEFAULT_IM.getSceneName();
                        }
                        String str5 = string6;
                        if (v2NIMMessageType == V2NIMMessageType.V2NIM_MESSAGE_TYPE_FILE) {
                            v2NIMMessageAttachmentB = d.a.a().e(string4).c(string3).b(string2).a(string).a(i).f(str5).d(string5).b();
                        } else if (v2NIMMessageType == V2NIMMessageType.V2NIM_MESSAGE_TYPE_IMAGE) {
                            v2NIMMessageAttachmentB = e.a.a().e(string4).c(string3).b(string2).a(string).a(i).f(str5).d(string5).a(jSONObject.has("w") ? jSONObject.getInt("w") : 0).b(jSONObject.has("h") ? jSONObject.getInt("h") : 0).b();
                        } else if (v2NIMMessageType == V2NIMMessageType.V2NIM_MESSAGE_TYPE_AUDIO) {
                            v2NIMMessageAttachmentB = b.a.a().e(string4).c(string3).b(string2).a(string).a(i).f(str5).d(string5).a(jSONObject.has("dur") ? jSONObject.getInt("dur") : 0).b();
                        } else if (v2NIMMessageType == V2NIMMessageType.V2NIM_MESSAGE_TYPE_VIDEO) {
                            v2NIMMessageAttachmentB = h.a.a().e(string4).c(string3).b(string2).a(string).a(i).f(str5).d(string5).a(jSONObject.has("w") ? jSONObject.getInt("w") : 0).b(jSONObject.has("h") ? jSONObject.getInt("h") : 0).c(jSONObject.has("dur") ? jSONObject.getInt("dur") : 0).b();
                        } else {
                            return new com.netease.nimlib.v2.i.b.a.a(str4);
                        }
                        if (v2NIMMessageAttachmentB instanceof com.netease.nimlib.v2.i.b.a.d) {
                            if (jSONObject.has(FileAttachment.KEY_V2_INTERNAL_UPLOAD_STATE)) {
                                v2NIMMessageAttachmentUploadStateTypeOfValue = V2NIMMessageAttachmentUploadState.typeOfValue(jSONObject.getInt(FileAttachment.KEY_V2_INTERNAL_UPLOAD_STATE));
                            } else {
                                v2NIMMessageAttachmentUploadStateTypeOfValue = V2NIMMessageAttachmentUploadState.V2NIM_MESSAGE_ATTACHMENT_UPLOAD_STATE_UNKNOWN;
                            }
                            ((com.netease.nimlib.v2.i.b.a.d) v2NIMMessageAttachmentB).a(v2NIMMessageAttachmentUploadStateTypeOfValue);
                        }
                        return v2NIMMessageAttachmentB;
                    case 5:
                        JSONObject jSONObject2 = new JSONObject(str);
                        return new f(jSONObject2.has("lat") ? jSONObject2.getDouble("lat") : 0.0d, jSONObject2.has("lng") ? jSONObject2.getDouble("lng") : 0.0d, jSONObject2.has("title") ? jSONObject2.getString("title") : null);
                    case 6:
                        JSONObject jSONObject3 = new JSONObject(str4);
                        V2NIMMessageNotificationType v2NIMMessageNotificationTypeTypeOfValue = jSONObject3.has("id") ? V2NIMMessageNotificationType.typeOfValue(jSONObject3.getInt("id")) : null;
                        ArrayList arrayList2 = new ArrayList();
                        if (jSONObject3.has("data")) {
                            try {
                                JSONObject jSONObject4 = jSONObject3.getJSONObject("data");
                                String string7 = jSONObject4.has(NotificationAttachmentWithExtension.TAG_ATTACH) ? jSONObject4.getString(NotificationAttachmentWithExtension.TAG_ATTACH) : "";
                                if (jSONObject4.has(MemberChangeAttachment.TAG_ACCOUNTS)) {
                                    JSONArray jSONArrayH = l.h(jSONObject4, MemberChangeAttachment.TAG_ACCOUNTS);
                                    if (jSONArrayH != null) {
                                        for (int i2 = 0; i2 < jSONArrayH.length(); i2++) {
                                            arrayList2.add(l.b(jSONArrayH, i2));
                                        }
                                    }
                                } else if (jSONObject4.has("id")) {
                                    arrayList2.add(l.e(jSONObject4, "id"));
                                }
                                if (jSONObject4.has(MuteMemberAttachment.TAG_MUTE)) {
                                    boolean z3 = true;
                                    if (jSONObject4.getInt(MuteMemberAttachment.TAG_MUTE) != 1) {
                                        z3 = false;
                                    }
                                    if (!jSONObject4.has(UpdateTeamAttachment.TAG_TINFO) || (jSONObjectOptJSONObject = jSONObject4.optJSONObject(UpdateTeamAttachment.TAG_TINFO)) == null) {
                                        z = z3;
                                        str3 = string7;
                                        arrayList = arrayList2;
                                    } else {
                                        gVar = new com.netease.nimlib.v2.p.a.g();
                                        z = z3;
                                        str3 = string7;
                                        arrayList = arrayList2;
                                        try {
                                            if (jSONObjectOptJSONObject.has("3")) {
                                                gVar.a(jSONObjectOptJSONObject.optString("3"));
                                            }
                                            if (jSONObjectOptJSONObject.has(GlobalSetting.NATIVE_UNIFIED_AD)) {
                                                gVar.a(jSONObjectOptJSONObject.optInt(GlobalSetting.NATIVE_UNIFIED_AD));
                                            }
                                            if (jSONObjectOptJSONObject.has(AgooConstants.ACK_PACK_NOBIND)) {
                                                gVar.b(jSONObjectOptJSONObject.optString(AgooConstants.ACK_PACK_NOBIND));
                                            }
                                            if (jSONObjectOptJSONObject.has(AgooConstants.ACK_PACK_ERROR)) {
                                                gVar.c(jSONObjectOptJSONObject.optString(AgooConstants.ACK_PACK_ERROR));
                                            }
                                            if (jSONObjectOptJSONObject.has("20")) {
                                                gVar.d(jSONObjectOptJSONObject.optString("20"));
                                            }
                                            if (jSONObjectOptJSONObject.has("18")) {
                                                gVar.e(jSONObjectOptJSONObject.optString("18"));
                                            }
                                            if (jSONObjectOptJSONObject.has("16")) {
                                                gVar.a(V2NIMTeamJoinMode.typeOfValue(jSONObjectOptJSONObject.optInt("16")));
                                            }
                                            if (jSONObjectOptJSONObject.has(AgooConstants.REPORT_MESSAGE_NULL)) {
                                                gVar.a(V2NIMTeamAgreeMode.typeOfValue(jSONObjectOptJSONObject.optInt(AgooConstants.REPORT_MESSAGE_NULL)));
                                            }
                                            if (jSONObjectOptJSONObject.has(AgooConstants.REPORT_ENCRYPT_FAIL)) {
                                                gVar.a(V2NIMTeamInviteMode.typeOfValue(jSONObjectOptJSONObject.optInt(AgooConstants.REPORT_ENCRYPT_FAIL)));
                                            }
                                            if (jSONObjectOptJSONObject.has(AgooConstants.REPORT_DUPLICATE_FAIL)) {
                                                gVar.a(V2NIMTeamUpdateInfoMode.typeOfValue(jSONObjectOptJSONObject.optInt(AgooConstants.REPORT_DUPLICATE_FAIL)));
                                            }
                                            if (jSONObjectOptJSONObject.has(AgooConstants.REPORT_NOT_ENCRYPT)) {
                                                gVar.a(V2NIMTeamUpdateExtensionMode.typeOfValue(jSONObjectOptJSONObject.optInt(AgooConstants.REPORT_NOT_ENCRYPT)));
                                            }
                                            if (jSONObjectOptJSONObject.has("101")) {
                                                gVar.a(V2NIMTeamChatBannedMode.typeOfValue(jSONObjectOptJSONObject.optInt("101")));
                                            }
                                            gVar3 = gVar;
                                        } catch (Exception e) {
                                            e = e;
                                            com.netease.nimlib.log.c.b.a.d("V2MessageModelConverter", "parseV2Attachment V2NIM_MESSAGE_TYPE_NOTIFICATION error", e);
                                            gVar2 = gVar;
                                            str2 = null;
                                            z2 = false;
                                        }
                                    }
                                    z2 = z;
                                    str2 = str3;
                                    gVar2 = gVar3;
                                    break;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                arrayList = arrayList2;
                                gVar = null;
                            }
                            return new com.netease.nimlib.v2.i.b.a.g(v2NIMMessageNotificationTypeTypeOfValue, str2, arrayList, z2, gVar2);
                        }
                        arrayList = arrayList2;
                        str2 = null;
                        gVar2 = null;
                        z2 = false;
                        return new com.netease.nimlib.v2.i.b.a.g(v2NIMMessageNotificationTypeTypeOfValue, str2, arrayList, z2, gVar2);
                    case 7:
                        return com.netease.nimlib.v2.i.b.a.c.a(str);
                    default:
                        return new com.netease.nimlib.v2.i.b.a.a(str4);
                }
            } catch (JSONException e3) {
                e = e3;
                str4 = str;
                com.netease.nimlib.log.c.b.a.d("V2MessageModelConverter", "parseV2Attachment " + e, e);
                return new com.netease.nimlib.v2.i.b.a.a(str4);
            }
        } catch (JSONException e4) {
            e = e4;
        }
    }

    public static V2NIMBroadcastNotification a(BroadcastMessage broadcastMessage) {
        return new com.netease.nimlib.v2.j.a(broadcastMessage.getId(), broadcastMessage.getFromAccount(), broadcastMessage.getTime(), broadcastMessage.getContent());
    }

    public static V2NIMCustomNotification a(CustomNotification customNotification, List<String> list, String str, Boolean bool, Boolean bool2, NIMAntiSpamOption nIMAntiSpamOption) {
        com.netease.nimlib.v2.j.b bVar = new com.netease.nimlib.v2.j.b();
        if (nIMAntiSpamOption != null) {
            V2NIMNotificationAntispamConfig.V2NIMNotificationAntispamConfigBuilder v2NIMNotificationAntispamConfigBuilderBuilder = V2NIMNotificationAntispamConfig.V2NIMNotificationAntispamConfigBuilder.builder();
            v2NIMNotificationAntispamConfigBuilderBuilder.withAntispamEnabled(nIMAntiSpamOption.enable).withAntispamCustomNotification(nIMAntiSpamOption.content);
            bVar.a(v2NIMNotificationAntispamConfigBuilderBuilder.build());
        }
        bVar.c(customNotification.getContent());
        bVar.a(a(customNotification.getSessionType()));
        V2NIMNotificationConfig.V2NIMNotificationConfigBuilder v2NIMNotificationConfigBuilderBuilder = V2NIMNotificationConfig.V2NIMNotificationConfigBuilder.builder();
        if (customNotification.getConfig() != null) {
            v2NIMNotificationConfigBuilderBuilder.withUnreadEnabled(customNotification.getConfig().enableUnreadCount);
        }
        v2NIMNotificationConfigBuilderBuilder.withOfflineEnabled(!customNotification.isSendToOnlineUserOnly());
        bVar.a(v2NIMNotificationConfigBuilderBuilder.build());
        V2NIMNotificationPushConfig.V2NIMNotificationPushConfigBuilder v2NIMNotificationPushConfigBuilderBuilder = V2NIMNotificationPushConfig.V2NIMNotificationPushConfigBuilder.builder();
        if (customNotification.getConfig() != null) {
            v2NIMNotificationPushConfigBuilderBuilder.withPushEnabled(customNotification.getConfig().enablePush);
            v2NIMNotificationPushConfigBuilderBuilder.withPushNickEnabled(customNotification.getConfig().enablePushNick);
            v2NIMNotificationPushConfigBuilderBuilder.withPushContent(customNotification.getApnsText());
            v2NIMNotificationPushConfigBuilderBuilder.withPushPayload(com.netease.nimlib.session.j.a(customNotification.getPushPayload()));
        }
        if (list != null) {
            v2NIMNotificationPushConfigBuilderBuilder.withForcePushAccountIds(list);
        }
        if (str != null) {
            v2NIMNotificationPushConfigBuilderBuilder.withForcePushContent(str);
        }
        if (bool != null) {
            v2NIMNotificationPushConfigBuilderBuilder.withForcePush(bool.booleanValue());
        }
        bVar.a(v2NIMNotificationPushConfigBuilderBuilder.build());
        bVar.b(a(customNotification.getSessionType(), customNotification.getFromAccount(), customNotification.getSessionId(), com.netease.nimlib.e.b()));
        V2NIMNotificationRouteConfig.V2NIMNotificationRouteConfigBuilder v2NIMNotificationRouteConfigBuilderBuilder = V2NIMNotificationRouteConfig.V2NIMNotificationRouteConfigBuilder.builder();
        if (bool2 != null) {
            v2NIMNotificationRouteConfigBuilderBuilder.withRouteEnabled(bool2.booleanValue());
        }
        if (customNotification.getEnv() != null) {
            v2NIMNotificationRouteConfigBuilderBuilder.withRouteEnvironment(customNotification.getEnv());
        }
        bVar.a(v2NIMNotificationRouteConfigBuilderBuilder.build());
        bVar.a(customNotification.getFromAccount());
        bVar.a(customNotification.getTime());
        return bVar;
    }

    public static String a(SessionTypeEnum sessionTypeEnum, String str, String str2, String str3) {
        if (sessionTypeEnum == null || sessionTypeEnum == SessionTypeEnum.None) {
            return "";
        }
        return sessionTypeEnum == SessionTypeEnum.P2P ? str3 == null ? "" : str3.equals(str) ? str2 : str3 : str2;
    }

    @NonNull
    public static SessionTypeEnum a(V2NIMConversationType v2NIMConversationType) {
        if (v2NIMConversationType == null) {
            return SessionTypeEnum.None;
        }
        int i = AnonymousClass1.f17263c[v2NIMConversationType.ordinal()];
        if (i == 1) {
            return SessionTypeEnum.P2P;
        }
        if (i == 2) {
            return SessionTypeEnum.Team;
        }
        if (i != 3) {
            return SessionTypeEnum.None;
        }
        return SessionTypeEnum.SUPER_TEAM;
    }

    public static V2NIMConversationType a(SessionTypeEnum sessionTypeEnum) {
        if (sessionTypeEnum == null) {
            return V2NIMConversationType.V2NIM_CONVERSATION_TYPE_UNKNOWN;
        }
        int i = AnonymousClass1.d[sessionTypeEnum.ordinal()];
        if (i == 1) {
            return V2NIMConversationType.V2NIM_CONVERSATION_TYPE_P2P;
        }
        if (i == 2) {
            return V2NIMConversationType.V2NIM_CONVERSATION_TYPE_TEAM;
        }
        if (i != 3) {
            return V2NIMConversationType.V2NIM_CONVERSATION_TYPE_UNKNOWN;
        }
        return V2NIMConversationType.V2NIM_CONVERSATION_TYPE_SUPER_TEAM;
    }

    @NonNull
    public static com.netease.nimlib.v2.i.b.g a(HandleQuickCommentOption handleQuickCommentOption) {
        return new com.netease.nimlib.v2.i.b.g(i.a(handleQuickCommentOption.getKey()), handleQuickCommentOption.getCommentOption().getFromAccount(), handleQuickCommentOption.getCommentOption().getReplyType(), handleQuickCommentOption.getCommentOption().getTime(), handleQuickCommentOption.getCommentOption().getExt());
    }

    @NonNull
    public static com.netease.nimlib.v2.i.b.g a(QuickCommentOptionWrapper quickCommentOptionWrapper, QuickCommentOption quickCommentOption) {
        return new com.netease.nimlib.v2.i.b.g(i.a(quickCommentOptionWrapper.getKey()), quickCommentOption.getFromAccount(), quickCommentOption.getReplyType(), quickCommentOption.getTime(), quickCommentOption.getExt());
    }

    @NonNull
    public static V2NIMTeamMessageReadReceipt a(TeamMsgAckInfo teamMsgAckInfo) {
        return new n(V2NIMConversationIdUtil.conversationId(teamMsgAckInfo.getTeamId(), V2NIMConversationType.V2NIM_CONVERSATION_TYPE_TEAM), teamMsgAckInfo.getMessageServerId(), teamMsgAckInfo.getMsgId(), teamMsgAckInfo.getAckCount(), teamMsgAckInfo.getUnAckCount(), teamMsgAckInfo.getNewReaderAccount());
    }
}
