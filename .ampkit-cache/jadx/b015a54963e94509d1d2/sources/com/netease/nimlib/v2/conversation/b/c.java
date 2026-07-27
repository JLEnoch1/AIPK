package com.netease.nimlib.v2.conversation.b;

import android.content.ContentValues;
import android.text.TextUtils;
import com.netease.nimlib.sdk.msg.MessageBuilder;
import com.netease.nimlib.sdk.msg.constant.MsgDirectionEnum;
import com.netease.nimlib.sdk.msg.constant.RevokeType;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType;
import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMLastMessageState;
import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation;
import com.netease.nimlib.sdk.v2.conversation.model.V2NIMLastMessage;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageRefer;
import com.netease.nimlib.sdk.v2.message.config.V2NIMMessageRobotConfig;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageSendingState;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageType;
import com.netease.nimlib.sdk.v2.utils.V2NIMConversationIdUtil;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.session.ac;
import com.netease.nimlib.session.g;
import com.netease.nimlib.session.j;
import com.netease.nimlib.session.u;
import com.netease.nimlib.v2.conversation.cache.V2ConversationDBHelper;
import com.netease.nimlib.v2.i.b.i;
import com.qq.e.comm.managers.setting.GlobalSetting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c implements V2NIMConversation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17100a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f17102c;
    private String d;
    private boolean e;
    private boolean f;
    private List<String> g;
    private String j;
    private V2NIMLastMessage k;
    private int l;
    private long m;
    private long n;
    private long o;
    private int p;
    private transient com.netease.nimlib.push.packet.b.c q;
    private boolean r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private V2NIMConversationType f17101b = V2NIMConversationType.V2NIM_CONVERSATION_TYPE_UNKNOWN;
    private String h = "";
    private String i = "";

    public c() {
        this.q = null;
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.q = cVar;
        cVar.a(2, 0L);
        this.q.a(3, 0L);
        this.q.a(4, 0L);
        this.q.a(5, 0L);
        this.q.a(7, 0L);
        this.q.a(8, 0L);
        this.q.a(9, 0L);
        this.q.a(11, 0L);
        this.q.a(12, 0L);
        this.q.a(13, 0L);
    }

    private static long a(boolean z, long j) {
        return z ? j + 1000000000000000L : j;
    }

    public static IMMessageImpl f(String str) {
        SessionTypeEnum sessionTypeEnumSessionTypeV1;
        if (TextUtils.isEmpty(str) || (sessionTypeEnumSessionTypeV1 = V2NIMConversationIdUtil.sessionTypeV1(V2NIMConversationIdUtil.conversationType(str))) == null) {
            return null;
        }
        return MsgDBHelper.queryLatestMessage(V2NIMConversationIdUtil.conversationTargetId(str), sessionTypeEnumSessionTypeV1.getValue());
    }

    private static Integer g(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                return Integer.valueOf(Integer.parseInt(str));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    private static long h(String str) {
        if (str == null || str.isEmpty()) {
            return 0L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    public void a(String str) {
        this.f17100a = str;
    }

    public void b(String str) {
        this.f17102c = str;
    }

    public void c(String str) {
        this.d = str;
    }

    public void d(String str) {
        if (str == null) {
            this.h = "";
        } else {
            this.h = str;
        }
    }

    public void e(String str) {
        if (str == null) {
            this.i = "";
        } else {
            this.i = str;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return Objects.equals(this.f17100a, ((c) obj).f17100a);
        }
        return false;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation
    public String getAvatar() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation
    public String getConversationId() {
        return this.f17100a;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation
    public long getCreateTime() {
        return this.n;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation
    public List<String> getGroupIds() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation
    public V2NIMLastMessage getLastMessage() {
        return this.k;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation
    public String getLocalExtension() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation
    public String getName() {
        return this.f17102c;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation
    public String getServerExtension() {
        return this.i;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation
    public long getSortOrder() {
        return this.m;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation
    public V2NIMConversationType getType() {
        return this.f17101b;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation
    public int getUnreadCount() {
        return this.l;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation
    public long getUpdateTime() {
        return this.o;
    }

    public int hashCode() {
        return Objects.hash(this.f17100a);
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation
    public boolean isMute() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation
    public boolean isStickTop() {
        return this.f;
    }

    public String toString() {
        return "V2NIMConversationImpl{conversationId='" + this.f17100a + "', type=" + this.f17101b + ", name='" + this.f17102c + "', avatar='" + this.d + "', mute=" + this.e + ", stickTop=" + this.f + ", groupIds=" + this.g + ", localExtension='" + this.h + "', serverExtension='" + this.i + "', lastMessage=" + this.k + ", unreadCount=" + this.l + ", sortOrder=" + this.m + ", createTime=" + this.n + ", updateTime=" + this.o + ", deleteFlag=" + this.p + ", fieldVersion=" + this.q + ", isLocal=" + this.r + '}';
    }

    public void a(V2NIMConversationType v2NIMConversationType) {
        this.f17101b = v2NIMConversationType;
    }

    public void b(boolean z) {
        this.f = z;
    }

    public void c(long j) {
        this.o = j;
    }

    public void a(boolean z) {
        this.e = z;
    }

    public ContentValues b(List<String> list) {
        a(list);
        ContentValues contentValues = new ContentValues();
        contentValues.put("group_ids", V2ConversationDBHelper.getInstance().toJsonArray(list));
        return contentValues;
    }

    public int c() {
        return this.p;
    }

    public boolean d() {
        return this.r;
    }

    public void a(List<String> list) {
        this.g = list;
    }

    public void c(int i) {
        this.p = i;
    }

    public void a(String str, int i, boolean z) {
        if (z) {
            a(str, i);
        } else {
            b(str, i);
        }
    }

    public void c(boolean z) {
        this.r = z;
    }

    private void b(String str, int i) {
        long createTime;
        V2NIMMessageRefer messageRefer;
        com.netease.nimlib.log.c.b.a.d("V2NIMConversation", "setLastMessageFromRemote lastMessageProperty = " + str + " lastMessageStatus = " + i);
        V2NIMLastMessageState v2NIMLastMessageState = V2NIMLastMessageState.V2NIM_LAST_MESSAGE_STATE_CLIENT_FILL;
        if (i == v2NIMLastMessageState.getValue()) {
            com.netease.nimlib.log.c.b.a.d("V2NIMConversation", "setLastMessageFromRemote lastMessageStatus == V2NIM_MESSAGE_STATE_BACKFILL");
            IMMessageImpl iMMessageImplF = f(this.f17100a);
            this.j = a(iMMessageImplF, com.netease.nimlib.e.b());
            this.k = a(iMMessageImplF, v2NIMLastMessageState);
            return;
        }
        c cVar = (c) com.netease.nimlib.v2.conversation.cache.a.a().a(this.f17100a);
        if (cVar != null) {
            this.j = cVar.j;
            this.k = cVar.k;
        }
        if (cVar == null || cVar.getLastMessage() == null || (messageRefer = cVar.getLastMessage().getMessageRefer()) == null) {
            createTime = 0;
        } else {
            createTime = messageRefer.getCreateTime();
            com.netease.nimlib.log.c.b.a.d("V2NIMConversation", "setLastMessageFromRemote currentLastMsgTime = " + createTime);
        }
        if (i == V2NIMLastMessageState.V2NIM_MESSAGE_STATE_REVOKED.getValue()) {
            f fVarA = a(str, this.f17100a);
            if (fVarA == null || fVarA.getMessageRefer() == null) {
                return;
            }
            long createTime2 = fVarA.getMessageRefer().getCreateTime();
            com.netease.nimlib.log.c.b.a.d("V2NIMConversation", "setLastMessageFromRemote lastMessageStatus == V2NIM_MESSAGE_STATE_REVOKED revokeMsgTime = " + createTime2 + " currentLastMsgTime = " + createTime);
            if (createTime2 >= createTime) {
                com.netease.nimlib.log.c.b.a.d("V2NIMConversation", "setLastMessageFromRemote lastMessageStatus == V2NIM_MESSAGE_STATE_REVOKED and revokeMsgTime >= currentLastMsgTime");
                this.j = str;
                this.k = fVarA;
                return;
            }
            com.netease.nimlib.log.c.b.a.d("V2NIMConversation", "setLastMessageFromRemote lastMessageStatus == V2NIM_MESSAGE_STATE_REVOKED and revokeMsgTime < currentLastMsgTime");
            return;
        }
        f fVarA2 = a(str, V2NIMLastMessageState.V2NIM_MESSAGE_STATE_DEFAULT);
        if (fVarA2 == null) {
            this.j = str;
            this.k = null;
        } else {
            if (fVarA2.getMessageRefer() == null || fVarA2.getMessageRefer().getCreateTime() < createTime) {
                return;
            }
            com.netease.nimlib.log.c.b.a.d("V2NIMConversation", "setLastMessageFromRemote lastMessageStatus == V2NIM_MESSAGE_STATE_DEFAULT and lastMsgTime >= currentLastMsgTime");
            this.j = str;
            this.k = fVarA2;
        }
    }

    public static List<V2NIMConversation> c(List<com.netease.nimlib.push.packet.b.c> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<com.netease.nimlib.push.packet.b.c> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(a(it.next()));
            }
            return arrayList;
        }
        return new ArrayList();
    }

    private void a(String str, int i) {
        com.netease.nimlib.log.c.b.a.d("V2NIMConversation", "setLastMessageFromDB lastMessageProperty = " + str + " lastMessageStatus = " + i);
        V2NIMLastMessageState v2NIMLastMessageStateTypeOfValue = V2NIMLastMessageState.typeOfValue(i);
        if (v2NIMLastMessageStateTypeOfValue == V2NIMLastMessageState.V2NIM_MESSAGE_STATE_REVOKED) {
            this.j = str;
            this.k = a(str, this.f17100a);
        } else {
            this.j = str;
            this.k = a(str, v2NIMLastMessageStateTypeOfValue);
        }
    }

    public String a() {
        return this.j;
    }

    public void a(int i) {
        this.l = i;
    }

    public void a(long j) {
        this.m = j;
    }

    public void a(int i, long j) {
        this.q.a(i, j);
    }

    public static c a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        c cVar2 = new c();
        long jE = cVar.e(10);
        cVar2.a(cVar.c(1));
        if (cVar.g(2)) {
            cVar2.a(V2NIMConversationType.typeOfValue(cVar.d(2)));
            cVar2.a(2, jE);
        }
        if (cVar.g(8)) {
            cVar2.b(cVar.d(8) == 1);
            cVar2.a(8, jE);
        }
        if (cVar.g(4)) {
            String strC = cVar.c(4);
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(strC)) {
                try {
                    JSONArray jSONArray = new JSONArray(strC);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        arrayList.add(jSONArray.optString(i));
                    }
                } catch (Throwable th) {
                    com.netease.nimlib.log.c.b.a.f("V2NIMConversation", "fromProperty error = " + th);
                }
            }
            cVar2.a(arrayList);
            cVar2.a(4, jE);
        }
        if (cVar.g(3)) {
            cVar2.e(cVar.c(3));
            cVar2.a(3, jE);
        }
        if (cVar.g(7)) {
            cVar2.a(cVar.d(7));
            cVar2.a(7, jE);
        }
        if (cVar.g(9)) {
            cVar2.a(cVar.e(9));
            cVar2.a(9, jE);
        }
        if (cVar.g(12)) {
            cVar2.b(cVar.e(12));
            cVar2.a(12, jE);
        }
        if (cVar.g(13)) {
            cVar2.c(cVar.e(13));
            cVar2.a(13, jE);
        }
        if (cVar.g(11)) {
            cVar2.c(cVar.d(11));
            cVar2.a(11, jE);
        }
        if (cVar.g(5)) {
            cVar2.a(cVar.c(5), cVar.d(6), false);
            cVar2.a(5, jE);
        }
        return cVar2;
    }

    public int b() {
        V2NIMLastMessageState lastMessageState;
        V2NIMLastMessage v2NIMLastMessage = this.k;
        if (v2NIMLastMessage != null && (lastMessageState = v2NIMLastMessage.getLastMessageState()) != null) {
            return lastMessageState.getValue();
        }
        return V2NIMLastMessageState.V2NIM_MESSAGE_STATE_DEFAULT.getValue();
    }

    public ContentValues b(int i) {
        a(i);
        ContentValues contentValues = new ContentValues();
        contentValues.put("unread_count", Integer.valueOf(i));
        return contentValues;
    }

    public void b(long j) {
        this.n = j;
    }

    public boolean b(int i, long j) {
        return this.q.e(i) < j;
    }

    private static f b(com.netease.nimlib.v2.i.b.d dVar) {
        if (dVar == null) {
            return null;
        }
        f fVar = new f(V2NIMLastMessageState.V2NIM_MESSAGE_STATE_DEFAULT);
        if (dVar.getDirect() == MsgDirectionEnum.Out) {
            fVar.a(dVar.getSendingState());
        }
        fVar.a(dVar.getMessageConfig().isLastMessageUpdateEnabled());
        i iVar = new i(dVar.getSenderId(), dVar.getReceiverId(), dVar.getMessageClientId(), dVar.getServerIdV1(), dVar.getConversationType(), dVar.getSessionId(), dVar.getCreateTime());
        fVar.a(iVar);
        fVar.a(dVar.getMessageType());
        fVar.a(dVar.getSubType());
        fVar.a(dVar.getText());
        fVar.a(dVar.getAttachment());
        fVar.c(dVar.getServerExtension());
        fVar.d(dVar.getCallbackExtension());
        if (dVar.getMessageType() == V2NIMMessageType.V2NIM_MESSAGE_TYPE_NOTIFICATION) {
            fVar.e("");
            return fVar;
        }
        if (!Objects.equals(com.netease.nimlib.e.b(), iVar.getSenderId())) {
            String strB = com.netease.nimlib.friend.c.b(iVar.getSenderId());
            if (TextUtils.isEmpty(strB)) {
                strB = u.c().b(iVar.a(), iVar.getConversationTypeV1(), iVar.getSenderId());
            }
            fVar.e(strB);
        } else {
            fVar.e("");
        }
        return fVar;
    }

    public c a(c cVar, ContentValues contentValues) {
        boolean z;
        if (cVar == null) {
            return this;
        }
        String conversationId = cVar.getConversationId();
        if (!TextUtils.isEmpty(conversationId) && conversationId.equals(getConversationId())) {
            V2NIMLastMessage v2NIMLastMessage = cVar.k;
            boolean z2 = true;
            boolean zA = v2NIMLastMessage != null ? ((f) v2NIMLastMessage).a() : true;
            if (d() != cVar.d()) {
                c(cVar.d());
                if (contentValues != null) {
                    contentValues.put("is_local", Integer.valueOf(cVar.d() ? 1 : 0));
                }
                z = true;
            } else {
                z = false;
            }
            if (cVar.q.e(2) > this.q.e(2) && getType() != cVar.getType()) {
                a(cVar.getType());
                a(2, cVar.q.e(2));
                if (contentValues != null) {
                    contentValues.put("type", Integer.valueOf(cVar.getType().getValue()));
                }
                z = true;
            }
            if (cVar.q.e(3) > this.q.e(3) && !Objects.equals(this.i, cVar.i)) {
                e(cVar.getServerExtension());
                a(3, cVar.q.e(3));
                if (contentValues != null) {
                    contentValues.put("server_extension", cVar.getServerExtension());
                }
                z = true;
            }
            if (cVar.q.e(4) > this.q.e(4) && !Objects.equals(getGroupIds(), cVar.getGroupIds())) {
                a(cVar.getGroupIds());
                a(4, cVar.q.e(4));
                if (contentValues != null) {
                    contentValues.put("group_ids", V2ConversationDBHelper.getInstance().toJsonArray(cVar.getGroupIds()));
                }
                z = true;
            }
            if (cVar.q.e(5) > this.q.e(5) && zA && !Objects.equals(this.k, cVar.k)) {
                this.j = cVar.j;
                this.k = cVar.k;
                a(5, cVar.q.e(5));
                if (contentValues != null) {
                    contentValues.put("last_message", cVar.a());
                    contentValues.put("last_message_status", Integer.valueOf(cVar.b()));
                }
                z = true;
            }
            if (cVar.q.e(7) > this.q.e(7) && getUnreadCount() != cVar.getUnreadCount()) {
                a(cVar.getUnreadCount());
                a(7, cVar.q.e(7));
                if (contentValues != null) {
                    contentValues.put("unread_count", Integer.valueOf(cVar.getUnreadCount()));
                }
                z = true;
            }
            if (cVar.q.e(8) > this.q.e(8) && isStickTop() != cVar.isStickTop()) {
                b(cVar.isStickTop());
                a(8, cVar.q.e(8));
                if (contentValues != null) {
                    contentValues.put("stick_top", Integer.valueOf(cVar.isStickTop() ? 1 : 0));
                }
                z = true;
            }
            if (cVar.q.e(11) > this.q.e(11) && c() != cVar.c()) {
                c(cVar.c());
                a(11, cVar.q.e(11));
                z = true;
            }
            if (cVar.q.e(12) > this.q.e(12) && getCreateTime() != cVar.getCreateTime()) {
                b(cVar.getCreateTime());
                a(12, cVar.q.e(12));
                if (contentValues != null) {
                    contentValues.put("create_time", Long.valueOf(cVar.getCreateTime()));
                }
                z = true;
            }
            if (cVar.q.e(9) > this.q.e(9) && getSortOrder() != cVar.getSortOrder()) {
                a(cVar.getSortOrder());
                a(9, cVar.q.e(9));
                if (contentValues != null) {
                    contentValues.put("sort_order", Long.valueOf(cVar.getSortOrder()));
                }
                z = true;
            }
            if (cVar.q.e(13) <= this.q.e(13) || getUpdateTime() == cVar.getUpdateTime()) {
                z2 = z;
            } else {
                c(cVar.getUpdateTime());
                a(13, cVar.q.e(13));
                if (contentValues != null) {
                    contentValues.put("update_time", Long.valueOf(cVar.getUpdateTime()));
                }
            }
            if (!z2 && contentValues != null) {
                contentValues.clear();
            }
        }
        return this;
    }

    public static f a(String str, V2NIMLastMessageState v2NIMLastMessageState) {
        Boolean bool;
        Boolean boolValueOf;
        JSONObject jSONObject;
        Object objRemove;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        try {
            jSONObject = new JSONObject(str);
            boolValueOf = (!jSONObject.has("last_message_send_status") || (objRemove = jSONObject.remove("last_message_send_status")) == null) ? null : Boolean.valueOf(((Boolean) objRemove).booleanValue());
        } catch (Throwable th) {
            th = th;
            bool = null;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String string = jSONObject.getString(next);
                Integer numG = g(next);
                if (numG != null) {
                    cVar.a(numG.intValue(), string);
                }
            }
        } catch (Throwable th2) {
            bool = boolValueOf;
            th = th2;
            com.netease.nimlib.log.c.b.a.d("V2NIMConversation", "getLastMessageFromProperty error,msgPropertyStr = " + str, th);
            boolValueOf = bool;
        }
        com.netease.nimlib.v2.i.b.d dVarA = com.netease.nimlib.v2.i.a.b.a(g.a(cVar, com.netease.nimlib.e.b()));
        f fVarB = b(dVarA);
        if (fVarB != null) {
            if (!dVarA.getMessageConfig().isHistoryEnabled()) {
                v2NIMLastMessageState = V2NIMLastMessageState.V2NIM_LAST_MESSAGE_STATE_CLIENT_FILL;
            }
            fVarB.a(v2NIMLastMessageState);
            if (boolValueOf != null) {
                fVarB.a(boolValueOf.booleanValue() ? V2NIMMessageSendingState.V2NIM_MESSAGE_SENDING_STATE_SUCCEEDED : V2NIMMessageSendingState.V2NIM_MESSAGE_SENDING_STATE_FAILED);
            } else {
                fVarB.a(dVarA.getDirect() == MsgDirectionEnum.Out ? V2NIMMessageSendingState.V2NIM_MESSAGE_SENDING_STATE_SUCCEEDED : null);
            }
        }
        return fVarB;
    }

    public static f a(IMMessageImpl iMMessageImpl, V2NIMLastMessageState v2NIMLastMessageState) {
        if (iMMessageImpl == null) {
            return null;
        }
        com.netease.nimlib.v2.i.b.d dVarA = com.netease.nimlib.v2.i.a.b.a(iMMessageImpl);
        f fVarB = b(dVarA);
        if (fVarB != null) {
            fVarB.a(v2NIMLastMessageState);
            if (dVarA.getDirect() == MsgDirectionEnum.Out) {
                fVarB.a(dVarA.getSendingState());
            }
        }
        return fVarB;
    }

    public static f a(String str, String str2) {
        String str3;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        f fVar = new f(V2NIMLastMessageState.V2NIM_MESSAGE_STATE_REVOKED);
        try {
            JSONObject jSONObject = new JSONObject(str);
            long jOptLong = jSONObject.optLong(AgooConstants.ACK_PACK_NOBIND);
            int iOptInt = jSONObject.optInt("1");
            String strOptString = jSONObject.optString("2");
            String strOptString2 = jSONObject.optString("3");
            String strOptString3 = jSONObject.optString("4");
            String strOptString4 = jSONObject.optString("5");
            long jH = h(jSONObject.optString(AgooConstants.ACK_BODY_NULL));
            String strOptString5 = jSONObject.optString(AgooConstants.ACK_REMOVE_PACKAGE);
            String strOptString6 = jSONObject.optString("16");
            String str4 = TextUtils.isEmpty(strOptString6) ? strOptString2 : strOptString6;
            String strOptString7 = jSONObject.optString(AgooConstants.REPORT_ENCRYPT_FAIL);
            String str5 = str4;
            try {
                i iVar = new i(strOptString2, strOptString, strOptString5, jH, V2NIMConversationIdUtil.conversationType(str2), V2NIMConversationIdUtil.conversationTargetId(str2), jOptLong);
                fVar.a(iVar);
                fVar.a(V2NIMMessageType.V2NIM_MESSAGE_TYPE_INVALID);
                fVar.b(str5);
                fVar.a(com.netease.nimlib.v2.i.a.b.a(RevokeType.typeOfValue(iOptInt)));
                fVar.a(strOptString3);
                fVar.c(strOptString4);
                fVar.d(strOptString7);
                if (!Objects.equals(com.netease.nimlib.e.b(), str5)) {
                    String strB = com.netease.nimlib.friend.c.b(str5);
                    if (TextUtils.isEmpty(strB)) {
                        strB = u.c().a(iVar.a(), iVar.getConversationTypeV1(), str5);
                    }
                    fVar.e(strB);
                } else {
                    fVar.e("");
                }
                str3 = "V2NIMConversation";
                try {
                    com.netease.nimlib.log.c.b.a.d(str3, "getRevokeLastMessageFromProperty message = " + fVar);
                } catch (Throwable th) {
                    th = th;
                    com.netease.nimlib.log.c.b.a.d(str3, "getRevokeLastMessageFromProperty error,propertyStr = " + str, th);
                }
            } catch (Throwable th2) {
                th = th2;
                str3 = "V2NIMConversation";
            }
        } catch (Throwable th3) {
            th = th3;
            str3 = "V2NIMConversation";
        }
        return fVar;
    }

    public static c a(com.netease.nimlib.v2.i.b.d dVar) {
        if (dVar == null) {
            return null;
        }
        c cVar = new c();
        cVar.a(dVar.getConversationId());
        cVar.a(dVar.getConversationType());
        f fVarB = b(dVar);
        fVarB.a(V2NIMLastMessageState.V2NIM_LAST_MESSAGE_STATE_CLIENT_FILL);
        cVar.k = fVarB;
        cVar.j = a(dVar, com.netease.nimlib.e.b());
        cVar.a(a(false, dVar.getCreateTime()));
        cVar.b(dVar.getCreateTime());
        cVar.c(dVar.getCreateTime());
        cVar.c(true);
        return cVar;
    }

    public void a(com.netease.nimlib.v2.i.b.d dVar, V2NIMLastMessageState v2NIMLastMessageState, ContentValues contentValues) {
        if (dVar == null) {
            return;
        }
        f fVarB = b(dVar);
        fVarB.a(v2NIMLastMessageState);
        if (fVarB.equals(this.k)) {
            return;
        }
        this.k = fVarB;
        this.j = a(dVar, com.netease.nimlib.e.b());
        this.o = com.netease.nimlib.n.f.a.b();
        com.netease.nimlib.log.c.b.a.d("V2NIMConversation", "updateConversationByV2Message conversationId = " + this.f17100a + " updateTime = " + this.o + "message.getCreateTime() = " + dVar.getCreateTime());
        a(a(isStickTop(), dVar.getCreateTime()));
        if (contentValues != null) {
            contentValues.put("last_message", this.j);
            contentValues.put("sort_order", Long.valueOf(getSortOrder()));
            contentValues.put("last_message_status", Integer.valueOf(v2NIMLastMessageState.getValue()));
            contentValues.put("update_time", Long.valueOf(this.o));
        }
    }

    public void a(String str, ContentValues contentValues) {
        IMMessageImpl iMMessageImplF = f(str);
        this.j = MessageBuilder.convertMessageToJson(iMMessageImplF);
        V2NIMLastMessageState v2NIMLastMessageState = V2NIMLastMessageState.V2NIM_LAST_MESSAGE_STATE_CLIENT_FILL;
        this.k = a(iMMessageImplF, v2NIMLastMessageState);
        this.o = com.netease.nimlib.n.f.a.b();
        if (contentValues != null) {
            contentValues.put("last_message", this.j);
            contentValues.put("last_message_status", Integer.valueOf(v2NIMLastMessageState.getValue()));
            contentValues.put("update_time", Long.valueOf(this.o));
        }
    }

    public void a(String str, String str2, ContentValues contentValues) {
        this.j = str2;
        this.k = a(str2, str);
        this.o = com.netease.nimlib.n.f.a.b();
        if (contentValues != null) {
            contentValues.put("last_message", str2);
            contentValues.put("last_message_status", Integer.valueOf(V2NIMLastMessageState.V2NIM_MESSAGE_STATE_REVOKED.getValue()));
            contentValues.put("update_time", Long.valueOf(this.o));
        }
    }

    public void a(ContentValues contentValues) {
        this.j = null;
        this.k = null;
        this.l = 0;
        this.o = com.netease.nimlib.n.f.a.b();
        if (contentValues != null) {
            contentValues.put("last_message", (String) null);
            contentValues.put("last_message_status", Integer.valueOf(V2NIMLastMessageState.V2NIM_MESSAGE_STATE_DEFAULT.getValue()));
            contentValues.put("unread_count", (Integer) 0);
            contentValues.put("update_time", Long.valueOf(this.o));
        }
    }

    private static String a(IMMessageImpl iMMessageImpl, String str) {
        return a(com.netease.nimlib.v2.i.a.b.a(iMMessageImpl), str);
    }

    private static String a(com.netease.nimlib.v2.i.b.d dVar, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0", dVar.getConversationTypeV1().getValue());
            jSONObject.put("1", dVar.getSessionId());
            jSONObject.put("2", dVar.getSenderId());
            jSONObject.put("4", dVar.a());
            if (dVar.getSessionId().equals(str)) {
                jSONObject.put("5", com.netease.nimlib.push.c.c());
            }
            String strB = dVar.b();
            if (!TextUtils.isEmpty(strB)) {
                jSONObject.put(GlobalSetting.NATIVE_UNIFIED_AD, strB);
            }
            jSONObject.put(GlobalSetting.UNIFIED_BANNER_AD, dVar.getCreateTime());
            jSONObject.put("8", dVar.getMessageTypeV1().getValue());
            String text = dVar.getText();
            if (!TextUtils.isEmpty(text)) {
                jSONObject.put("9", text);
            }
            String attachmentText = dVar.getAttachmentText();
            if (!TextUtils.isEmpty(attachmentText)) {
                jSONObject.put(AgooConstants.ACK_REMOVE_PACKAGE, attachmentText);
            }
            jSONObject.put(AgooConstants.ACK_BODY_NULL, dVar.getMessageClientId());
            jSONObject.put(AgooConstants.ACK_PACK_NULL, dVar.getMessageServerId());
            String serverExtension = dVar.getServerExtension();
            if (!TextUtils.isEmpty(serverExtension)) {
                jSONObject.put(AgooConstants.ACK_PACK_ERROR, serverExtension);
            }
            boolean z = true;
            if (dVar.getPushConfig().isPushEnabled()) {
                jSONObject.put("107", 1);
                if (!TextUtils.isEmpty(dVar.getPushConfig().getPushContent())) {
                    jSONObject.put("17", dVar.getPushConfig().getPushContent());
                }
                if (!TextUtils.isEmpty(dVar.getPushConfig().getPushPayload())) {
                    jSONObject.put("16", dVar.getPushConfig().getPushPayload());
                }
                jSONObject.put("110", dVar.getPushConfig().isPushNickEnabled() ? 1 : 0);
            } else {
                jSONObject.put("107", 0);
            }
            jSONObject.put("20", dVar.getPushConfig().isForcePush() ? 1 : 0);
            if (!TextUtils.isEmpty(dVar.getPushConfig().getForcePushContent())) {
                jSONObject.put("19", dVar.getPushConfig().getForcePushContent());
            }
            List<String> forcePushAccountIds = dVar.getPushConfig().getForcePushAccountIds();
            jSONObject.put("18", forcePushAccountIds == null ? "#%@all@%#" : j.e(forcePushAccountIds));
            if (dVar.getAntispamConfig() != null) {
                if (dVar.getAntispamConfig().isAntispamEnabled()) {
                    jSONObject.put("25", 1);
                    if (!TextUtils.isEmpty(dVar.getAntispamConfig().getAntispamCustomMessage())) {
                        jSONObject.put(AgooConstants.REPORT_MESSAGE_NULL, 1);
                        jSONObject.put(AgooConstants.REPORT_ENCRYPT_FAIL, dVar.getAntispamConfig().getAntispamCustomMessage());
                    } else {
                        jSONObject.put(AgooConstants.REPORT_MESSAGE_NULL, 0);
                    }
                    if (!TextUtils.isEmpty(dVar.getAntispamConfig().getAntispamBusinessId())) {
                        jSONObject.put(AgooConstants.REPORT_DUPLICATE_FAIL, dVar.getAntispamConfig().getAntispamBusinessId());
                    }
                } else {
                    jSONObject.put("25", 0);
                }
                if (dVar.getAntispamConfig() != null) {
                    jSONObject.put("42", dVar.getAntispamConfig().getAntispamCheating());
                }
                jSONObject.put("44", dVar.getAntispamConfig().getAntispamExtension());
            }
            jSONObject.put("106", dVar.isInBlackList() ? 1 : 0);
            jSONObject.put("109", dVar.getMessageConfig().isUnreadEnabled() ? 1 : 0);
            jSONObject.put("28", dVar.getMessageConfig().isLastMessageUpdateEnabled() ? 1 : 0);
            V2NIMMessageRefer threadReply = dVar.getThreadReply();
            if (threadReply != null) {
                jSONObject.put("29", threadReply.getSenderId());
                jSONObject.put("30", threadReply.getReceiverId());
                jSONObject.put("31", threadReply.getCreateTime());
                jSONObject.put("32", threadReply.getMessageServerId());
                jSONObject.put("33", threadReply.getMessageClientId());
            }
            V2NIMMessageRefer threadRoot = dVar.getThreadRoot();
            if (threadRoot != null) {
                jSONObject.put("34", threadRoot.getSenderId());
                jSONObject.put("35", threadRoot.getReceiverId());
                jSONObject.put("36", threadRoot.getCreateTime());
                jSONObject.put("37", threadRoot.getMessageServerId());
                jSONObject.put("38", threadRoot.getMessageClientId());
            }
            jSONObject.put("39", dVar.e() ? 1 : 0);
            String callbackExtension = dVar.getCallbackExtension();
            if (!TextUtils.isEmpty(callbackExtension)) {
                jSONObject.put("40", callbackExtension);
            }
            int subType = dVar.getSubType();
            if (subType > 0) {
                jSONObject.put("41", subType);
            }
            String env = dVar.getEnv();
            if (!TextUtils.isEmpty(env)) {
                jSONObject.put("43", env);
            }
            ac timeConsumingStatistics = dVar.getTimeConsumingStatistics();
            if (timeConsumingStatistics != null) {
                jSONObject.put("46", timeConsumingStatistics.d().toString());
            }
            V2NIMMessageRobotConfig robotConfig = dVar.getRobotConfig();
            if (robotConfig != null) {
                jSONObject.put("47", robotConfig.getFunction());
                jSONObject.put("48", robotConfig.getTopic());
                jSONObject.put("49", robotConfig.getCustomContent());
                jSONObject.put("50", robotConfig.getAccountId());
            }
            if (dVar.getDirect() == MsgDirectionEnum.Out) {
                if (dVar.getSendingState() != V2NIMMessageSendingState.V2NIM_MESSAGE_SENDING_STATE_SUCCEEDED) {
                    z = false;
                }
                jSONObject.put("last_message_send_status", z);
            }
            return jSONObject.toString();
        } catch (Throwable unused) {
            return null;
        }
    }
}
