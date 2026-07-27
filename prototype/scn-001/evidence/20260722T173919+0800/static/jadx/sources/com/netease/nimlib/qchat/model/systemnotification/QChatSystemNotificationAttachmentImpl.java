package com.netease.nimlib.qchat.model.systemnotification;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.c;
import com.netease.nimlib.log.b;
import com.netease.nimlib.log.c.b.a;
import com.netease.nimlib.o.f;
import com.netease.nimlib.qchat.d;
import com.netease.nimlib.qchat.e;
import com.netease.nimlib.qchat.model.QChatSystemNotificationImpl;
import com.netease.nimlib.qchat.model.g;
import com.netease.nimlib.qchat.model.v;
import com.netease.nimlib.qchat.model.x;
import com.netease.nimlib.qchat.model.y;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelBlackWhiteOperateType;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelBlackWhiteType;
import com.netease.nimlib.sdk.qchat.enums.QChatInOutType;
import com.netease.nimlib.sdk.qchat.enums.QChatQuickCommentOperateType;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleOption;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleResource;
import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeOperateType;
import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeType;
import com.netease.nimlib.sdk.qchat.enums.QChatSystemNotificationType;
import com.netease.nimlib.sdk.qchat.model.QChatChannel;
import com.netease.nimlib.sdk.qchat.model.QChatChannelCategory;
import com.netease.nimlib.sdk.qchat.model.QChatChannelIdInfo;
import com.netease.nimlib.sdk.qchat.model.QChatQuickComment;
import com.netease.nimlib.sdk.qchat.model.QChatServer;
import com.netease.nimlib.sdk.qchat.model.QChatServerMember;
import com.netease.nimlib.sdk.qchat.model.QChatUpdatedMyMemberInfoImpl;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatAddServerRoleMembersAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatApplyJoinServerMemberAcceptAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatApplyJoinServerMemberAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatApplyJoinServerMemberDoneAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatCreateChannelCategoryAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatCreateChannelNotificationAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatCreateServerAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatDeleteChannelCategoryAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatDeleteChannelNotificationAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatDeleteServerRoleMembersAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatInviteServerMemberAcceptAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatInviteServerMemberAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatInviteServerMembersDoneAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatJoinServerByInviteCodeAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatKickServerMembersDoneAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatLeaveServerAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatMyMemberInfoUpdatedAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatQuickCommentAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatRejectApplyServerMemberAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatRejectInviteServerMemberAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatRemoveServerAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatServerEnterLeaveAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatSystemNotificationAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelBlackWhiteMemberAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelBlackWhiteRoleAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelCategoryAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelCategoryBlackWhiteMemberAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelCategoryBlackWhiteRoleAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelNotificationAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelRoleAuthsAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelVisibilityAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateMemberRoleAuthsAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateServerAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateServerMemberAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateServerRoleAuthsAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateVisitorChannelVisibilityAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdatedMyMemberInfo;
import com.qq.e.comm.managers.setting.GlobalSetting;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class QChatSystemNotificationAttachmentImpl implements QChatAddServerRoleMembersAttachment, QChatApplyJoinServerMemberAcceptAttachment, QChatApplyJoinServerMemberAttachment, QChatApplyJoinServerMemberDoneAttachment, QChatCreateChannelCategoryAttachment, QChatCreateChannelNotificationAttachment, QChatCreateServerAttachment, QChatDeleteChannelCategoryAttachment, QChatDeleteChannelNotificationAttachment, QChatDeleteServerRoleMembersAttachment, QChatInviteServerMemberAcceptAttachment, QChatInviteServerMemberAttachment, QChatInviteServerMembersDoneAttachment, QChatJoinServerByInviteCodeAttachment, QChatKickServerMembersDoneAttachment, QChatLeaveServerAttachment, QChatMyMemberInfoUpdatedAttachment, QChatQuickCommentAttachment, QChatRejectApplyServerMemberAttachment, QChatRejectInviteServerMemberAttachment, QChatRemoveServerAttachment, QChatServerEnterLeaveAttachment, QChatSystemNotificationAttachment, QChatUpdateChannelBlackWhiteMemberAttachment, QChatUpdateChannelBlackWhiteRoleAttachment, QChatUpdateChannelCategoryAttachment, QChatUpdateChannelCategoryBlackWhiteMemberAttachment, QChatUpdateChannelCategoryBlackWhiteRoleAttachment, QChatUpdateChannelNotificationAttachment, QChatUpdateChannelRoleAuthsAttachment, QChatUpdateChannelVisibilityAttachment, QChatUpdateMemberRoleAuthsAttachment, QChatUpdateServerAttachment, QChatUpdateServerMemberAttachment, QChatUpdateServerRoleAuthsAttachment, QChatUpdateVisitorChannelVisibilityAttachment {
    private static final String TAG = "QChatSystemNotificationAttachmentImpl";
    private QChatChannel channel;
    private QChatChannelBlackWhiteOperateType channelBlackWhiteOperateType;
    private QChatChannelBlackWhiteType channelBlackWhiteType;
    private QChatChannelCategory channelCategory;
    private Long channelCategoryId;
    private Long channelId;
    private String id;
    private List<String> ids;
    private QChatInOutType inOutType;
    private String inviteCode;
    private String notify;
    private Long parentRoleId;
    private QChatQuickComment quickComment;
    private Long requestId;
    private Long roleId;
    private QChatServer server;
    private Long serverId;
    private QChatServerMember serverMember;
    private List<String> toAccids;
    private Map<QChatRoleResource, QChatRoleOption> updateAuths;
    private ArrayList<QChatUpdatedMyMemberInfo> updatedInfos;

    private static void parseMyMemberInfoUpdatedAttachment(JSONObject jSONObject, QChatSystemNotificationAttachmentImpl qChatSystemNotificationAttachmentImpl) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("reuseServers");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(Constants.KEY_USER_ID);
        if (jSONArrayOptJSONArray == null || jSONObjectOptJSONObject == null) {
            a.e(TAG, "failed to find reuseServers or userInfo from " + jSONObject);
            return;
        }
        String strOptString = jSONObjectOptJSONObject.has("name") ? jSONObjectOptJSONObject.optString("name") : null;
        String strOptString2 = jSONObjectOptJSONObject.has(RemoteMessageConst.Notification.ICON) ? jSONObjectOptJSONObject.optString(RemoteMessageConst.Notification.ICON) : null;
        int length = jSONArrayOptJSONArray.length();
        ArrayList<QChatUpdatedMyMemberInfo> arrayList = new ArrayList<>(length);
        for (int i = 0; i < length; i++) {
            try {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                if (jSONObject2 != null && jSONObject2.has("serverId") && jSONObject2.has("bits")) {
                    String strOptString3 = jSONObject2.optString("serverId");
                    String strOptString4 = jSONObject2.optString("bits");
                    long j = Long.parseLong(strOptString3);
                    int i2 = Integer.parseInt(strOptString4);
                    if (j > 0 && i2 > 0) {
                        boolean z = (i2 & 1) == 1;
                        boolean z2 = (i2 & 2) == 2;
                        boolean z3 = strOptString != null && z;
                        boolean z4 = strOptString2 != null && z2;
                        arrayList.add(new QChatUpdatedMyMemberInfoImpl(j, z3 ? strOptString : null, z3, z4 ? strOptString2 : null, z4));
                    }
                }
            } catch (Throwable th) {
                a.f(TAG, String.format("parse servers %s with exception, %s", jSONObject, th));
            }
        }
        qChatSystemNotificationAttachmentImpl.setUpdatedInfos(arrayList);
    }

    public static void parseQChatSystemNotificationAttachment(QChatSystemNotificationImpl qChatSystemNotificationImpl) {
        QChatSystemNotificationType type = qChatSystemNotificationImpl.getType();
        if (type == null || type.getValue() >= QChatSystemNotificationType.CUSTOM.getValue()) {
            return;
        }
        QChatSystemNotificationAttachmentImpl qChatSystemNotificationAttachmentImpl = new QChatSystemNotificationAttachmentImpl();
        qChatSystemNotificationImpl.setAttachment(qChatSystemNotificationAttachmentImpl);
        if (type == QChatSystemNotificationType.SERVER_REMOVE) {
            long serverId = qChatSystemNotificationImpl.getServerId();
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(serverId));
            b.h("auto remove server cache，serverId = " + serverId);
            d.a().a(Long.valueOf(serverId));
            d.a().b(Long.valueOf(serverId));
            d.a().a((List<Long>) f.a(Long.valueOf(serverId)));
            d.a().b(serverId);
            d.a().c((List<Long>) arrayList, true);
            d.a().c(arrayList);
            d.a().d(arrayList);
        } else if (type == QChatSystemNotificationType.CHANNEL_REMOVE) {
            long channelId = qChatSystemNotificationImpl.getChannelId();
            long serverId2 = qChatSystemNotificationImpl.getServerId();
            b.h("auto remove channel cache，serverId = " + serverId2 + "，channelId = " + channelId);
            QChatChannelIdInfo qChatChannelIdInfo = new QChatChannelIdInfo(serverId2, channelId);
            d.a().a(qChatChannelIdInfo);
            d.a().b(qChatChannelIdInfo);
        }
        try {
            JSONObject jSONObject = new JSONObject(qChatSystemNotificationImpl.getAttach());
            Object objOpt = jSONObject.opt("serverInfo");
            if (objOpt instanceof JSONObject) {
                qChatSystemNotificationAttachmentImpl.setServer(x.a((JSONObject) objOpt));
            }
            Object objOpt2 = jSONObject.opt("channelInfo");
            if (objOpt2 instanceof JSONObject) {
                qChatSystemNotificationAttachmentImpl.setChannel(g.a((JSONObject) objOpt2));
            }
            Object objOpt3 = jSONObject.opt("serverMember");
            if (objOpt3 instanceof JSONObject) {
                qChatSystemNotificationAttachmentImpl.setServerMember(y.a((JSONObject) objOpt3));
            }
            Object objOpt4 = jSONObject.opt("serverIdentifyInfo");
            if (objOpt4 instanceof JSONObject) {
                JSONObject jSONObject2 = (JSONObject) objOpt4;
                String strValueOf = String.valueOf(1);
                if (jSONObject2.has(strValueOf)) {
                    qChatSystemNotificationAttachmentImpl.setServerId(Long.valueOf(jSONObject2.optLong(strValueOf)));
                }
                String strValueOf2 = String.valueOf(2);
                if (jSONObject2.has(strValueOf2)) {
                    qChatSystemNotificationAttachmentImpl.setRoleId(Long.valueOf(jSONObject2.optLong(strValueOf2)));
                }
            }
            ArrayList arrayList2 = new ArrayList();
            String strOptString = jSONObject.optString("addAccids");
            if (!TextUtils.isEmpty(strOptString)) {
                try {
                    JSONArray jSONArray = new JSONArray(strOptString);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        arrayList2.add(jSONArray.getString(i));
                    }
                } catch (Exception unused) {
                    arrayList2.add(strOptString);
                }
                qChatSystemNotificationAttachmentImpl.setIds(arrayList2);
            }
            ArrayList arrayList3 = new ArrayList();
            String strOptString2 = jSONObject.optString("deleteAccids");
            if (!TextUtils.isEmpty(strOptString2)) {
                try {
                    JSONArray jSONArray2 = new JSONArray(strOptString2);
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        arrayList3.add(jSONArray2.getString(i2));
                    }
                } catch (Exception unused2) {
                    arrayList3.add(strOptString2);
                }
                qChatSystemNotificationAttachmentImpl.setIds(arrayList3);
            }
            String strOptString3 = jSONObject.optString("updateAuths");
            if (!TextUtils.isEmpty(strOptString3)) {
                qChatSystemNotificationAttachmentImpl.setUpdateAuths(com.netease.nimlib.qchat.d.a.a(strOptString3));
            }
            Object objOpt5 = jSONObject.opt("channelIdentifyInfo");
            if (objOpt5 instanceof JSONObject) {
                JSONObject jSONObject3 = (JSONObject) objOpt5;
                String strValueOf3 = String.valueOf(1);
                if (jSONObject3.has(strValueOf3)) {
                    qChatSystemNotificationAttachmentImpl.setServerId(Long.valueOf(jSONObject3.optLong(strValueOf3)));
                }
                String strValueOf4 = String.valueOf(4);
                if (jSONObject3.has(strValueOf4)) {
                    qChatSystemNotificationAttachmentImpl.setChannelId(Long.valueOf(jSONObject3.optLong(strValueOf4)));
                }
                String strValueOf5 = String.valueOf(2);
                if (jSONObject3.has(strValueOf5)) {
                    qChatSystemNotificationAttachmentImpl.setRoleId(Long.valueOf(jSONObject3.optLong(strValueOf5)));
                }
                String strValueOf6 = String.valueOf(3);
                if (jSONObject3.has(strValueOf6)) {
                    qChatSystemNotificationAttachmentImpl.setParentRoleId(Long.valueOf(jSONObject3.optLong(strValueOf6)));
                }
            }
            Object objOpt6 = jSONObject.opt("userIdentifyInfo");
            if (objOpt6 instanceof JSONObject) {
                JSONObject jSONObject4 = (JSONObject) objOpt6;
                String strValueOf7 = String.valueOf(1);
                if (jSONObject4.has(strValueOf7)) {
                    qChatSystemNotificationAttachmentImpl.setServerId(Long.valueOf(jSONObject4.optLong(strValueOf7)));
                }
                String strValueOf8 = String.valueOf(4);
                if (jSONObject4.has(strValueOf8)) {
                    qChatSystemNotificationAttachmentImpl.setChannelId(Long.valueOf(jSONObject4.optLong(strValueOf8)));
                }
                String strValueOf9 = String.valueOf(3);
                if (jSONObject4.has(strValueOf9)) {
                    qChatSystemNotificationAttachmentImpl.setId(jSONObject4.optString(strValueOf9));
                }
            }
            ArrayList arrayList4 = new ArrayList();
            String strOptString4 = jSONObject.optString("invitedAccids");
            if (!TextUtils.isEmpty(strOptString4)) {
                try {
                    JSONArray jSONArray3 = new JSONArray(strOptString4);
                    for (int i3 = 0; i3 < jSONArray3.length(); i3++) {
                        arrayList4.add(jSONArray3.getString(i3));
                    }
                } catch (Exception unused3) {
                    arrayList4.add(strOptString4);
                }
                qChatSystemNotificationAttachmentImpl.setIds(arrayList4);
            }
            String strOptString5 = jSONObject.optString("inviteAccid");
            if (!TextUtils.isEmpty(strOptString5)) {
                qChatSystemNotificationAttachmentImpl.setId(strOptString5);
            }
            ArrayList arrayList5 = new ArrayList();
            String strOptString6 = jSONObject.optString("kickedAccids");
            if (!TextUtils.isEmpty(strOptString6)) {
                try {
                    JSONArray jSONArray4 = new JSONArray(strOptString6);
                    for (int i4 = 0; i4 < jSONArray4.length(); i4++) {
                        arrayList5.add(jSONArray4.getString(i4));
                    }
                } catch (Exception unused4) {
                    arrayList5.add(strOptString6);
                }
                qChatSystemNotificationAttachmentImpl.setIds(arrayList5);
            }
            String strOptString7 = jSONObject.optString("applyAccid");
            if (!TextUtils.isEmpty(strOptString7)) {
                qChatSystemNotificationAttachmentImpl.setId(strOptString7);
            }
            Object objOpt7 = jSONObject.opt("categoryInfo");
            if (objOpt7 instanceof JSONObject) {
                qChatSystemNotificationAttachmentImpl.setChannelCategory(com.netease.nimlib.qchat.model.d.a((JSONObject) objOpt7));
            }
            try {
                String strOptString8 = jSONObject.optString("categoryId");
                if (!TextUtils.isEmpty(strOptString8)) {
                    qChatSystemNotificationAttachmentImpl.setChannelCategoryId(Long.valueOf(Long.parseLong(strOptString8)));
                }
            } catch (Exception e) {
                a.d(TAG, String.format("Parse categoryId Exception: %s", qChatSystemNotificationImpl.getAttach()), e);
            }
            QChatSystemNotificationType qChatSystemNotificationType = QChatSystemNotificationType.CHANNEL_VISIBILITY_UPDATE;
            if (type == qChatSystemNotificationType || type == QChatSystemNotificationType.SERVER_ENTER_LEAVE) {
                qChatSystemNotificationAttachmentImpl.setInOutType(QChatInOutType.typeOfValue(jSONObject.optInt(NotificationCompat.CATEGORY_EVENT)));
                if (qChatSystemNotificationAttachmentImpl.getInOutType() != QChatInOutType.OUT) {
                    if (type == qChatSystemNotificationType && c.f().qchatAutoSubscribe) {
                        e.j().b(QChatSubscribeType.CHANNEL_MSG, QChatSubscribeOperateType.SUB, f.a(new QChatChannelIdInfo(qChatSystemNotificationImpl.getServerId(), qChatSystemNotificationImpl.getChannelId())));
                    }
                    if (type == QChatSystemNotificationType.SERVER_ENTER_LEAVE) {
                        long serverId3 = qChatSystemNotificationImpl.getServerId();
                        if (c.f().qchatAutoSubscribe) {
                            e.j().a(QChatSubscribeType.SERVER_MSG, QChatSubscribeOperateType.SUB, f.a(Long.valueOf(serverId3)));
                        }
                        if (d.a().c(Long.valueOf(serverId3))) {
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(Long.valueOf(serverId3));
                            d.a().c((List<Long>) arrayList6, true);
                            e.j().a(arrayList6);
                        }
                    }
                } else if (type == qChatSystemNotificationType) {
                    e.j().a(qChatSystemNotificationImpl.getServerId(), qChatSystemNotificationImpl.getChannelId());
                } else {
                    e.j().a(qChatSystemNotificationImpl.getServerId());
                }
            }
            if (type == QChatSystemNotificationType.VISITOR_CHANNEL_VISIBILITY_UPDATE) {
                qChatSystemNotificationAttachmentImpl.setInOutType(QChatInOutType.typeOfValue(jSONObject.optInt(NotificationCompat.CATEGORY_EVENT)));
                if (qChatSystemNotificationAttachmentImpl.getInOutType() == QChatInOutType.OUT) {
                    e.j().a(Long.valueOf(qChatSystemNotificationImpl.getServerId()), Long.valueOf(qChatSystemNotificationImpl.getChannelId()));
                }
            }
            if (type == QChatSystemNotificationType.MY_MEMBER_INFO_UPDATED) {
                parseMyMemberInfoUpdatedAttachment(jSONObject, qChatSystemNotificationAttachmentImpl);
            }
            long jOptLong = jSONObject.optLong("requestId");
            if (jOptLong > 0) {
                qChatSystemNotificationAttachmentImpl.setRequestId(Long.valueOf(jOptLong));
            }
            String strOptString9 = jSONObject.optString("inviteCode");
            if (!TextUtils.isEmpty(strOptString9)) {
                qChatSystemNotificationAttachmentImpl.setInviteCode(strOptString9);
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AgooConstants.MESSAGE_NOTIFICATION);
            if (jSONObjectOptJSONObject != null) {
                qChatSystemNotificationAttachmentImpl.setNotify(jSONObjectOptJSONObject.toString());
                if (type == QChatSystemNotificationType.CHANNEL_UPDATE_WHITE_BLACK_ROLE) {
                    qChatSystemNotificationAttachmentImpl.setServerId(Long.valueOf(jSONObjectOptJSONObject.optLong("1")));
                    qChatSystemNotificationAttachmentImpl.setChannelId(Long.valueOf(jSONObjectOptJSONObject.optLong("2")));
                    qChatSystemNotificationAttachmentImpl.setChannelBlackWhiteType(QChatChannelBlackWhiteType.typeOfValue(jSONObjectOptJSONObject.optInt("3", 0)));
                    qChatSystemNotificationAttachmentImpl.setChannelBlackWhiteOperateType(QChatChannelBlackWhiteOperateType.typeOfValue(jSONObjectOptJSONObject.optInt("4", 0)));
                    qChatSystemNotificationAttachmentImpl.setChannelBlackWhiteRoleId(Long.valueOf(jSONObjectOptJSONObject.optLong("5")));
                    return;
                }
                if (type == QChatSystemNotificationType.CHANNEL_UPDATE_WHITE_BLACK_MEMBER) {
                    qChatSystemNotificationAttachmentImpl.setServerId(Long.valueOf(jSONObjectOptJSONObject.optLong("1")));
                    qChatSystemNotificationAttachmentImpl.setChannelId(Long.valueOf(jSONObjectOptJSONObject.optLong("2")));
                    qChatSystemNotificationAttachmentImpl.setChannelBlackWhiteType(QChatChannelBlackWhiteType.typeOfValue(jSONObjectOptJSONObject.optInt("3", 0)));
                    qChatSystemNotificationAttachmentImpl.setChannelBlackWhiteOperateType(QChatChannelBlackWhiteOperateType.typeOfValue(jSONObjectOptJSONObject.optInt("4", 0)));
                    String strOptString10 = jSONObjectOptJSONObject.optString("5");
                    if (TextUtils.isEmpty(strOptString10)) {
                        return;
                    }
                    JSONArray jSONArray5 = new JSONArray(strOptString10);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i5 = 0; i5 < jSONArray5.length(); i5++) {
                        arrayList7.add(jSONArray5.getString(i5));
                    }
                    qChatSystemNotificationAttachmentImpl.setChannelBlackWhiteToAccids(arrayList7);
                    return;
                }
                if (type == QChatSystemNotificationType.UPDATE_QUICK_COMMENT) {
                    v vVar = new v();
                    vVar.a(Long.valueOf(jSONObjectOptJSONObject.optLong("1")));
                    vVar.b(Long.valueOf(jSONObjectOptJSONObject.optLong("2")));
                    vVar.a(jSONObjectOptJSONObject.optString("3"));
                    vVar.c(Long.valueOf(jSONObjectOptJSONObject.optLong("4")));
                    vVar.d(Long.valueOf(jSONObjectOptJSONObject.optLong("5")));
                    vVar.a(Integer.valueOf(jSONObjectOptJSONObject.optInt(GlobalSetting.NATIVE_UNIFIED_AD)));
                    vVar.b(jSONObjectOptJSONObject.optString("8"));
                    vVar.a(QChatQuickCommentOperateType.typeOfValue(jSONObjectOptJSONObject.optInt(GlobalSetting.UNIFIED_BANNER_AD)));
                    qChatSystemNotificationAttachmentImpl.setQuickComment(vVar);
                    return;
                }
                if (type == QChatSystemNotificationType.CHANNEL_CATEGORY_UPDATE_WHITE_BLACK_ROLE) {
                    qChatSystemNotificationAttachmentImpl.setServerId(Long.valueOf(jSONObjectOptJSONObject.optLong("1")));
                    qChatSystemNotificationAttachmentImpl.setChannelCategoryId(Long.valueOf(jSONObjectOptJSONObject.optLong("2")));
                    qChatSystemNotificationAttachmentImpl.setChannelBlackWhiteType(QChatChannelBlackWhiteType.typeOfValue(jSONObjectOptJSONObject.optInt("3", 0)));
                    qChatSystemNotificationAttachmentImpl.setChannelBlackWhiteOperateType(QChatChannelBlackWhiteOperateType.typeOfValue(jSONObjectOptJSONObject.optInt("4", 0)));
                    qChatSystemNotificationAttachmentImpl.setRoleId(Long.valueOf(jSONObjectOptJSONObject.optLong("5")));
                    return;
                }
                if (type == QChatSystemNotificationType.CHANNEL_CATEGORY_UPDATE_WHITE_BLACK_MEMBER) {
                    qChatSystemNotificationAttachmentImpl.setServerId(Long.valueOf(jSONObjectOptJSONObject.optLong("1")));
                    qChatSystemNotificationAttachmentImpl.setChannelCategoryId(Long.valueOf(jSONObjectOptJSONObject.optLong("2")));
                    qChatSystemNotificationAttachmentImpl.setChannelBlackWhiteType(QChatChannelBlackWhiteType.typeOfValue(jSONObjectOptJSONObject.optInt("3", 0)));
                    qChatSystemNotificationAttachmentImpl.setChannelBlackWhiteOperateType(QChatChannelBlackWhiteOperateType.typeOfValue(jSONObjectOptJSONObject.optInt("4", 0)));
                    String strOptString11 = jSONObjectOptJSONObject.optString("5");
                    if (TextUtils.isEmpty(strOptString11)) {
                        return;
                    }
                    JSONArray jSONArray6 = new JSONArray(strOptString11);
                    ArrayList arrayList8 = new ArrayList();
                    for (int i6 = 0; i6 < jSONArray6.length(); i6++) {
                        arrayList8.add(jSONArray6.getString(i6));
                    }
                    qChatSystemNotificationAttachmentImpl.setToAccids(arrayList8);
                }
            }
        } catch (Exception e2) {
            a.d(TAG, String.format("Parse Attach Exception: %s", qChatSystemNotificationImpl.getAttach()), e2);
        }
    }

    private void setUpdatedInfos(ArrayList<QChatUpdatedMyMemberInfo> arrayList) {
        this.updatedInfos = arrayList;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateMemberRoleAuthsAttachment
    public String getAccid() {
        return this.id;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatAddServerRoleMembersAttachment
    public List<String> getAddAccids() {
        return this.ids;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatApplyJoinServerMemberAcceptAttachment
    public String getApplyAccid() {
        return this.id;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatCreateChannelNotificationAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelNotificationAttachment
    public QChatChannel getChannel() {
        return this.channel;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelBlackWhiteMemberAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelBlackWhiteRoleAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelCategoryBlackWhiteMemberAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelCategoryBlackWhiteRoleAttachment
    public QChatChannelBlackWhiteOperateType getChannelBlackWhiteOperateType() {
        return this.channelBlackWhiteOperateType;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelBlackWhiteRoleAttachment
    public Long getChannelBlackWhiteRoleId() {
        return this.roleId;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelBlackWhiteMemberAttachment
    public List<String> getChannelBlackWhiteToAccids() {
        return this.toAccids;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelBlackWhiteMemberAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelBlackWhiteRoleAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelCategoryBlackWhiteMemberAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelCategoryBlackWhiteRoleAttachment
    public QChatChannelBlackWhiteType getChannelBlackWhiteType() {
        return this.channelBlackWhiteType;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatCreateChannelCategoryAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelCategoryAttachment
    public QChatChannelCategory getChannelCategory() {
        return this.channelCategory;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatDeleteChannelCategoryAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelCategoryBlackWhiteMemberAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelCategoryBlackWhiteRoleAttachment
    public Long getChannelCategoryId() {
        return this.channelCategoryId;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelBlackWhiteMemberAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelBlackWhiteRoleAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelRoleAuthsAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateMemberRoleAuthsAttachment
    public Long getChannelId() {
        return this.channelId;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatDeleteServerRoleMembersAttachment
    public List<String> getDeleteAccids() {
        return this.ids;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatServerEnterLeaveAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelVisibilityAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateVisitorChannelVisibilityAttachment
    public QChatInOutType getInOutType() {
        return this.inOutType;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatInviteServerMemberAcceptAttachment
    public String getInviteAccid() {
        return this.id;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatJoinServerByInviteCodeAttachment
    public String getInviteCode() {
        return this.inviteCode;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatInviteServerMembersDoneAttachment
    public List<String> getInvitedAccids() {
        return this.ids;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatKickServerMembersDoneAttachment
    public List<String> getKickedAccids() {
        return this.ids;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelRoleAuthsAttachment
    public Long getParentRoleId() {
        return this.parentRoleId;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatQuickCommentAttachment
    public QChatQuickComment getQuickComment() {
        return this.quickComment;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatApplyJoinServerMemberAcceptAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatApplyJoinServerMemberAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatApplyJoinServerMemberDoneAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatInviteServerMemberAcceptAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatInviteServerMemberAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatInviteServerMembersDoneAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatJoinServerByInviteCodeAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatRejectApplyServerMemberAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatRejectInviteServerMemberAttachment
    public Long getRequestId() {
        return this.requestId;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatAddServerRoleMembersAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatDeleteServerRoleMembersAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelCategoryBlackWhiteRoleAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelRoleAuthsAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateServerRoleAuthsAttachment
    public Long getRoleId() {
        return this.roleId;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatApplyJoinServerMemberAcceptAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatApplyJoinServerMemberDoneAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatCreateServerAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatInviteServerMemberAcceptAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatInviteServerMembersDoneAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatJoinServerByInviteCodeAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatKickServerMembersDoneAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatLeaveServerAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateServerAttachment
    public QChatServer getServer() {
        return this.server;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatAddServerRoleMembersAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatDeleteServerRoleMembersAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelBlackWhiteMemberAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelBlackWhiteRoleAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelCategoryBlackWhiteMemberAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelCategoryBlackWhiteRoleAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelRoleAuthsAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateMemberRoleAuthsAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateServerRoleAuthsAttachment
    public Long getServerId() {
        return this.serverId;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateServerMemberAttachment
    public QChatServerMember getServerMember() {
        return this.serverMember;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelCategoryBlackWhiteMemberAttachment
    public List<String> getToAccids() {
        return this.toAccids;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateChannelRoleAuthsAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateMemberRoleAuthsAttachment, com.netease.nimlib.sdk.qchat.model.systemnotification.QChatUpdateServerRoleAuthsAttachment
    public Map<QChatRoleResource, QChatRoleOption> getUpdateAuths() {
        return this.updateAuths;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.systemnotification.QChatMyMemberInfoUpdatedAttachment
    public List<QChatUpdatedMyMemberInfo> getUpdatedInfos() {
        return this.updatedInfos;
    }

    public void setChannel(QChatChannel qChatChannel) {
        this.channel = qChatChannel;
    }

    public void setChannelBlackWhiteOperateType(QChatChannelBlackWhiteOperateType qChatChannelBlackWhiteOperateType) {
        this.channelBlackWhiteOperateType = qChatChannelBlackWhiteOperateType;
    }

    public void setChannelBlackWhiteRoleId(Long l) {
        this.roleId = l;
    }

    public void setChannelBlackWhiteToAccids(List<String> list) {
        this.toAccids = list;
    }

    public void setChannelBlackWhiteType(QChatChannelBlackWhiteType qChatChannelBlackWhiteType) {
        this.channelBlackWhiteType = qChatChannelBlackWhiteType;
    }

    public void setChannelCategory(QChatChannelCategory qChatChannelCategory) {
        this.channelCategory = qChatChannelCategory;
    }

    public void setChannelCategoryId(Long l) {
        this.channelCategoryId = l;
    }

    public void setChannelId(Long l) {
        this.channelId = l;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setIds(List<String> list) {
        this.ids = list;
    }

    public void setInOutType(QChatInOutType qChatInOutType) {
        this.inOutType = qChatInOutType;
    }

    public void setInviteCode(String str) {
        this.inviteCode = str;
    }

    public void setNotify(String str) {
        this.notify = str;
    }

    public void setParentRoleId(Long l) {
        this.parentRoleId = l;
    }

    public void setQuickComment(QChatQuickComment qChatQuickComment) {
        this.quickComment = qChatQuickComment;
    }

    public void setRequestId(Long l) {
        this.requestId = l;
    }

    public void setRoleId(Long l) {
        this.roleId = l;
    }

    public void setServer(QChatServer qChatServer) {
        this.server = qChatServer;
    }

    public void setServerId(Long l) {
        this.serverId = l;
    }

    public void setServerMember(QChatServerMember qChatServerMember) {
        this.serverMember = qChatServerMember;
    }

    public void setToAccids(List<String> list) {
        this.toAccids = list;
    }

    public void setUpdateAuths(Map<QChatRoleResource, QChatRoleOption> map) {
        this.updateAuths = map;
    }
}
