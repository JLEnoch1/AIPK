package com.netease.nimflutter;

import androidx.core.app.NotificationCompat;
import com.aliyun.ams.emas.push.AgooMessageReceiver;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimflutter.services.AttachmentHelper;
import com.netease.nimflutter.services.CustomAttachment;
import com.netease.nimflutter.services.MessageHelper;
import com.netease.nimlib.chatroom.model.ChatRoomMessageImpl;
import com.netease.nimlib.sdk.avsignalling.constant.SignallingEventType;
import com.netease.nimlib.sdk.avsignalling.event.CanceledInviteEvent;
import com.netease.nimlib.sdk.avsignalling.event.ChannelCommonEvent;
import com.netease.nimlib.sdk.avsignalling.event.InviteAckEvent;
import com.netease.nimlib.sdk.avsignalling.event.InvitedEvent;
import com.netease.nimlib.sdk.avsignalling.event.MemberUpdateEvent;
import com.netease.nimlib.sdk.avsignalling.event.SyncChannelListEvent;
import com.netease.nimlib.sdk.avsignalling.event.UserJoinEvent;
import com.netease.nimlib.sdk.avsignalling.model.ChannelBaseInfo;
import com.netease.nimlib.sdk.avsignalling.model.ChannelFullInfo;
import com.netease.nimlib.sdk.avsignalling.model.MemberInfo;
import com.netease.nimlib.sdk.avsignalling.model.SignallingPushConfig;
import com.netease.nimlib.sdk.chatroom.constant.MemberType;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomInfo;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomMember;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomMessage;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomMessageExtension;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomNotificationAttachment;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomPartClearAttachment;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomQueueChangeAttachment;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomRoomMemberInAttachment;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomTempMuteAddAttachment;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomTempMuteRemoveAttachment;
import com.netease.nimlib.sdk.chatroom.model.CustomChatRoomMessageConfig;
import com.netease.nimlib.sdk.chatroom.model.EnterChatRoomResultData;
import com.netease.nimlib.sdk.event.model.Event;
import com.netease.nimlib.sdk.event.model.EventSubscribeResult;
import com.netease.nimlib.sdk.friend.model.Friend;
import com.netease.nimlib.sdk.friend.model.MuteListChangedNotify;
import com.netease.nimlib.sdk.msg.attachment.AudioAttachment;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.netease.nimlib.sdk.msg.attachment.ImageAttachment;
import com.netease.nimlib.sdk.msg.attachment.LocationAttachment;
import com.netease.nimlib.sdk.msg.attachment.NotificationAttachmentWithExtension;
import com.netease.nimlib.sdk.msg.attachment.VideoAttachment;
import com.netease.nimlib.sdk.msg.constant.ChatRoomQueueChangeType;
import com.netease.nimlib.sdk.msg.constant.MsgDirectionEnum;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.RevokeType;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.AttachmentProgress;
import com.netease.nimlib.sdk.msg.model.BroadcastMessage;
import com.netease.nimlib.sdk.msg.model.CollectInfo;
import com.netease.nimlib.sdk.msg.model.CustomMessageConfig;
import com.netease.nimlib.sdk.msg.model.CustomNotification;
import com.netease.nimlib.sdk.msg.model.CustomNotificationConfig;
import com.netease.nimlib.sdk.msg.model.HandleQuickCommentOption;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.MemberPushOption;
import com.netease.nimlib.sdk.msg.model.MessageKey;
import com.netease.nimlib.sdk.msg.model.MessageReceipt;
import com.netease.nimlib.sdk.msg.model.MsgPinDbOption;
import com.netease.nimlib.sdk.msg.model.MsgPinSyncResponseOption;
import com.netease.nimlib.sdk.msg.model.MsgThreadOption;
import com.netease.nimlib.sdk.msg.model.NIMAntiSpamOption;
import com.netease.nimlib.sdk.msg.model.QuickCommentOption;
import com.netease.nimlib.sdk.msg.model.QuickCommentOptionWrapper;
import com.netease.nimlib.sdk.msg.model.RecentContact;
import com.netease.nimlib.sdk.msg.model.RecentSession;
import com.netease.nimlib.sdk.msg.model.RecentSessionList;
import com.netease.nimlib.sdk.msg.model.RevokeMsgNotification;
import com.netease.nimlib.sdk.msg.model.StickTopSessionInfo;
import com.netease.nimlib.sdk.msg.model.SystemMessage;
import com.netease.nimlib.sdk.msg.model.TeamMessageReceipt;
import com.netease.nimlib.sdk.msg.model.TeamMsgAckInfo;
import com.netease.nimlib.sdk.msg.model.ThreadTalkHistory;
import com.netease.nimlib.sdk.nos.model.NosTransferInfo;
import com.netease.nimlib.sdk.nos.model.NosTransferProgress;
import com.netease.nimlib.sdk.passthrough.model.PassthroughNotifyData;
import com.netease.nimlib.sdk.passthrough.model.PassthroughProxyData;
import com.netease.nimlib.sdk.superteam.SuperTeam;
import com.netease.nimlib.sdk.superteam.SuperTeamMember;
import com.netease.nimlib.sdk.team.constant.TeamFieldEnum;
import com.netease.nimlib.sdk.team.model.CreateTeamResult;
import com.netease.nimlib.sdk.team.model.DismissAttachment;
import com.netease.nimlib.sdk.team.model.LeaveTeamAttachment;
import com.netease.nimlib.sdk.team.model.MemberChangeAttachment;
import com.netease.nimlib.sdk.team.model.MuteMemberAttachment;
import com.netease.nimlib.sdk.team.model.Team;
import com.netease.nimlib.sdk.team.model.TeamMember;
import com.netease.nimlib.sdk.team.model.UpdateTeamAttachment;
import com.netease.nimlib.sdk.uinfo.model.NimUserInfo;
import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType;
import com.netease.nimlib.sdk.v2.message.V2NIMMessage;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageRefer;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageRevokeNotification;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAttachment;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageConfig;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageAttachmentUploadState;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageSendingState;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageType;
import com.netease.nimlib.session.IMMessageImpl;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.a.a.d;
import com.umeng.analytics.pro.bd;
import com.umeng.analytics.pro.cj;
import com.umeng.ccg.a;
import defpackage.k14;
import defpackage.pn1;
import defpackage.s31;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p;
import kotlin.text.StringsKt__StringsKt;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes4.dex */
public final class ExtensionsKt {
    private static final Map<MemberType, String> memberTypeToDartName = b0.k(k14.a(MemberType.UNKNOWN, "unknown"), k14.a(MemberType.GUEST, "guest"), k14.a(MemberType.LIMITED, "restricted"), k14.a(MemberType.NORMAL, "normal"), k14.a(MemberType.CREATOR, "creator"), k14.a(MemberType.ADMIN, "manager"), k14.a(MemberType.ANONYMOUS, "anonymous"));

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SignallingEventType.values().length];
            try {
                iArr[SignallingEventType.JOIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SignallingEventType.INVITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SignallingEventType.CANCEL_INVITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SignallingEventType.ACCEPT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SignallingEventType.REJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String getDartName(MemberType memberType) {
        pn1.f(memberType, "<this>");
        String str = memberTypeToDartName.get(memberType);
        pn1.c(str);
        return str;
    }

    public static final Map<MemberType, String> getMemberTypeToDartName() {
        return memberTypeToDartName;
    }

    public static final <T> List<T> toList(JSONArray jSONArray) {
        pn1.f(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            arrayList.add(jSONArray.get(i));
        }
        return arrayList;
    }

    public static final Map<String, Object> toMap(V2NIMMessage v2NIMMessage, boolean z) {
        Map<String, Object> mapF;
        pn1.f(v2NIMMessage, "<this>");
        boolean z2 = v2NIMMessage.getMessageType() == V2NIMMessageType.V2NIM_MESSAGE_TYPE_CUSTOM;
        Pair[] pairArr = new Pair[17];
        pairArr[0] = k14.a("messageClientId", v2NIMMessage.getMessageClientId());
        pairArr[1] = k14.a("messageServerId", v2NIMMessage.getMessageServerId());
        pairArr[2] = k14.a("createTime", Long.valueOf(v2NIMMessage.getCreateTime()));
        pairArr[3] = k14.a("senderId", v2NIMMessage.getSenderId());
        pairArr[4] = k14.a("receiverId", v2NIMMessage.getReceiverId());
        V2NIMConversationType conversationType = v2NIMMessage.getConversationType();
        pairArr[5] = k14.a("conversationType", conversationType != null ? Integer.valueOf(conversationType.getValue()) : null);
        pairArr[6] = k14.a("conversationId", v2NIMMessage.getConversationId());
        pairArr[7] = k14.a("isSelf", Boolean.valueOf(z ? true : v2NIMMessage.isSelf()));
        V2NIMMessageAttachmentUploadState attachmentUploadState = v2NIMMessage.getAttachmentUploadState();
        pairArr[8] = k14.a("attachmentUploadState", attachmentUploadState != null ? Integer.valueOf(attachmentUploadState.getValue()) : null);
        V2NIMMessageSendingState sendingState = v2NIMMessage.getSendingState();
        pairArr[9] = k14.a("sendingState", sendingState != null ? Integer.valueOf(sendingState.getValue()) : null);
        V2NIMMessageType messageType = v2NIMMessage.getMessageType();
        pairArr[10] = k14.a("messageType", messageType != null ? Integer.valueOf(messageType.getValue()) : null);
        pairArr[11] = k14.a("subType", Integer.valueOf(v2NIMMessage.getSubType()));
        pairArr[12] = k14.a("text", v2NIMMessage.getText());
        if (z2) {
            V2NIMMessageAttachment attachment = v2NIMMessage.getAttachment();
            mapF = a0.f(k14.a(ResIdentify.RES_TYPE_RAW, attachment != null ? attachment.getRaw() : null));
        } else {
            Utils utils = Utils.INSTANCE;
            V2NIMMessageAttachment attachment2 = v2NIMMessage.getAttachment();
            mapF = utils.jsonStringToMap(attachment2 != null ? attachment2.getRaw() : null);
        }
        pairArr[13] = k14.a("attachment", mapF);
        pairArr[14] = k14.a("serverExtension", v2NIMMessage.getServerExtension());
        pairArr[15] = k14.a("localExtension", v2NIMMessage.getLocalExtension());
        V2NIMMessageConfig messageConfig = v2NIMMessage.getMessageConfig();
        pn1.e(messageConfig, "messageConfig");
        pairArr[16] = k14.a("messageConfig", toMap(messageConfig));
        return b0.k(pairArr);
    }

    public static final <K, V> V update(Map<K, V> map, K k, s31<? super K, ? super V, ? extends V> s31Var) {
        pn1.f(map, "<this>");
        pn1.f(s31Var, "remappingFunction");
        Objects.requireNonNull(s31Var);
        V v = map.get(k);
        V vInvoke = s31Var.invoke(k, v);
        if (vInvoke == null) {
            vInvoke = null;
            if (v != null || map.containsKey(k)) {
                map.remove(k);
            }
        } else {
            map.put(k, vInvoke);
        }
        return vInvoke;
    }

    public static final Map<String, Object> toMap(IMMessage iMMessage) {
        pn1.f(iMMessage, "<this>");
        return toMap((IMMessageImpl) iMMessage);
    }

    public static final Map<String, Object> toMap(V2NIMMessageRevokeNotification v2NIMMessageRevokeNotification) {
        pn1.f(v2NIMMessageRevokeNotification, "<this>");
        V2NIMMessageRefer messageRefer = v2NIMMessageRevokeNotification.getMessageRefer();
        pn1.e(messageRefer, "messageRefer");
        return b0.k(k14.a("messageRefer", toMap(messageRefer)), k14.a("serverExtension", v2NIMMessageRevokeNotification.getServerExtension()), k14.a("revokeAccountId", v2NIMMessageRevokeNotification.getRevokeAccountId()), k14.a("postscript", v2NIMMessageRevokeNotification.getPostscript()), k14.a("revokeType", Integer.valueOf(v2NIMMessageRevokeNotification.getRevokeType().getValue())), k14.a("callbackExtension", v2NIMMessageRevokeNotification.getCallbackExtension()));
    }

    public static final Map<String, Object> toMap(V2NIMMessageRefer v2NIMMessageRefer) {
        pn1.f(v2NIMMessageRefer, "<this>");
        Pair[] pairArr = new Pair[7];
        pairArr[0] = k14.a("messageClientId", v2NIMMessageRefer.getMessageClientId());
        pairArr[1] = k14.a("messageServerId", v2NIMMessageRefer.getMessageServerId());
        pairArr[2] = k14.a("createTime", Long.valueOf(v2NIMMessageRefer.getCreateTime()));
        pairArr[3] = k14.a("senderId", v2NIMMessageRefer.getSenderId());
        pairArr[4] = k14.a("receiverId", v2NIMMessageRefer.getReceiverId());
        V2NIMConversationType conversationType = v2NIMMessageRefer.getConversationType();
        pairArr[5] = k14.a("conversationType", conversationType != null ? Integer.valueOf(conversationType.getValue()) : null);
        pairArr[6] = k14.a("conversationId", v2NIMMessageRefer.getConversationId());
        return b0.k(pairArr);
    }

    public static final Map<String, Object> toMap(V2NIMMessageConfig v2NIMMessageConfig) {
        pn1.f(v2NIMMessageConfig, "<this>");
        return b0.k(k14.a("readReceiptEnabled", Boolean.valueOf(v2NIMMessageConfig.isReadReceiptEnabled())), k14.a("lastMessageUpdateEnabled", Boolean.valueOf(v2NIMMessageConfig.isLastMessageUpdateEnabled())), k14.a("historyEnabled", Boolean.valueOf(v2NIMMessageConfig.isHistoryEnabled())), k14.a("roamingEnabled", Boolean.valueOf(v2NIMMessageConfig.isRoamingEnabled())), k14.a("onlineSyncEnabled", Boolean.valueOf(v2NIMMessageConfig.isOnlineSyncEnabled())), k14.a("offlineEnabled", Boolean.valueOf(v2NIMMessageConfig.isOfflineEnabled())), k14.a("unreadEnabled", Boolean.valueOf(v2NIMMessageConfig.isUnreadEnabled())));
    }

    public static final Map<String, Object> toMap(ChatRoomMessage chatRoomMessage) {
        pn1.f(chatRoomMessage, "<this>");
        return toMap((ChatRoomMessageImpl) chatRoomMessage);
    }

    public static final Map<String, Object> toMap(IMMessageImpl iMMessageImpl) {
        CustomMessageConfig config;
        pn1.f(iMMessageImpl, "<this>");
        Pair[] pairArr = new Pair[40];
        pairArr[0] = k14.a(AgooMessageReceiver.MESSAGE_ID, String.valueOf(iMMessageImpl.getMessageId()));
        pairArr[1] = k14.a("sessionId", iMMessageImpl.getSessionId());
        pairArr[2] = k14.a("sessionType", FLTConvertKt.stringFromSessionTypeEnum(iMMessageImpl.getSessionType()));
        pairArr[3] = k14.a("messageType", FLTConvertKt.stringFromMsgTypeEnum(iMMessageImpl.getMsgType()));
        pairArr[4] = k14.a("messageSubType", Integer.valueOf(iMMessageImpl.getSubtype()));
        pairArr[5] = k14.a("status", FLTConvertKt.stringFromMsgStatusEnum(iMMessageImpl.getStatus(), Boolean.valueOf(iMMessageImpl.getDirect() == MsgDirectionEnum.Out && iMMessageImpl.getSessionType() == SessionTypeEnum.P2P && iMMessageImpl.isRemoteRead())));
        pairArr[6] = k14.a("messageDirection", FLTConvertKt.stringFromMsgDirectionEnum(iMMessageImpl.getDirect()));
        pairArr[7] = k14.a("fromAccount", iMMessageImpl.getFromAccount());
        pairArr[8] = k14.a("content", iMMessageImpl.getContent());
        pairArr[9] = k14.a("timestamp", Long.valueOf(iMMessageImpl.getTime()));
        AttachmentHelper attachmentHelper = AttachmentHelper.INSTANCE;
        MsgTypeEnum msgType = iMMessageImpl.getMsgType();
        pn1.e(msgType, "msgType");
        pairArr[10] = k14.a("messageAttachment", attachmentHelper.attachmentToMap(msgType, iMMessageImpl.getAttachment()));
        pairArr[11] = k14.a("attachmentStatus", FLTConvertKt.stringFromAttachStatusEnum(iMMessageImpl.getAttachStatus()));
        pairArr[12] = k14.a("uuid", iMMessageImpl.getUuid());
        pairArr[13] = k14.a("serverId", Long.valueOf(iMMessageImpl.getServerId()));
        if (iMMessageImpl.getConfig() == null) {
            config = new CustomMessageConfig();
        } else {
            config = iMMessageImpl.getConfig();
            pn1.e(config, "config");
        }
        pairArr[14] = k14.a("config", toMap(config));
        pairArr[15] = k14.a("remoteExtension", iMMessageImpl.getRemoteExtension());
        pairArr[16] = k14.a("localExtension", iMMessageImpl.getLocalExtension());
        pairArr[17] = k14.a("callbackExtension", iMMessageImpl.getCallbackExtension());
        pairArr[18] = k14.a("pushPayload", iMMessageImpl.getPushPayload());
        pairArr[19] = k14.a("pushContent", iMMessageImpl.getPushContent());
        MemberPushOption memberPushOption = iMMessageImpl.getMemberPushOption();
        pairArr[20] = k14.a("memberPushOption", memberPushOption != null ? toMap(memberPushOption) : null);
        pairArr[21] = k14.a("senderClientType", FLTConvertKt.stringFromClientTypeEnum(Integer.valueOf(iMMessageImpl.getFromClientType())));
        NIMAntiSpamOption nIMAntiSpamOption = iMMessageImpl.getNIMAntiSpamOption();
        pairArr[22] = k14.a("antiSpamOption", nIMAntiSpamOption != null ? toMap(nIMAntiSpamOption) : null);
        pairArr[23] = k14.a("messageAck", Boolean.valueOf(iMMessageImpl.needMsgAck()));
        pairArr[24] = k14.a("hasSendAck", Boolean.valueOf(iMMessageImpl.hasSendAck()));
        pairArr[25] = k14.a("ackCount", Integer.valueOf(iMMessageImpl.getUuid() == null ? 0 : iMMessageImpl.getTeamMsgAckCount()));
        pairArr[26] = k14.a("unAckCount", Integer.valueOf(iMMessageImpl.getUuid() != null ? iMMessageImpl.getTeamMsgUnAckCount() : 0));
        pairArr[27] = k14.a("clientAntiSpam", Boolean.valueOf(iMMessageImpl.getClientAntiSpam()));
        pairArr[28] = k14.a("isInBlackList", Boolean.valueOf(iMMessageImpl.isInBlackList()));
        pairArr[29] = k14.a("isChecked", iMMessageImpl.isChecked());
        pairArr[30] = k14.a("sessionUpdate", Boolean.valueOf(iMMessageImpl.isSessionUpdate()));
        MsgThreadOption threadOption = iMMessageImpl.getThreadOption();
        pairArr[31] = k14.a("messageThreadOption", threadOption != null ? toMap(threadOption) : null);
        pairArr[32] = k14.a("quickCommentUpdateTime", Long.valueOf(iMMessageImpl.getQuickCommentUpdateTime()));
        pairArr[33] = k14.a("isDeleted", Boolean.valueOf(iMMessageImpl.isDeleted()));
        pairArr[34] = k14.a("yidunAntiCheating", Utils.INSTANCE.jsonStringToMap(iMMessageImpl.getYidunAntiCheating()));
        pairArr[35] = k14.a("yidunAntiSpamExt", iMMessageImpl.getYidunAntiSpamExt());
        pairArr[36] = k14.a("yidunAntiSpamRes", iMMessageImpl.getYidunAntiSpamRes());
        pairArr[37] = k14.a(bd.f18270a, iMMessageImpl.getEnv());
        pairArr[38] = k14.a("fromNickname", iMMessageImpl.getFromNick());
        pairArr[39] = k14.a("isRemoteRead", Boolean.valueOf(iMMessageImpl.isRemoteRead()));
        return b0.k(pairArr);
    }

    public static final Map<String, Object> toMap(ChatRoomMessageImpl chatRoomMessageImpl) {
        pn1.f(chatRoomMessageImpl, "<this>");
        Pair[] pairArr = new Pair[3];
        CustomChatRoomMessageConfig chatRoomConfig = chatRoomMessageImpl.getChatRoomConfig();
        pairArr[0] = k14.a("enableHistory", Boolean.valueOf(chatRoomConfig == null || !chatRoomConfig.skipHistory));
        pairArr[1] = k14.a("isHighPriorityMessage", Boolean.valueOf(chatRoomMessageImpl.isHighPriorityMessage()));
        Pair[] pairArr2 = new Pair[3];
        ChatRoomMessageExtension chatRoomMessageExtension = chatRoomMessageImpl.getChatRoomMessageExtension();
        pairArr2[0] = k14.a("nickname", chatRoomMessageExtension != null ? chatRoomMessageExtension.getSenderNick() : null);
        ChatRoomMessageExtension chatRoomMessageExtension2 = chatRoomMessageImpl.getChatRoomMessageExtension();
        pairArr2[1] = k14.a("avatar", chatRoomMessageExtension2 != null ? chatRoomMessageExtension2.getSenderAvatar() : null);
        ChatRoomMessageExtension chatRoomMessageExtension3 = chatRoomMessageImpl.getChatRoomMessageExtension();
        pairArr2[2] = k14.a("senderExtension", chatRoomMessageExtension3 != null ? chatRoomMessageExtension3.getSenderExtension() : null);
        pairArr[2] = k14.a("extension", b0.k(pairArr2));
        HashMap mapJ = b0.j(pairArr);
        mapJ.putAll(toMap((IMMessageImpl) chatRoomMessageImpl));
        return mapJ;
    }

    public static final Map<String, Object> toMap(CustomAttachment customAttachment) {
        pn1.f(customAttachment, "<this>");
        Map<String, Object> mapV = b0.v(customAttachment.getAttach());
        mapV.put("messageType", FLTConvertKt.stringFromMsgTypeEnum(MsgTypeEnum.custom));
        return mapV;
    }

    public static final Map<String, Object> toMap(ImageAttachment imageAttachment) {
        pn1.f(imageAttachment, "<this>");
        return b0.k(k14.a("w", Integer.valueOf(imageAttachment.getWidth())), k14.a("h", Integer.valueOf(imageAttachment.getHeight())), k14.a(FileAttachment.KEY_PATH, imageAttachment.getPath()), k14.a("size", Long.valueOf(imageAttachment.getSize())), k14.a(FileAttachment.KEY_MD5, imageAttachment.getMd5()), k14.a("url", imageAttachment.getUrl()), k14.a("name", imageAttachment.getDisplayName()), k14.a("ext", imageAttachment.getExtension()), k14.a(FileAttachment.KEY_EXPIRE, Long.valueOf(imageAttachment.getExpire())), k14.a(FileAttachment.KEY_FORCE_UPLOAD, Boolean.valueOf(imageAttachment.isForceUpload())), k14.a("messageType", FLTConvertKt.stringFromMsgTypeEnum(MsgTypeEnum.image)), k14.a("thumbPath", imageAttachment.getThumbPath()), k14.a("thumbUrl", imageAttachment.getThumbUrl()), k14.a(FileAttachment.KEY_SCENE, FLTConvertKt.stringFromNimNosSceneKeyConstant(imageAttachment.getNosTokenSceneKey())));
    }

    public static final Map<String, Object> toMap(AudioAttachment audioAttachment) {
        pn1.f(audioAttachment, "<this>");
        return b0.k(k14.a("dur", Long.valueOf(audioAttachment.getDuration())), k14.a("autoTransform", Boolean.valueOf(audioAttachment.getAutoTransform())), k14.a("text", audioAttachment.getText()), k14.a(FileAttachment.KEY_PATH, audioAttachment.getPath()), k14.a("size", Long.valueOf(audioAttachment.getSize())), k14.a(FileAttachment.KEY_MD5, audioAttachment.getMd5()), k14.a("url", audioAttachment.getUrl()), k14.a("name", audioAttachment.getDisplayName()), k14.a("ext", audioAttachment.getExtension()), k14.a(FileAttachment.KEY_EXPIRE, Long.valueOf(audioAttachment.getExpire())), k14.a(FileAttachment.KEY_FORCE_UPLOAD, Boolean.valueOf(audioAttachment.isForceUpload())), k14.a("messageType", FLTConvertKt.stringFromMsgTypeEnum(MsgTypeEnum.audio)), k14.a("thumbPath", audioAttachment.getThumbPath()), k14.a(FileAttachment.KEY_SCENE, FLTConvertKt.stringFromNimNosSceneKeyConstant(audioAttachment.getNosTokenSceneKey())));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Map<String, Object> toMap(VideoAttachment videoAttachment) {
        pn1.f(videoAttachment, "<this>");
        String thumbPath = videoAttachment.getThumbPath();
        String thumbPathForSave = videoAttachment.getThumbPathForSave();
        if (thumbPath != null) {
            if (thumbPath.length() == 0) {
            }
        } else {
            pn1.e(thumbPathForSave, "thumbForSave");
            String strSubstring = thumbPathForSave.substring(0, StringsKt__StringsKt.Q(thumbPathForSave, '/', 0, false, 6, null));
            pn1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String str = strSubstring + '/' + videoAttachment.getDisplayName();
            if (new File(str).exists()) {
                thumbPath = str;
            }
        }
        return b0.k(k14.a("dur", Long.valueOf(videoAttachment.getDuration())), k14.a("w", Integer.valueOf(videoAttachment.getWidth())), k14.a("h", Integer.valueOf(videoAttachment.getHeight())), k14.a(FileAttachment.KEY_PATH, videoAttachment.getPath()), k14.a("size", Long.valueOf(videoAttachment.getSize())), k14.a(FileAttachment.KEY_MD5, videoAttachment.getMd5()), k14.a("url", videoAttachment.getUrl()), k14.a("name", videoAttachment.getDisplayName()), k14.a("ext", videoAttachment.getExtension()), k14.a(FileAttachment.KEY_EXPIRE, Long.valueOf(videoAttachment.getExpire())), k14.a(FileAttachment.KEY_FORCE_UPLOAD, Boolean.valueOf(videoAttachment.isForceUpload())), k14.a("messageType", FLTConvertKt.stringFromMsgTypeEnum(MsgTypeEnum.video)), k14.a("thumbPath", thumbPath), k14.a("thumbUrl", videoAttachment.getThumbUrl()), k14.a(FileAttachment.KEY_SCENE, FLTConvertKt.stringFromNimNosSceneKeyConstant(videoAttachment.getNosTokenSceneKey())));
    }

    public static final Map<String, Object> toMap(LocationAttachment locationAttachment) {
        pn1.f(locationAttachment, "<this>");
        return b0.k(k14.a("lat", Double.valueOf(locationAttachment.getLatitude())), k14.a("lng", Double.valueOf(locationAttachment.getLongitude())), k14.a("title", locationAttachment.getAddress()), k14.a("messageType", FLTConvertKt.stringFromMsgTypeEnum(MsgTypeEnum.location)));
    }

    public static final Map<String, Object> toMap(FileAttachment fileAttachment) {
        pn1.f(fileAttachment, "<this>");
        return b0.k(k14.a(FileAttachment.KEY_PATH, fileAttachment.getPath()), k14.a("size", Long.valueOf(fileAttachment.getSize())), k14.a(FileAttachment.KEY_MD5, fileAttachment.getMd5()), k14.a("url", fileAttachment.getUrl()), k14.a("name", fileAttachment.getDisplayName()), k14.a("ext", fileAttachment.getExtension()), k14.a(FileAttachment.KEY_EXPIRE, Long.valueOf(fileAttachment.getExpire())), k14.a(FileAttachment.KEY_FORCE_UPLOAD, Boolean.valueOf(fileAttachment.isForceUpload())), k14.a("messageType", FLTConvertKt.stringFromMsgTypeEnum(MsgTypeEnum.file)), k14.a("thumbPath", fileAttachment.getThumbPath()), k14.a(FileAttachment.KEY_SCENE, FLTConvertKt.stringFromNimNosSceneKeyConstant(fileAttachment.getNosTokenSceneKey())));
    }

    public static final Map<String, Object> toMap(CustomMessageConfig customMessageConfig) {
        pn1.f(customMessageConfig, "<this>");
        return b0.k(k14.a("enableHistory", Boolean.valueOf(customMessageConfig.enableHistory)), k14.a("enableRoaming", Boolean.valueOf(customMessageConfig.enableRoaming)), k14.a("enableSelfSync", Boolean.valueOf(customMessageConfig.enableSelfSync)), k14.a(d.JSON_CMD_ENABLEPUSH, Boolean.valueOf(customMessageConfig.enablePush)), k14.a("enablePushNick", Boolean.valueOf(customMessageConfig.enablePushNick)), k14.a("enableUnreadCount", Boolean.valueOf(customMessageConfig.enableUnreadCount)), k14.a("enableRoute", Boolean.valueOf(customMessageConfig.enableRoute)), k14.a("enablePersist", Boolean.valueOf(customMessageConfig.enablePersist)));
    }

    public static final Map<String, Object> toMap(MessageReceipt messageReceipt) {
        pn1.f(messageReceipt, "<this>");
        return b0.k(k14.a("sessionId", messageReceipt.getSessionId()), k14.a("time", Long.valueOf(messageReceipt.getTime())));
    }

    public static final Map<String, Object> toMap(TeamMessageReceipt teamMessageReceipt) {
        pn1.f(teamMessageReceipt, "<this>");
        return b0.k(k14.a(AgooMessageReceiver.MESSAGE_ID, teamMessageReceipt.getMsgId()), k14.a("ackCount", Integer.valueOf(teamMessageReceipt.getAckCount())), k14.a("unAckCount", Integer.valueOf(teamMessageReceipt.getUnAckCount())), k14.a("newReaderAccount", teamMessageReceipt.getNewReaderAccount()));
    }

    public static final Map<String, Object> toMap(NIMAntiSpamOption nIMAntiSpamOption) {
        pn1.f(nIMAntiSpamOption, "<this>");
        return b0.k(k14.a(cj.q, Boolean.valueOf(nIMAntiSpamOption.enable)), k14.a("content", nIMAntiSpamOption.content), k14.a("antiSpamConfigId", nIMAntiSpamOption.antiSpamConfigId));
    }

    public static final Map<String, Object> toMap(MemberPushOption memberPushOption) {
        pn1.f(memberPushOption, "<this>");
        return b0.k(k14.a("forcePushContent", memberPushOption.getForcePushContent()), k14.a("isForcePush", Boolean.valueOf(memberPushOption.isForcePush())), k14.a("forcePushList", memberPushOption.getForcePushList()));
    }

    public static final Map<String, Object> toMap(MsgThreadOption msgThreadOption) {
        pn1.f(msgThreadOption, "<this>");
        return b0.k(k14.a("replyMessageFromAccount", msgThreadOption.getReplyMsgFromAccount()), k14.a("replyMessageToAccount", msgThreadOption.getReplyMsgToAccount()), k14.a("replyMessageTime", Long.valueOf(msgThreadOption.getReplyMsgTime())), k14.a("replyMessageIdServer", Long.valueOf(msgThreadOption.getReplyMsgIdServer())), k14.a("replyMessageIdClient", msgThreadOption.getReplyMsgIdClient()), k14.a("threadMessageFromAccount", msgThreadOption.getThreadMsgFromAccount()), k14.a("threadMessageToAccount", msgThreadOption.getThreadMsgToAccount()), k14.a("threadMessageTime", Long.valueOf(msgThreadOption.getThreadMsgTime())), k14.a("threadMessageIdServer", Long.valueOf(msgThreadOption.getThreadMsgIdServer())), k14.a("threadMessageIdClient", msgThreadOption.getThreadMsgIdClient()));
    }

    public static final Map<String, Object> toMap(AttachmentProgress attachmentProgress) {
        pn1.f(attachmentProgress, "<this>");
        Pair[] pairArr = new Pair[2];
        pairArr[0] = k14.a("id", attachmentProgress.getUuid());
        pairArr[1] = k14.a(NotificationCompat.CATEGORY_PROGRESS, attachmentProgress.getTotal() > 0 ? Double.valueOf(attachmentProgress.getTransferred() / attachmentProgress.getTotal()) : 1);
        return b0.k(pairArr);
    }

    public static final Map<String, Object> toMap(NosTransferProgress nosTransferProgress) {
        pn1.f(nosTransferProgress, "<this>");
        return b0.k(k14.a("key", nosTransferProgress.getKey()), k14.a("transferred", Long.valueOf(nosTransferProgress.getTransferred())), k14.a("total", Long.valueOf(nosTransferProgress.getTotal())));
    }

    public static final Map<String, Object> toMap(NosTransferInfo nosTransferInfo) {
        pn1.f(nosTransferInfo, "<this>");
        String strName = nosTransferInfo.getTransferType().name();
        Locale locale = Locale.ROOT;
        String lowerCase = strName.toLowerCase(locale);
        pn1.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        String lowerCase2 = nosTransferInfo.getStatus().name().toLowerCase(locale);
        pn1.e(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return b0.k(k14.a("transferType", lowerCase), k14.a("key", nosTransferInfo.getKey()), k14.a(FileAttachment.KEY_PATH, nosTransferInfo.getPath()), k14.a("size", Long.valueOf(nosTransferInfo.getSize())), k14.a(FileAttachment.KEY_MD5, nosTransferInfo.getMd5()), k14.a("url", nosTransferInfo.getUrl()), k14.a("extension", nosTransferInfo.getExtension()), k14.a("status", lowerCase2));
    }

    public static final Map<String, Object> toMap(RevokeMsgNotification revokeMsgNotification) {
        pn1.f(revokeMsgNotification, "<this>");
        RevokeType revokeType = revokeMsgNotification.getRevokeType();
        pn1.e(revokeType, "revokeType");
        return b0.k(k14.a(NotificationAttachmentWithExtension.TAG_ATTACH, revokeMsgNotification.getAttach()), k14.a("revokeAccount", revokeMsgNotification.getRevokeAccount()), k14.a("customInfo", revokeMsgNotification.getCustomInfo()), k14.a("notificationType", Integer.valueOf(revokeMsgNotification.getNotificationType())), k14.a("revokeType", FLTConvertKt.stringFromRevokeMessageType(revokeType)), k14.a("callbackExt", revokeMsgNotification.getCallbackExt()));
    }

    public static final Map<String, Object> toMap(BroadcastMessage broadcastMessage) {
        pn1.f(broadcastMessage, "<this>");
        return b0.k(k14.a("id", Long.valueOf(broadcastMessage.getId())), k14.a("fromAccount", broadcastMessage.getFromAccount()), k14.a("time", Long.valueOf(broadcastMessage.getTime())), k14.a("content", broadcastMessage.getContent()));
    }

    public static final Map<String, Object> toMap(NimUserInfo nimUserInfo) {
        pn1.f(nimUserInfo, "<this>");
        String lowerCase = nimUserInfo.getGenderEnum().name().toLowerCase(Locale.ROOT);
        pn1.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return b0.k(k14.a("userId", nimUserInfo.getAccount()), k14.a("nick", nimUserInfo.getName()), k14.a("avatar", nimUserInfo.getAvatar()), k14.a(a.A, nimUserInfo.getSignature()), k14.a("gender", lowerCase), k14.a(NotificationCompat.CATEGORY_EMAIL, nimUserInfo.getEmail()), k14.a("birthday", nimUserInfo.getBirthday()), k14.a(UtilityImpl.NET_TYPE_MOBILE, nimUserInfo.getMobile()), k14.a("extension", nimUserInfo.getExtension()));
    }

    public static final Map<String, Object> toMap(Friend friend) {
        pn1.f(friend, "<this>");
        return b0.k(k14.a("userId", friend.getAccount()), k14.a("alias", friend.getAlias()), k14.a("extension", friend.getExtension()), k14.a("serverExtension", friend.getServerExtension()));
    }

    public static final Map<String, Object> toMap(SystemMessage systemMessage) {
        pn1.f(systemMessage, "<this>");
        return b0.k(k14.a(AgooMessageReceiver.MESSAGE_ID, Long.valueOf(systemMessage.getMessageId())), k14.a("type", FLTConvertKt.stringFromSystemMessageType(systemMessage.getType())), k14.a("fromAccount", systemMessage.getFromAccount()), k14.a("targetId", systemMessage.getTargetId()), k14.a("time", Long.valueOf(systemMessage.getTime())), k14.a("status", FLTConvertKt.stringFromSystemMessageStatus(systemMessage.getStatus())), k14.a("content", systemMessage.getContent()), k14.a(NotificationAttachmentWithExtension.TAG_ATTACH, systemMessage.getAttach()), k14.a("unread", Boolean.valueOf(systemMessage.isUnread())), k14.a("customInfo", systemMessage.getCustomInfo()));
    }

    public static final Map<String, Object> toMap(CustomNotification customNotification) {
        pn1.f(customNotification, "<this>");
        Pair[] pairArr = new Pair[11];
        pairArr[0] = k14.a("sessionId", customNotification.getSessionId());
        pairArr[1] = k14.a("sessionType", FLTConvertKt.stringFromSessionTypeEnum(customNotification.getSessionType()));
        pairArr[2] = k14.a("fromAccount", customNotification.getFromAccount());
        pairArr[3] = k14.a("time", Long.valueOf(customNotification.getTime()));
        pairArr[4] = k14.a("content", customNotification.getContent());
        pairArr[5] = k14.a("sendToOnlineUserOnly", Boolean.valueOf(customNotification.isSendToOnlineUserOnly()));
        pairArr[6] = k14.a("apnsText", customNotification.getApnsText());
        pairArr[7] = k14.a("pushPayload", customNotification.getPushPayload());
        CustomNotificationConfig config = customNotification.getConfig();
        pairArr[8] = k14.a("config", config != null ? toMap(config) : null);
        NIMAntiSpamOption nIMAntiSpamOption = customNotification.getNIMAntiSpamOption();
        pairArr[9] = k14.a("antiSpamOption", nIMAntiSpamOption != null ? toMap(nIMAntiSpamOption) : null);
        pairArr[10] = k14.a(bd.f18270a, customNotification.getEnv());
        return b0.k(pairArr);
    }

    public static final Map<String, Object> toMap(CustomNotificationConfig customNotificationConfig) {
        pn1.f(customNotificationConfig, "<this>");
        return b0.k(k14.a(d.JSON_CMD_ENABLEPUSH, Boolean.valueOf(customNotificationConfig.enablePush)), k14.a("enablePushNick", Boolean.valueOf(customNotificationConfig.enablePushNick)), k14.a("enableUnreadCount", Boolean.valueOf(customNotificationConfig.enableUnreadCount)));
    }

    public static final Map<String, Object> toMap(EnterChatRoomResultData enterChatRoomResultData) {
        pn1.f(enterChatRoomResultData, "<this>");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = k14.a("roomId", enterChatRoomResultData.getRoomId());
        ChatRoomInfo roomInfo = enterChatRoomResultData.getRoomInfo();
        pairArr[1] = k14.a("roomInfo", roomInfo != null ? toMap(roomInfo) : null);
        ChatRoomMember member = enterChatRoomResultData.getMember();
        pairArr[2] = k14.a("member", member != null ? toMap(member) : null);
        return b0.k(pairArr);
    }

    public static final Map<String, Object> toMap(ChatRoomInfo chatRoomInfo) {
        pn1.f(chatRoomInfo, "<this>");
        Pair[] pairArr = new Pair[10];
        pairArr[0] = k14.a("roomId", chatRoomInfo.getRoomId());
        pairArr[1] = k14.a("name", chatRoomInfo.getName());
        pairArr[2] = k14.a("announcement", chatRoomInfo.getAnnouncement());
        pairArr[3] = k14.a("broadcastUrl", chatRoomInfo.getBroadcastUrl());
        pairArr[4] = k14.a("creator", chatRoomInfo.getCreator());
        pairArr[5] = k14.a("validFlag", Integer.valueOf(chatRoomInfo.isValid() ? 1 : 0));
        pairArr[6] = k14.a("onlineUserCount", Integer.valueOf(chatRoomInfo.getOnlineUserCount()));
        pairArr[7] = k14.a(MuteMemberAttachment.TAG_MUTE, Integer.valueOf(chatRoomInfo.isMute() ? 1 : 0));
        pairArr[8] = k14.a("extension", chatRoomInfo.getExtension());
        pairArr[9] = k14.a("queueModificationLevel", chatRoomInfo.getQueueLevel() == 1 ? "manager" : "anyone");
        return b0.k(pairArr);
    }

    public static final Map<String, Object> toMap(ChatRoomMember chatRoomMember) {
        pn1.f(chatRoomMember, "<this>");
        Pair[] pairArr = new Pair[15];
        pairArr[0] = k14.a("roomId", chatRoomMember.getRoomId());
        pairArr[1] = k14.a("account", chatRoomMember.getAccount());
        MemberType memberType = chatRoomMember.getMemberType();
        pn1.e(memberType, "memberType");
        pairArr[2] = k14.a("memberType", getDartName(memberType));
        pairArr[3] = k14.a("nickname", chatRoomMember.getNick());
        pairArr[4] = k14.a("avatar", chatRoomMember.getAvatar());
        pairArr[5] = k14.a("extension", chatRoomMember.getExtension());
        pairArr[6] = k14.a("isOnline", Boolean.valueOf(chatRoomMember.isOnline()));
        pairArr[7] = k14.a("isInBlackList", Boolean.valueOf(chatRoomMember.isInBlackList()));
        pairArr[8] = k14.a("isMuted", Boolean.valueOf(chatRoomMember.isMuted()));
        pairArr[9] = k14.a("isTempMuted", Boolean.valueOf(chatRoomMember.isTempMuted()));
        pairArr[10] = k14.a("tempMuteDuration", Long.valueOf(chatRoomMember.getTempMuteDuration()));
        pairArr[11] = k14.a("isValid", Boolean.valueOf(chatRoomMember.isValid()));
        pairArr[12] = k14.a("enterTime", Long.valueOf(chatRoomMember.getEnterTime()));
        String tags = chatRoomMember.getTags();
        pairArr[13] = k14.a("tags", tags == null || tags.length() == 0 ? null : toList(new JSONArray(chatRoomMember.getTags())));
        pairArr[14] = k14.a("notifyTargetTags", chatRoomMember.getNotifyTargetTags());
        return b0.k(pairArr);
    }

    public static final Map<String, Object> toMap(TeamMsgAckInfo teamMsgAckInfo) {
        pn1.f(teamMsgAckInfo, "<this>");
        return b0.k(k14.a("teamId", teamMsgAckInfo.getTeamId()), k14.a("msgId", teamMsgAckInfo.getMsgId()), k14.a("newReaderAccount", teamMsgAckInfo.getNewReaderAccount()), k14.a("ackCount", Integer.valueOf(teamMsgAckInfo.getAckCount())), k14.a("unAckCount", Integer.valueOf(teamMsgAckInfo.getUnAckCount())), k14.a("ackAccountList", teamMsgAckInfo.getAckAccountList()), k14.a("unAckAccountList", teamMsgAckInfo.getUnAckAccountList()));
    }

    public static final Map<String, Object> toMap(NotificationAttachmentWithExtension notificationAttachmentWithExtension) {
        pn1.f(notificationAttachmentWithExtension, "<this>");
        return b0.k(k14.a("extension", notificationAttachmentWithExtension.getExtension()), k14.a("messageType", FLTConvertKt.stringFromMsgTypeEnum(MsgTypeEnum.notification)));
    }

    public static final Map<String, Object> toMap(MemberChangeAttachment memberChangeAttachment) {
        pn1.f(memberChangeAttachment, "<this>");
        return b0.k(k14.a(cj.o, memberChangeAttachment.getTargets()), k14.a("extension", memberChangeAttachment.getExtension()), k14.a("messageType", FLTConvertKt.stringFromMsgTypeEnum(MsgTypeEnum.notification)));
    }

    public static final Map<String, Object> toMap(DismissAttachment dismissAttachment) {
        pn1.f(dismissAttachment, "<this>");
        return b0.k(k14.a("extension", dismissAttachment.getExtension()), k14.a("messageType", FLTConvertKt.stringFromMsgTypeEnum(MsgTypeEnum.notification)));
    }

    public static final Map<String, Object> toMap(LeaveTeamAttachment leaveTeamAttachment) {
        pn1.f(leaveTeamAttachment, "<this>");
        return b0.k(k14.a("extension", leaveTeamAttachment.getExtension()), k14.a("messageType", FLTConvertKt.stringFromMsgTypeEnum(MsgTypeEnum.notification)));
    }

    public static final Map<String, Object> toMap(MuteMemberAttachment muteMemberAttachment) {
        pn1.f(muteMemberAttachment, "<this>");
        return b0.n(a0.f(k14.a(MuteMemberAttachment.TAG_MUTE, Boolean.valueOf(muteMemberAttachment.isMute()))), toMap((MemberChangeAttachment) muteMemberAttachment));
    }

    public static final Map<String, Object> toMap(UpdateTeamAttachment updateTeamAttachment) {
        pn1.f(updateTeamAttachment, "<this>");
        Map<TeamFieldEnum, Object> updatedFields = updateTeamAttachment.getUpdatedFields();
        pn1.e(updatedFields, "updatedFields");
        return b0.n(a0.f(k14.a("updatedFields", FLTConvertKt.convertToTeamFieldEnumMap(updatedFields))), toMap((NotificationAttachmentWithExtension) updateTeamAttachment));
    }

    public static final Map<String, Object> toMap(ChatRoomNotificationAttachment chatRoomNotificationAttachment) {
        pn1.f(chatRoomNotificationAttachment, "<this>");
        return b0.k(k14.a("type", Integer.valueOf(chatRoomNotificationAttachment.getType().getValue())), k14.a(cj.o, chatRoomNotificationAttachment.getTargets()), k14.a("targetNicks", chatRoomNotificationAttachment.getTargetNicks()), k14.a("operator", chatRoomNotificationAttachment.getOperator()), k14.a("operatorNick", chatRoomNotificationAttachment.getOperatorNick()), k14.a("extension", chatRoomNotificationAttachment.getExtension()), k14.a("messageType", FLTConvertKt.stringFromMsgTypeEnum(MsgTypeEnum.notification)));
    }

    public static final Map<String, Object> toMap(ChatRoomRoomMemberInAttachment chatRoomRoomMemberInAttachment) {
        pn1.f(chatRoomRoomMemberInAttachment, "<this>");
        return b0.n(b0.k(k14.a("muted", Boolean.valueOf(chatRoomRoomMemberInAttachment.isMuted())), k14.a("tempMuted", Boolean.valueOf(chatRoomRoomMemberInAttachment.isTempMuted())), k14.a("tempMutedDuration", Long.valueOf(chatRoomRoomMemberInAttachment.getTempMutedTime()))), toMap((ChatRoomNotificationAttachment) chatRoomRoomMemberInAttachment));
    }

    public static final Map<String, Object> toMap(ChatRoomTempMuteAddAttachment chatRoomTempMuteAddAttachment) {
        pn1.f(chatRoomTempMuteAddAttachment, "<this>");
        return b0.n(a0.f(k14.a("duration", Long.valueOf(chatRoomTempMuteAddAttachment.getMuteDuration()))), toMap((ChatRoomNotificationAttachment) chatRoomTempMuteAddAttachment));
    }

    public static final Map<String, Object> toMap(ChatRoomTempMuteRemoveAttachment chatRoomTempMuteRemoveAttachment) {
        pn1.f(chatRoomTempMuteRemoveAttachment, "<this>");
        return b0.n(a0.f(k14.a("duration", Long.valueOf(chatRoomTempMuteRemoveAttachment.getMuteDuration()))), toMap((ChatRoomNotificationAttachment) chatRoomTempMuteRemoveAttachment));
    }

    public static final Map<String, Object> toMap(ChatRoomQueueChangeAttachment chatRoomQueueChangeAttachment) {
        pn1.f(chatRoomQueueChangeAttachment, "<this>");
        Pair[] pairArr = new Pair[4];
        pairArr[0] = k14.a("key", chatRoomQueueChangeAttachment.getKey());
        pairArr[1] = k14.a("content", chatRoomQueueChangeAttachment.getContent());
        pairArr[2] = k14.a("contentMap", chatRoomQueueChangeAttachment.getContentMap());
        EnumTypeMappingRegistry enumTypeMappingRegistry = EnumTypeMappingRegistry.INSTANCE;
        ChatRoomQueueChangeType chatRoomQueueChangeType = chatRoomQueueChangeAttachment.getChatRoomQueueChangeType();
        if (chatRoomQueueChangeType == null) {
            chatRoomQueueChangeType = ChatRoomQueueChangeType.undefined;
        }
        Map<?, Object> map = enumTypeMappingRegistry.getEnumTypeMappingRegistry().get(ChatRoomQueueChangeType.class);
        pairArr[3] = k14.a("queueChangeType", map != null ? map.get(chatRoomQueueChangeType) : null);
        return b0.n(b0.k(pairArr), toMap((ChatRoomNotificationAttachment) chatRoomQueueChangeAttachment));
    }

    public static final Map<String, Object> toMap(ChatRoomPartClearAttachment chatRoomPartClearAttachment) {
        pn1.f(chatRoomPartClearAttachment, "<this>");
        Pair[] pairArr = new Pair[2];
        pairArr[0] = k14.a("contentMap", chatRoomPartClearAttachment.getContentMap());
        EnumTypeMappingRegistry enumTypeMappingRegistry = EnumTypeMappingRegistry.INSTANCE;
        ChatRoomQueueChangeType chatRoomQueueChangeType = chatRoomPartClearAttachment.getChatRoomQueueChangeType();
        if (chatRoomQueueChangeType == null) {
            chatRoomQueueChangeType = ChatRoomQueueChangeType.undefined;
        }
        Map<?, Object> map = enumTypeMappingRegistry.getEnumTypeMappingRegistry().get(ChatRoomQueueChangeType.class);
        pairArr[1] = k14.a("queueChangeType", map != null ? map.get(chatRoomQueueChangeType) : null);
        return b0.n(b0.k(pairArr), toMap((ChatRoomNotificationAttachment) chatRoomPartClearAttachment));
    }

    public static final Map<String, Object> toMap(Team team) {
        pn1.f(team, "<this>");
        return b0.k(k14.a("id", team.getId()), k14.a("name", team.getName()), k14.a(RemoteMessageConst.Notification.ICON, team.getIcon()), k14.a("type", FLTConvertKt.stringFromTeamTypeEnumMap(team.getType())), k14.a("announcement", team.getAnnouncement()), k14.a("introduce", team.getIntroduce()), k14.a("creator", team.getCreator()), k14.a("memberCount", Integer.valueOf(team.getMemberCount())), k14.a("memberLimit", Integer.valueOf(team.getMemberLimit())), k14.a("verifyType", FLTConvertKt.stringFromVerifyTypeEnumMap(team.getVerifyType())), k14.a("createTime", Long.valueOf(team.getCreateTime())), k14.a("isMyTeam", Boolean.valueOf(team.isMyTeam())), k14.a("extension", team.getExtension()), k14.a("extServer", team.getExtServer()), k14.a("messageNotifyType", FLTConvertKt.stringFromTeamMessageNotifyTypMap(team.getMessageNotifyType())), k14.a("teamInviteMode", FLTConvertKt.stringFromTeamInviteModeEnumMap(team.getTeamInviteMode())), k14.a("teamBeInviteModeEnum", FLTConvertKt.stringFromTeamBeInviteModeEnumMap(team.getTeamBeInviteMode())), k14.a("teamUpdateMode", FLTConvertKt.stringFromTeamUpdateModeEnumMap(team.getTeamUpdateMode())), k14.a("teamExtensionUpdateMode", FLTConvertKt.stringFromTeamExtensionUpdateModeEnumMap(team.getTeamExtensionUpdateMode())), k14.a("isAllMute", Boolean.valueOf(team.isAllMute())), k14.a("muteMode", FLTConvertKt.stringFromTeamAllMuteModeEnumMap(team.getMuteMode())));
    }

    public static final Map<String, Object> toMap(TeamMember teamMember) {
        pn1.f(teamMember, "<this>");
        return b0.k(k14.a("id", teamMember.getTid()), k14.a("account", teamMember.getAccount()), k14.a("type", FLTConvertKt.stringFromTeamMemberTypeMapMap(teamMember.getType())), k14.a("teamNick", teamMember.getTeamNick()), k14.a("isInTeam", Boolean.valueOf(teamMember.isInTeam())), k14.a("extension", teamMember.getExtension()), k14.a("isMute", Boolean.valueOf(teamMember.isMute())), k14.a("joinTime", Long.valueOf(teamMember.getJoinTime())), k14.a("invitorAccid", teamMember.getInvitorAccid()));
    }

    public static final Map<String, Object> toMap(SuperTeam superTeam) {
        pn1.f(superTeam, "<this>");
        return b0.k(k14.a("id", superTeam.getId()), k14.a("name", superTeam.getName()), k14.a(RemoteMessageConst.Notification.ICON, superTeam.getIcon()), k14.a("type", "superTeam"), k14.a("announcement", superTeam.getAnnouncement()), k14.a("introduce", superTeam.getIntroduce()), k14.a("creator", superTeam.getCreator()), k14.a("memberCount", Integer.valueOf(superTeam.getMemberCount())), k14.a("memberLimit", Integer.valueOf(superTeam.getMemberLimit())), k14.a("verifyType", FLTConvertKt.stringFromVerifyTypeEnumMap(superTeam.getVerifyType())), k14.a("createTime", Long.valueOf(superTeam.getCreateTime())), k14.a("isMyTeam", Boolean.valueOf(superTeam.isMyTeam())), k14.a("extension", superTeam.getExtension()), k14.a("extServer", superTeam.getExtServer()), k14.a("messageNotifyType", FLTConvertKt.stringFromTeamMessageNotifyTypMap(superTeam.getMessageNotifyType())), k14.a("teamInviteMode", FLTConvertKt.stringFromTeamInviteModeEnumMap(superTeam.getTeamInviteMode())), k14.a("teamBeInviteModeEnum", FLTConvertKt.stringFromTeamBeInviteModeEnumMap(superTeam.getTeamBeInviteMode())), k14.a("teamUpdateMode", FLTConvertKt.stringFromTeamUpdateModeEnumMap(superTeam.getTeamUpdateMode())), k14.a("teamExtensionUpdateMode", FLTConvertKt.stringFromTeamExtensionUpdateModeEnumMap(superTeam.getTeamExtensionUpdateMode())), k14.a("isAllMute", Boolean.valueOf(superTeam.isAllMute())), k14.a("muteMode", FLTConvertKt.stringFromTeamAllMuteModeEnumMap(superTeam.getMuteMode())));
    }

    public static final Map<String, Object> toMap(SuperTeamMember superTeamMember) {
        pn1.f(superTeamMember, "<this>");
        return b0.k(k14.a("id", superTeamMember.getTid()), k14.a("account", superTeamMember.getAccount()), k14.a("type", FLTConvertKt.stringFromTeamMemberTypeMapMap(superTeamMember.getType())), k14.a("teamNick", superTeamMember.getTeamNick()), k14.a("isInTeam", Boolean.valueOf(superTeamMember.isInTeam())), k14.a("extension", Utils.INSTANCE.jsonStringToMap(superTeamMember.getExtension())), k14.a("isMute", Boolean.valueOf(superTeamMember.isMute())), k14.a("joinTime", Long.valueOf(superTeamMember.getJoinTime())), k14.a("invitorAccid", superTeamMember.getInvitorAccid()));
    }

    public static final Map<String, Object> toMap(ThreadTalkHistory threadTalkHistory) {
        pn1.f(threadTalkHistory, "<this>");
        return b0.h();
    }

    public static final Map<String, Object> toMap(CreateTeamResult createTeamResult) {
        pn1.f(createTeamResult, "<this>");
        Pair[] pairArr = new Pair[2];
        Team team = createTeamResult.getTeam();
        pairArr[0] = k14.a("team", team != null ? toMap(team) : null);
        pairArr[1] = k14.a("failedInviteAccounts", createTeamResult.getFailedInviteAccounts());
        return b0.k(pairArr);
    }

    public static final Map<String, Object> toMap(EventSubscribeResult eventSubscribeResult) {
        pn1.f(eventSubscribeResult, "<this>");
        return b0.k(k14.a("eventType", Integer.valueOf(eventSubscribeResult.getEventType())), k14.a("expiry", Long.valueOf(eventSubscribeResult.getExpiry())), k14.a("time", Long.valueOf(eventSubscribeResult.getTime())), k14.a("publisherAccount", eventSubscribeResult.getPublisherAccount()));
    }

    public static final Map<String, Object> toMap(RecentContact recentContact) {
        pn1.f(recentContact, "<this>");
        AttachmentHelper attachmentHelper = AttachmentHelper.INSTANCE;
        MsgTypeEnum msgType = recentContact.getMsgType();
        pn1.e(msgType, "msgType");
        return b0.k(k14.a("sessionId", recentContact.getContactId()), k14.a("senderAccount", recentContact.getFromAccount()), k14.a("senderNickname", recentContact.getFromNick()), k14.a("sessionType", FLTConvertKt.stringFromSessionTypeEnum(recentContact.getSessionType())), k14.a("lastMessageId", recentContact.getRecentMessageId()), k14.a("lastMessageType", FLTConvertKt.stringFromMsgTypeEnum(recentContact.getMsgType())), k14.a("lastMessageStatus", FLTConvertKt.stringFromMsgStatusEnum(recentContact.getMsgStatus(), Boolean.FALSE)), k14.a("lastMessageContent", recentContact.getContent()), k14.a("lastMessageTime", Long.valueOf(recentContact.getTime())), k14.a("lastMessageAttachment", attachmentHelper.attachmentToMap(msgType, recentContact.getAttachment())), k14.a("unreadCount", Integer.valueOf(recentContact.getUnreadCount())), k14.a("extension", recentContact.getExtension()), k14.a(RemoteMessageConst.Notification.TAG, Long.valueOf(recentContact.getTag())));
    }

    public static final Map<String, Object> toMap(Event event) {
        pn1.f(event, "<this>");
        return b0.k(k14.a("eventId", event.getEventId()), k14.a("eventType", Integer.valueOf(event.getEventType())), k14.a("eventValue", Integer.valueOf(event.getEventValue())), k14.a("config", event.getConfig()), k14.a("expiry", Long.valueOf(event.getExpiry())), k14.a("broadcastOnlineOnly", Boolean.valueOf(event.isBroadcastOnlineOnly())), k14.a("syncSelfEnable", Boolean.valueOf(event.isSyncSelfEnable())), k14.a("publisherAccount", event.getPublisherAccount()), k14.a("publishTime", Long.valueOf(event.getPublishTime())), k14.a("publisherClientType", Integer.valueOf(event.getPublisherClientType())), k14.a("multiClientConfig", event.getMultiClientConfig()), k14.a("nimConfig", event.getNimConfig()));
    }

    public static final Map<String, Object> toMap(PassthroughProxyData passthroughProxyData) {
        pn1.f(passthroughProxyData, "<this>");
        return b0.k(k14.a("zone", passthroughProxyData.getZone()), k14.a(FileAttachment.KEY_PATH, passthroughProxyData.getPath()), k14.a("method", Integer.valueOf(passthroughProxyData.getMethod())), k14.a("header", passthroughProxyData.getHeader()), k14.a(AgooConstants.MESSAGE_BODY, passthroughProxyData.getBody()));
    }

    public static final Map<String, Object> toMap(PassthroughNotifyData passthroughNotifyData) {
        pn1.f(passthroughNotifyData, "<this>");
        return b0.k(k14.a("fromAccid", passthroughNotifyData.getFromAccid()), k14.a(AgooConstants.MESSAGE_BODY, passthroughNotifyData.getBody()), k14.a("time", Long.valueOf(passthroughNotifyData.getTime())));
    }

    public static final Map<String, Object> toMap(CollectInfo collectInfo) {
        pn1.f(collectInfo, "<this>");
        return b0.k(k14.a("id", Long.valueOf(collectInfo.getId())), k14.a("type", Integer.valueOf(collectInfo.getType())), k14.a("data", collectInfo.getData()), k14.a("ext", collectInfo.getExt()), k14.a("uniqueId", collectInfo.getUniqueId()), k14.a("createTime", Double.valueOf(collectInfo.getCreateTime())), k14.a("updateTime", Double.valueOf(collectInfo.getUpdateTime())));
    }

    public static final Map<String, Object> toMap(MsgPinDbOption msgPinDbOption, SessionTypeEnum sessionTypeEnum, IMMessage iMMessage) {
        pn1.f(msgPinDbOption, "<this>");
        pn1.f(sessionTypeEnum, "sessionType");
        Pair[] pairArr = new Pair[10];
        pairArr[0] = k14.a("sessionId", msgPinDbOption.getSessionId());
        pairArr[1] = k14.a("sessionType", FLTConvertKt.stringFromSessionTypeEnum(sessionTypeEnum));
        pairArr[2] = k14.a("messageFromAccount", iMMessage != null ? iMMessage.getFromAccount() : null);
        pairArr[3] = k14.a("messageToAccount", iMMessage != null ? MessageHelper.INSTANCE.receiverOfMsg(iMMessage) : null);
        pairArr[4] = k14.a("messageServerId", iMMessage != null ? Long.valueOf(iMMessage.getServerId()) : null);
        pairArr[5] = k14.a("messageUuid", msgPinDbOption.getUuid());
        pairArr[6] = k14.a("pinOperatorAccount", msgPinDbOption.getPinOption().getAccount());
        pairArr[7] = k14.a("pinExt", msgPinDbOption.getPinOption().getExt());
        pairArr[8] = k14.a("pinCreateTime", Long.valueOf(msgPinDbOption.getPinOption().getCreateTime()));
        pairArr[9] = k14.a("pinUpdateTime", Long.valueOf(msgPinDbOption.getPinOption().getUpdateTime()));
        return b0.k(pairArr);
    }

    public static final Map<String, Object> toMap(MsgPinSyncResponseOption msgPinSyncResponseOption) {
        pn1.f(msgPinSyncResponseOption, "<this>");
        MessageHelper messageHelper = MessageHelper.INSTANCE;
        MessageKey key = msgPinSyncResponseOption.getKey();
        pn1.e(key, "key");
        return b0.k(k14.a("sessionId", messageHelper.sessionIdOfMsg(key)), k14.a("sessionType", FLTConvertKt.stringFromSessionTypeEnum(msgPinSyncResponseOption.getKey().getSessionType())), k14.a("messageFromAccount", msgPinSyncResponseOption.getKey().getFromAccount()), k14.a("messageToAccount", msgPinSyncResponseOption.getKey().getToAccount()), k14.a("messageServerId", Long.valueOf(msgPinSyncResponseOption.getKey().getServerId())), k14.a("messageUuid", msgPinSyncResponseOption.getKey().getUuid()), k14.a("pinOperatorAccount", msgPinSyncResponseOption.getPinOption().getAccount()), k14.a("pinExt", msgPinSyncResponseOption.getPinOption().getExt()), k14.a("pinCreateTime", Long.valueOf(msgPinSyncResponseOption.getPinOption().getCreateTime())), k14.a("pinUpdateTime", Long.valueOf(msgPinSyncResponseOption.getPinOption().getUpdateTime())));
    }

    public static final Map<String, Object> toMap(RecentSession recentSession) {
        pn1.f(recentSession, "<this>");
        Pair[] pairArr = new Pair[9];
        pairArr[0] = k14.a("sessionId", recentSession.getSessionId());
        pairArr[1] = k14.a("updateTime", Long.valueOf(recentSession.getUpdateTime()));
        pairArr[2] = k14.a("ext", recentSession.getExt());
        pairArr[3] = k14.a("lastMsg", recentSession.getLastMsg());
        pairArr[4] = k14.a("lastMsgType", Integer.valueOf(recentSession.getLastMsgType()));
        RecentContact recentContact = recentSession.toRecentContact();
        pairArr[5] = k14.a("recentSession", recentContact != null ? toMap(recentContact) : null);
        pairArr[6] = k14.a("sessionType", FLTConvertKt.stringFromSessionTypeEnum((SessionTypeEnum) recentSession.parseSessionId().first));
        pairArr[7] = k14.a("sessionTypePair", recentSession.parseSessionId().second);
        RevokeMsgNotification revokeNotification = recentSession.getRevokeNotification();
        pairArr[8] = k14.a("revokeNotification", revokeNotification != null ? toMap(revokeNotification) : null);
        return b0.k(pairArr);
    }

    public static final Map<String, Object> toMap(RecentSessionList recentSessionList) {
        Map<String, Object> map;
        pn1.f(recentSessionList, "<this>");
        Pair[] pairArr = new Pair[2];
        pairArr[0] = k14.a("hasMore", Boolean.valueOf(recentSessionList.hasMore()));
        List<RecentSession> sessionList = recentSessionList.getSessionList();
        pn1.e(sessionList, "sessionList");
        List<RecentSession> list = sessionList;
        ArrayList arrayList = new ArrayList(p.s(list, 10));
        for (RecentSession recentSession : list) {
            if (recentSession != null) {
                pn1.e(recentSession, "it");
                map = toMap(recentSession);
            } else {
                map = null;
            }
            arrayList.add(map);
        }
        pairArr[1] = k14.a("sessionList", CollectionsKt___CollectionsKt.i0(arrayList));
        return b0.k(pairArr);
    }

    public static final Map<String, Object> toMap(QuickCommentOption quickCommentOption) {
        pn1.f(quickCommentOption, "<this>");
        return b0.k(k14.a("fromAccount", quickCommentOption.getFromAccount()), k14.a("replyType", Long.valueOf(quickCommentOption.getReplyType())), k14.a("time", Long.valueOf(quickCommentOption.getTime())), k14.a("ext", quickCommentOption.getExt()), k14.a("needBadge", Boolean.valueOf(quickCommentOption.isNeedBadge())), k14.a("needPush", Boolean.valueOf(quickCommentOption.isNeedPush())), k14.a("pushTitle", quickCommentOption.getPushTitle()), k14.a("pushContent", quickCommentOption.getPushContent()), k14.a("pushPayload", quickCommentOption.getPushPayload()));
    }

    public static final Map<String, Object> toMap(MessageKey messageKey) {
        pn1.f(messageKey, "<this>");
        return b0.k(k14.a("sessionType", FLTConvertKt.stringFromSessionTypeEnum(messageKey.getSessionType())), k14.a("fromAccount", messageKey.getFromAccount()), k14.a("toAccount", messageKey.getToAccount()), k14.a("time", Long.valueOf(messageKey.getTime())), k14.a("serverId", Long.valueOf(messageKey.getServerId())), k14.a("uuid", messageKey.getUuid()));
    }

    public static final Map<String, Object> toMap(QuickCommentOptionWrapper quickCommentOptionWrapper) {
        List listI0;
        pn1.f(quickCommentOptionWrapper, "<this>");
        Pair[] pairArr = new Pair[4];
        MessageKey key = quickCommentOptionWrapper.getKey();
        pn1.e(key, "key");
        pairArr[0] = k14.a("key", toMap(key));
        ArrayList<QuickCommentOption> quickCommentList = quickCommentOptionWrapper.getQuickCommentList();
        if (quickCommentList != null) {
            ArrayList arrayList = new ArrayList(p.s(quickCommentList, 10));
            for (QuickCommentOption quickCommentOption : quickCommentList) {
                pn1.e(quickCommentOption, "it");
                arrayList.add(toMap(quickCommentOption));
            }
            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
        } else {
            listI0 = null;
        }
        pairArr[1] = k14.a("quickCommentList", listI0);
        pairArr[2] = k14.a("modify", Boolean.valueOf(quickCommentOptionWrapper.isModify()));
        pairArr[3] = k14.a("time", Long.valueOf(quickCommentOptionWrapper.getTime()));
        return b0.k(pairArr);
    }

    public static final Map<String, Object> toMap(StickTopSessionInfo stickTopSessionInfo) {
        pn1.f(stickTopSessionInfo, "<this>");
        return b0.k(k14.a("sessionId", stickTopSessionInfo.getSessionId()), k14.a("sessionType", FLTConvertKt.stringFromSessionTypeEnum(stickTopSessionInfo.getSessionType())), k14.a("ext", stickTopSessionInfo.getExt()), k14.a("createTime", Long.valueOf(stickTopSessionInfo.getCreateTime())), k14.a("updateTime", Long.valueOf(stickTopSessionInfo.getUpdateTime())));
    }

    public static final Map<String, Object> toMap(HandleQuickCommentOption handleQuickCommentOption) {
        pn1.f(handleQuickCommentOption, "<this>");
        Pair[] pairArr = new Pair[2];
        MessageKey key = handleQuickCommentOption.getKey();
        pairArr[0] = k14.a("key", key != null ? toMap(key) : null);
        QuickCommentOption commentOption = handleQuickCommentOption.getCommentOption();
        pairArr[1] = k14.a("commentOption", commentOption != null ? toMap(commentOption) : null);
        return b0.k(pairArr);
    }

    public static final Map<String, Object> toMap(MuteListChangedNotify muteListChangedNotify) {
        pn1.f(muteListChangedNotify, "<this>");
        return b0.k(k14.a("account", muteListChangedNotify.getAccount()), k14.a(MuteMemberAttachment.TAG_MUTE, Boolean.valueOf(muteListChangedNotify.isMute())));
    }

    public static final Map<String, Object> toMap(ChannelBaseInfo channelBaseInfo) {
        pn1.f(channelBaseInfo, "<this>");
        return b0.k(k14.a("channelName", channelBaseInfo.getChannelName()), k14.a(RemoteMessageConst.Notification.CHANNEL_ID, channelBaseInfo.getChannelId()), k14.a("type", FLTConvertKt.stringFromChannelTypeEnum(channelBaseInfo.getType())), k14.a("channelExt", channelBaseInfo.getChannelExt()), k14.a("createTimestamp", Long.valueOf(channelBaseInfo.getCreateTimestamp())), k14.a("expireTimestamp", Long.valueOf(channelBaseInfo.getExpireTimestamp())), k14.a("creatorAccountId", channelBaseInfo.getCreatorAccountId()), k14.a("channelStatus", FLTConvertKt.stringFromChannelStatusEnum(channelBaseInfo.getChannelStatus())));
    }

    public static final Map<String, Object> toMap(ChannelFullInfo channelFullInfo) {
        List listI0;
        pn1.f(channelFullInfo, "<this>");
        Pair[] pairArr = new Pair[2];
        ChannelBaseInfo channelBaseInfo = channelFullInfo.getChannelBaseInfo();
        pn1.e(channelBaseInfo, "channelBaseInfo");
        pairArr[0] = k14.a("channelBaseInfo", toMap(channelBaseInfo));
        ArrayList<MemberInfo> members = channelFullInfo.getMembers();
        if (members != null) {
            ArrayList arrayList = new ArrayList(p.s(members, 10));
            for (MemberInfo memberInfo : members) {
                pn1.e(memberInfo, "it");
                arrayList.add(toMap(memberInfo));
            }
            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
        } else {
            listI0 = null;
        }
        pairArr[1] = k14.a("members", listI0);
        return b0.k(pairArr);
    }

    public static final Map<String, Object> toMap(MemberInfo memberInfo) {
        pn1.f(memberInfo, "<this>");
        return b0.k(k14.a("accountId", memberInfo.getAccountId()), k14.a("uid", Long.valueOf(memberInfo.getUid())), k14.a("joinTime", Long.valueOf(memberInfo.getJoinTime())), k14.a("expireTime", Long.valueOf(memberInfo.getExpireTime())));
    }

    public static final Map<String, Object> toMap(SignallingPushConfig signallingPushConfig) {
        pn1.f(signallingPushConfig, "<this>");
        return b0.k(k14.a("needPush", Boolean.valueOf(signallingPushConfig.needPush())), k14.a("pushTitle", signallingPushConfig.getPushTitle()), k14.a("pushContent", signallingPushConfig.getPushContent()), k14.a("pushPayload", Utils.INSTANCE.jsonStringToMap(signallingPushConfig.getPushPayload())));
    }

    public static final Map<String, Object> toMap(ChannelCommonEvent channelCommonEvent) {
        pn1.f(channelCommonEvent, "<this>");
        ChannelBaseInfo channelBaseInfo = channelCommonEvent.getChannelBaseInfo();
        pn1.e(channelBaseInfo, "channelBaseInfo");
        Map<String, Object> mapL = b0.l(k14.a("signallingEvent", b0.k(k14.a("channelBaseInfo", toMap(channelBaseInfo)), k14.a("eventType", FLTConvertKt.stringFromSignallingEventType(channelCommonEvent.getEventType())), k14.a("fromAccountId", channelCommonEvent.getFromAccountId()), k14.a("time", Long.valueOf(channelCommonEvent.getTime())), k14.a("customInfo", channelCommonEvent.getCustomInfo()))));
        SignallingEventType eventType = channelCommonEvent.getEventType();
        int i = eventType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[eventType.ordinal()];
        if (i == 1) {
            MemberInfo memberInfo = ((UserJoinEvent) channelCommonEvent).getMemberInfo();
            pn1.e(memberInfo, "this as UserJoinEvent).memberInfo");
            mapL.put("joinMember", toMap(memberInfo));
        } else if (i == 2) {
            InvitedEvent invitedEvent = (InvitedEvent) channelCommonEvent;
            mapL.put("toAccountId", invitedEvent.getToAccountId());
            mapL.put("requestId", invitedEvent.getRequestId());
            SignallingPushConfig pushConfig = invitedEvent.getPushConfig();
            pn1.e(pushConfig, "invent.pushConfig");
            mapL.put("pushConfig", toMap(pushConfig));
        } else if (i == 3) {
            CanceledInviteEvent canceledInviteEvent = (CanceledInviteEvent) channelCommonEvent;
            mapL.put("toAccountId", canceledInviteEvent.getToAccount());
            mapL.put("requestId", canceledInviteEvent.getRequestId());
        } else if (i == 4 || i == 5) {
            InviteAckEvent inviteAckEvent = (InviteAckEvent) channelCommonEvent;
            mapL.put("toAccountId", inviteAckEvent.getToAccountId());
            mapL.put("requestId", inviteAckEvent.getRequestId());
            mapL.put("ackStatus", FLTConvertKt.getInviteAckStatusMap().get(inviteAckEvent.getAckStatus()));
        }
        return mapL;
    }

    public static final Map<String, Object> toMap(MemberUpdateEvent memberUpdateEvent) {
        pn1.f(memberUpdateEvent, "<this>");
        ChannelFullInfo channelFullInfo = memberUpdateEvent.getChannelFullInfo();
        pn1.e(channelFullInfo, "channelFullInfo");
        return a0.f(k14.a("channelFullInfo", toMap(channelFullInfo)));
    }

    public static final Map<String, Object> toMap(SyncChannelListEvent syncChannelListEvent) {
        pn1.f(syncChannelListEvent, "<this>");
        ChannelFullInfo channelFullInfo = syncChannelListEvent.getChannelFullInfo();
        pn1.e(channelFullInfo, "channelFullInfo");
        return a0.f(k14.a("channelFullInfo", toMap(channelFullInfo)));
    }
}
