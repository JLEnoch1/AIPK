package com.netease.nimflutter;

import android.app.Activity;
import anetwork.channel.util.RequestConstant;
import com.baidu.platform.comapi.map.MapController;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.NimNosSceneKeyConstant;
import com.netease.nimlib.push.net.lbs.IPVersion;
import com.netease.nimlib.push.packet.asymmetric.AsymmetricType;
import com.netease.nimlib.push.packet.symmetry.SymmetryType;
import com.netease.nimlib.sdk.NimHandshakeType;
import com.netease.nimlib.sdk.NotificationFoldStyle;
import com.netease.nimlib.sdk.ServerAddresses;
import com.netease.nimlib.sdk.StatusBarNotificationConfig;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.avsignalling.constant.ChannelStatus;
import com.netease.nimlib.sdk.avsignalling.constant.ChannelType;
import com.netease.nimlib.sdk.avsignalling.constant.InviteAckStatus;
import com.netease.nimlib.sdk.avsignalling.constant.SignallingEventType;
import com.netease.nimlib.sdk.event.model.Event;
import com.netease.nimlib.sdk.msg.constant.AttachStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgDirectionEnum;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.NotificationExtraTypeEnum;
import com.netease.nimlib.sdk.msg.constant.RevokeType;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SystemMessageStatus;
import com.netease.nimlib.sdk.msg.constant.SystemMessageType;
import com.netease.nimlib.sdk.msg.model.CustomMessageConfig;
import com.netease.nimlib.sdk.msg.model.CustomNotification;
import com.netease.nimlib.sdk.msg.model.CustomNotificationConfig;
import com.netease.nimlib.sdk.msg.model.MemberPushOption;
import com.netease.nimlib.sdk.msg.model.MsgFullKeywordSearchConfig;
import com.netease.nimlib.sdk.msg.model.MsgSearchOption;
import com.netease.nimlib.sdk.msg.model.MsgThreadOption;
import com.netease.nimlib.sdk.msg.model.NIMAntiSpamOption;
import com.netease.nimlib.sdk.msg.model.QueryDirectionEnum;
import com.netease.nimlib.sdk.msg.model.SearchOrderEnum;
import com.netease.nimlib.sdk.team.constant.TeamAllMuteModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamBeInviteModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamExtensionUpdateModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamFieldEnum;
import com.netease.nimlib.sdk.team.constant.TeamInviteModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamMemberType;
import com.netease.nimlib.sdk.team.constant.TeamMessageNotifyTypeEnum;
import com.netease.nimlib.sdk.team.constant.TeamTypeEnum;
import com.netease.nimlib.sdk.team.constant.TeamUpdateModeEnum;
import com.netease.nimlib.sdk.team.constant.VerifyTypeEnum;
import com.netease.nimlib.sdk.team.model.MuteMemberAttachment;
import com.taobao.agoo.a.a.b;
import com.taobao.agoo.a.a.d;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.pro.bd;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.cj;
import defpackage.k14;
import defpackage.pn1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.o;
import kotlin.collections.p;
import xyz.adscope.common.v2.persistent.db.IBaseDBOperator;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTConvertKt {
    private static final Map<MsgTypeEnum, String> msgTypeEnumMap = b0.k(k14.a(MsgTypeEnum.undef, "undef"), k14.a(MsgTypeEnum.text, "text"), k14.a(MsgTypeEnum.image, "image"), k14.a(MsgTypeEnum.audio, MediaFormat.KEY_AUDIO), k14.a(MsgTypeEnum.video, "video"), k14.a(MsgTypeEnum.location, MapController.LOCATION_LAYER_TAG), k14.a(MsgTypeEnum.file, "file"), k14.a(MsgTypeEnum.avchat, "avchat"), k14.a(MsgTypeEnum.notification, RemoteMessageConst.NOTIFICATION), k14.a(MsgTypeEnum.tip, "tip"), k14.a(MsgTypeEnum.robot, "robot"), k14.a(MsgTypeEnum.nrtc_netcall, "netcall"), k14.a(MsgTypeEnum.custom, "custom"), k14.a(MsgTypeEnum.appCustom, "appCustom"), k14.a(MsgTypeEnum.qiyuCustom, "qiyuCustom"), k14.a(MsgTypeEnum.qchatCustom, "qchatCustom"));
    private static final Map<MsgDirectionEnum, String> msgDirectionEnumMap = b0.k(k14.a(MsgDirectionEnum.Out, "outgoing"), k14.a(MsgDirectionEnum.In, "received"));
    private static final Map<SessionTypeEnum, String> sessionTypeEnumMap = b0.k(k14.a(SessionTypeEnum.None, "none"), k14.a(SessionTypeEnum.P2P, "p2p"), k14.a(SessionTypeEnum.Team, "team"), k14.a(SessionTypeEnum.SUPER_TEAM, "superTeam"), k14.a(SessionTypeEnum.System, "system"), k14.a(SessionTypeEnum.Ysf, "ysf"), k14.a(SessionTypeEnum.ChatRoom, "chatRoom"));
    private static final Map<MsgStatusEnum, String> msgStatusEnumMap = b0.k(k14.a(MsgStatusEnum.sending, "sending"), k14.a(MsgStatusEnum.success, b.JSON_SUCCESS), k14.a(MsgStatusEnum.fail, "fail"), k14.a(MsgStatusEnum.read, "read"), k14.a(MsgStatusEnum.unread, "unread"), k14.a(MsgStatusEnum.draft, "draft"));
    private static final Map<AttachStatusEnum, String> attachStatusEnumMap = b0.k(k14.a(AttachStatusEnum.def, "initial"), k14.a(AttachStatusEnum.transferring, "transferring"), k14.a(AttachStatusEnum.fail, "failed"), k14.a(AttachStatusEnum.transferred, "transferred"), k14.a(AttachStatusEnum.cancel, "cancel"));
    private static final Map<String, String> nimNosSceneKeyConstantMap = b0.k(k14.a(NimNosSceneKeyConstant.NIM_DEFAULT_IM, "defaultIm"), k14.a(NimNosSceneKeyConstant.NIM_DEFAULT_PROFILE, "defaultProfile"), k14.a(NimNosSceneKeyConstant.NIM_SYSTEM_NOS_SCENE, "systemNosScene"), k14.a(NimNosSceneKeyConstant.NIM_SECURITY_PREFIX, "securityPrefix"));
    private static final Map<Integer, String> clientTypeEnumMap = b0.k(k14.a(0, "unknown"), k14.a(1, "android"), k14.a(2, "ios"), k14.a(4, "windows"), k14.a(8, "wp"), k14.a(16, "web"), k14.a(32, "rest"), k14.a(64, "macos"));
    private static final Map<Integer, String> clientTypeV2EnumMap = b0.k(k14.a(0, "unknown"), k14.a(1, "android"), k14.a(2, "ios"), k14.a(4, "windows"), k14.a(8, "wp"), k14.a(16, "web"), k14.a(32, "rest"), k14.a(64, "macos"));
    private static final Map<SystemMessageType, String> systemMessageTypeEnumMap = b0.k(k14.a(SystemMessageType.undefined, "undefined"), k14.a(SystemMessageType.ApplyJoinTeam, "applyJoinTeam"), k14.a(SystemMessageType.RejectTeamApply, "rejectTeamApply"), k14.a(SystemMessageType.TeamInvite, "teamInvite"), k14.a(SystemMessageType.DeclineTeamInvite, "declineTeamInvite"), k14.a(SystemMessageType.AddFriend, "addFriend"), k14.a(SystemMessageType.SuperTeamApply, "superTeamApply"), k14.a(SystemMessageType.SuperTeamApplyReject, "superTeamApplyReject"), k14.a(SystemMessageType.SuperTeamInvite, "superTeamInvite"), k14.a(SystemMessageType.SuperTeamInviteReject, "superTeamInviteReject"));
    private static final Map<SystemMessageStatus, String> systemMessageStatusEnumMap = b0.k(k14.a(SystemMessageStatus.init, "init"), k14.a(SystemMessageStatus.passed, "passed"), k14.a(SystemMessageStatus.declined, "declined"), k14.a(SystemMessageStatus.ignored, "ignored"), k14.a(SystemMessageStatus.expired, "expired"), k14.a(SystemMessageStatus.extension1, "extension1"), k14.a(SystemMessageStatus.extension2, "extension2"), k14.a(SystemMessageStatus.extension3, "extension3"), k14.a(SystemMessageStatus.extension4, "extension4"), k14.a(SystemMessageStatus.extension5, "extension5"));
    private static final Map<RevokeType, String> revokeMessageTypeEnumMap = b0.k(k14.a(RevokeType.undefined, "undefined"), k14.a(RevokeType.P2P_DELETE_MSG, "p2pDeleteMsg"), k14.a(RevokeType.TEAM_DELETE_MSG, "teamDeleteMsg"), k14.a(RevokeType.SUPER_TEAM_DELETE_MSG, "superTeamDeleteMsg"), k14.a(RevokeType.P2P_ONE_WAY_DELETE_MSG, "p2pOneWayDeleteMsg"), k14.a(RevokeType.TEAM_ONE_WAY_DELETE_MSG, "teamOneWayDeleteMsg"));
    private static final Map<TeamMessageNotifyTypeEnum, String> teamMessageNotifyTypeEnumMap = b0.k(k14.a(TeamMessageNotifyTypeEnum.All, "all"), k14.a(TeamMessageNotifyTypeEnum.Manager, "manager"), k14.a(TeamMessageNotifyTypeEnum.Mute, MuteMemberAttachment.TAG_MUTE));
    private static final Map<TeamTypeEnum, String> teamTypeEnumMap = b0.k(k14.a(TeamTypeEnum.Normal, "normal"), k14.a(TeamTypeEnum.Advanced, "advanced"));
    private static final Map<VerifyTypeEnum, String> verifyTypeEnumMap = b0.k(k14.a(VerifyTypeEnum.Free, "free"), k14.a(VerifyTypeEnum.Apply, "apply"), k14.a(VerifyTypeEnum.Private, "private"));
    private static final Map<TeamInviteModeEnum, String> teamInviteModeEnumMap = b0.k(k14.a(TeamInviteModeEnum.Manager, "manager"), k14.a(TeamInviteModeEnum.All, "all"));
    private static final Map<TeamBeInviteModeEnum, String> teamBeInviteModeEnumMap = b0.k(k14.a(TeamBeInviteModeEnum.NeedAuth, "needAuth"), k14.a(TeamBeInviteModeEnum.NoAuth, "noAuth"));
    private static final Map<TeamUpdateModeEnum, String> teamUpdateModeEnumMap = b0.k(k14.a(TeamUpdateModeEnum.Manager, "manager"), k14.a(TeamUpdateModeEnum.All, "all"));
    private static final Map<TeamExtensionUpdateModeEnum, String> teamExtensionUpdateModeEnumMap = b0.k(k14.a(TeamExtensionUpdateModeEnum.Manager, "manager"), k14.a(TeamExtensionUpdateModeEnum.All, "all"));
    private static final Map<TeamAllMuteModeEnum, String> teamAllMuteModeEnumMap = b0.k(k14.a(TeamAllMuteModeEnum.Cancel, "cancel"), k14.a(TeamAllMuteModeEnum.MuteNormal, "muteNormal"), k14.a(TeamAllMuteModeEnum.MuteALL, "muteAll"));
    private static final Map<TeamMemberType, String> teamMemberTypeMap = b0.k(k14.a(TeamMemberType.Normal, "normal"), k14.a(TeamMemberType.Owner, "owner"), k14.a(TeamMemberType.Manager, "manager"), k14.a(TeamMemberType.Apply, "apply"));
    private static final Map<TeamFieldEnum, String> teamFieldEnumTypeMap = b0.k(k14.a(TeamFieldEnum.undefined, "undefined"), k14.a(TeamFieldEnum.Name, "name"), k14.a(TeamFieldEnum.ICON, RemoteMessageConst.Notification.ICON), k14.a(TeamFieldEnum.Introduce, "introduce"), k14.a(TeamFieldEnum.Announcement, "announcement"), k14.a(TeamFieldEnum.Extension, "extension"), k14.a(TeamFieldEnum.Ext_Server_Only, "serverExtension"), k14.a(TeamFieldEnum.VerifyType, "verifyType"), k14.a(TeamFieldEnum.InviteMode, "inviteMode"), k14.a(TeamFieldEnum.BeInviteMode, "beInviteMode"), k14.a(TeamFieldEnum.TeamUpdateMode, "teamUpdateMode"), k14.a(TeamFieldEnum.TeamExtensionUpdateMode, "teamExtensionUpdateMode"), k14.a(TeamFieldEnum.AllMute, "allMuteMode"), k14.a(TeamFieldEnum.MaxMemberCount, "maxMemberCount"));
    private static final Map<AsymmetricType, String> asymmetricTypeMap = b0.k(k14.a(AsymmetricType.RSA, "rsa"), k14.a(AsymmetricType.SM2, "sm2"), k14.a(AsymmetricType.RSA_OAEP_1, "rsaOaep1"), k14.a(AsymmetricType.RSA_OAEP_256, "rsaOaep256"));
    private static final Map<SymmetryType, String> symmetryTypeMap = b0.k(k14.a(SymmetryType.RC4, "rc4"), k14.a(SymmetryType.AES, "aes"), k14.a(SymmetryType.SM4, "sm4"));
    private static final Map<IPVersion, String> versionOfIPMap = b0.k(k14.a(IPVersion.IPV4, "ipv4"), k14.a(IPVersion.IPV6, "ipv6"), k14.a(IPVersion.ANY, "any"));
    private static final Map<NimHandshakeType, String> nimHandshakeTypeMap = b0.k(k14.a(NimHandshakeType.V0, "v0"), k14.a(NimHandshakeType.V1, "v1"));
    private static final Map<ChannelType, String> channelTypeEnumTypeMap = b0.k(k14.a(ChannelType.VIDEO, "video"), k14.a(ChannelType.AUDIO, MediaFormat.KEY_AUDIO), k14.a(ChannelType.CUSTOM, "custom"));
    private static final Map<ChannelStatus, String> channelStatusEnumTypeMap = b0.k(k14.a(ChannelStatus.NORMAL, "normal"), k14.a(ChannelStatus.INVALID, "invalid"));
    private static final Map<SignallingEventType, String> signallingEventTypeMap = b0.k(k14.a(SignallingEventType.UN_KNOW, "unKnow"), k14.a(SignallingEventType.CLOSE, "close"), k14.a(SignallingEventType.JOIN, "join"), k14.a(SignallingEventType.INVITE, "invite"), k14.a(SignallingEventType.CANCEL_INVITE, "cancelInvite"), k14.a(SignallingEventType.REJECT, "reject"), k14.a(SignallingEventType.ACCEPT, "accept"), k14.a(SignallingEventType.LEAVE, "leave"), k14.a(SignallingEventType.CONTROL, "control"));
    private static final Map<InviteAckStatus, String> inviteAckStatusMap = b0.k(k14.a(InviteAckStatus.REJECT, "reject"), k14.a(InviteAckStatus.ACCEPT, "accept"));

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TeamFieldEnum.values().length];
            try {
                iArr[TeamFieldEnum.Name.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TeamFieldEnum.ICON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TeamFieldEnum.Introduce.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TeamFieldEnum.Announcement.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TeamFieldEnum.Extension.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TeamFieldEnum.Ext_Server_Only.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TeamFieldEnum.VerifyType.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[TeamFieldEnum.InviteMode.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[TeamFieldEnum.BeInviteMode.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[TeamFieldEnum.TeamUpdateMode.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[TeamFieldEnum.TeamExtensionUpdateMode.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[TeamFieldEnum.AllMute.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[TeamFieldEnum.MaxMemberCount.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[StatusCode.values().length];
            try {
                iArr2[StatusCode.UNLOGIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[StatusCode.NET_BROKEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[StatusCode.CONNECTING.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[StatusCode.LOGINING.ordinal()] = 4;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[StatusCode.LOGINED.ordinal()] = 5;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[StatusCode.KICKOUT.ordinal()] = 6;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[StatusCode.KICK_BY_OTHER_CLIENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[StatusCode.FORBIDDEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[StatusCode.VER_ERROR.ordinal()] = 9;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[StatusCode.PWD_ERROR.ordinal()] = 10;
            } catch (NoSuchFieldError unused23) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final CustomMessageConfig convertCustomMessageConfig(Map<String, ? extends Object> map) {
        if (map == null) {
            return null;
        }
        CustomMessageConfig customMessageConfig = new CustomMessageConfig();
        Object obj = map.get("enableHistory");
        if (obj == null) {
            obj = Boolean.TRUE;
        }
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
        customMessageConfig.enableHistory = ((Boolean) obj).booleanValue();
        Object obj2 = map.get("enablePersist");
        if (obj2 == null) {
            obj2 = Boolean.TRUE;
        }
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        customMessageConfig.enablePersist = ((Boolean) obj2).booleanValue();
        Object obj3 = map.get(d.JSON_CMD_ENABLEPUSH);
        if (obj3 == null) {
            obj3 = Boolean.TRUE;
        }
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
        customMessageConfig.enablePush = ((Boolean) obj3).booleanValue();
        Object obj4 = map.get("enablePushNick");
        if (obj4 == null) {
            obj4 = Boolean.TRUE;
        }
        pn1.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
        customMessageConfig.enablePushNick = ((Boolean) obj4).booleanValue();
        Object obj5 = map.get("enableRoaming");
        if (obj5 == null) {
            obj5 = Boolean.TRUE;
        }
        pn1.d(obj5, "null cannot be cast to non-null type kotlin.Boolean");
        customMessageConfig.enableRoaming = ((Boolean) obj5).booleanValue();
        Object obj6 = map.get("enableRoute");
        if (obj6 == null) {
            obj6 = Boolean.TRUE;
        }
        pn1.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
        customMessageConfig.enableRoute = ((Boolean) obj6).booleanValue();
        Object obj7 = map.get("enableSelfSync");
        if (obj7 == null) {
            obj7 = Boolean.TRUE;
        }
        pn1.d(obj7, "null cannot be cast to non-null type kotlin.Boolean");
        customMessageConfig.enableSelfSync = ((Boolean) obj7).booleanValue();
        Object obj8 = map.get("enableUnreadCount");
        if (obj8 == null) {
            obj8 = Boolean.TRUE;
        }
        pn1.d(obj8, "null cannot be cast to non-null type kotlin.Boolean");
        customMessageConfig.enableUnreadCount = ((Boolean) obj8).booleanValue();
        return customMessageConfig;
    }

    public static final MemberPushOption convertMemberPushOption(Map<String, ? extends Object> map) {
        if (map == null) {
            return null;
        }
        MemberPushOption memberPushOption = new MemberPushOption();
        Object objJ = map.get("forcePushList");
        if (objJ == null) {
            objJ = o.j();
        }
        pn1.d(objJ, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        memberPushOption.setForcePushList((List) objJ);
        Object obj = map.get("forcePushContent");
        if (obj == null) {
            obj = "";
        }
        pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
        memberPushOption.setForcePushContent((String) obj);
        Object obj2 = map.get("isForcePush");
        if (obj2 == null) {
            obj2 = Boolean.TRUE;
        }
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        memberPushOption.setForcePush(((Boolean) obj2).booleanValue());
        return memberPushOption;
    }

    public static final MsgThreadOption convertMsgThreadOption(Map<String, ? extends Object> map) {
        if (map == null) {
            return null;
        }
        MsgThreadOption msgThreadOption = new MsgThreadOption();
        Object obj = map.get("replyMessageFromAccount");
        if (obj == null) {
            obj = "";
        }
        pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
        msgThreadOption.setReplyMsgFromAccount((String) obj);
        Object obj2 = map.get("replyMessageToAccount");
        if (obj2 == null) {
            obj2 = "";
        }
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.String");
        msgThreadOption.setReplyMsgToAccount((String) obj2);
        Object obj3 = map.get("replyMessageTime");
        if (obj3 == null) {
            obj3 = 0L;
        }
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.Number");
        msgThreadOption.setReplyMsgTime(((Number) obj3).longValue());
        Object obj4 = map.get("replyMessageIdServer");
        if (obj4 == null) {
            obj4 = 0L;
        }
        pn1.d(obj4, "null cannot be cast to non-null type kotlin.Number");
        msgThreadOption.setReplyMsgIdServer(((Number) obj4).longValue());
        Object obj5 = map.get("replyMessageIdClient");
        if (obj5 == null) {
            obj5 = "";
        }
        pn1.d(obj5, "null cannot be cast to non-null type kotlin.String");
        msgThreadOption.setReplyMsgIdClient((String) obj5);
        Object obj6 = map.get("threadMessageFromAccount");
        if (obj6 == null) {
            obj6 = "";
        }
        pn1.d(obj6, "null cannot be cast to non-null type kotlin.String");
        msgThreadOption.setThreadMsgFromAccount((String) obj6);
        Object obj7 = map.get("threadMessageToAccount");
        if (obj7 == null) {
            obj7 = "";
        }
        pn1.d(obj7, "null cannot be cast to non-null type kotlin.String");
        msgThreadOption.setThreadMsgToAccount((String) obj7);
        Object obj8 = map.get("threadMessageTime");
        if (obj8 == null) {
            obj8 = 0L;
        }
        pn1.d(obj8, "null cannot be cast to non-null type kotlin.Number");
        msgThreadOption.setThreadMsgTime(((Number) obj8).longValue());
        Object obj9 = map.get("threadMessageIdServer");
        if (obj9 == null) {
            obj9 = 0L;
        }
        pn1.d(obj9, "null cannot be cast to non-null type kotlin.Number");
        msgThreadOption.setThreadMsgIdServer(((Number) obj9).longValue());
        Object obj10 = map.get("threadMessageIdClient");
        Object obj11 = obj10 != null ? obj10 : "";
        pn1.d(obj11, "null cannot be cast to non-null type kotlin.String");
        msgThreadOption.setThreadMsgIdClient((String) obj11);
        return msgThreadOption;
    }

    public static final NIMAntiSpamOption convertNIMAntiSpamOption(Map<String, ? extends Object> map) {
        if (map == null) {
            return null;
        }
        NIMAntiSpamOption nIMAntiSpamOption = new NIMAntiSpamOption();
        Object obj = map.get(cj.q);
        if (obj == null) {
            obj = Boolean.TRUE;
        }
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
        nIMAntiSpamOption.enable = ((Boolean) obj).booleanValue();
        nIMAntiSpamOption.content = (String) map.get("content");
        nIMAntiSpamOption.antiSpamConfigId = (String) map.get("antiSpamConfigId");
        return nIMAntiSpamOption;
    }

    public static final CustomNotification convertToCustomNotification(Map<String, ? extends Object> map) {
        if (map == null) {
            return null;
        }
        CustomNotification customNotification = new CustomNotification();
        Object obj = map.get("sessionId");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
        customNotification.setSessionId((String) obj);
        Object obj2 = map.get("sessionType");
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.String");
        customNotification.setSessionType(stringToSessionTypeEnum((String) obj2));
        customNotification.setFromAccount((String) map.get("fromAccount"));
        Object obj3 = map.get("time");
        if (obj3 == null) {
            obj3 = 0L;
        }
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.Number");
        customNotification.setTime(((Number) obj3).longValue());
        customNotification.setContent((String) map.get("content"));
        Object obj4 = map.get("sendToOnlineUserOnly");
        if (obj4 == null) {
            obj4 = Boolean.TRUE;
        }
        pn1.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
        customNotification.setSendToOnlineUserOnly(((Boolean) obj4).booleanValue());
        customNotification.setApnsText((String) map.get("apnsText"));
        customNotification.setPushPayload((Map) map.get("pushPayload"));
        customNotification.setConfig(convertToCustomNotificationConfig((Map) map.get("config")));
        customNotification.setNIMAntiSpamOption(convertToNIMAntiSpamOption((Map) map.get("antiSpamOption")));
        customNotification.setEnv((String) map.get(bd.f18270a));
        return customNotification;
    }

    public static final CustomNotificationConfig convertToCustomNotificationConfig(Map<String, ? extends Object> map) {
        if (map == null) {
            return null;
        }
        CustomNotificationConfig customNotificationConfig = new CustomNotificationConfig();
        Object obj = map.get(d.JSON_CMD_ENABLEPUSH);
        if (obj == null) {
            obj = Boolean.TRUE;
        }
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
        customNotificationConfig.enablePush = ((Boolean) obj).booleanValue();
        Object obj2 = map.get("enablePushNick");
        if (obj2 == null) {
            obj2 = Boolean.FALSE;
        }
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        customNotificationConfig.enablePushNick = ((Boolean) obj2).booleanValue();
        Object obj3 = map.get("enableUnreadCount");
        if (obj3 == null) {
            obj3 = Boolean.TRUE;
        }
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
        customNotificationConfig.enableUnreadCount = ((Boolean) obj3).booleanValue();
        return customNotificationConfig;
    }

    public static final Event convertToEvent(Map<String, ?> map) {
        pn1.f(map, RemoteMessageConst.MessageBody.PARAM);
        Object obj = map.get("eventType");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Number");
        int iIntValue = ((Number) obj).intValue();
        Object obj2 = map.get("eventValue");
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Number");
        int iIntValue2 = ((Number) obj2).intValue();
        Object obj3 = map.get("expiry");
        if (obj3 == null) {
            obj3 = 0L;
        }
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.Number");
        Event event = new Event(iIntValue, iIntValue2, ((Number) obj3).longValue());
        event.setConfig((String) map.get("config"));
        Object obj4 = map.get("broadcastOnlineOnly");
        if (obj4 == null) {
            obj4 = Boolean.FALSE;
        }
        pn1.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
        event.setBroadcastOnlineOnly(((Boolean) obj4).booleanValue());
        Object obj5 = map.get("syncSelfEnable");
        if (obj5 == null) {
            obj5 = Boolean.FALSE;
        }
        pn1.d(obj5, "null cannot be cast to non-null type kotlin.Boolean");
        event.setSyncSelfEnable(((Boolean) obj5).booleanValue());
        return event;
    }

    public static final NIMAntiSpamOption convertToNIMAntiSpamOption(Map<String, ? extends Object> map) {
        if (map == null) {
            return null;
        }
        NIMAntiSpamOption nIMAntiSpamOption = new NIMAntiSpamOption();
        Object obj = map.get(cj.q);
        if (obj == null) {
            obj = Boolean.TRUE;
        }
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
        nIMAntiSpamOption.enable = ((Boolean) obj).booleanValue();
        Object obj2 = map.get("content");
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.String");
        nIMAntiSpamOption.content = (String) obj2;
        Object obj3 = map.get("antiSpamConfigId");
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.String");
        nIMAntiSpamOption.antiSpamConfigId = (String) obj3;
        return nIMAntiSpamOption;
    }

    public static final ServerAddresses convertToNIMServerAddresses(Map<String, ? extends Object> map) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Set<String> setM0 = null;
        if (map == null) {
            return null;
        }
        ServerAddresses serverAddresses = new ServerAddresses();
        serverAddresses.module = (String) map.get(bt.e);
        Object obj = map.get("publicKeyVersion");
        if (obj == null) {
            obj = 0;
        }
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Int");
        serverAddresses.publicKeyVersion = ((Integer) obj).intValue();
        serverAddresses.lbs = (String) map.get("lbs");
        List<String> list = (List) map.get("lbsBackup");
        if (list != null) {
            arrayList = new ArrayList();
            for (String str : list) {
                if (str != null) {
                    arrayList.add(str);
                }
            }
        } else {
            arrayList = null;
        }
        serverAddresses.lbsBackup = arrayList;
        serverAddresses.defaultLink = (String) map.get("defaultLink");
        List<String> list2 = (List) map.get("defaultLinkBackup");
        if (list2 != null) {
            arrayList2 = new ArrayList();
            for (String str2 : list2) {
                if (str2 != null) {
                    arrayList2.add(str2);
                }
            }
        } else {
            arrayList2 = null;
        }
        serverAddresses.defaultLinkBackup = arrayList2;
        serverAddresses.nosUploadLbs = (String) map.get("nosUploadLbs");
        serverAddresses.nosUploadDefaultLink = (String) map.get("nosUploadDefaultLink");
        serverAddresses.nosUpload = (String) map.get("nosUpload");
        Object obj2 = map.get("nosSupportHttps");
        if (obj2 == null) {
            obj2 = Boolean.TRUE;
        }
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        serverAddresses.nosSupportHttps = ((Boolean) obj2).booleanValue();
        serverAddresses.nosDownloadUrlFormat = (String) map.get("nosDownloadUrlFormat");
        serverAddresses.nosDownload = (String) map.get("nosDownload");
        serverAddresses.nosAccess = (String) map.get("nosAccess");
        serverAddresses.ntServerAddress = (String) map.get("ntServerAddress");
        serverAddresses.bdServerAddress = (String) map.get("bdServerAddress");
        Object obj3 = map.get(RequestConstant.ENV_TEST);
        if (obj3 == null) {
            obj3 = Boolean.FALSE;
        }
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
        serverAddresses.test = ((Boolean) obj3).booleanValue();
        Object obj4 = map.get("dedicatedClusteFlag");
        if (obj4 == null) {
            obj4 = 0;
        }
        pn1.d(obj4, "null cannot be cast to non-null type kotlin.Int");
        serverAddresses.dedicatedClusteFlag = ((Integer) obj4).intValue();
        serverAddresses.negoKeyNeca = stringToAsymmetricType((String) map.get("negoKeyNeca"));
        Object obj5 = map.get("negoKeyEncaKeyVersion");
        if (obj5 == null) {
            obj5 = 0;
        }
        pn1.d(obj5, "null cannot be cast to non-null type kotlin.Int");
        serverAddresses.negoKeyEncaKeyVersion = ((Integer) obj5).intValue();
        serverAddresses.negoKeyEncaKeyParta = (String) map.get("negoKeyEncaKeyParta");
        serverAddresses.negoKeyEncaKeyPartb = (String) map.get("negoKeyEncaKeyPartb");
        serverAddresses.commEnca = stringToSymmetryType((String) map.get("commEnca"));
        serverAddresses.linkIpv6 = (String) map.get("linkIpv6");
        serverAddresses.ipProtocolVersion = stringToIPVersion((String) map.get("ipProtocolVersion"));
        serverAddresses.probeIpv4Url = (String) map.get("probeIpv4Url");
        serverAddresses.probeIpv6Url = (String) map.get("probeIpv6Url");
        serverAddresses.handshakeType = stringToNimHandshakeType((String) map.get("handshakeType"));
        Object obj6 = map.get("nosCdnEnable");
        if (obj6 == null) {
            obj6 = Boolean.TRUE;
        }
        pn1.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
        serverAddresses.nosCdnEnable = ((Boolean) obj6).booleanValue();
        List<String> list3 = (List) map.get("nosDownloadSet");
        if (list3 != null) {
            ArrayList arrayList3 = new ArrayList();
            for (String str3 : list3) {
                if (str3 != null) {
                    arrayList3.add(str3);
                }
            }
            setM0 = CollectionsKt___CollectionsKt.m0(arrayList3);
        }
        serverAddresses.nosDownloadSet = setM0;
        return serverAddresses;
    }

    public static final QueryDirectionEnum convertToQueryDirectionEnum(int i) {
        return i == 0 ? QueryDirectionEnum.QUERY_OLD : QueryDirectionEnum.QUERY_NEW;
    }

    public static final MsgFullKeywordSearchConfig convertToSearchConfig(Map<String, ? extends Object> map) {
        List<String> listI0;
        List<String> listI02;
        List<String> listI03;
        List<MsgTypeEnum> listI04;
        List<Integer> listI05 = null;
        Object obj = map != null ? map.get("keyword") : null;
        pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        Object obj2 = map.get("fromTime");
        if (obj2 == null) {
            obj2 = 0L;
        }
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Number");
        long jLongValue = ((Number) obj2).longValue();
        Object obj3 = map.get("toTime");
        if (obj3 == null) {
            obj3 = 0L;
        }
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.Number");
        MsgFullKeywordSearchConfig msgFullKeywordSearchConfig = new MsgFullKeywordSearchConfig(str, jLongValue, ((Number) obj3).longValue());
        Object obj4 = map.get("sessionLimit");
        if (obj4 == null) {
            obj4 = 0;
        }
        pn1.d(obj4, "null cannot be cast to non-null type kotlin.Number");
        msgFullKeywordSearchConfig.setSessionLimit(((Number) obj4).intValue());
        Object obj5 = map.get("msgLimit");
        if (obj5 == null) {
            obj5 = 0;
        }
        pn1.d(obj5, "null cannot be cast to non-null type kotlin.Number");
        msgFullKeywordSearchConfig.setMsgLimit(((Number) obj5).intValue());
        Object obj6 = map.get(IBaseDBOperator.ORDER_BY_ASC);
        if (obj6 == null) {
            obj6 = Boolean.FALSE;
        }
        pn1.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
        msgFullKeywordSearchConfig.setAsc(((Boolean) obj6).booleanValue());
        List list = (List) map.get("p2pList");
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(p.s(list2, 10));
            for (Object obj7 : list2) {
                pn1.d(obj7, "null cannot be cast to non-null type kotlin.String");
                arrayList.add((String) obj7);
            }
            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
        } else {
            listI0 = null;
        }
        msgFullKeywordSearchConfig.setP2pList(listI0);
        List list3 = (List) map.get("teamList");
        if (list3 != null) {
            List list4 = list3;
            ArrayList arrayList2 = new ArrayList(p.s(list4, 10));
            for (Object obj8 : list4) {
                pn1.d(obj8, "null cannot be cast to non-null type kotlin.String");
                arrayList2.add((String) obj8);
            }
            listI02 = CollectionsKt___CollectionsKt.i0(arrayList2);
        } else {
            listI02 = null;
        }
        msgFullKeywordSearchConfig.setTeamList(listI02);
        List list5 = (List) map.get("senderList");
        if (list5 != null) {
            List list6 = list5;
            ArrayList arrayList3 = new ArrayList(p.s(list6, 10));
            for (Object obj9 : list6) {
                pn1.d(obj9, "null cannot be cast to non-null type kotlin.String");
                arrayList3.add((String) obj9);
            }
            listI03 = CollectionsKt___CollectionsKt.i0(arrayList3);
        } else {
            listI03 = null;
        }
        msgFullKeywordSearchConfig.setSenderList(listI03);
        List list7 = (List) map.get("msgTypeList");
        if (list7 != null) {
            List list8 = list7;
            ArrayList arrayList4 = new ArrayList(p.s(list8, 10));
            for (Object obj10 : list8) {
                pn1.d(obj10, "null cannot be cast to non-null type kotlin.String");
                arrayList4.add(stringToMsgTypeEnum((String) obj10));
            }
            listI04 = CollectionsKt___CollectionsKt.i0(arrayList4);
        } else {
            listI04 = null;
        }
        msgFullKeywordSearchConfig.setMsgTypeList(listI04);
        List list9 = (List) map.get("msgSubtypeList");
        if (list9 != null) {
            List list10 = list9;
            ArrayList arrayList5 = new ArrayList(p.s(list10, 10));
            for (Object obj11 : list10) {
                pn1.d(obj11, "null cannot be cast to non-null type kotlin.Number");
                arrayList5.add(Integer.valueOf(((Number) obj11).intValue()));
            }
            listI05 = CollectionsKt___CollectionsKt.i0(arrayList5);
        }
        msgFullKeywordSearchConfig.setMsgSubtypeList(listI05);
        return msgFullKeywordSearchConfig;
    }

    public static final MsgSearchOption convertToSearchOption(Map<String, ? extends Object> map) {
        List<MsgTypeEnum> listI0;
        List<Integer> listI02;
        List<String> listI03 = null;
        if (map == null) {
            return null;
        }
        MsgSearchOption msgSearchOption = new MsgSearchOption();
        Object obj = map.get(AnalyticsConfig.RTD_START_TIME);
        if (obj == null) {
            obj = 0L;
        }
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Number");
        msgSearchOption.setStartTime(((Number) obj).longValue());
        Object obj2 = map.get("endTime");
        if (obj2 == null) {
            obj2 = 0L;
        }
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Number");
        msgSearchOption.setEndTime(((Number) obj2).longValue());
        Object obj3 = map.get("limit");
        if (obj3 == null) {
            obj3 = 100;
        }
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.Number");
        msgSearchOption.setLimit(((Number) obj3).intValue());
        Object obj4 = map.get("order");
        if (obj4 == null) {
            obj4 = 0;
        }
        pn1.d(obj4, "null cannot be cast to non-null type kotlin.Number");
        msgSearchOption.setOrder(((Number) obj4).intValue() == 0 ? SearchOrderEnum.DESC : SearchOrderEnum.ASC);
        List list = (List) map.get("msgTypeList");
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(p.s(list2, 10));
            for (Object obj5 : list2) {
                pn1.d(obj5, "null cannot be cast to non-null type kotlin.String");
                arrayList.add(stringToMsgTypeEnum((String) obj5));
            }
            listI0 = CollectionsKt___CollectionsKt.i0(arrayList);
        } else {
            listI0 = null;
        }
        msgSearchOption.setMessageTypes(listI0);
        List list3 = (List) map.get("messageSubTypes");
        if (list3 != null) {
            List list4 = list3;
            ArrayList arrayList2 = new ArrayList(p.s(list4, 10));
            for (Object obj6 : list4) {
                pn1.d(obj6, "null cannot be cast to non-null type kotlin.Number");
                arrayList2.add(Integer.valueOf(((Number) obj6).intValue()));
            }
            listI02 = CollectionsKt___CollectionsKt.i0(arrayList2);
        } else {
            listI02 = null;
        }
        msgSearchOption.setMessageSubTypes(listI02);
        Object obj7 = map.get("allMessageTypes");
        if (obj7 == null) {
            obj7 = Boolean.FALSE;
        }
        pn1.d(obj7, "null cannot be cast to non-null type kotlin.Boolean");
        msgSearchOption.setAllMessageTypes(((Boolean) obj7).booleanValue());
        msgSearchOption.setSearchContent((String) map.get("searchContent"));
        List list5 = (List) map.get("fromIds");
        if (list5 != null) {
            List list6 = list5;
            ArrayList arrayList3 = new ArrayList(p.s(list6, 10));
            for (Object obj8 : list6) {
                pn1.d(obj8, "null cannot be cast to non-null type kotlin.String");
                arrayList3.add((String) obj8);
            }
            listI03 = CollectionsKt___CollectionsKt.i0(arrayList3);
        }
        msgSearchOption.setFromIds(listI03);
        Object obj9 = map.get("enableContentTransfer");
        if (obj9 == null) {
            obj9 = Boolean.TRUE;
        }
        pn1.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
        msgSearchOption.setEnableContentTransfer(((Boolean) obj9).booleanValue());
        return msgSearchOption;
    }

    public static final StatusBarNotificationConfig convertToStatusBarNotificationConfig(Map<String, ? extends Object> map) {
        if (map == null) {
            return null;
        }
        StatusBarNotificationConfig statusBarNotificationConfig = new StatusBarNotificationConfig();
        Object obj = map.get("ring");
        pn1.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
        statusBarNotificationConfig.ring = ((Boolean) obj).booleanValue();
        statusBarNotificationConfig.notificationSound = (String) map.get("notificationSound");
        Object obj2 = map.get("vibrate");
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        statusBarNotificationConfig.vibrate = ((Boolean) obj2).booleanValue();
        Object obj3 = map.get("ledARGB");
        if (obj3 == null) {
            obj3 = -1;
        }
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.Number");
        statusBarNotificationConfig.ledARGB = ((Number) obj3).intValue();
        Object obj4 = map.get("ledOnMs");
        if (obj4 == null) {
            obj4 = -1;
        }
        pn1.d(obj4, "null cannot be cast to non-null type kotlin.Number");
        statusBarNotificationConfig.ledOnMs = ((Number) obj4).intValue();
        Object obj5 = map.get("ledOffMs");
        if (obj5 == null) {
            obj5 = -1;
        }
        pn1.d(obj5, "null cannot be cast to non-null type kotlin.Number");
        statusBarNotificationConfig.ledOffMs = ((Number) obj5).intValue();
        Object obj6 = map.get("hideContent");
        pn1.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
        statusBarNotificationConfig.hideContent = ((Boolean) obj6).booleanValue();
        Object obj7 = map.get("downTimeToggle");
        pn1.d(obj7, "null cannot be cast to non-null type kotlin.Boolean");
        statusBarNotificationConfig.downTimeToggle = ((Boolean) obj7).booleanValue();
        Object obj8 = map.get("downTimeEnableNotification");
        pn1.d(obj8, "null cannot be cast to non-null type kotlin.Boolean");
        statusBarNotificationConfig.downTimeEnableNotification = ((Boolean) obj8).booleanValue();
        statusBarNotificationConfig.downTimeBegin = (String) map.get("downTimeBegin");
        statusBarNotificationConfig.downTimeEnd = (String) map.get("downTimeEnd");
        String str = (String) map.get("notificationEntranceClassName");
        if (str != null) {
            statusBarNotificationConfig.notificationEntrance = Class.forName(str).asSubclass(Activity.class);
        }
        Object obj9 = map.get("titleOnlyShowAppName");
        pn1.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
        statusBarNotificationConfig.titleOnlyShowAppName = ((Boolean) obj9).booleanValue();
        Object obj10 = map.get("notificationColor");
        if (obj10 == null) {
            obj10 = 0;
        }
        pn1.d(obj10, "null cannot be cast to non-null type kotlin.Number");
        statusBarNotificationConfig.notificationColor = ((Number) obj10).intValue();
        Object obj11 = map.get("showBadge");
        pn1.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
        statusBarNotificationConfig.showBadge = ((Boolean) obj11).booleanValue();
        statusBarNotificationConfig.customTitleWhenTeamNameEmpty = (String) map.get("customTitleWhenTeamNameEmpty");
        EnumTypeMappingRegistry enumTypeMappingRegistry = EnumTypeMappingRegistry.INSTANCE;
        Object obj12 = map.get("notificationFoldStyle");
        pn1.d(obj12, "null cannot be cast to non-null type kotlin.String");
        String str2 = (String) obj12;
        Map<?, Object> map2 = enumTypeMappingRegistry.getEnumTypeMappingRegistry().get(NotificationFoldStyle.class);
        pn1.d(map2, "null cannot be cast to non-null type kotlin.collections.Map<TYPE of com.netease.nimflutter.EnumTypeMappingRegistry.enumFromValue, V of com.netease.nimflutter.EnumTypeMappingRegistry.enumFromValue>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<?, Object> entry : map2.entrySet()) {
            if (pn1.a(entry.getValue(), str2)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        statusBarNotificationConfig.notificationFoldStyle = (NotificationFoldStyle) CollectionsKt___CollectionsKt.L(linkedHashMap.keySet());
        EnumTypeMappingRegistry enumTypeMappingRegistry2 = EnumTypeMappingRegistry.INSTANCE;
        Object obj13 = map.get("notificationExtraType");
        pn1.d(obj13, "null cannot be cast to non-null type kotlin.String");
        String str3 = (String) obj13;
        Map<?, Object> map3 = enumTypeMappingRegistry2.getEnumTypeMappingRegistry().get(NotificationExtraTypeEnum.class);
        pn1.d(map3, "null cannot be cast to non-null type kotlin.collections.Map<TYPE of com.netease.nimflutter.EnumTypeMappingRegistry.enumFromValue, V of com.netease.nimflutter.EnumTypeMappingRegistry.enumFromValue>");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<?, Object> entry2 : map3.entrySet()) {
            if (pn1.a(entry2.getValue(), str3)) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        statusBarNotificationConfig.notificationExtraType = (NotificationExtraTypeEnum) CollectionsKt___CollectionsKt.L(linkedHashMap2.keySet());
        return statusBarNotificationConfig;
    }

    public static final Map<String, Object> convertToTeamFieldEnumMap(Map<TeamFieldEnum, ?> map) {
        pn1.f(map, RemoteMessageConst.MessageBody.PARAM);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<TeamFieldEnum, ?> entry : map.entrySet()) {
            switch (WhenMappings.$EnumSwitchMapping$0[entry.getKey().ordinal()]) {
                case 1:
                    linkedHashMap.put("updatedName", (String) entry.getValue());
                    break;
                case 2:
                    linkedHashMap.put("updatedIcon", (String) entry.getValue());
                    break;
                case 3:
                    linkedHashMap.put("updatedIntroduce", (String) entry.getValue());
                    break;
                case 4:
                    linkedHashMap.put("updatedAnnouncement", (String) entry.getValue());
                    break;
                case 5:
                    linkedHashMap.put("updatedExtension", (String) entry.getValue());
                    break;
                case 6:
                    linkedHashMap.put("updatedServerExtension", (String) entry.getValue());
                    break;
                case 7:
                    Object value = entry.getValue();
                    linkedHashMap.put("updatedVerifyType", stringFromVerifyTypeEnumMap(value instanceof VerifyTypeEnum ? (VerifyTypeEnum) value : null));
                    break;
                case 8:
                    Object value2 = entry.getValue();
                    linkedHashMap.put("updatedInviteMode", stringFromTeamInviteModeEnumMap(value2 instanceof TeamInviteModeEnum ? (TeamInviteModeEnum) value2 : null));
                    break;
                case 9:
                    Object value3 = entry.getValue();
                    linkedHashMap.put("updatedBeInviteMode", stringFromTeamBeInviteModeEnumMap(value3 instanceof TeamBeInviteModeEnum ? (TeamBeInviteModeEnum) value3 : null));
                    break;
                case 10:
                    Object value4 = entry.getValue();
                    linkedHashMap.put("updatedUpdateMode", stringFromTeamUpdateModeEnumMap(value4 instanceof TeamUpdateModeEnum ? (TeamUpdateModeEnum) value4 : null));
                    break;
                case 11:
                    Object value5 = entry.getValue();
                    linkedHashMap.put("updatedExtensionUpdateMode", stringFromTeamExtensionUpdateModeEnumMap(value5 instanceof TeamExtensionUpdateModeEnum ? (TeamExtensionUpdateModeEnum) value5 : null));
                    break;
                case 12:
                    Object value6 = entry.getValue();
                    linkedHashMap.put("updatedAllMuteMode", stringFromTeamAllMuteModeEnumMap(value6 instanceof TeamAllMuteModeEnum ? (TeamAllMuteModeEnum) value6 : null));
                    break;
                case 13:
                    Object value7 = entry.getValue();
                    linkedHashMap.put("updatedMaxMemberCount", value7 instanceof Integer ? (Integer) value7 : null);
                    break;
            }
        }
        return linkedHashMap;
    }

    public static final String dartNameOfStatusCode(StatusCode statusCode) {
        pn1.f(statusCode, "status");
        switch (WhenMappings.$EnumSwitchMapping$1[statusCode.ordinal()]) {
            case 1:
                return "unLogin";
            case 2:
                return "netBroken";
            case 3:
                return "connecting";
            case 4:
                return "logging";
            case 5:
                return "loggedIn";
            case 6:
                return "kickOut";
            case 7:
                return "kickOutByOtherClient";
            case 8:
                return "forbidden";
            case 9:
                return "versionError";
            case 10:
                return "pwdError";
            default:
                return "unknown";
        }
    }

    public static final Map<AsymmetricType, String> getAsymmetricTypeMap() {
        return asymmetricTypeMap;
    }

    public static final Map<AttachStatusEnum, String> getAttachStatusEnumMap() {
        return attachStatusEnumMap;
    }

    public static final Map<ChannelStatus, String> getChannelStatusEnumTypeMap() {
        return channelStatusEnumTypeMap;
    }

    public static final Map<ChannelType, String> getChannelTypeEnumTypeMap() {
        return channelTypeEnumTypeMap;
    }

    public static final Map<Integer, String> getClientTypeEnumMap() {
        return clientTypeEnumMap;
    }

    public static final Map<Integer, String> getClientTypeV2EnumMap() {
        return clientTypeV2EnumMap;
    }

    public static final Map<InviteAckStatus, String> getInviteAckStatusMap() {
        return inviteAckStatusMap;
    }

    public static final Map<MsgDirectionEnum, String> getMsgDirectionEnumMap() {
        return msgDirectionEnumMap;
    }

    public static final Map<MsgStatusEnum, String> getMsgStatusEnumMap() {
        return msgStatusEnumMap;
    }

    public static final Map<MsgTypeEnum, String> getMsgTypeEnumMap() {
        return msgTypeEnumMap;
    }

    public static final Map<NimHandshakeType, String> getNimHandshakeTypeMap() {
        return nimHandshakeTypeMap;
    }

    public static final Map<String, String> getNimNosSceneKeyConstantMap() {
        return nimNosSceneKeyConstantMap;
    }

    public static final Map<RevokeType, String> getRevokeMessageTypeEnumMap() {
        return revokeMessageTypeEnumMap;
    }

    public static final Map<SessionTypeEnum, String> getSessionTypeEnumMap() {
        return sessionTypeEnumMap;
    }

    public static final Map<SignallingEventType, String> getSignallingEventTypeMap() {
        return signallingEventTypeMap;
    }

    public static final Map<SymmetryType, String> getSymmetryTypeMap() {
        return symmetryTypeMap;
    }

    public static final Map<SystemMessageStatus, String> getSystemMessageStatusEnumMap() {
        return systemMessageStatusEnumMap;
    }

    public static final Map<SystemMessageType, String> getSystemMessageTypeEnumMap() {
        return systemMessageTypeEnumMap;
    }

    public static final Map<TeamAllMuteModeEnum, String> getTeamAllMuteModeEnumMap() {
        return teamAllMuteModeEnumMap;
    }

    public static final Map<TeamBeInviteModeEnum, String> getTeamBeInviteModeEnumMap() {
        return teamBeInviteModeEnumMap;
    }

    public static final Map<TeamExtensionUpdateModeEnum, String> getTeamExtensionUpdateModeEnumMap() {
        return teamExtensionUpdateModeEnumMap;
    }

    public static final Map<TeamFieldEnum, String> getTeamFieldEnumTypeMap() {
        return teamFieldEnumTypeMap;
    }

    public static final Map<TeamInviteModeEnum, String> getTeamInviteModeEnumMap() {
        return teamInviteModeEnumMap;
    }

    public static final Map<TeamMemberType, String> getTeamMemberTypeMap() {
        return teamMemberTypeMap;
    }

    public static final Map<TeamMessageNotifyTypeEnum, String> getTeamMessageNotifyTypeEnumMap() {
        return teamMessageNotifyTypeEnumMap;
    }

    public static final Map<TeamTypeEnum, String> getTeamTypeEnumMap() {
        return teamTypeEnumMap;
    }

    public static final Map<TeamUpdateModeEnum, String> getTeamUpdateModeEnumMap() {
        return teamUpdateModeEnumMap;
    }

    public static final Map<VerifyTypeEnum, String> getVerifyTypeEnumMap() {
        return verifyTypeEnumMap;
    }

    public static final Map<IPVersion, String> getVersionOfIPMap() {
        return versionOfIPMap;
    }

    public static final String stringFromAttachStatusEnum(AttachStatusEnum attachStatusEnum) {
        Map<AttachStatusEnum, String> map = attachStatusEnumMap;
        String str = map.get(attachStatusEnum);
        return str == null ? map.get(AttachStatusEnum.def) : str;
    }

    public static final String stringFromChannelStatusEnum(ChannelStatus channelStatus) {
        Map<ChannelStatus, String> map = channelStatusEnumTypeMap;
        String str = map.get(channelStatus);
        return str == null ? map.get(ChannelStatus.NORMAL) : str;
    }

    public static final String stringFromChannelTypeEnum(ChannelType channelType) {
        Map<ChannelType, String> map = channelTypeEnumTypeMap;
        String str = map.get(channelType);
        return str == null ? map.get(ChannelType.CUSTOM) : str;
    }

    public static final String stringFromClientTypeEnum(Integer num) {
        Map<Integer, String> map = clientTypeEnumMap;
        String str = map.get(num);
        return str == null ? map.get(0) : str;
    }

    public static final String stringFromMsgDirectionEnum(MsgDirectionEnum msgDirectionEnum) {
        Map<MsgDirectionEnum, String> map = msgDirectionEnumMap;
        String str = map.get(msgDirectionEnum);
        return str == null ? map.get(MsgDirectionEnum.Out) : str;
    }

    public static final String stringFromMsgStatusEnum(MsgStatusEnum msgStatusEnum, Boolean bool) {
        if (pn1.a(bool, Boolean.TRUE) && msgStatusEnum == MsgStatusEnum.success) {
            Map<MsgStatusEnum, String> map = msgStatusEnumMap;
            String str = map.get(MsgStatusEnum.read);
            return str == null ? map.get(MsgStatusEnum.sending) : str;
        }
        Map<MsgStatusEnum, String> map2 = msgStatusEnumMap;
        String str2 = map2.get(msgStatusEnum);
        return str2 == null ? map2.get(MsgStatusEnum.sending) : str2;
    }

    public static final String stringFromMsgTypeEnum(MsgTypeEnum msgTypeEnum) {
        Map<MsgTypeEnum, String> map = msgTypeEnumMap;
        String str = map.get(msgTypeEnum);
        return str == null ? map.get(MsgTypeEnum.undef) : str;
    }

    public static final String stringFromNimNosSceneKeyConstant(String str) {
        Map<String, String> map = nimNosSceneKeyConstantMap;
        String str2 = map.get(str);
        return str2 == null ? map.get(NimNosSceneKeyConstant.NIM_DEFAULT_IM) : str2;
    }

    public static final String stringFromRevokeMessageType(RevokeType revokeType) {
        pn1.f(revokeType, "type");
        Map<RevokeType, String> map = revokeMessageTypeEnumMap;
        String str = map.get(revokeType);
        return str == null ? map.get(RevokeType.undefined) : str;
    }

    public static final String stringFromSessionTypeEnum(SessionTypeEnum sessionTypeEnum) {
        Map<SessionTypeEnum, String> map = sessionTypeEnumMap;
        String str = map.get(sessionTypeEnum);
        return str == null ? map.get(SessionTypeEnum.P2P) : str;
    }

    public static final String stringFromSignallingEventType(SignallingEventType signallingEventType) {
        Map<SignallingEventType, String> map = signallingEventTypeMap;
        String str = map.get(signallingEventType);
        return str == null ? map.get(SignallingEventType.UN_KNOW) : str;
    }

    public static final String stringFromSystemMessageStatus(SystemMessageStatus systemMessageStatus) {
        Map<SystemMessageStatus, String> map = systemMessageStatusEnumMap;
        String str = map.get(systemMessageStatus);
        return str == null ? map.get(SystemMessageStatus.init) : str;
    }

    public static final String stringFromSystemMessageType(SystemMessageType systemMessageType) {
        Map<SystemMessageType, String> map = systemMessageTypeEnumMap;
        String str = map.get(systemMessageType);
        return str == null ? map.get(SystemMessageType.undefined) : str;
    }

    public static final String stringFromTeamAllMuteModeEnumMap(TeamAllMuteModeEnum teamAllMuteModeEnum) {
        Map<TeamAllMuteModeEnum, String> map = teamAllMuteModeEnumMap;
        String str = map.get(teamAllMuteModeEnum);
        return str == null ? map.get(TeamAllMuteModeEnum.Cancel) : str;
    }

    public static final String stringFromTeamBeInviteModeEnumMap(TeamBeInviteModeEnum teamBeInviteModeEnum) {
        Map<TeamBeInviteModeEnum, String> map = teamBeInviteModeEnumMap;
        String str = map.get(teamBeInviteModeEnum);
        return str == null ? map.get(TeamBeInviteModeEnum.NeedAuth) : str;
    }

    public static final String stringFromTeamExtensionUpdateModeEnumMap(TeamExtensionUpdateModeEnum teamExtensionUpdateModeEnum) {
        Map<TeamExtensionUpdateModeEnum, String> map = teamExtensionUpdateModeEnumMap;
        String str = map.get(teamExtensionUpdateModeEnum);
        return str == null ? map.get(TeamExtensionUpdateModeEnum.Manager) : str;
    }

    public static final String stringFromTeamFieldEnumTypeMap(TeamFieldEnum teamFieldEnum) {
        Map<TeamFieldEnum, String> map = teamFieldEnumTypeMap;
        String str = map.get(teamFieldEnum);
        if (str != null) {
            return str;
        }
        String str2 = map.get(TeamFieldEnum.undefined);
        pn1.c(str2);
        return str2;
    }

    public static final String stringFromTeamInviteModeEnumMap(TeamInviteModeEnum teamInviteModeEnum) {
        Map<TeamInviteModeEnum, String> map = teamInviteModeEnumMap;
        String str = map.get(teamInviteModeEnum);
        return str == null ? map.get(TeamInviteModeEnum.Manager) : str;
    }

    public static final String stringFromTeamMemberTypeMapMap(TeamMemberType teamMemberType) {
        Map<TeamMemberType, String> map = teamMemberTypeMap;
        if (teamMemberType == null) {
            teamMemberType = TeamMemberType.Normal;
        }
        return map.get(teamMemberType);
    }

    public static final String stringFromTeamMessageNotifyTypMap(TeamMessageNotifyTypeEnum teamMessageNotifyTypeEnum) {
        Map<TeamMessageNotifyTypeEnum, String> map = teamMessageNotifyTypeEnumMap;
        String str = map.get(teamMessageNotifyTypeEnum);
        return str == null ? map.get(TeamMessageNotifyTypeEnum.All) : str;
    }

    public static final String stringFromTeamTypeEnumMap(TeamTypeEnum teamTypeEnum) {
        Map<TeamTypeEnum, String> map = teamTypeEnumMap;
        String str = map.get(teamTypeEnum);
        return str == null ? map.get(TeamTypeEnum.Normal) : str;
    }

    public static final String stringFromTeamUpdateModeEnumMap(TeamUpdateModeEnum teamUpdateModeEnum) {
        Map<TeamUpdateModeEnum, String> map = teamUpdateModeEnumMap;
        String str = map.get(teamUpdateModeEnum);
        return str == null ? map.get(TeamUpdateModeEnum.Manager) : str;
    }

    public static final String stringFromVerifyTypeEnumMap(VerifyTypeEnum verifyTypeEnum) {
        Map<VerifyTypeEnum, String> map = verifyTypeEnumMap;
        String str = map.get(verifyTypeEnum);
        return str == null ? map.get(VerifyTypeEnum.Free) : str;
    }

    public static final AsymmetricType stringToAsymmetricType(String str) {
        Map<AsymmetricType, String> map = asymmetricTypeMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<AsymmetricType, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        AsymmetricType asymmetricType = (AsymmetricType) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return asymmetricType == null ? AsymmetricType.RSA : asymmetricType;
    }

    public static final AttachStatusEnum stringToAttachStatusEnum(String str) {
        Map<AttachStatusEnum, String> map = attachStatusEnumMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<AttachStatusEnum, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        AttachStatusEnum attachStatusEnum = (AttachStatusEnum) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return attachStatusEnum == null ? AttachStatusEnum.def : attachStatusEnum;
    }

    public static final ChannelType stringToChannelTypeEnum(String str) {
        pn1.f(str, "type");
        Map<ChannelType, String> map = channelTypeEnumTypeMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<ChannelType, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ChannelType channelType = (ChannelType) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return channelType == null ? ChannelType.CUSTOM : channelType;
    }

    public static final int stringToClientTypeEnum(String str) {
        Map<Integer, String> map = clientTypeEnumMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Integer num = (Integer) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final IPVersion stringToIPVersion(String str) {
        Map<IPVersion, String> map = versionOfIPMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<IPVersion, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        IPVersion iPVersion = (IPVersion) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return iPVersion == null ? IPVersion.IPV4 : iPVersion;
    }

    public static final MsgDirectionEnum stringToMsgDirectionEnum(String str) {
        Map<MsgDirectionEnum, String> map = msgDirectionEnumMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<MsgDirectionEnum, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        MsgDirectionEnum msgDirectionEnum = (MsgDirectionEnum) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return msgDirectionEnum == null ? MsgDirectionEnum.Out : msgDirectionEnum;
    }

    public static final MsgStatusEnum stringToMsgStatusEnum(String str) {
        Map<MsgStatusEnum, String> map = msgStatusEnumMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<MsgStatusEnum, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        MsgStatusEnum msgStatusEnum = (MsgStatusEnum) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return msgStatusEnum == null ? MsgStatusEnum.sending : msgStatusEnum;
    }

    public static final MsgTypeEnum stringToMsgTypeEnum(String str) {
        Map<MsgTypeEnum, String> map = msgTypeEnumMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<MsgTypeEnum, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        MsgTypeEnum msgTypeEnum = (MsgTypeEnum) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return msgTypeEnum == null ? MsgTypeEnum.undef : msgTypeEnum;
    }

    public static final NimHandshakeType stringToNimHandshakeType(String str) {
        Map<NimHandshakeType, String> map = nimHandshakeTypeMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<NimHandshakeType, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        NimHandshakeType nimHandshakeType = (NimHandshakeType) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return nimHandshakeType == null ? NimHandshakeType.V1 : nimHandshakeType;
    }

    public static final String stringToNimNosSceneKeyConstant(String str) {
        Map<String, String> map = nimNosSceneKeyConstantMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        String str2 = (String) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return str2 == null ? NimNosSceneKeyConstant.NIM_DEFAULT_IM : str2;
    }

    public static final SessionTypeEnum stringToSessionTypeEnum(String str) {
        Map<SessionTypeEnum, String> map = sessionTypeEnumMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<SessionTypeEnum, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        SessionTypeEnum sessionTypeEnum = (SessionTypeEnum) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return sessionTypeEnum == null ? SessionTypeEnum.P2P : sessionTypeEnum;
    }

    public static final SymmetryType stringToSymmetryType(String str) {
        Map<SymmetryType, String> map = symmetryTypeMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<SymmetryType, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        SymmetryType symmetryType = (SymmetryType) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return symmetryType == null ? SymmetryType.RC4 : symmetryType;
    }

    public static final SystemMessageStatus stringToSystemMessageStatus(String str) {
        Map<SystemMessageStatus, String> map = systemMessageStatusEnumMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<SystemMessageStatus, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        SystemMessageStatus systemMessageStatus = (SystemMessageStatus) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return systemMessageStatus == null ? SystemMessageStatus.init : systemMessageStatus;
    }

    public static final SystemMessageType stringToSystemMessageType(String str) {
        Map<SystemMessageType, String> map = systemMessageTypeEnumMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<SystemMessageType, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        SystemMessageType systemMessageType = (SystemMessageType) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return systemMessageType == null ? SystemMessageType.undefined : systemMessageType;
    }

    public static final TeamAllMuteModeEnum stringToTeamAllMuteModeEnumMap(String str) {
        Map<TeamAllMuteModeEnum, String> map = teamAllMuteModeEnumMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<TeamAllMuteModeEnum, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        TeamAllMuteModeEnum teamAllMuteModeEnum = (TeamAllMuteModeEnum) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return teamAllMuteModeEnum == null ? TeamAllMuteModeEnum.Cancel : teamAllMuteModeEnum;
    }

    public static final TeamBeInviteModeEnum stringToTeamBeInviteModeEnumMap(String str) {
        Map<TeamBeInviteModeEnum, String> map = teamBeInviteModeEnumMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<TeamBeInviteModeEnum, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        TeamBeInviteModeEnum teamBeInviteModeEnum = (TeamBeInviteModeEnum) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return teamBeInviteModeEnum == null ? TeamBeInviteModeEnum.NeedAuth : teamBeInviteModeEnum;
    }

    public static final TeamExtensionUpdateModeEnum stringToTeamExtensionUpdateModeEnumMap(String str) {
        Map<TeamExtensionUpdateModeEnum, String> map = teamExtensionUpdateModeEnumMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<TeamExtensionUpdateModeEnum, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        TeamExtensionUpdateModeEnum teamExtensionUpdateModeEnum = (TeamExtensionUpdateModeEnum) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return teamExtensionUpdateModeEnum == null ? TeamExtensionUpdateModeEnum.Manager : teamExtensionUpdateModeEnum;
    }

    public static final TeamFieldEnum stringToTeamFieldEnumTypeMap(String str) {
        Map<TeamFieldEnum, String> map = teamFieldEnumTypeMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<TeamFieldEnum, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        TeamFieldEnum teamFieldEnum = (TeamFieldEnum) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return teamFieldEnum == null ? TeamFieldEnum.undefined : teamFieldEnum;
    }

    public static final TeamInviteModeEnum stringToTeamInviteModeEnumMap(String str) {
        Map<TeamInviteModeEnum, String> map = teamInviteModeEnumMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<TeamInviteModeEnum, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        TeamInviteModeEnum teamInviteModeEnum = (TeamInviteModeEnum) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return teamInviteModeEnum == null ? TeamInviteModeEnum.Manager : teamInviteModeEnum;
    }

    public static final TeamMemberType stringToTeamMemberTypeMapMap(String str) {
        Map<TeamMemberType, String> map = teamMemberTypeMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<TeamMemberType, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        TeamMemberType teamMemberType = (TeamMemberType) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return teamMemberType == null ? TeamMemberType.Normal : teamMemberType;
    }

    public static final TeamMessageNotifyTypeEnum stringToTeamMessageNotifyTypeEnumMap(String str) {
        Map<TeamMessageNotifyTypeEnum, String> map = teamMessageNotifyTypeEnumMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<TeamMessageNotifyTypeEnum, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        TeamMessageNotifyTypeEnum teamMessageNotifyTypeEnum = (TeamMessageNotifyTypeEnum) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return teamMessageNotifyTypeEnum == null ? TeamMessageNotifyTypeEnum.All : teamMessageNotifyTypeEnum;
    }

    public static final TeamTypeEnum stringToTeamTypeEnumMap(String str) {
        Map<TeamTypeEnum, String> map = teamTypeEnumMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<TeamTypeEnum, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        TeamTypeEnum teamTypeEnum = (TeamTypeEnum) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return teamTypeEnum == null ? TeamTypeEnum.Normal : teamTypeEnum;
    }

    public static final TeamUpdateModeEnum stringToTeamUpdateModeEnumMap(String str) {
        Map<TeamUpdateModeEnum, String> map = teamUpdateModeEnumMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<TeamUpdateModeEnum, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        TeamUpdateModeEnum teamUpdateModeEnum = (TeamUpdateModeEnum) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return teamUpdateModeEnum == null ? TeamUpdateModeEnum.Manager : teamUpdateModeEnum;
    }

    public static final VerifyTypeEnum stringToVerifyTypeEnumMap(String str) {
        Map<VerifyTypeEnum, String> map = verifyTypeEnumMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<VerifyTypeEnum, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        VerifyTypeEnum verifyTypeEnum = (VerifyTypeEnum) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return verifyTypeEnum == null ? VerifyTypeEnum.Free : verifyTypeEnum;
    }
}
