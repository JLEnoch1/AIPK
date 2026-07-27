package com.netease.nimlib.session;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.NimNosSceneKeyConstant;
import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.RecentContactContentSource;
import com.netease.nimlib.sdk.friend.model.AddFriendNotify;
import com.netease.nimlib.sdk.friend.model.TeamInviteNotify;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.netease.nimlib.sdk.msg.attachment.ImageAttachment;
import com.netease.nimlib.sdk.msg.attachment.NotificationAttachmentWithExtension;
import com.netease.nimlib.sdk.msg.attachment.VideoAttachment;
import com.netease.nimlib.sdk.msg.constant.MsgDirectionEnum;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SystemMessageType;
import com.netease.nimlib.sdk.msg.model.CustomMessageConfig;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.MemberPushOption;
import com.netease.nimlib.sdk.msg.model.NIMAntiSpamOption;
import com.netease.nimlib.sdk.msg.model.RevokeMsgNotification;
import com.netease.nimlib.sdk.msg.model.ShowNotificationWhenRevokeFilter;
import com.netease.nimlib.sdk.msg.model.SystemMessage;
import com.netease.nimlib.sdk.team.model.IMMessageFilter;
import com.netease.nimlib.sdk.team.model.UpdateTeamAttachment;
import com.netease.nimlib.sdk.v2.utils.V2NIMConversationIdUtil;
import com.netease.nimlib.session.j;
import com.netease.nimlib.team.TeamDBHelper;
import com.netease.nimlib.user.UserInfoDBHelper;
import com.netease.nimlib.v2.i.a.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static IMMessageFilter f16711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ShowNotificationWhenRevokeFilter f16712b;

    /* JADX INFO: renamed from: com.netease.nimlib.session.j$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16713a;

        static {
            int[] iArr = new int[SessionTypeEnum.values().length];
            f16713a = iArr;
            try {
                iArr[SessionTypeEnum.P2P.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16713a[SessionTypeEnum.Team.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16713a[SessionTypeEnum.SUPER_TEAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<IMMessageImpl> f16714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<IMMessageImpl> f16715b;

        public a(List<IMMessageImpl> list) {
            this(list, null);
        }

        public boolean a() {
            List<IMMessageImpl> list = this.f16715b;
            return (list == null || list.isEmpty()) ? false : true;
        }

        public boolean b() {
            List<IMMessageImpl> list = this.f16714a;
            return (list == null || list.isEmpty()) ? false : true;
        }

        public a(List<IMMessageImpl> list, List<IMMessageImpl> list2) {
            this.f16715b = list;
            this.f16714a = list2;
        }
    }

    public static q a(IMMessageImpl iMMessageImpl) {
        return a((com.netease.nimlib.v2.i.a.a) iMMessageImpl, iMMessageImpl.getStatus(), 0);
    }

    public static q b(com.netease.nimlib.v2.i.a.a aVar) {
        return a(aVar, a(aVar, true) ? 1 : 0, true);
    }

    public static q c(com.netease.nimlib.v2.i.a.a aVar) {
        return f(aVar);
    }

    public static void d(com.netease.nimlib.v2.i.a.a aVar) {
        q qVarQueryRecentContact;
        if (!com.netease.nimlib.c.f().shouldConsiderRevokedMessageUnreadCount || (qVarQueryRecentContact = MsgDBHelper.queryRecentContact(aVar.getSessionId(), aVar.getConversationTypeV1())) == null) {
            return;
        }
        qVarQueryRecentContact.a(Math.max(qVarQueryRecentContact.getUnreadCount() - 1, 0));
        MsgDBHelper.saveRecent(qVarQueryRecentContact);
        com.netease.nimlib.i.c.a(qVarQueryRecentContact);
    }

    public static void e(com.netease.nimlib.v2.i.a.a aVar) {
        q qVarC;
        String sessionId = aVar.getSessionId();
        SessionTypeEnum conversationTypeV1 = aVar.getConversationTypeV1();
        q qVarQueryRecentContact = MsgDBHelper.queryRecentContact(sessionId, conversationTypeV1);
        if (qVarQueryRecentContact == null || !TextUtils.equals(qVarQueryRecentContact.getRecentMessageId(), aVar.getMessageClientId())) {
            return;
        }
        IMMessageImpl iMMessageImplQueryLatestMessage = MsgDBHelper.queryLatestMessage(sessionId, conversationTypeV1.getValue());
        if (iMMessageImplQueryLatestMessage == null) {
            boolean z = com.netease.nimlib.c.f().shouldConsiderRevokedMessageUnreadCount;
            int unreadCount = qVarQueryRecentContact.getUnreadCount();
            com.netease.nimlib.log.b.v(String.format("unreadCount is %s when last message is deleted (option:%s)", Integer.valueOf(unreadCount), Boolean.valueOf(z)));
            qVarC = a(sessionId, conversationTypeV1, qVarQueryRecentContact);
            if (!z) {
                qVarC.a(unreadCount);
                MsgDBHelper.saveRecent(qVarC);
            }
        } else {
            qVarC = c(iMMessageImplQueryLatestMessage);
            a(qVarC);
        }
        com.netease.nimlib.i.c.a(qVarC);
    }

    public static q f(@NonNull com.netease.nimlib.v2.i.a.a aVar) {
        return a(aVar, aVar.getStatus(), aVar.getCreateTime());
    }

    public static q g(com.netease.nimlib.v2.i.a.a aVar) {
        String sessionId = aVar.getSessionId();
        if (TextUtils.isEmpty(sessionId)) {
            com.netease.nimlib.log.c.b.a.f("MsgHelper", "updateLocalRecentContact uid is null");
            return null;
        }
        q qVarQueryRecentContact = MsgDBHelper.queryRecentContact(sessionId, aVar.getConversationTypeV1());
        q qVarH = h(aVar);
        qVarH.setMsgStatus(aVar.getStatus());
        if (qVarQueryRecentContact != null) {
            if (aVar.getCreateTime() < qVarQueryRecentContact.getTime()) {
                com.netease.nimlib.log.c.b.a.f("MsgHelper", "updateLocalRecentContact , too old , msg time = " + aVar.getCreateTime() + " , old time = " + qVarQueryRecentContact.getTime());
                return null;
            }
            qVarH.a(qVarQueryRecentContact.getUnreadCount());
            qVarH.setTag(qVarQueryRecentContact.getTag());
            qVarH.f(qVarQueryRecentContact.c());
        }
        MsgDBHelper.saveRecent(qVarH);
        return qVarH;
    }

    public static q h(com.netease.nimlib.v2.i.a.a aVar) {
        return b(aVar, aVar.getStatus(), aVar.getCreateTime());
    }

    public static String i(com.netease.nimlib.v2.i.a.a aVar) {
        if (com.netease.nimlib.c.f().recentContactContentSource != RecentContactContentSource.MessageTypeTipPreferred) {
            if (com.netease.nimlib.c.f().recentContactContentSource != RecentContactContentSource.MessageContentPreferred) {
                return com.netease.nimlib.c.f().recentContactContentSource == RecentContactContentSource.MessageTypeTip ? aVar.getMessageTypeV1().getSendMessageTip() : com.netease.nimlib.c.f().recentContactContentSource == RecentContactContentSource.MessageContent ? aVar.getText() : "";
            }
            String text = aVar.getText();
            if (!TextUtils.isEmpty(text)) {
                return text;
            }
            String sendMessageTip = aVar.getMessageTypeV1().getSendMessageTip();
            return !TextUtils.isEmpty(sendMessageTip) ? sendMessageTip : "";
        }
        String sendMessageTip2 = aVar.getMessageTypeV1().getSendMessageTip();
        if (TextUtils.isEmpty(sendMessageTip2)) {
            return aVar.getText();
        }
        return "[" + sendMessageTip2 + "]";
    }

    private static JSONArray j(List list) throws JSONException {
        if (list == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (Object obj : list) {
            if (obj instanceof List) {
                jSONArray.put(j((List) obj));
            } else if (obj instanceof Map) {
                jSONArray.put(b((Map) obj));
            } else {
                jSONArray.put(obj);
            }
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean k(com.netease.nimlib.v2.i.a.a aVar) {
        if (aVar == null) {
            return null;
        }
        return Boolean.valueOf(a(aVar, true));
    }

    public static q a(IMMessage iMMessage, int i) {
        return a((com.netease.nimlib.v2.i.a.a) iMMessage, i, false);
    }

    public static void c(List<IMMessageImpl> list) {
        JSONArray jSONArrayH;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (IMMessageImpl iMMessageImpl : list) {
            if (iMMessageImpl.getSessionType() == SessionTypeEnum.Team || iMMessageImpl.getSessionType() == SessionTypeEnum.SUPER_TEAM) {
                if (iMMessageImpl.getMsgType() == MsgTypeEnum.notification) {
                    String attachStr = iMMessageImpl.getAttachStr(false);
                    if (!TextUtils.isEmpty(attachStr)) {
                        try {
                            JSONObject jSONObject = new JSONObject(attachStr).getJSONObject("data");
                            if (jSONObject.has("uinfos") && (jSONArrayH = com.netease.nimlib.o.l.h(jSONObject, "uinfos")) != null) {
                                for (int i = 0; i < jSONArrayH.length(); i++) {
                                    com.netease.nimlib.user.b bVarA = com.netease.nimlib.user.b.a(new JSONObject(com.netease.nimlib.o.l.b(jSONArrayH, i)));
                                    if (bVarA != null && !bVarA.getAccount().equals(com.netease.nimlib.e.b()) && !hashSet.contains(bVarA.getAccount()) && bVarA.c() > UserInfoDBHelper.getUpdateTimeTag(bVarA.getAccount())) {
                                        hashSet.add(bVarA.getAccount());
                                        arrayList.add(bVarA);
                                    }
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        com.netease.nimlib.user.c.b(arrayList);
    }

    public static void f(List<IMMessageImpl> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<IMMessageImpl> it = list.iterator();
        while (it.hasNext()) {
            com.netease.nimlib.biz.l.o(it.next().getTime());
        }
    }

    public static Set<String> h(List<com.netease.nimlib.v2.i.a.a> list) {
        if (f16711a == null || list == null || list.isEmpty()) {
            return null;
        }
        HashSet hashSet = new HashSet();
        for (com.netease.nimlib.v2.i.a.a aVar : list) {
            if ((aVar instanceof IMMessageImpl) && f16711a.shouldIgnore((IMMessage) aVar)) {
                hashSet.add(aVar.getMessageClientId());
                com.netease.nimlib.log.c.b.a.N("IMMessageFilter ignore received message, uuid=" + aVar.getMessageClientId());
            }
        }
        return hashSet;
    }

    public static q a(com.netease.nimlib.v2.i.a.a aVar, int i, boolean z) {
        return a(aVar, aVar.getStatus(), i, z);
    }

    public static q b(com.netease.nimlib.v2.i.a.a aVar, MsgStatusEnum msgStatusEnum, long j) {
        q qVar = new q();
        qVar.a(aVar.getSessionId());
        qVar.b(aVar.getSenderId());
        qVar.c(aVar.getMessageClientId());
        qVar.d(i(aVar));
        qVar.a(aVar.getConversationTypeV1());
        qVar.a(j);
        qVar.setMsgStatus(msgStatusEnum);
        qVar.b(aVar.getMessageTypeV1().getValue());
        qVar.e(aVar.getAttachmentText());
        return qVar;
    }

    public static q a(com.netease.nimlib.v2.i.a.a aVar) {
        return a(aVar, MsgStatusEnum.fail, 0);
    }

    public static void a(List<com.netease.nimlib.v2.i.a.a> list) {
        com.netease.nimlib.v2.i.a.a aVar;
        String sessionId;
        SessionTypeEnum conversationTypeV1;
        q qVarQueryRecentContact;
        q qVarC;
        if (com.netease.nimlib.o.f.c((Collection) list) || (qVarQueryRecentContact = MsgDBHelper.queryRecentContact((sessionId = (aVar = list.get(0)).getSessionId()), (conversationTypeV1 = aVar.getConversationTypeV1()))) == null) {
            return;
        }
        final String recentMessageId = qVarQueryRecentContact.getRecentMessageId();
        if (com.netease.nimlib.o.f.b(list, new f.b() { // from class: a95
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return j.a(recentMessageId, (a) obj);
            }
        })) {
            IMMessageImpl iMMessageImplQueryLatestMessage = MsgDBHelper.queryLatestMessage(sessionId, conversationTypeV1.getValue());
            if (iMMessageImplQueryLatestMessage == null) {
                qVarC = a(sessionId, conversationTypeV1, qVarQueryRecentContact);
            } else {
                qVarC = c(iMMessageImplQueryLatestMessage);
                a(qVarC);
            }
            com.netease.nimlib.i.c.a(qVarC);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String j(com.netease.nimlib.v2.i.a.a aVar) {
        if (aVar == null) {
            return null;
        }
        String sessionId = aVar.getSessionId();
        SessionTypeEnum conversationTypeV1 = aVar.getConversationTypeV1();
        if (com.netease.nimlib.o.w.a((CharSequence) sessionId) || conversationTypeV1 == null) {
            return null;
        }
        return v.e(sessionId, conversationTypeV1);
    }

    public static void d(List<IMMessageImpl> list) {
        JSONArray jSONArrayH;
        JSONArray jSONArrayH2;
        com.netease.nimlib.log.b.L("updateTeamNotificationInfo messages size = " + list.size());
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (IMMessageImpl iMMessageImpl : list) {
            if (iMMessageImpl.getSessionType() == SessionTypeEnum.Team && iMMessageImpl.getMsgType() == MsgTypeEnum.notification) {
                String attachStr = iMMessageImpl.getAttachStr(false);
                if (!TextUtils.isEmpty(attachStr)) {
                    try {
                        JSONObject jSONObject = new JSONObject(attachStr).getJSONObject("data");
                        com.netease.nimlib.log.b.a("updateTeamNotificationInfo uuid = %s,data = %s", iMMessageImpl.getUuid(), jSONObject);
                        if (jSONObject.has("uinfos") && (jSONArrayH2 = com.netease.nimlib.o.l.h(jSONObject, "uinfos")) != null) {
                            for (int i = 0; i < jSONArrayH2.length(); i++) {
                                String strB = com.netease.nimlib.o.l.b(jSONArrayH2, i);
                                if (!TextUtils.isEmpty(strB)) {
                                    com.netease.nimlib.user.b bVarA = com.netease.nimlib.user.b.a(new JSONObject(strB));
                                    String account = bVarA != null ? bVarA.getAccount() : null;
                                    if (account != null && !account.equals(com.netease.nimlib.e.b()) && !hashSet.contains(account)) {
                                        hashSet.add(account);
                                        map.put(account, bVarA);
                                    }
                                }
                            }
                        }
                        if (jSONObject.has(UpdateTeamAttachment.TAG_TINFO)) {
                            com.netease.nimlib.team.c cVarA = com.netease.nimlib.team.b.a(com.netease.nimlib.o.l.g(jSONObject, UpdateTeamAttachment.TAG_TINFO));
                            String id = cVarA != null ? cVarA.getId() : null;
                            if (id != null && !hashSet2.contains(id)) {
                                hashSet2.add(id);
                                map2.put(id, cVarA);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            if (iMMessageImpl.getSessionType() == SessionTypeEnum.SUPER_TEAM && iMMessageImpl.getMsgType() == MsgTypeEnum.notification) {
                String attachStr2 = iMMessageImpl.getAttachStr(false);
                if (!TextUtils.isEmpty(attachStr2)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(attachStr2).getJSONObject("data");
                        com.netease.nimlib.log.b.a("updateSuperTeamNotificationInfo uuid = %s,data = %s", iMMessageImpl.getUuid(), jSONObject2);
                        if (jSONObject2.has("uinfos") && (jSONArrayH = com.netease.nimlib.o.l.h(jSONObject2, "uinfos")) != null) {
                            for (int i2 = 0; i2 < jSONArrayH.length(); i2++) {
                                String strB2 = com.netease.nimlib.o.l.b(jSONArrayH, i2);
                                if (!TextUtils.isEmpty(strB2)) {
                                    com.netease.nimlib.user.b bVarA2 = com.netease.nimlib.user.b.a(new JSONObject(strB2));
                                    String account2 = bVarA2 != null ? bVarA2.getAccount() : null;
                                    if (account2 != null && !account2.equals(com.netease.nimlib.e.b()) && !hashSet.contains(account2)) {
                                        hashSet.add(account2);
                                        map.put(account2, bVarA2);
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Map<String, Long> updateTimeTags = UserInfoDBHelper.getUpdateTimeTags(hashSet);
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            com.netease.nimlib.user.b bVar = (com.netease.nimlib.user.b) entry.getValue();
            if (bVar != null) {
                Long l = updateTimeTags.get(str);
                if (l == null) {
                    l = 0L;
                }
                if (bVar.c() > l.longValue()) {
                    arrayList.add(bVar);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            com.netease.nimlib.log.b.L("updateTeamNotificationInfo saveUserInfo size = " + arrayList.size());
            com.netease.nimlib.user.c.b(arrayList);
        }
        Map<String, Long> mapQueryTeamTimeTagMapById = TeamDBHelper.queryTeamTimeTagMapById(hashSet2);
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            com.netease.nimlib.team.c cVar = (com.netease.nimlib.team.c) entry2.getValue();
            Long l2 = mapQueryTeamTimeTagMapById.get(str2);
            if (l2 == null || cVar.c() > l2.longValue()) {
                arrayList2.add(cVar);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        com.netease.nimlib.log.b.L("updateTeamNotificationInfo saveTeams size = " + arrayList2.size());
        TeamDBHelper.saveTeams(arrayList2);
    }

    public static void b(ArrayList<SystemMessage> arrayList) {
        Iterator<SystemMessage> it = arrayList.iterator();
        while (it.hasNext()) {
            b(it.next());
        }
    }

    public static void b(SystemMessage systemMessage) {
        if (systemMessage.getType() == SystemMessageType.TeamInvite) {
            String attach = systemMessage.getAttach();
            if (TextUtils.isEmpty(attach)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(attach);
                systemMessage.setAttachObject(new TeamInviteNotify(com.netease.nimlib.team.b.a(attach), b(jSONObject.has(NotificationAttachmentWithExtension.TAG_ATTACH) ? jSONObject.getString(NotificationAttachmentWithExtension.TAG_ATTACH) : null)));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public static String e(List<String> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        return jSONArray.toString();
    }

    public static void i(List<IMMessageImpl> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("notify received messages: ");
        sb.append("[");
        sb.append(list.get(0).getSessionType());
        sb.append(" ");
        sb.append(list.get(0).getSessionId());
        sb.append("]");
        sb.append(" [");
        for (IMMessageImpl iMMessageImpl : list) {
            sb.append(iMMessageImpl.getUuid());
            sb.append(", ");
            sb.append(iMMessageImpl.getCallbackExtension());
            sb.append(" ");
        }
        sb.append("]");
        com.netease.nimlib.log.c.b.a.N(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(String str, com.netease.nimlib.v2.i.a.a aVar) {
        return Boolean.valueOf(TextUtils.equals(str, aVar.getMessageClientId()));
    }

    public static void a(q qVar) {
        if (qVar != null && qVar.getMsgStatus() == MsgStatusEnum.fail && d.a().c(qVar.getRecentMessageId())) {
            qVar.setMsgStatus(MsgStatusEnum.sending);
        }
    }

    public static Set<String> g(List<IMMessageImpl> list) {
        return h(new ArrayList(list));
    }

    @NonNull
    public static q a(String str, SessionTypeEnum sessionTypeEnum, q qVar) {
        q qVar2 = new q();
        qVar2.a(str);
        qVar2.c("");
        qVar2.d("");
        qVar2.a(sessionTypeEnum);
        qVar2.setMsgStatus(MsgStatusEnum.success);
        qVar2.e("");
        qVar2.a(0);
        qVar2.a(qVar.getTime());
        qVar2.setTag(qVar.getTag());
        qVar2.f(qVar.c());
        MsgDBHelper.saveRecent(qVar2);
        return qVar2;
    }

    public static void b(List<com.netease.nimlib.push.packet.b.c> list) {
        String strC;
        if (com.netease.nimlib.e.h()) {
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList(list.size());
            for (com.netease.nimlib.push.packet.b.c cVar : list) {
                if (cVar.g(14) && (strC = cVar.c(2)) != null) {
                    map.put(strC, Long.valueOf(cVar.e(14)));
                }
            }
            Map<String, Long> updateTimeTags = UserInfoDBHelper.getUpdateTimeTags(map.keySet());
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Long l = updateTimeTags.get(str);
                if (l == null) {
                    l = 0L;
                }
                if (((Long) entry.getValue()).longValue() > l.longValue()) {
                    arrayList.add(str);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            com.netease.nimlib.user.c.a(arrayList);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair<com.netease.nimlib.sdk.msg.constant.SessionTypeEnum, java.lang.String> c(java.lang.String r7) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            java.lang.String r1 = ""
            r2 = 0
            if (r0 == 0) goto Lf
            android.util.Pair r7 = new android.util.Pair
            r7.<init>(r2, r1)
            return r7
        Lf:
            java.lang.String r0 = "\\|"
            java.lang.String[] r7 = r7.split(r0)
            int r0 = r7.length
            r3 = 2
            if (r0 >= r3) goto L1f
            android.util.Pair r7 = new android.util.Pair
            r7.<init>(r2, r1)
            return r7
        L1f:
            r0 = 0
            r1 = r7[r0]
            r1.hashCode()
            int r4 = r1.hashCode()
            r5 = 1
            r6 = -1
            switch(r4) {
                case -1718157151: goto L44;
                case 109294: goto L39;
                case 3555933: goto L30;
                default: goto L2e;
            }
        L2e:
            r3 = -1
            goto L4e
        L30:
            java.lang.String r0 = "team"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L4e
            goto L2e
        L39:
            java.lang.String r0 = "p2p"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L42
            goto L2e
        L42:
            r3 = 1
            goto L4e
        L44:
            java.lang.String r3 = "super_team"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L4d
            goto L2e
        L4d:
            r3 = 0
        L4e:
            switch(r3) {
                case 0: goto L58;
                case 1: goto L55;
                case 2: goto L52;
                default: goto L51;
            }
        L51:
            goto L5a
        L52:
            com.netease.nimlib.sdk.msg.constant.SessionTypeEnum r2 = com.netease.nimlib.sdk.msg.constant.SessionTypeEnum.Team
            goto L5a
        L55:
            com.netease.nimlib.sdk.msg.constant.SessionTypeEnum r2 = com.netease.nimlib.sdk.msg.constant.SessionTypeEnum.P2P
            goto L5a
        L58:
            com.netease.nimlib.sdk.msg.constant.SessionTypeEnum r2 = com.netease.nimlib.sdk.msg.constant.SessionTypeEnum.SUPER_TEAM
        L5a:
            android.util.Pair r0 = new android.util.Pair
            r7 = r7[r5]
            r0.<init>(r2, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.session.j.c(java.lang.String):android.util.Pair");
    }

    public static q a(com.netease.nimlib.v2.i.a.a aVar, MsgStatusEnum msgStatusEnum, long j) {
        String sessionId = aVar.getSessionId();
        if (TextUtils.isEmpty(sessionId)) {
            return null;
        }
        q qVarQueryRecentContact = MsgDBHelper.queryRecentContact(sessionId, aVar.getConversationTypeV1());
        q qVarB = b(aVar, msgStatusEnum, j);
        if (qVarQueryRecentContact != null) {
            qVarB.a(qVarQueryRecentContact.getUnreadCount());
            qVarB.setTag(qVarQueryRecentContact.getTag());
            qVarB.f(qVarQueryRecentContact.c());
        } else {
            qVarB.a(0);
        }
        MsgDBHelper.saveRecent(qVarB);
        return qVarB;
    }

    public static boolean c(ArrayList<IMMessageImpl> arrayList) {
        return d((ArrayList<com.netease.nimlib.v2.i.a.a>) new ArrayList(arrayList));
    }

    public static void b(IMMessageImpl iMMessageImpl) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(iMMessageImpl);
        c((List<IMMessageImpl>) arrayList);
    }

    private static q a(com.netease.nimlib.v2.i.a.a aVar, MsgStatusEnum msgStatusEnum, int i) {
        return a(aVar, msgStatusEnum, i, false);
    }

    private static q a(com.netease.nimlib.v2.i.a.a aVar, MsgStatusEnum msgStatusEnum, int i, boolean z) {
        if (msgStatusEnum == MsgStatusEnum.success && !z) {
            com.netease.nimlib.biz.l.o(aVar.getCreateTime());
        }
        String sessionId = aVar.getSessionId();
        if (TextUtils.isEmpty(sessionId)) {
            com.netease.nimlib.log.c.b.a.f("MsgHelper", "updateRecentDatabase uid is null");
            return null;
        }
        SessionTypeEnum conversationTypeV1 = aVar.getConversationTypeV1();
        q qVarQueryRecentContact = MsgDBHelper.queryRecentContact(sessionId, conversationTypeV1);
        boolean z2 = qVarQueryRecentContact != null && aVar.getCreateTime() < qVarQueryRecentContact.getTime();
        q qVarH = z2 ? qVarQueryRecentContact : h(aVar);
        if (!z2) {
            qVarH.setMsgStatus(msgStatusEnum);
        }
        if (qVarQueryRecentContact != null) {
            qVarH.a(i + qVarQueryRecentContact.getUnreadCount());
            qVarH.setTag(qVarQueryRecentContact.getTag());
            qVarH.f(qVarQueryRecentContact.c());
        } else {
            qVarH.a(v.b(sessionId, conversationTypeV1));
        }
        MsgDBHelper.saveRecent(qVarH);
        return qVarH;
    }

    private static JSONObject b(Map map) throws JSONException {
        if (map == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            String strValueOf = String.valueOf(entry.getKey());
            Object value = entry.getValue();
            if (value instanceof List) {
                jSONObject.put(strValueOf, j((List) value));
            } else if (value instanceof Map) {
                jSONObject.put(strValueOf, b((Map) value));
            } else if (value instanceof JSONObject) {
                jSONObject.put(strValueOf, b(a((JSONObject) value)));
            } else if (value instanceof JSONArray) {
                jSONObject.put(strValueOf, j(a((JSONArray) value)));
            } else {
                jSONObject.put(strValueOf, value);
            }
        }
        return jSONObject;
    }

    public static void a(String str, SessionTypeEnum sessionTypeEnum) {
        q qVarQueryRecentContact = MsgDBHelper.queryRecentContact(str, sessionTypeEnum);
        if (qVarQueryRecentContact != null) {
            IMMessageImpl iMMessageImplQueryLatestMessage = MsgDBHelper.queryLatestMessage(str, sessionTypeEnum.getValue());
            if (iMMessageImplQueryLatestMessage == null) {
                com.netease.nimlib.i.c.a(a(str, sessionTypeEnum, qVarQueryRecentContact));
                com.netease.nimlib.v2.conversation.cache.a.a().a(V2NIMConversationIdUtil.conversationId(str, sessionTypeEnum), false);
            } else {
                if (TextUtils.equals(qVarQueryRecentContact.getRecentMessageId(), iMMessageImplQueryLatestMessage.getUuid())) {
                    return;
                }
                q qVarH = h(iMMessageImplQueryLatestMessage);
                qVarH.a(qVarQueryRecentContact.getUnreadCount());
                qVarH.setTag(qVarQueryRecentContact.getTag());
                qVarH.f(qVarQueryRecentContact.c());
                MsgDBHelper.saveRecent(qVarH);
                com.netease.nimlib.i.c.a(qVarH);
                com.netease.nimlib.v2.conversation.cache.a.a().a((com.netease.nimlib.v2.i.a.a) iMMessageImplQueryLatestMessage, false);
            }
        }
    }

    public static Map<String, Object> b(String str) {
        Map<String, Object> map;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            try {
                map = a(com.netease.nimlib.o.l.a(str));
            } catch (JSONException e) {
                com.netease.nimlib.log.c.b.a.f("MsgHelper", "getMapFromJsonString exception =" + e.getMessage());
                map = new HashMap<>(1);
            }
            if (map == null) {
                map = new HashMap<>(1);
                map.put("ext", str);
            }
            return map;
        } catch (Throwable th) {
            new HashMap(1).put("ext", str);
            throw th;
        }
    }

    public static void b(List<com.netease.nimlib.v2.i.a.a> list, boolean z) {
        HashMap mapA = com.netease.nimlib.o.f.a((Collection) list, true, new f.b() { // from class: w85
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return j.k((a) obj);
            }
        });
        ArrayList arrayList = (ArrayList) mapA.get(Boolean.FALSE);
        if (com.netease.nimlib.o.f.d((Collection) arrayList)) {
            MsgDBHelper.deleteMessage(new ArrayList(arrayList), !z);
        }
        List list2 = (List) mapA.get(Boolean.TRUE);
        for (Map.Entry<String, Integer> entry : v.a((List<com.netease.nimlib.v2.i.a.a>) list2).entrySet()) {
            Pair<String, SessionTypeEnum> pairA = v.a(entry.getKey());
            if (pairA != null) {
                String str = (String) pairA.first;
                SessionTypeEnum sessionTypeEnum = (SessionTypeEnum) pairA.second;
                if (!TextUtils.isEmpty(str) && sessionTypeEnum != null) {
                    q qVarQueryRecentContact = MsgDBHelper.queryRecentContact(str, sessionTypeEnum);
                    if (qVarQueryRecentContact == null) {
                        return;
                    }
                    Integer value = entry.getValue();
                    qVarQueryRecentContact.a(Math.max(0, qVarQueryRecentContact.getUnreadCount() - Integer.valueOf((value == null || value.intValue() < 0) ? 0 : value.intValue()).intValue()));
                    MsgDBHelper.saveRecent(qVarQueryRecentContact);
                    MsgDBHelper.deleteMessage((List<? extends com.netease.nimlib.v2.i.a.a>) list2, !z);
                }
            }
        }
        for (Map.Entry<String, ArrayList<com.netease.nimlib.v2.i.a.a>> entry2 : a((Collection<com.netease.nimlib.v2.i.a.a>) list).entrySet()) {
            final Pair<String, SessionTypeEnum> pairA2 = v.a(entry2.getKey());
            if (pairA2 != null && !com.netease.nimlib.o.w.a((CharSequence) pairA2.first) && pairA2.second != null) {
                a((List<com.netease.nimlib.v2.i.a.a>) com.netease.nimlib.o.f.d(entry2.getValue(), new f.b() { // from class: y85
                    @Override // com.netease.nimlib.o.f.b
                    public final Object transform(Object obj) {
                        return j.a(pairA2, (a) obj);
                    }
                }));
            }
        }
    }

    public static String a(String str, int i) {
        return i + HXBridgeUtil.UNDERLINE_STR + str;
    }

    public static MsgTypeEnum a(int i) {
        if (i != 100) {
            switch (i) {
                case 0:
                    return MsgTypeEnum.text;
                case 1:
                    return MsgTypeEnum.image;
                case 2:
                    return MsgTypeEnum.audio;
                case 3:
                    return MsgTypeEnum.video;
                case 4:
                    return MsgTypeEnum.location;
                case 5:
                    return MsgTypeEnum.notification;
                case 6:
                    return MsgTypeEnum.file;
                case 7:
                    return MsgTypeEnum.avchat;
                default:
                    switch (i) {
                        case 10:
                            return MsgTypeEnum.tip;
                        case 11:
                            return MsgTypeEnum.robot;
                        case 12:
                            return MsgTypeEnum.nrtc_netcall;
                        default:
                            return MsgTypeEnum.undef;
                    }
            }
        }
        return MsgTypeEnum.custom;
    }

    public static boolean d(ArrayList<com.netease.nimlib.v2.i.a.a> arrayList) {
        Set<String> setH = h(arrayList);
        return setH == null || setH.isEmpty();
    }

    public static boolean d(String str) {
        int iLastIndexOf = str.lastIndexOf(HXBridgeUtil.SPLIT_MARK);
        if (iLastIndexOf >= 0 && iLastIndexOf < str.length() - 1) {
            String strSubstring = str.substring(iLastIndexOf + 1);
            if (strSubstring.contains("?")) {
                strSubstring = strSubstring.substring(0, strSubstring.indexOf("?"));
            }
            try {
                return new String(Base64.decode(strSubstring, 0)).contains(NimNosSceneKeyConstant.NIM_SECURITY_PREFIX);
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static void a(ArrayList<SystemMessage> arrayList) {
        Iterator<SystemMessage> it = arrayList.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }

    public static void a(SystemMessage systemMessage) {
        if (systemMessage.getType() == SystemMessageType.AddFriend) {
            String attach = systemMessage.getAttach();
            if (TextUtils.isEmpty(attach)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(attach);
                int i = jSONObject.getInt("vt");
                JSONObject jSONObject2 = jSONObject.getJSONObject("serverex");
                String string = null;
                if (jSONObject2 != null && jSONObject2.getInt("0") == 1) {
                    string = jSONObject2.getString("1");
                }
                systemMessage.setAttachObject(new AddFriendNotify(systemMessage.getFromAccount(), AddFriendNotify.Event.eventOfValue((byte) i), systemMessage.getContent(), string));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public static void a(com.netease.nimlib.push.packet.b.c cVar) {
        if (com.netease.nimlib.e.h() && cVar.g(14)) {
            long jE = cVar.e(14);
            String strC = cVar.c(2);
            if (jE > UserInfoDBHelper.getUpdateTimeTag(strC)) {
                com.netease.nimlib.user.c.a(strC);
            }
        }
    }

    public static String a(CustomMessageConfig customMessageConfig, String str, Boolean bool) {
        if (customMessageConfig == null) {
            return "";
        }
        HashMap map = new HashMap();
        boolean z = customMessageConfig.enableHistory;
        if (!z) {
            map.put(CustomMessageConfig.KEY_ENABLE_HISTORY, Boolean.valueOf(z));
        }
        boolean z2 = customMessageConfig.enableRoaming;
        if (!z2) {
            map.put(CustomMessageConfig.KEY_ENABLE_ROAMING, Boolean.valueOf(z2));
        }
        boolean z3 = customMessageConfig.enableSelfSync;
        if (!z3) {
            map.put(CustomMessageConfig.KEY_ENABLE_SELF_SYNC, Boolean.valueOf(z3));
        }
        boolean z4 = customMessageConfig.enablePush;
        if (!z4) {
            map.put(CustomMessageConfig.KEY_ENABLE_PUSH, Boolean.valueOf(z4));
        }
        boolean z5 = customMessageConfig.enablePersist;
        if (!z5) {
            map.put(CustomMessageConfig.KEY_ENABLE_PERSIST, Boolean.valueOf(z5));
        }
        boolean z6 = customMessageConfig.enablePushNick;
        if (!z6) {
            map.put(CustomMessageConfig.KEY_ENABLE_PUSH_NICK, Boolean.valueOf(z6));
        }
        boolean z7 = customMessageConfig.enableUnreadCount;
        if (!z7) {
            map.put(CustomMessageConfig.KEY_ENABLE_UNREAD_COUNT, Boolean.valueOf(z7));
        }
        boolean z8 = customMessageConfig.enableRoute;
        if (!z8) {
            map.put(CustomMessageConfig.KEY_ENABLE_ROUTE, Boolean.valueOf(z8));
        }
        if (str != null) {
            map.put(CustomMessageConfig.KEY_V2_ROUTE_ENV, str);
        }
        if (bool != null) {
            map.put(CustomMessageConfig.KEY_V2_CONVERSATION_UPDATE_ENABLED, bool);
        }
        String strA = a(map);
        return strA != null ? strA : "";
    }

    public static String a(MemberPushOption memberPushOption) {
        if (memberPushOption == null) {
            return "";
        }
        HashMap map = new HashMap();
        map.put(IMMessageImpl.KEY_IS_FORCE_PUSH, Boolean.valueOf(memberPushOption.isForcePush()));
        map.put(IMMessageImpl.KEY_FORCE_PUSH_CONTENT, memberPushOption.getForcePushContent());
        map.put(IMMessageImpl.KEY_FORCE_PUSH_LIST, e(memberPushOption.getForcePushList()));
        String strA = a(map);
        return strA != null ? strA : "";
    }

    public static String a(NIMAntiSpamOption nIMAntiSpamOption) {
        return a(nIMAntiSpamOption, (String) null, (String) null);
    }

    public static String a(NIMAntiSpamOption nIMAntiSpamOption, String str, String str2) {
        if (nIMAntiSpamOption == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("k_ye", Boolean.valueOf(nIMAntiSpamOption.enable));
        map.put("k_asc", nIMAntiSpamOption.content);
        map.put("k_as_id", nIMAntiSpamOption.antiSpamConfigId);
        if (str != null) {
            map.put("KEY_V2_ANTISPAM_CHEATING", str);
        }
        if (str2 != null) {
            map.put("KEY_V2_ANTISPAM_EXTENSION", str2);
        }
        return a(map);
    }

    public static List<String> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.getString(i));
            }
        } catch (JSONException e) {
            com.netease.nimlib.log.c.b.a.f("MsgHelper", "getListFromJsonString exception =" + e.getMessage());
        }
        return arrayList;
    }

    public static String a(Map map) {
        if (map != null && !map.isEmpty()) {
            try {
                return b(map).toString();
            } catch (Exception e) {
                com.netease.nimlib.log.c.b.a.f("MsgHelper", "getJsonStringFromMap exception =" + e.getMessage());
            }
        }
        return null;
    }

    private static Map<String, Object> a(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap(jSONObject.length());
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONArray) {
                map.put(next, a((JSONArray) obj));
            } else if (obj instanceof JSONObject) {
                map.put(next, a((JSONObject) obj));
            } else {
                map.put(next, obj);
            }
        }
        return map;
    }

    private static List a(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            Object obj = jSONArray.get(i);
            if (obj instanceof JSONArray) {
                arrayList.add(a((JSONArray) obj));
            } else if (obj instanceof JSONObject) {
                arrayList.add(a((JSONObject) obj));
            } else {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static String a(SessionTypeEnum sessionTypeEnum, String str) {
        String str2;
        if (sessionTypeEnum == null || TextUtils.isEmpty(str)) {
            return "";
        }
        int i = AnonymousClass1.f16713a[sessionTypeEnum.ordinal()];
        if (i == 1) {
            str2 = "p2p";
        } else if (i == 2) {
            str2 = "team";
        } else {
            if (i != 3) {
                return "";
            }
            str2 = "super_team";
        }
        return str2 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + str;
    }

    public static a a(List<IMMessageImpl> list, Set<String> set) {
        if (set != null && !set.isEmpty()) {
            a aVar = new a(new ArrayList(), new ArrayList());
            for (IMMessageImpl iMMessageImpl : list) {
                if (set.contains(iMMessageImpl.getUuid())) {
                    aVar.f16714a.add(iMMessageImpl);
                } else {
                    aVar.f16715b.add(iMMessageImpl);
                }
            }
            return aVar;
        }
        return new a(list);
    }

    public static synchronized void a(IMMessageFilter iMMessageFilter) {
        f16711a = iMMessageFilter;
        if (iMMessageFilter != null) {
            com.netease.nimlib.log.c.b.a.N("register IMMessageFilter");
        } else {
            com.netease.nimlib.log.c.b.a.N("unregister IMMessageFilter");
        }
    }

    public static boolean a(IMMessage iMMessage) {
        IMMessageFilter iMMessageFilter = f16711a;
        if (iMMessageFilter == null || iMMessage == null) {
            return false;
        }
        return iMMessageFilter.shouldIgnore(iMMessage);
    }

    public static synchronized void a(ShowNotificationWhenRevokeFilter showNotificationWhenRevokeFilter) {
        f16712b = showNotificationWhenRevokeFilter;
        if (showNotificationWhenRevokeFilter != null) {
            com.netease.nimlib.log.c.b.a.N("register ShowNotificationWhenRevokeFilter");
        } else {
            com.netease.nimlib.log.c.b.a.N("unregister ShowNotificationWhenRevokeFilter");
        }
    }

    public static boolean a(RevokeMsgNotification revokeMsgNotification) {
        ShowNotificationWhenRevokeFilter showNotificationWhenRevokeFilter = f16712b;
        if (showNotificationWhenRevokeFilter == null) {
            return true;
        }
        return showNotificationWhenRevokeFilter.showNotification(revokeMsgNotification);
    }

    public static boolean a(com.netease.nimlib.v2.i.a.a aVar, boolean z) {
        SessionTypeEnum conversationTypeV1;
        if (aVar != null) {
            String sessionId = aVar.getSessionId();
            if (!TextUtils.isEmpty(sessionId) && (conversationTypeV1 = aVar.getConversationTypeV1()) != null && aVar.getDirect() != MsgDirectionEnum.Out) {
                boolean zIsEnableUnreadCount = aVar.isEnableUnreadCount();
                if (MsgTypeEnum.notification == aVar.getMessageTypeV1()) {
                    zIsEnableUnreadCount &= com.netease.nimlib.c.f().teamNotificationMessageMarkUnread;
                }
                if (zIsEnableUnreadCount && z && com.netease.nimlib.c.f().sessionReadAck) {
                    return aVar.getCreateTime() > MsgDBHelper.querySessionReadTimeTag(sessionId, conversationTypeV1);
                }
                return zIsEnableUnreadCount;
            }
        }
        return false;
    }

    public static boolean a(com.netease.nimlib.v2.i.a.a aVar, boolean z, long j) {
        if (aVar == null || TextUtils.isEmpty(aVar.getSessionId()) || aVar.getConversationTypeV1() == null || aVar.getDirect() == MsgDirectionEnum.Out) {
            return false;
        }
        boolean zIsEnableUnreadCount = aVar.isEnableUnreadCount();
        if (MsgTypeEnum.notification == aVar.getMessageTypeV1()) {
            zIsEnableUnreadCount &= com.netease.nimlib.c.f().teamNotificationMessageMarkUnread;
        }
        if (zIsEnableUnreadCount && z && com.netease.nimlib.c.f().sessionReadAck) {
            return aVar.getCreateTime() > j;
        }
        return zIsEnableUnreadCount;
    }

    public static List<IMMessageImpl> a(List<IMMessageImpl> list, boolean z) {
        LinkedList linkedList = new LinkedList();
        if (list != null && !list.isEmpty()) {
            HashMap map = new HashMap();
            long jE = com.netease.nimlib.biz.l.E();
            if (!z) {
                for (IMMessageImpl iMMessageImpl : list) {
                    long time = iMMessageImpl.getTime();
                    if (jE < time) {
                        SessionTypeEnum sessionType = iMMessageImpl.getSessionType();
                        String sessionId = iMMessageImpl.getSessionId();
                        if (time > 0 && sessionType != null && !TextUtils.isEmpty(sessionId)) {
                            String str = sessionType.getValue() + HXBridgeUtil.UNDERLINE_STR + sessionId;
                            Long lValueOf = (Long) map.get(str);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(MsgDBHelper.getClearSessionTime(sessionId, sessionType));
                                map.remove(str);
                                map.put(str, lValueOf);
                            }
                            if (lValueOf.longValue() >= time) {
                            }
                        }
                        linkedList.add(iMMessageImpl);
                    }
                }
            } else {
                linkedList.addAll(list);
            }
            Set<String> setHasDeleteTag = MsgDBHelper.hasDeleteTag(linkedList);
            if (setHasDeleteTag != null && !setHasDeleteTag.isEmpty()) {
                int size = setHasDeleteTag.size();
                Iterator it = linkedList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    IMMessageImpl iMMessageImpl2 = (IMMessageImpl) it.next();
                    if (iMMessageImpl2 != null && setHasDeleteTag.contains(iMMessageImpl2.getUuid())) {
                        it.remove();
                        i++;
                        if (i >= size) {
                            break;
                        }
                    }
                }
            }
        }
        return linkedList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(Pair pair, com.netease.nimlib.v2.i.a.a aVar) {
        return Boolean.valueOf(aVar != null && ((String) pair.first).equals(aVar.getSessionId()) && pair.second == aVar.getConversationTypeV1());
    }

    public static Map<String, ArrayList<com.netease.nimlib.v2.i.a.a>> a(Collection<com.netease.nimlib.v2.i.a.a> collection) {
        return com.netease.nimlib.o.f.a((Collection) collection, true, new f.b() { // from class: c95
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return j.j((a) obj);
            }
        });
    }

    public static void a(com.netease.nimlib.v2.i.a.a aVar, int i) {
        StringBuilder sb = new StringBuilder();
        if (i == 200) {
            sb.append("send message ack: ");
        } else {
            sb.append("send message failed: ");
            sb.append("[");
            sb.append("response code = ");
            sb.append(i);
            sb.append("] ");
        }
        sb.append("[");
        sb.append(aVar.getConversationTypeV1());
        sb.append(" ");
        sb.append(aVar.getSessionId());
        sb.append(" ");
        sb.append(aVar.getMessageClientId());
        sb.append(" ");
        sb.append(aVar.getCallbackExtension());
        sb.append("]");
        com.netease.nimlib.log.c.b.a.N(sb.toString());
    }

    public static String a(FileAttachment fileAttachment, String str) {
        if (str == null) {
            return null;
        }
        if (com.netease.nimlib.biz.b.b.a().b()) {
            return str;
        }
        if (!(fileAttachment instanceof ImageAttachment)) {
            return fileAttachment instanceof VideoAttachment ? com.netease.nimlib.net.a.c.d.b(str) : str;
        }
        ImageAttachment imageAttachment = (ImageAttachment) fileAttachment;
        return com.netease.nimlib.net.a.c.d.a(str, imageAttachment.getWidth(), imageAttachment.getHeight());
    }
}
