package com.netease.nimlib.session;

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.session.v;
import com.netease.nimlib.v2.i.a.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class v {
    public static boolean a(String str, SessionTypeEnum sessionTypeEnum, long j) {
        long jQuerySessionReadTimeTag = MsgDBHelper.querySessionReadTimeTag(str, sessionTypeEnum);
        if (j > jQuerySessionReadTimeTag) {
            MsgDBHelper.saveSessionReadRecord(str, sessionTypeEnum, j);
            return true;
        }
        com.netease.nimlib.log.b.y("local saved timetag=" + jQuerySessionReadTimeTag + ", received new timetag=" + j + ", no need to update session read record, sessionId=" + str);
        return false;
    }

    public static int b(String str, SessionTypeEnum sessionTypeEnum) {
        long jQuerySessionReadTimeTag = MsgDBHelper.querySessionReadTimeTag(str, sessionTypeEnum);
        ArrayList arrayListC = com.netease.nimlib.o.f.c(MsgDBHelper.queryUnreadMessages(str, sessionTypeEnum, jQuerySessionReadTimeTag), new f.b<IMMessageImpl, IMMessage>() { // from class: com.netease.nimlib.session.v.1
            @Override // com.netease.nimlib.o.f.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public IMMessage transform(IMMessageImpl iMMessageImpl) {
                return iMMessageImpl;
            }
        });
        if (arrayListC.isEmpty()) {
            return 0;
        }
        com.netease.nimlib.log.b.a("calculateUnreadCount sessionId = %s,sessionType = %s,lastReadTimeTag = %d", str, sessionTypeEnum, Long.valueOf(jQuerySessionReadTimeTag));
        Iterator it = arrayListC.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (j.a((com.netease.nimlib.v2.i.a.a) it.next(), false, jQuerySessionReadTimeTag)) {
                i++;
            }
        }
        com.netease.nimlib.log.b.a("calculateUnreadCount sessionId = %s,sessionType = %s,unread = %d", str, sessionTypeEnum, Integer.valueOf(i));
        return i;
    }

    public static void c(String str, SessionTypeEnum sessionTypeEnum) {
        boolean z;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int iB = b(str, sessionTypeEnum);
        q qVarQueryRecentContact = MsgDBHelper.queryRecentContact(str, sessionTypeEnum);
        int unreadCount = (qVarQueryRecentContact == null || iB <= qVarQueryRecentContact.getUnreadCount()) ? iB : qVarQueryRecentContact.getUnreadCount();
        if (qVarQueryRecentContact == null || unreadCount == qVarQueryRecentContact.getUnreadCount()) {
            z = false;
        } else {
            MsgDBHelper.updateRecentUnreadNum(str, sessionTypeEnum, unreadCount);
            qVarQueryRecentContact.a(unreadCount);
            j.a(qVarQueryRecentContact);
            com.netease.nimlib.i.c.a(qVarQueryRecentContact);
            z = true;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        StringBuilder sb = new StringBuilder();
        sb.append("recalculate unread count, sessionId=");
        sb.append(str);
        sb.append(", type=");
        sb.append(sessionTypeEnum);
        sb.append(", recalculate unread=");
        sb.append(iB);
        sb.append(", recent unread=");
        sb.append(qVarQueryRecentContact != null ? qVarQueryRecentContact.getUnreadCount() : 0);
        sb.append(", output unread=");
        sb.append(unreadCount);
        sb.append(", updateAndNotify=");
        sb.append(z);
        sb.append(", cost time=");
        sb.append(jElapsedRealtime2);
        sb.append("ms");
        com.netease.nimlib.log.c.b.a.N(sb.toString());
    }

    public static long d(String str, SessionTypeEnum sessionTypeEnum) {
        return b(e(str, sessionTypeEnum));
    }

    @NonNull
    public static String e(String str, SessionTypeEnum sessionTypeEnum) {
        return str + HXBridgeUtil.UNDERLINE_STR + sessionTypeEnum.getValue();
    }

    public static long a(String str, SessionTypeEnum sessionTypeEnum) {
        long sessionLastReceivedMsgTimeTag = MsgDBHelper.getSessionLastReceivedMsgTimeTag(str, sessionTypeEnum);
        long jQuerySessionReadTimeTag = MsgDBHelper.querySessionReadTimeTag(str, sessionTypeEnum);
        if (sessionLastReceivedMsgTimeTag > 0 && sessionLastReceivedMsgTimeTag > jQuerySessionReadTimeTag) {
            com.netease.nimlib.log.c.b.a.d("SessionAckHelper", String.format("update session read record from %s to %s", Long.valueOf(jQuerySessionReadTimeTag), Long.valueOf(sessionLastReceivedMsgTimeTag)));
            MsgDBHelper.saveSessionReadRecord(str, sessionTypeEnum, sessionLastReceivedMsgTimeTag);
        }
        return sessionLastReceivedMsgTimeTag;
    }

    private static int a(String str, SessionTypeEnum sessionTypeEnum, List<com.netease.nimlib.v2.i.a.a> list) {
        if (TextUtils.isEmpty(str) || sessionTypeEnum == null) {
            return -1;
        }
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return 0;
        }
        long jQuerySessionReadTimeTag = MsgDBHelper.querySessionReadTimeTag(str, sessionTypeEnum);
        int i = 0;
        for (com.netease.nimlib.v2.i.a.a aVar : list) {
            if (aVar != null && str.equals(aVar.getSessionId()) && sessionTypeEnum == aVar.getConversationTypeV1()) {
                i += (aVar.getCreateTime() <= jQuerySessionReadTimeTag || !j.a(aVar, false, jQuerySessionReadTimeTag)) ? 0 : 1;
            }
        }
        return i;
    }

    private static void b(String str, SessionTypeEnum sessionTypeEnum, long j, @Nullable com.netease.nimlib.i.l lVar) {
        if (!com.netease.nimlib.c.f().sessionReadAck || j <= 0 || !c(str, sessionTypeEnum, j)) {
            if (lVar != null) {
                lVar.b((Object) null).o();
                return;
            }
            return;
        }
        com.netease.nimlib.biz.d.j.b bVar = new com.netease.nimlib.biz.d.j.b(sessionTypeEnum, str, j);
        if (lVar != null) {
            bVar.a(lVar);
        }
        com.netease.nimlib.biz.i.a().a(bVar, com.netease.nimlib.biz.g.a.f14840b);
        com.netease.nimlib.log.b.y("send session ack to other clients, sessionId=" + str + ", timetag=" + j);
    }

    @NonNull
    public static Map<String, Integer> a(@Nullable List<com.netease.nimlib.v2.i.a.a> list) {
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return new HashMap(0);
        }
        HashMap mapA = com.netease.nimlib.o.f.a((Collection) list, true, new f.b() { // from class: zi5
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return v.a((a) obj);
            }
        });
        HashMap map = new HashMap(((mapA.size() << 2) / 3) + 1);
        for (Map.Entry entry : mapA.entrySet()) {
            String str = (String) entry.getKey();
            ArrayList arrayList = (ArrayList) entry.getValue();
            Pair<String, SessionTypeEnum> pairA = a(str);
            if (!TextUtils.isEmpty(str) && pairA != null) {
                map.put(str, Integer.valueOf(a((String) pairA.first, (SessionTypeEnum) pairA.second, arrayList)));
            }
        }
        return map;
    }

    public static long b(String str, SessionTypeEnum sessionTypeEnum, long j) {
        long jD = d(str, sessionTypeEnum);
        if (j <= jD) {
            return jD;
        }
        a(e(str, sessionTypeEnum), j);
        return j;
    }

    private static long b(String str) {
        return a().getLong(str, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String a(com.netease.nimlib.v2.i.a.a aVar) {
        if (aVar == null) {
            return null;
        }
        return e(aVar.getSessionId(), aVar.getConversationTypeV1());
    }

    public static void a(String str, SessionTypeEnum sessionTypeEnum, long j, @Nullable com.netease.nimlib.i.l lVar) {
        b(str, sessionTypeEnum, j, lVar);
    }

    @Nullable
    public static Pair<String, SessionTypeEnum> a(@Nullable String str) {
        int iIndexOf;
        if (!com.netease.nimlib.o.w.a((CharSequence) str) && (iIndexOf = str.indexOf(95)) > 0 && iIndexOf != str.length() - 1) {
            try {
                return new Pair<>(str.substring(0, iIndexOf), SessionTypeEnum.typeOfValue(Integer.parseInt(str.substring(iIndexOf + 1))));
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("SessionAckHelper", "readKey error, sessionKey=" + str, th);
            }
        }
        return null;
    }

    public static boolean c(String str, SessionTypeEnum sessionTypeEnum, long j) {
        return j > d(str, sessionTypeEnum);
    }

    private static void a(String str, long j) {
        SharedPreferences.Editor editorEdit = a().edit();
        editorEdit.putLong(str, j);
        editorEdit.commit();
    }

    private static SharedPreferences a() {
        return com.netease.nimlib.c.b().getSharedPreferences("NIMSDK_SESSION_ACK_" + com.netease.nimlib.c.d() + HXBridgeUtil.UNDERLINE_STR + com.netease.nimlib.e.b(), 0);
    }
}
