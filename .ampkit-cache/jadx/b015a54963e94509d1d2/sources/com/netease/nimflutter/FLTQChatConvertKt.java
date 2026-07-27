package com.netease.nimflutter;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelBlackWhiteOperateType;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelBlackWhiteType;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelMode;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelSearchSortEnum;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelSyncMode;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelType;
import com.netease.nimlib.sdk.qchat.enums.QChatInOutType;
import com.netease.nimlib.sdk.qchat.enums.QChatKickOutReason;
import com.netease.nimlib.sdk.qchat.enums.QChatMessageReferType;
import com.netease.nimlib.sdk.qchat.enums.QChatMessageSearchSortEnum;
import com.netease.nimlib.sdk.qchat.enums.QChatMultiSpotNotifyType;
import com.netease.nimlib.sdk.qchat.enums.QChatNotifyReason;
import com.netease.nimlib.sdk.qchat.enums.QChatQuickCommentOperateType;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleOption;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleResource;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleType;
import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeOperateType;
import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeType;
import com.netease.nimlib.sdk.qchat.enums.QChatSystemMessageToType;
import com.netease.nimlib.sdk.qchat.enums.QChatSystemNotificationType;
import com.netease.nimlib.sdk.qchat.enums.QChatVisitorMode;
import com.umeng.analytics.pro.bt;
import defpackage.k14;
import defpackage.pn1;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTQChatConvertKt {
    private static final Map<QChatChannelType, String> qChatChannelTypeMap = b0.k(k14.a(QChatChannelType.CustomChannel, "customChannel"), k14.a(QChatChannelType.RTCChannel, "RTCChannel"), k14.a(QChatChannelType.MessageChannel, "messageChannel"));
    private static final Map<QChatVisitorMode, String> qChatVisitorModeMap = b0.k(k14.a(QChatVisitorMode.VISIBLE, MapBundleKey.MapObjKey.OBJ_SL_VISI), k14.a(QChatVisitorMode.INVISIBLE, "invisible"), k14.a(QChatVisitorMode.FOLLOW, "follow"));
    private static final Map<QChatChannelMode, String> qChatChannelModeMap = b0.k(k14.a(QChatChannelMode.PRIVATE, "private"), k14.a(QChatChannelMode.PUBLIC, "public"));
    private static final Map<QChatChannelSyncMode, String> qQChatChannelSyncMode = b0.k(k14.a(QChatChannelSyncMode.NONE, "none"), k14.a(QChatChannelSyncMode.SYNC, "sync"));
    private static final Map<QChatSubscribeType, String> qChatSubscribeTypeMap = b0.k(k14.a(QChatSubscribeType.CHANNEL_MSG, "channelMsg"), k14.a(QChatSubscribeType.CHANNEL_MSG_TYPING, "channelMsgTyping"), k14.a(QChatSubscribeType.CHANNEL_MSG_UNREAD_COUNT, "channelMsgUnreadCount"), k14.a(QChatSubscribeType.SERVER_MSG, "serverMsg"), k14.a(QChatSubscribeType.CHANNEL_MSG_UNREAD_STATUS, "channelMsgUnreadStatus"));
    private static final Map<QChatSubscribeOperateType, String> qChatSubscribeOperateTypeMap = b0.k(k14.a(QChatSubscribeOperateType.SUB, "sub"), k14.a(QChatSubscribeOperateType.UN_SUB, "unSub"));
    private static final Map<QChatChannelSearchSortEnum, String> qChatChannelSearchSortEnumMap = b0.k(k14.a(QChatChannelSearchSortEnum.ReorderWeight, "ReorderWeight"), k14.a(QChatChannelSearchSortEnum.CreateTime, "CreateTime"));
    private static final Map<QChatNotifyReason, String> qChatNotifyReasonMap = b0.k(k14.a(QChatNotifyReason.notifyAll, "notifyAll"), k14.a(QChatNotifyReason.notifySubscribe, "notifySubscribe"));
    private static final Map<QChatSystemNotificationType, String> qChatSystemNotificationTypeMap = b0.k(k14.a(QChatSystemNotificationType.SERVER_MEMBER_INVITE, "server_member_invite"), k14.a(QChatSystemNotificationType.SERVER_MEMBER_INVITE_REJECT, "server_member_invite_reject"), k14.a(QChatSystemNotificationType.SERVER_MEMBER_APPLY, "server_member_apply"), k14.a(QChatSystemNotificationType.SERVER_MEMBER_APPLY_REJECT, "server_member_apply_reject"), k14.a(QChatSystemNotificationType.SERVER_CREATE, "server_create"), k14.a(QChatSystemNotificationType.SERVER_REMOVE, "server_remove"), k14.a(QChatSystemNotificationType.SERVER_UPDATE, "server_update"), k14.a(QChatSystemNotificationType.SERVER_MEMBER_INVITE_DONE, "server_member_invite_done"), k14.a(QChatSystemNotificationType.SERVER_MEMBER_INVITE_ACCEPT, "server_member_invite_accept"), k14.a(QChatSystemNotificationType.SERVER_MEMBER_APPLY_DONE, "server_member_apply_done"), k14.a(QChatSystemNotificationType.SERVER_MEMBER_APPLY_ACCEPT, "server_member_apply_accept"), k14.a(QChatSystemNotificationType.SERVER_MEMBER_KICK, "server_member_kick"), k14.a(QChatSystemNotificationType.SERVER_MEMBER_LEAVE, "server_member_leave"), k14.a(QChatSystemNotificationType.SERVER_MEMBER_UPDATE, "server_member_update"), k14.a(QChatSystemNotificationType.CHANNEL_CREATE, "channel_create"), k14.a(QChatSystemNotificationType.CHANNEL_REMOVE, "channel_remove"), k14.a(QChatSystemNotificationType.CHANNEL_UPDATE, "channel_update"), k14.a(QChatSystemNotificationType.CHANNEL_UPDATE_WHITE_BLACK_ROLE, "channel_update_white_black_role"), k14.a(QChatSystemNotificationType.CHANNEL_UPDATE_WHITE_BLACK_MEMBER, "channel_update_white_black_member"), k14.a(QChatSystemNotificationType.UPDATE_QUICK_COMMENT, "update_quick_comment"), k14.a(QChatSystemNotificationType.CHANNEL_CATEGORY_CREATE, "channelL_category_create"), k14.a(QChatSystemNotificationType.CHANNEL_CATEGORY_REMOVE, "channel_category_remove"), k14.a(QChatSystemNotificationType.CHANNEL_CATEGORY_UPDATE, "channel_category_update"), k14.a(QChatSystemNotificationType.CHANNEL_CATEGORY_UPDATE_WHITE_BLACK_ROLE, "channel_category_update_white_black_role"), k14.a(QChatSystemNotificationType.CHANNEL_CATEGORY_UPDATE_WHITE_BLACK_MEMBER, "channel_category_update_white_black_member"), k14.a(QChatSystemNotificationType.SERVER_ROLE_MEMBER_ADD, "server_role_member_add"), k14.a(QChatSystemNotificationType.SERVER_ROLE_MEMBER_DELETE, "server_role_member_delete"), k14.a(QChatSystemNotificationType.SERVER_ROLE_AUTH_UPDATE, "server_role_auth_update"), k14.a(QChatSystemNotificationType.CHANNEL_ROLE_AUTH_UPDATE, "channel_role_auth_update"), k14.a(QChatSystemNotificationType.MEMBER_ROLE_AUTH_UPDATE, "member_role_auth_update"), k14.a(QChatSystemNotificationType.CHANNEL_VISIBILITY_UPDATE, "channel_visibility_update"), k14.a(QChatSystemNotificationType.SERVER_ENTER_LEAVE, "server_enter_leave"), k14.a(QChatSystemNotificationType.SERVER_MEMBER_JOIN_BY_INVITE_CODE, "server_member_join_by_invite_code"), k14.a(QChatSystemNotificationType.CUSTOM, "custom"), k14.a(QChatSystemNotificationType.MY_MEMBER_INFO_UPDATED, "my_member_info_update"));
    private static final Map<QChatSystemMessageToType, String> qChatSystemMessageToTypeEnumMap = b0.k(k14.a(QChatSystemMessageToType.SERVER, "server"), k14.a(QChatSystemMessageToType.CHANNEL, "channel"), k14.a(QChatSystemMessageToType.SERVER_ACCIDS, "server_accids"), k14.a(QChatSystemMessageToType.CHANNEL_ACCIDS, "channel_accids"), k14.a(QChatSystemMessageToType.ACCIDS, "accids"));
    private static final Map<QChatMultiSpotNotifyType, String> qchatMultiSpotNotifyTypeMap = b0.k(k14.a(QChatMultiSpotNotifyType.QCHAT_IN, "qchat_in"), k14.a(QChatMultiSpotNotifyType.QCHAT_OUT, "qchat_out"));
    private static final Map<QChatKickOutReason, String> qChatKickOutReasonMap = b0.k(k14.a(QChatKickOutReason.KICK_BY_SAME_PLATFORM, "kick_by_same_platform"), k14.a(QChatKickOutReason.KICK_BY_SERVER, "kick_by_server"), k14.a(QChatKickOutReason.KICK_BY_OTHER_PLATFORM, "kick_by_other_platform"), k14.a(QChatKickOutReason.UNKNOWN, "unknown"));
    private static final Map<QChatChannelBlackWhiteType, String> qChatChannelBlackWhiteTypeMap = b0.k(k14.a(QChatChannelBlackWhiteType.WHITE, "white"), k14.a(QChatChannelBlackWhiteType.BLACK, "black"));
    private static final Map<QChatChannelBlackWhiteOperateType, String> qChatChannelBlackWhiteOperateTypeMap = b0.k(k14.a(QChatChannelBlackWhiteOperateType.ADD, "add"), k14.a(QChatChannelBlackWhiteOperateType.REMOVE, "remove"));
    private static final Map<QChatQuickCommentOperateType, String> qChatQuickCommentOperateTypeMap = b0.k(k14.a(QChatQuickCommentOperateType.ADD, "add"), k14.a(QChatQuickCommentOperateType.REMOVE, "remove"));
    private static final Map<QChatRoleResource, String> qChatRoleResourceMap = b0.k(k14.a(QChatRoleResource.MANAGE_SERVER, "manageServer"), k14.a(QChatRoleResource.MANAGE_CHANNEL, "manageChannel"), k14.a(QChatRoleResource.MANAGE_ROLE, "manageRole"), k14.a(QChatRoleResource.SEND_MSG, "sendMsg"), k14.a(QChatRoleResource.ACCOUNT_INFO_SELF, "accountInfoSelf"), k14.a(QChatRoleResource.INVITE_SERVER, "inviteServer"), k14.a(QChatRoleResource.KICK_SERVER, "kickServer"), k14.a(QChatRoleResource.ACCOUNT_INFO_OTHER, "accountInfoOther"), k14.a(QChatRoleResource.RECALL_MSG, "recallMsg"), k14.a(QChatRoleResource.DELETE_MSG, "deleteMsg"), k14.a(QChatRoleResource.REMIND_OTHER, "remindOther"), k14.a(QChatRoleResource.REMIND_EVERYONE, "remindEveryone"), k14.a(QChatRoleResource.MANAGE_BLACK_WHITE_LIST, "manageBlackWhiteList"), k14.a(QChatRoleResource.BAN_SERVER_MEMBER, "banServerMember"), k14.a(QChatRoleResource.RTC_CHANNEL_CONNECT, "rtcChannelConnect"), k14.a(QChatRoleResource.RTC_CHANNEL_DISCONNECT_OTHER, "rtcChannelDisconnectOther"), k14.a(QChatRoleResource.RTC_CHANNEL_OPEN_MICROPHONE, "rtcChannelOpenMicrophone"), k14.a(QChatRoleResource.RTC_CHANNEL_OPEN_CAMERA, "rtcChannelOpenCamera"), k14.a(QChatRoleResource.RTC_CHANNEL_OPEN_CLOSE_OTHER_MICROPHONE, "rtcChannelOpenCloseOtherMicrophone"), k14.a(QChatRoleResource.RTC_CHANNEL_OPEN_CLOSE_OTHER_CAMERA, "rtcChannelOpenCloseOtherCamera"), k14.a(QChatRoleResource.RTC_CHANNEL_OPEN_CLOSE_EVERYONE_MICROPHONE, "rtcChannelOpenCloseEveryoneMicrophone"), k14.a(QChatRoleResource.RTC_CHANNEL_OPEN_CLOSE_EVERYONE_CAMERA, "rtcChannelOpenCloseEveryoneCamera"), k14.a(QChatRoleResource.RTC_CHANNEL_OPEN_SCREEN_SHARE, "rtcChannelOpenScreenShare"), k14.a(QChatRoleResource.RTC_CHANNEL_CLOSE_OTHER_SCREEN_SHARE, "rtcChannelCloseOtherScreenShare"), k14.a(QChatRoleResource.SERVER_APPLY_HANDLE, "serverApplyHandle"), k14.a(QChatRoleResource.INVITE_APPLY_HISTORY_QUERY, "inviteApplyHistoryQuery"), k14.a(QChatRoleResource.MENTIONED_ROLE, "mentionedRole"));
    private static final Map<QChatRoleOption, String> qChatRoleOptionMap = b0.k(k14.a(QChatRoleOption.ALLOW, "allow"), k14.a(QChatRoleOption.DENY, "deny"), k14.a(QChatRoleOption.INHERIT, "inherit"));
    private static final Map<QChatInOutType, String> qChatInOutTypeMap = b0.k(k14.a(QChatInOutType.OUT, "out"), k14.a(QChatInOutType.IN, bt.as));
    private static final Map<QChatRoleType, String> qChatRoleTypeMap = b0.k(k14.a(QChatRoleType.EVERYONE, "everyone"), k14.a(QChatRoleType.CUSTOM, "custom"));
    private static final Map<QChatMessageReferType, String> qChatMessageReferTypeMap = b0.k(k14.a(QChatMessageReferType.ALL, "all"), k14.a(QChatMessageReferType.REPLAY, "replay"), k14.a(QChatMessageReferType.THREAD, "thread"));
    private static final Map<QChatMessageSearchSortEnum, String> qQChatMessageSearchSortEnum = a0.f(k14.a(QChatMessageSearchSortEnum.CreateTime, "createTime"));

    public static final Map<QChatChannelBlackWhiteOperateType, String> getQChatChannelBlackWhiteOperateTypeMap() {
        return qChatChannelBlackWhiteOperateTypeMap;
    }

    public static final Map<QChatChannelBlackWhiteType, String> getQChatChannelBlackWhiteTypeMap() {
        return qChatChannelBlackWhiteTypeMap;
    }

    public static final Map<QChatChannelMode, String> getQChatChannelModeMap() {
        return qChatChannelModeMap;
    }

    public static final Map<QChatChannelSearchSortEnum, String> getQChatChannelSearchSortEnumMap() {
        return qChatChannelSearchSortEnumMap;
    }

    public static final Map<QChatChannelType, String> getQChatChannelTypeMap() {
        return qChatChannelTypeMap;
    }

    public static final Map<QChatInOutType, String> getQChatInOutTypeMap() {
        return qChatInOutTypeMap;
    }

    public static final Map<QChatKickOutReason, String> getQChatKickOutReasonMap() {
        return qChatKickOutReasonMap;
    }

    public static final Map<QChatMessageReferType, String> getQChatMessageReferTypeMap() {
        return qChatMessageReferTypeMap;
    }

    public static final Map<QChatNotifyReason, String> getQChatNotifyReasonMap() {
        return qChatNotifyReasonMap;
    }

    public static final Map<QChatQuickCommentOperateType, String> getQChatQuickCommentOperateTypeMap() {
        return qChatQuickCommentOperateTypeMap;
    }

    public static final Map<QChatRoleOption, String> getQChatRoleOptionMap() {
        return qChatRoleOptionMap;
    }

    public static final Map<QChatRoleResource, String> getQChatRoleResourceMap() {
        return qChatRoleResourceMap;
    }

    public static final Map<QChatRoleType, String> getQChatRoleTypeMap() {
        return qChatRoleTypeMap;
    }

    public static final Map<QChatSubscribeOperateType, String> getQChatSubscribeOperateTypeMap() {
        return qChatSubscribeOperateTypeMap;
    }

    public static final Map<QChatSubscribeType, String> getQChatSubscribeTypeMap() {
        return qChatSubscribeTypeMap;
    }

    public static final Map<QChatSystemMessageToType, String> getQChatSystemMessageToTypeEnumMap() {
        return qChatSystemMessageToTypeEnumMap;
    }

    public static final Map<QChatSystemNotificationType, String> getQChatSystemNotificationTypeMap() {
        return qChatSystemNotificationTypeMap;
    }

    public static final Map<QChatVisitorMode, String> getQChatVisitorModeMap() {
        return qChatVisitorModeMap;
    }

    public static final Map<QChatChannelSyncMode, String> getQQChatChannelSyncMode() {
        return qQChatChannelSyncMode;
    }

    public static final Map<QChatMessageSearchSortEnum, String> getQQChatMessageSearchSortEnum() {
        return qQChatMessageSearchSortEnum;
    }

    public static final Map<QChatMultiSpotNotifyType, String> getQchatMultiSpotNotifyTypeMap() {
        return qchatMultiSpotNotifyTypeMap;
    }

    public static final String stringFromQChatChannelBlackWhiteOperateType(QChatChannelBlackWhiteOperateType qChatChannelBlackWhiteOperateType) {
        return qChatChannelBlackWhiteOperateTypeMap.get(qChatChannelBlackWhiteOperateType);
    }

    public static final String stringFromQChatChannelBlackWhiteType(QChatChannelBlackWhiteType qChatChannelBlackWhiteType) {
        return qChatChannelBlackWhiteTypeMap.get(qChatChannelBlackWhiteType);
    }

    public static final String stringFromQChatChannelMode(QChatChannelMode qChatChannelMode) {
        return qChatChannelModeMap.get(qChatChannelMode);
    }

    public static final String stringFromQChatChannelSyncMode(QChatChannelSyncMode qChatChannelSyncMode) {
        return qQChatChannelSyncMode.get(qChatChannelSyncMode);
    }

    public static final String stringFromQChatChannelType(QChatChannelType qChatChannelType) {
        Map<QChatChannelType, String> map = qChatChannelTypeMap;
        String str = map.get(qChatChannelType);
        return str == null ? map.get(QChatChannelType.MessageChannel) : str;
    }

    public static final String stringFromQChatInOutType(QChatInOutType qChatInOutType) {
        return qChatInOutTypeMap.get(qChatInOutType);
    }

    public static final String stringFromQChatKickOutReason(QChatKickOutReason qChatKickOutReason) {
        return qChatKickOutReasonMap.get(qChatKickOutReason);
    }

    public static final String stringFromQChatMessageReferType(QChatMessageReferType qChatMessageReferType) {
        Map<QChatMessageReferType, String> map = qChatMessageReferTypeMap;
        String str = map.get(qChatMessageReferType);
        return str == null ? map.get(QChatMessageReferType.ALL) : str;
    }

    public static final String stringFromQChatMultiSpotNotifyType(QChatMultiSpotNotifyType qChatMultiSpotNotifyType) {
        return qchatMultiSpotNotifyTypeMap.get(qChatMultiSpotNotifyType);
    }

    public static final String stringFromQChatNotifyReason(QChatNotifyReason qChatNotifyReason) {
        return qChatNotifyReasonMap.get(qChatNotifyReason);
    }

    public static final String stringFromQChatQuickCommentOperateType(QChatQuickCommentOperateType qChatQuickCommentOperateType) {
        return qChatQuickCommentOperateTypeMap.get(qChatQuickCommentOperateType);
    }

    public static final String stringFromQChatRoleOption(QChatRoleOption qChatRoleOption) {
        return qChatRoleOptionMap.get(qChatRoleOption);
    }

    public static final String stringFromQChatRoleResource(QChatRoleResource qChatRoleResource) {
        return qChatRoleResourceMap.get(qChatRoleResource);
    }

    public static final String stringFromQChatRoleType(QChatRoleType qChatRoleType) {
        Map<QChatRoleType, String> map = qChatRoleTypeMap;
        String str = map.get(qChatRoleType);
        return str == null ? map.get(QChatRoleType.EVERYONE) : str;
    }

    public static final String stringFromQChatSubscribeOperateType(QChatSubscribeOperateType qChatSubscribeOperateType) {
        return qChatSubscribeOperateTypeMap.get(qChatSubscribeOperateType);
    }

    public static final String stringFromQChatSubscribeType(QChatSubscribeType qChatSubscribeType) {
        return qChatSubscribeTypeMap.get(qChatSubscribeType);
    }

    public static final String stringFromQChatSystemMessageToType(QChatSystemMessageToType qChatSystemMessageToType) {
        return qChatSystemMessageToTypeEnumMap.get(qChatSystemMessageToType);
    }

    public static final String stringFromQChatSystemNotificationType(QChatSystemNotificationType qChatSystemNotificationType) {
        return qChatSystemNotificationTypeMap.get(qChatSystemNotificationType);
    }

    public static final String stringFromQChatVisitorMode(QChatVisitorMode qChatVisitorMode) {
        return qChatVisitorModeMap.get(qChatVisitorMode);
    }

    public static final QChatChannelBlackWhiteOperateType stringToQChatChannelBlackWhiteOperateType(String str) {
        Map<QChatChannelBlackWhiteOperateType, String> map = qChatChannelBlackWhiteOperateTypeMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<QChatChannelBlackWhiteOperateType, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return (QChatChannelBlackWhiteOperateType) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
    }

    public static final QChatChannelBlackWhiteType stringToQChatChannelBlackWhiteType(String str) {
        Map<QChatChannelBlackWhiteType, String> map = qChatChannelBlackWhiteTypeMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<QChatChannelBlackWhiteType, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return (QChatChannelBlackWhiteType) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
    }

    public static final QChatChannelMode stringToQChatChannelMode(String str) {
        Map<QChatChannelMode, String> map = qChatChannelModeMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<QChatChannelMode, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return (QChatChannelMode) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
    }

    public static final QChatChannelSearchSortEnum stringToQChatChannelSearchSortEnum(String str) {
        Map<QChatChannelSearchSortEnum, String> map = qChatChannelSearchSortEnumMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<QChatChannelSearchSortEnum, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return (QChatChannelSearchSortEnum) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
    }

    public static final QChatChannelSyncMode stringToQChatChannelSyncMode(String str) {
        Map<QChatChannelSyncMode, String> map = qQChatChannelSyncMode;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<QChatChannelSyncMode, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return (QChatChannelSyncMode) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
    }

    public static final QChatChannelType stringToQChatChannelType(String str) {
        pn1.f(str, "type");
        Map<QChatChannelType, String> map = qChatChannelTypeMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<QChatChannelType, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        QChatChannelType qChatChannelType = (QChatChannelType) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return qChatChannelType == null ? QChatChannelType.MessageChannel : qChatChannelType;
    }

    public static final QChatMessageReferType stringToQChatMessageReferType(String str) {
        pn1.f(str, "type");
        Map<QChatMessageReferType, String> map = qChatMessageReferTypeMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<QChatMessageReferType, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        QChatMessageReferType qChatMessageReferType = (QChatMessageReferType) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return qChatMessageReferType == null ? QChatMessageReferType.ALL : qChatMessageReferType;
    }

    public static final QChatMessageSearchSortEnum stringToQChatMessageSearchSortEnum(String str) {
        Map<QChatMessageSearchSortEnum, String> map = qQChatMessageSearchSortEnum;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<QChatMessageSearchSortEnum, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return (QChatMessageSearchSortEnum) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
    }

    public static final QChatRoleOption stringToQChatRoleOption(String str) {
        pn1.f(str, "type");
        Map<QChatRoleOption, String> map = qChatRoleOptionMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<QChatRoleOption, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        QChatRoleOption qChatRoleOption = (QChatRoleOption) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return qChatRoleOption == null ? QChatRoleOption.ALLOW : qChatRoleOption;
    }

    public static final QChatRoleResource stringToQChatRoleResource(String str) {
        pn1.f(str, "type");
        Map<QChatRoleResource, String> map = qChatRoleResourceMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<QChatRoleResource, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Object objL = CollectionsKt___CollectionsKt.L(linkedHashMap.keySet());
        pn1.e(objL, "qChatRoleResourceMap.fil…it == type }.keys.first()");
        return (QChatRoleResource) objL;
    }

    public static final QChatRoleType stringToQChatRoleType(String str) {
        pn1.f(str, "type");
        Map<QChatRoleType, String> map = qChatRoleTypeMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<QChatRoleType, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        QChatRoleType qChatRoleType = (QChatRoleType) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
        return qChatRoleType == null ? QChatRoleType.EVERYONE : qChatRoleType;
    }

    public static final QChatSubscribeOperateType stringToQChatSubscribeOperateType(String str) {
        Map<QChatSubscribeOperateType, String> map = qChatSubscribeOperateTypeMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<QChatSubscribeOperateType, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return (QChatSubscribeOperateType) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
    }

    public static final QChatSubscribeType stringToQChatSubscribeType(String str) {
        Map<QChatSubscribeType, String> map = qChatSubscribeTypeMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<QChatSubscribeType, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return (QChatSubscribeType) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
    }

    public static final QChatSystemMessageToType stringToQChatSystemMessageToType(String str) {
        Map<QChatSystemMessageToType, String> map = qChatSystemMessageToTypeEnumMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<QChatSystemMessageToType, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return (QChatSystemMessageToType) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
    }

    public static final QChatSystemNotificationType stringToQChatSystemNotificationType(String str) {
        Map<QChatSystemNotificationType, String> map = qChatSystemNotificationTypeMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<QChatSystemNotificationType, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return (QChatSystemNotificationType) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
    }

    public static final QChatVisitorMode stringToQChatVisitorMode(String str) {
        Map<QChatVisitorMode, String> map = qChatVisitorModeMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<QChatVisitorMode, String> entry : map.entrySet()) {
            if (pn1.a(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return (QChatVisitorMode) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
    }
}
