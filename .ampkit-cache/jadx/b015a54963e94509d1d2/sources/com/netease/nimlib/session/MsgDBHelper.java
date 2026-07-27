package com.netease.nimlib.session;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.msg.attachment.NotificationAttachmentWithExtension;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SystemMessageStatus;
import com.netease.nimlib.sdk.msg.constant.SystemMessageType;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.MessageKey;
import com.netease.nimlib.sdk.msg.model.MessageReceipt;
import com.netease.nimlib.sdk.msg.model.MsgPinDbOption;
import com.netease.nimlib.sdk.msg.model.MsgSearchOption;
import com.netease.nimlib.sdk.msg.model.QueryDirectionEnum;
import com.netease.nimlib.sdk.msg.model.QuickCommentOption;
import com.netease.nimlib.sdk.msg.model.RecentContact;
import com.netease.nimlib.sdk.msg.model.RoamMsgHasMoreOption;
import com.netease.nimlib.sdk.msg.model.StickTopSessionInfo;
import com.netease.nimlib.sdk.msg.model.SystemMessage;
import com.netease.nimlib.sdk.msg.model.TeamMsgAckInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MsgDBHelper {
    public static boolean abTestSelected = com.netease.nimlib.biz.a.f();
    public static boolean abTestSelectedMsg = com.netease.nimlib.biz.a.g();

    public static void clearAllMessages(boolean z) {
        MsgDBHelperUtils.database().a("DELETE FROM msghistory");
        MsgDBHelperInternal.recordClearAllMsg();
        com.netease.nimlib.search.b.g().d();
        if (z) {
            MsgDBHelperUtils.database().a("DELETE FROM lstmsg");
        }
    }

    public static void clearMessage(String str, SessionTypeEnum sessionTypeEnum, boolean z) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.clearMessage(str, sessionTypeEnum, z);
        } else {
            MsgDBHelperA.clearMessage(str, sessionTypeEnum, z);
        }
    }

    public static void clearStickTopSession() {
        MsgDBHelperUtils.database().a("DELETE FROM session_stick_top");
    }

    public static void clearSystemMessages() {
        MsgDBHelperUtils.database().a("DELETE FROM system_msg");
    }

    public static int countAllMessage() {
        Cursor cursorRawQuery = MsgDBHelperUtils.rawQuery("select count(*) from msghistory");
        if (cursorRawQuery == null) {
            return -1;
        }
        int i = cursorRawQuery.moveToNext() ? cursorRawQuery.getInt(0) : -1;
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return i;
    }

    public static void createTimeIndex(com.netease.nimlib.database.d dVar) {
        dVar.a("CREATE INDEX IF NOT EXISTS lstmsg_time_index on lstmsg(time)");
    }

    public static void deleteCollectInfo(List<Long> list) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.deleteCollectInfo(list);
        } else {
            MsgDBHelperA.deleteCollectInfo(list);
        }
    }

    public static int deleteMessage(com.netease.nimlib.v2.i.a.a aVar) {
        return deleteMessage(aVar, true);
    }

    public static void deleteMsgPin(String str, String str2) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.deleteMsgPin(str, str2);
        } else {
            MsgDBHelperA.deleteMsgPin(str, str2);
        }
    }

    public static void deleteQuickComment(String str, String str2, long j) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.deleteQuickComment(str, str2, j);
        } else {
            MsgDBHelperA.deleteQuickComment(str, str2, j);
        }
    }

    public static void deleteRangeHistory(String str, SessionTypeEnum sessionTypeEnum, long j, long j2) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.deleteRangeHistory(str, sessionTypeEnum, j, j2);
        } else {
            MsgDBHelperA.deleteRangeHistory(str, sessionTypeEnum, j, j2);
        }
    }

    public static void deleteRecentContact(String str, SessionTypeEnum sessionTypeEnum) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.deleteRecentContact(str, sessionTypeEnum);
        } else {
            MsgDBHelperA.deleteRecentContact(str, sessionTypeEnum);
        }
    }

    public static void deleteRoamMsgHasMoreTime(String str, SessionTypeEnum sessionTypeEnum) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.deleteRoamMsgHasMoreTime(str, sessionTypeEnum);
        } else {
            MsgDBHelperA.deleteRoamMsgHasMoreTime(str, sessionTypeEnum);
        }
    }

    public static void deleteStickTopSession(String str) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.deleteStickTopSession(str);
        } else {
            MsgDBHelperA.deleteStickTopSession(str);
        }
    }

    public static void deleteSystemMessage(long j) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.deleteSystemMessage(j);
        } else {
            MsgDBHelperA.deleteSystemMessage(j);
        }
    }

    public static void dropTimeIndex(com.netease.nimlib.database.d dVar) {
        dVar.a("DROP INDEX IF EXISTS lstmsg_time_index");
    }

    @NonNull
    public static JSONArray fromCursorToJsonArray(Cursor cursor) {
        JSONArray jSONArray = new JSONArray();
        if (cursor.moveToFirst()) {
            do {
                JSONObject jSONObject = new JSONObject();
                for (int i = 0; i < cursor.getColumnCount(); i++) {
                    try {
                        int type = cursor.getType(i);
                        if (type == 0) {
                            jSONObject.put(cursor.getColumnName(i), JSONObject.NULL);
                        } else if (type == 1) {
                            jSONObject.put(cursor.getColumnName(i), cursor.getLong(i));
                        } else if (type == 3) {
                            jSONObject.put(cursor.getColumnName(i), cursor.getString(i));
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                jSONArray.put(jSONObject);
            } while (cursor.moveToNext());
        }
        return jSONArray;
    }

    public static long getClearSessionTime(String str, SessionTypeEnum sessionTypeEnum) {
        return abTestSelectedMsg ? MsgDBHelperB.getClearSessionTime(str, sessionTypeEnum) : MsgDBHelperA.getClearSessionTime(str, sessionTypeEnum);
    }

    public static List<MessageKey> getDeleteRecords(SessionTypeEnum sessionTypeEnum, String str) {
        if (sessionTypeEnum == null || str == null || str.isEmpty()) {
            return new ArrayList(0);
        }
        Cursor cursorRawQuery = MsgDBHelperUtils.rawQuery(String.format("SELECT %s FROM delete_message_record WHERE session_id=? AND session_type=? ORDER BY time ASC, server_id ASC", "uuid,session_id,session_type,time,server_id,from_account"), new String[]{str, String.valueOf(sessionTypeEnum.getValue())});
        ArrayList arrayList = new ArrayList();
        if (cursorRawQuery != null) {
            while (cursorRawQuery.moveToNext()) {
                String string = cursorRawQuery.getString(0);
                String string2 = cursorRawQuery.getString(1);
                SessionTypeEnum sessionTypeEnumTypeOfValue = SessionTypeEnum.typeOfValue(cursorRawQuery.getInt(2));
                long j = cursorRawQuery.getLong(3);
                long j2 = cursorRawQuery.getLong(4);
                String string3 = cursorRawQuery.getString(5);
                arrayList.add(new MessageKey(sessionTypeEnumTypeOfValue, string3, g.a(string2, sessionTypeEnum, string3, com.netease.nimlib.e.b()), j, j2, string));
            }
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
        }
        return arrayList;
    }

    @NonNull
    public static String getMessageJsonStringByTime(String str, int i, long j, long j2, int i2, boolean z) {
        Cursor cursorRawQuery;
        if (j <= 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT * FROM msghistory WHERE id = ? AND sessiontype = ? ORDER BY time ");
            sb.append(z ? "ASC" : "DESC");
            sb.append(", serverid ");
            sb.append(z ? "ASC" : "DESC");
            sb.append(" LIMIT ?");
            cursorRawQuery = MsgDBHelperUtils.rawQuery(sb.toString(), new String[]{str, String.valueOf(i), String.valueOf(i2)});
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SELECT * FROM msghistory WHERE id = ? AND sessiontype = ? AND (time ");
            sb2.append(z ? ">" : "<");
            sb2.append(" ? OR (time = ? AND serverid ");
            sb2.append(z ? ">" : "<");
            sb2.append(" ?)) ORDER BY time ");
            sb2.append(z ? "ASC" : "DESC");
            sb2.append(", serverid ");
            sb2.append(z ? "ASC" : "DESC");
            sb2.append(" LIMIT ?");
            cursorRawQuery = MsgDBHelperUtils.rawQuery(sb2.toString(), new String[]{str, String.valueOf(i), String.valueOf(j), String.valueOf(j), String.valueOf(j2), String.valueOf(i2)});
        }
        if (cursorRawQuery == null) {
            return new JSONArray().toString();
        }
        JSONArray jSONArrayFromCursorToJsonArray = fromCursorToJsonArray(cursorRawQuery);
        cursorRawQuery.close();
        return jSONArrayFromCursorToJsonArray.toString();
    }

    @NonNull
    public static String getMessageJsonStringByUuids(List<String> list) {
        if (list == null || list.isEmpty()) {
            return new JSONArray().toString();
        }
        Cursor cursorRawQuery = MsgDBHelperUtils.rawQuery("SELECT * FROM msghistory WHERE uuid IN ('" + TextUtils.join("','", list) + "')", null);
        if (cursorRawQuery == null) {
            return new JSONArray().toString();
        }
        JSONArray jSONArrayFromCursorToJsonArray = fromCursorToJsonArray(cursorRawQuery);
        cursorRawQuery.close();
        return jSONArrayFromCursorToJsonArray.toString();
    }

    public static long getMessageTimeByUuid(String str) {
        return abTestSelectedMsg ? MsgDBHelperB.getMessageTimeByUuid(str) : MsgDBHelperA.getMessageTimeByUuid(str);
    }

    public static long getSessionLastReceivedMsgTimeTag(String str, SessionTypeEnum sessionTypeEnum) {
        return abTestSelectedMsg ? MsgDBHelperB.getSessionLastReceivedMsgTimeTag(str, sessionTypeEnum) : MsgDBHelperA.getSessionLastReceivedMsgTimeTag(str, sessionTypeEnum);
    }

    public static boolean hasDeleteTag(String str) {
        return abTestSelectedMsg ? MsgDBHelperB.hasDeleteTag(str) : MsgDBHelperA.hasDeleteTag(str);
    }

    public static Set<String> hasDeleteTagByIds(Collection<String> collection) {
        return abTestSelectedMsg ? MsgDBHelperB.hasDeleteTag(collection) : MsgDBHelperA.hasDeleteTag(collection);
    }

    public static void importRecentContactByUnionKey(List<q> list) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.importRecentContactByUnionKey(list);
        } else {
            MsgDBHelperA.importRecentContactByUnionKey(list);
        }
    }

    public static boolean isRemovedWhileClearingSession(String str, SessionTypeEnum sessionTypeEnum, long j) {
        long clearSessionTime = getClearSessionTime(str, sessionTypeEnum);
        return clearSessionTime > 0 && clearSessionTime >= j;
    }

    public static boolean isStickTopSession(String str, SessionTypeEnum sessionTypeEnum) {
        return abTestSelectedMsg ? MsgDBHelperB.isStickTopSession(str, sessionTypeEnum) : MsgDBHelperA.isStickTopSession(str, sessionTypeEnum);
    }

    public static void markHasSendTeamMsgAck(List<String> list) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.markHasSendTeamMsgAck(list);
        } else {
            MsgDBHelperA.markHasSendTeamMsgAck(list);
        }
    }

    public static void migrateMessages(Context context, String str, String str2, boolean z) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.migrateMessages(context, str, str2, z);
        } else {
            MsgDBHelperA.migrateMessages(context, str, str2, z);
        }
    }

    public static List<f> queryAllMessageReceipt() {
        Cursor cursorRawQuery = MsgDBHelperUtils.rawQuery("SELECT session_id,time,max_time FROM message_receipt");
        ArrayList arrayList = new ArrayList();
        if (cursorRawQuery != null) {
            while (cursorRawQuery.moveToNext()) {
                arrayList.add(MsgDBHelperCursorTransfer.readReceiptFromCursor(cursorRawQuery));
            }
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
        }
        return arrayList;
    }

    public static List<MessageReceipt> queryAllSendReceiptRecord() {
        Cursor cursorRawQuery = MsgDBHelperUtils.rawQuery("SELECT session_id,time FROM send_receipt_record");
        ArrayList arrayList = new ArrayList();
        if (cursorRawQuery != null) {
            while (cursorRawQuery.moveToNext()) {
                arrayList.add(MsgDBHelperCursorTransfer.readSendReceiptRecordFromCursor(cursorRawQuery));
            }
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
        }
        return arrayList;
    }

    public static Map<String, String> queryAllSenderNick() {
        return abTestSelectedMsg ? MsgDBHelperB.queryAllSenderNick() : MsgDBHelperA.queryAllSenderNick();
    }

    public static List<RecentContact> queryAllUnreadRecentContact() {
        return MsgDBHelperInternal.queryRecentContacts("select uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension from lstmsg where unreadnum > 0 order by time desc");
    }

    public static Set<String> queryExistUuidsByUuids(List<com.netease.nimlib.push.packet.b.c> list) {
        HashSet hashSet = new HashSet();
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            com.netease.nimlib.log.b.L("queryExistUuidsByUuids msgPropList is empty");
            return hashSet;
        }
        int size = list.size();
        if (size <= 200) {
            return MsgDBHelperInternal.queryExistUuidsByUuids(list, hashSet);
        }
        int i = size / 200;
        int i2 = size % 200;
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = i3 * 200;
            int i5 = i4 + 200;
            List<com.netease.nimlib.push.packet.b.c> listSubList = list.subList(i4, i5);
            com.netease.nimlib.log.b.a("queryExistUuidsByUuids for i = %d,fromIndex = %d,toIndex = %d", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
            MsgDBHelperInternal.queryExistUuidsByUuids(listSubList, hashSet);
        }
        if (i2 > 0) {
            int i6 = i * 200;
            int i7 = i2 + i6;
            List<com.netease.nimlib.push.packet.b.c> listSubList2 = list.subList(i6, i7);
            com.netease.nimlib.log.b.a("queryExistUuidsByUuids lastFromIndex = %d,lastToIndex = %d", Integer.valueOf(i6), Integer.valueOf(i7));
            MsgDBHelperInternal.queryExistUuidsByUuids(listSubList2, hashSet);
        }
        return hashSet;
    }

    public static long queryLastMessageId() {
        Cursor cursorRawQuery = MsgDBHelperUtils.rawQuery("SELECT messageid FROM msghistory order by messageid desc LIMIT 1 OFFSET 0");
        if (cursorRawQuery != null) {
            j = cursorRawQuery.moveToNext() ? cursorRawQuery.getLong(0) : -1L;
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
        }
        return j;
    }

    public static com.netease.nimlib.session.a.e queryLastSessionReliableInfo(@NonNull String str, @NonNull SessionTypeEnum sessionTypeEnum) {
        return abTestSelectedMsg ? MsgDBHelperB.queryLastSessionReliableInfo(str, sessionTypeEnum) : MsgDBHelperA.queryLastSessionReliableInfo(str, sessionTypeEnum);
    }

    public static IMMessageImpl queryLatestMessage(String str, int i) {
        ArrayList<IMMessageImpl> arrayListQueryMessageList = queryMessageList(str, i, 0L, 1);
        if (arrayListQueryMessageList.size() != 1) {
            return null;
        }
        return arrayListQueryMessageList.get(0);
    }

    public static IMMessage queryLatestMessageFilterMsgType(String str, int i, List<Integer> list) {
        return abTestSelectedMsg ? MsgDBHelperB.queryLatestMessageFilterMsgType(str, i, list) : MsgDBHelperA.queryLatestMessageFilterMsgType(str, i, list);
    }

    @NonNull
    public static List<com.netease.nimlib.session.a.e> queryMayOverLappedInfos(@NonNull com.netease.nimlib.session.a.e eVar) {
        return abTestSelectedMsg ? MsgDBHelperB.queryMayOverLappedInfos(eVar) : MsgDBHelperA.queryMayOverLappedInfos(eVar);
    }

    public static ArrayList<IMMessageImpl> queryMessageByPage(int i, int i2, boolean z) {
        return abTestSelectedMsg ? MsgDBHelperB.queryMessageByPage(i, i2, z) : MsgDBHelperA.queryMessageByPage(i, i2, z);
    }

    public static IMMessage queryMessageBySeqId(long j) {
        return abTestSelectedMsg ? MsgDBHelperB.queryMessageBySeqId(j) : MsgDBHelperA.queryMessageBySeqId(j);
    }

    public static IMMessageImpl queryMessageByUuid(String str) {
        return abTestSelectedMsg ? MsgDBHelperB.queryMessageByUuid(str) : MsgDBHelperA.queryMessageByUuid(str);
    }

    public static long queryMessageIdByUuid(String str) {
        return abTestSelectedMsg ? MsgDBHelperB.queryMessageIdByUuid(str) : MsgDBHelperA.queryMessageIdByUuid(str);
    }

    public static ArrayList<IMMessageImpl> queryMessageList(String str, int i, long j, int i2) {
        return abTestSelectedMsg ? MsgDBHelperB.queryMessageList(str, i, j, i2) : MsgDBHelperA.queryMessageList(str, i, j, i2);
    }

    public static ArrayList<IMMessageImpl> queryMessageListBySubtype(MsgTypeEnum msgTypeEnum, IMMessage iMMessage, int i, int i2) {
        return abTestSelectedMsg ? MsgDBHelperB.queryMessageListBySubtype(msgTypeEnum, iMMessage, i, i2) : MsgDBHelperA.queryMessageListBySubtype(msgTypeEnum, iMMessage, i, i2);
    }

    public static List<IMMessageImpl> queryMessageListByType(MsgTypeEnum msgTypeEnum, IMMessage iMMessage, int i) {
        return abTestSelectedMsg ? MsgDBHelperB.queryMessageListByType(msgTypeEnum, iMMessage, i) : MsgDBHelperA.queryMessageListByType(msgTypeEnum, iMMessage, i);
    }

    @NonNull
    public static ArrayList<IMMessageImpl> queryMessageListEx(IMMessageImpl iMMessageImpl, QueryDirectionEnum queryDirectionEnum, int i, boolean z) {
        com.netease.nimlib.log.b.v(String.format("queryMessageListEx(%s, %s, %s, %s)", IMMessageImpl.toStringSimple((IMMessage) iMMessageImpl), queryDirectionEnum, Integer.valueOf(i), Boolean.valueOf(z)));
        ArrayList<IMMessageImpl> arrayListQueryMessageListEx = queryMessageListEx(null, iMMessageImpl, 0L, queryDirectionEnum, i, false);
        if ((queryDirectionEnum == QueryDirectionEnum.QUERY_NEW) != z) {
            Collections.reverse(arrayListQueryMessageListEx);
        }
        return arrayListQueryMessageListEx;
    }

    public static ArrayList<IMMessageImpl> queryMessageListExWrapper(List<MsgTypeEnum> list, IMMessageImpl iMMessageImpl, long j, QueryDirectionEnum queryDirectionEnum, int i, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = false;
        com.netease.nimlib.log.b.v(String.format("queryMessageListEx(%s, %s, %s, %s, %s, %s), type size is %s", list, IMMessageImpl.toStringSimple((IMMessage) iMMessageImpl), Long.valueOf(j), queryDirectionEnum, Integer.valueOf(i), Boolean.valueOf(z), Integer.valueOf(com.netease.nimlib.o.f.e(list))));
        ArrayList<IMMessageImpl> arrayListQueryMessageListEx = queryMessageListEx(list, iMMessageImpl, j, queryDirectionEnum, i, z2);
        if (queryDirectionEnum == QueryDirectionEnum.QUERY_NEW) {
            z3 = z;
            z4 = true;
        } else {
            z3 = z;
        }
        if (z4 != z3) {
            Collections.reverse(arrayListQueryMessageListEx);
        }
        return arrayListQueryMessageListEx;
    }

    public static List<IMMessageImpl> queryMessageListInSeqIdRange(long j, long j2, int[] iArr, int[] iArr2) {
        return abTestSelectedMsg ? MsgDBHelperB.queryMessageListInSeqIdRange(j, j2, iArr, iArr2) : MsgDBHelperA.queryMessageListInSeqIdRange(j, j2, iArr, iArr2);
    }

    public static Map<String, f> queryMessageReceipt(List<String> list) {
        return abTestSelectedMsg ? MsgDBHelperB.queryMessageReceipt(list) : MsgDBHelperA.queryMessageReceipt(list);
    }

    public static List<IMMessageImpl> queryMsgListByServerId(List<String> list) {
        return abTestSelectedMsg ? MsgDBHelperB.queryMsgListByServerId(list) : MsgDBHelperA.queryMsgListByServerId(list);
    }

    public static List<IMMessageImpl> queryMsgListByUuid(List<String> list) {
        return abTestSelectedMsg ? MsgDBHelperB.queryMsgListByUuid(list) : MsgDBHelperA.queryMsgListByUuid(list);
    }

    public static Map<String, IMMessage> queryMsgMapByProperty(List<com.netease.nimlib.push.packet.b.c> list) {
        return abTestSelectedMsg ? MsgDBHelperB.queryMsgMapByProperty(list) : MsgDBHelperA.queryMsgMapByProperty(list);
    }

    public static List<MsgPinDbOption> queryMsgPin(String str) {
        return abTestSelectedMsg ? MsgDBHelperB.queryMsgPin(str) : MsgDBHelperA.queryMsgPin(str);
    }

    @NonNull
    public static List<com.netease.nimlib.session.a.e> queryParentInfos(@NonNull com.netease.nimlib.session.a.e eVar) {
        return abTestSelectedMsg ? MsgDBHelperB.queryParentInfos(eVar) : MsgDBHelperA.queryParentInfos(eVar);
    }

    public static ArrayList<QuickCommentOption> queryQuickCommentByUuid(String str) {
        return abTestSelectedMsg ? MsgDBHelperB.queryQuickCommentByUuid(str) : MsgDBHelperA.queryQuickCommentByUuid(str);
    }

    public static q queryRecentContact(String str, SessionTypeEnum sessionTypeEnum) {
        return abTestSelectedMsg ? MsgDBHelperB.queryRecentContact(str, sessionTypeEnum) : MsgDBHelperA.queryRecentContact(str, sessionTypeEnum);
    }

    public static List<RecentContact> queryRecentContacts() {
        return MsgDBHelperInternal.queryRecentContacts("select uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension from lstmsg order by time desc");
    }

    public static int queryReplyCount(String str, String str2, SessionTypeEnum sessionTypeEnum) {
        return abTestSelectedMsg ? MsgDBHelperB.queryReplyCount(str, str2, sessionTypeEnum) : MsgDBHelperA.queryReplyCount(str, str2, sessionTypeEnum);
    }

    public static List<IMMessageImpl> queryReplyMsgList(String str, String str2, SessionTypeEnum sessionTypeEnum) {
        return MsgDBHelperB.queryReplyMsgList(str, str2, sessionTypeEnum);
    }

    public static String queryRevokeMessage(String str) {
        return abTestSelectedMsg ? MsgDBHelperB.queryRevokeMessage(str) : MsgDBHelperA.queryRevokeMessage(str);
    }

    public static long queryRoamMsgHasMoreServerId(String str, SessionTypeEnum sessionTypeEnum) {
        return abTestSelectedMsg ? MsgDBHelperB.queryRoamMsgHasMoreServerId(str, sessionTypeEnum) : MsgDBHelperA.queryRoamMsgHasMoreServerId(str, sessionTypeEnum);
    }

    public static long queryRoamMsgHasMoreTime(String str, SessionTypeEnum sessionTypeEnum) {
        return abTestSelectedMsg ? MsgDBHelperB.queryRoamMsgHasMoreTime(str, sessionTypeEnum) : MsgDBHelperA.queryRoamMsgHasMoreTime(str, sessionTypeEnum);
    }

    public static String queryServerIdByUuid(String str) {
        return abTestSelectedMsg ? MsgDBHelperB.queryServerIdByUuid(str) : MsgDBHelperA.queryServerIdByUuid(str);
    }

    public static long querySessionReadTimeTag(String str, SessionTypeEnum sessionTypeEnum) {
        return abTestSelectedMsg ? MsgDBHelperB.querySessionReadTimeTag(str, sessionTypeEnum) : MsgDBHelperA.querySessionReadTimeTag(str, sessionTypeEnum);
    }

    public static int queryStatus(String str, boolean z) {
        return abTestSelectedMsg ? MsgDBHelperB.queryStatus(str, z) : MsgDBHelperA.queryStatus(str, z);
    }

    public static List<z> queryStickTopSession() {
        Cursor cursorRawQuery = MsgDBHelperUtils.rawQuery("SELECT session_id, session_type, ext, create_time, update_time FROM session_stick_top");
        ArrayList arrayList = new ArrayList();
        if (cursorRawQuery == null) {
            return arrayList;
        }
        while (cursorRawQuery.moveToNext()) {
            arrayList.add(new z(cursorRawQuery.getString(0), SessionTypeEnum.typeOfValue(cursorRawQuery.getInt(1)), cursorRawQuery.getString(2), cursorRawQuery.getLong(3), cursorRawQuery.getLong(4)));
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayList;
    }

    public static ArrayList<SystemMessage> querySystemMessage(List<SystemMessageType> list, long j, int i) {
        return abTestSelectedMsg ? MsgDBHelperB.querySystemMessage(list, j, i) : MsgDBHelperA.querySystemMessage(list, j, i);
    }

    public static ArrayList<SystemMessage> querySystemMessageUnread() {
        Cursor cursorRawQuery = MsgDBHelperUtils.rawQuery("SELECT messageid, serverId, id, fromid, type, time, status, content, attach, unread FROM system_msg where unread=='1'");
        ArrayList<SystemMessage> arrayList = new ArrayList<>();
        if (cursorRawQuery != null) {
            while (cursorRawQuery.moveToNext()) {
                arrayList.add(MsgDBHelperCursorTransfer.systemMsgFromCursor(cursorRawQuery));
            }
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
        }
        return arrayList;
    }

    public static int querySystemMessageUnreadNum() {
        Cursor cursorRawQuery = MsgDBHelperUtils.rawQuery("SELECT count(*) FROM system_msg where unread=='1'");
        if (cursorRawQuery != null) {
            i = cursorRawQuery.moveToNext() ? cursorRawQuery.getInt(0) : 0;
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
        }
        return i;
    }

    public static ArrayList<SystemMessage> querySystemMessages(int i, int i2) {
        return abTestSelectedMsg ? MsgDBHelperB.querySystemMessages(i, i2) : MsgDBHelperA.querySystemMessages(i, i2);
    }

    public static int querySystemMessagesDistinctCount(SystemMessageType systemMessageType, SystemMessageStatus systemMessageStatus, boolean z) {
        Cursor cursorRawQuery = MsgDBHelperUtils.rawQuery("SELECT COUNT(DISTINCT fromid) FROM system_msg WHERE type = ? AND status = ? AND unread = ?", new String[]{String.valueOf(systemMessageType.getValue()), String.valueOf(systemMessageStatus.getValue()), String.valueOf(z ? 1 : 0)});
        if (cursorRawQuery != null) {
            try {
                i = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(0) : -1;
            } finally {
                cursorRawQuery.close();
            }
        }
        return i;
    }

    public static TeamMsgAckInfo queryTeamMsgAckDetail(String str) {
        return abTestSelectedMsg ? MsgDBHelperB.queryTeamMsgAckDetail(str) : MsgDBHelperA.queryTeamMsgAckDetail(str);
    }

    public static ArrayList<IMMessageImpl> queryUnreadMessages(String str, SessionTypeEnum sessionTypeEnum, long j) {
        return abTestSelectedMsg ? MsgDBHelperB.queryUnreadMessages(str, sessionTypeEnum, j) : MsgDBHelperA.queryUnreadMessages(str, sessionTypeEnum, j);
    }

    public static int queryUnreadMsgCount() {
        Cursor cursorRawQuery = MsgDBHelperUtils.rawQuery("SELECT sum(unreadnum) FROM lstmsg");
        if (cursorRawQuery != null) {
            i = cursorRawQuery.moveToNext() ? cursorRawQuery.getInt(0) : 0;
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
        }
        return i;
    }

    public static List<RecentContact> queryUnreadRecentContactBySessionType(SessionTypeEnum sessionTypeEnum) {
        return MsgDBHelperInternal.queryRecentContacts("select uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension from lstmsg where unreadnum > 0 AND sessiontype=" + sessionTypeEnum.getValue() + " order by time desc");
    }

    public static int removeAllSessionReliableInfo() {
        com.netease.nimlib.log.b.v("to remove session reliable info with no whereClause");
        return MsgDBHelperUtils.database().a("session_reliable_table", (String) null);
    }

    public static int removeSessionReliableInfo(@NonNull List<Long> list) {
        return abTestSelectedMsg ? MsgDBHelperB.removeSessionReliableInfo(list) : MsgDBHelperA.removeSessionReliableInfo(list);
    }

    public static void saveCollectInfo(List<a> list) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.saveCollectInfo(list);
        } else {
            MsgDBHelperA.saveCollectInfo(list);
        }
    }

    public static void saveMessage(IMMessageImpl iMMessageImpl, MsgStatusEnum msgStatusEnum) {
        MsgDBHelperUtils.database().f();
        try {
            ContentValues values = MsgDBHelperInternal.toValues(iMMessageImpl);
            if (msgStatusEnum != null) {
                values.put("status", Integer.valueOf(msgStatusEnum.getValue()));
            }
            iMMessageImpl.setMessageId(MsgDBHelperUtils.database().a("msghistory", (String) null, values));
            MsgDBHelperInternal.updateIndex(iMMessageImpl);
            MsgDBHelperUtils.database().h();
        } finally {
            MsgDBHelperUtils.database().g();
        }
    }

    public static void saveMessageReceipt(List<f> list) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.saveMessageReceipt(list);
        } else {
            MsgDBHelperA.saveMessageReceipt(list);
        }
    }

    public static boolean saveMessages(List<IMMessageImpl> list) {
        if (list == null || list.isEmpty()) {
            return true;
        }
        MsgDBHelperUtils.database().f();
        try {
            for (IMMessageImpl iMMessageImpl : list) {
                iMMessageImpl.setMessageId(MsgDBHelperUtils.database().a("msghistory", (String) null, MsgDBHelperInternal.toValues(iMMessageImpl)));
            }
            MsgDBHelperUtils.database().h();
            MsgDBHelperUtils.database().g();
            if (com.netease.nimlib.search.b.g().a()) {
                k kVar = new k();
                Iterator<IMMessageImpl> it = list.iterator();
                while (it.hasNext()) {
                    kVar.a(it.next());
                }
                kVar.a();
            }
            return true;
        } catch (Throwable th) {
            MsgDBHelperUtils.database().g();
            throw th;
        }
    }

    public static void saveMsgPin(List<o> list) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.saveMsgPin(list);
        } else {
            MsgDBHelperA.saveMsgPin(list);
        }
    }

    public static void saveQuickComment(String str, List<QuickCommentOption> list) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.saveQuickComment(str, list);
        } else {
            MsgDBHelperA.saveQuickComment(str, list);
        }
    }

    public static void saveRecent(q qVar) {
        if (com.netease.nimlib.biz.a.h()) {
            MsgDBHelperB.saveRecent(qVar);
        } else {
            MsgDBHelperA.saveRecent(qVar);
        }
    }

    public static void saveRevokeMessage(String str) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.saveRevokeMessage(str);
        } else {
            MsgDBHelperA.saveRevokeMessage(str);
        }
    }

    public static void saveRoamMsgHasMore(List<RoamMsgHasMoreOption> list) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.saveRoamMsgHasMore(list);
        } else {
            MsgDBHelperA.saveRoamMsgHasMore(list);
        }
    }

    public static void saveSendReceiptRecord(MessageReceipt messageReceipt) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.saveSendReceiptRecord(messageReceipt);
        } else {
            MsgDBHelperA.saveSendReceiptRecord(messageReceipt);
        }
    }

    public static void saveSenderNick(String str, String str2) {
        if (com.netease.nimlib.biz.a.h()) {
            MsgDBHelperB.saveSenderNick(str, str2);
        } else {
            MsgDBHelperA.saveSenderNick(str, str2);
        }
    }

    public static void saveSenderNickMap(Map<String, String> map) {
        if (com.netease.nimlib.biz.a.h()) {
            MsgDBHelperB.saveSenderNickMap(map);
        } else {
            MsgDBHelperA.saveSenderNickMap(map);
        }
    }

    public static void saveSessionReadRecord(String str, SessionTypeEnum sessionTypeEnum, long j) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.saveSessionReadRecord(str, sessionTypeEnum, j);
        } else {
            MsgDBHelperA.saveSessionReadRecord(str, sessionTypeEnum, j);
        }
    }

    public static long saveSessionReliableInfo(@NonNull com.netease.nimlib.session.a.e eVar) {
        com.netease.nimlib.log.b.v(String.format("to save session reliable info %s", eVar));
        return MsgDBHelperUtils.database().a("session_reliable_table", (String) null, MsgDBHelperInternal.toValues(eVar));
    }

    public static void saveStickTopSession(StickTopSessionInfo stickTopSessionInfo) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(stickTopSessionInfo);
        saveStickTopSession(arrayList);
    }

    public static void saveSystemMessage(SystemMessage systemMessage, int i) {
        ContentValues contentValues = new ContentValues(8);
        contentValues.put("id", systemMessage.getTargetId());
        contentValues.put("serverId", systemMessage.getMessageServerId());
        contentValues.put("fromid", systemMessage.getFromAccount());
        contentValues.put("type", Integer.valueOf(i));
        contentValues.put("time", Long.valueOf(systemMessage.getTime()));
        contentValues.put("status", Integer.valueOf(systemMessage.getStatus().getValue()));
        contentValues.put("content", systemMessage.getContent());
        contentValues.put(NotificationAttachmentWithExtension.TAG_ATTACH, systemMessage.getAttach());
        contentValues.put("unread", Boolean.valueOf(systemMessage.isUnread()));
        systemMessage.setMessageId(MsgDBHelperUtils.database().a("system_msg", (String) null, contentValues));
    }

    public static void saveTeamMsgAckDetail(TeamMsgAckInfo teamMsgAckInfo, String str) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.saveTeamMsgAckDetail(teamMsgAckInfo, str);
        } else {
            MsgDBHelperA.saveTeamMsgAckDetail(teamMsgAckInfo, str);
        }
    }

    public static List<IMMessageImpl> searchAllMessage(MsgSearchOption msgSearchOption) {
        return abTestSelectedMsg ? MsgDBHelperB.searchAllMessage(msgSearchOption) : MsgDBHelperA.searchAllMessage(msgSearchOption);
    }

    public static List<IMMessageImpl> searchAllMessageHistory(String str, List<String> list, long j, int i) {
        return abTestSelectedMsg ? MsgDBHelperB.searchAllMessageHistory(str, list, j, i) : MsgDBHelperA.searchAllMessageHistory(str, list, j, i);
    }

    public static List<IMMessageImpl> searchMessage(SessionTypeEnum sessionTypeEnum, String str, MsgSearchOption msgSearchOption) {
        return (abTestSelectedMsg && msgSearchOption.isEnableContentTransfer()) ? MsgDBHelperB.searchMessage(sessionTypeEnum, str, msgSearchOption) : MsgDBHelperA.searchMessage(sessionTypeEnum, str, msgSearchOption);
    }

    public static List<IMMessageImpl> searchMessageHistory(String str, List<String> list, IMMessage iMMessage, QueryDirectionEnum queryDirectionEnum, int i) {
        return abTestSelectedMsg ? MsgDBHelperB.searchMessageHistory(str, list, iMMessage, queryDirectionEnum, i) : MsgDBHelperA.searchMessageHistory(str, list, iMMessage, queryDirectionEnum, i);
    }

    public static void setAllSystemMessageRead() {
        MsgDBHelperUtils.database().a("UPDATE system_msg SET unread='0'");
    }

    public static void setMessageBlacked(long j, boolean z) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.setMessageBlacked(j, z);
        } else {
            MsgDBHelperA.setMessageBlacked(j, z);
        }
    }

    public static void setMessageStatus(long j, int i, long j2, long j3) {
        if (j2 > 0) {
            MsgDBHelperInternal.updateMessageStatusAndTime(j, i, j2, j3);
        } else {
            MsgDBHelperInternal.updateMessageStatus(j, i);
        }
    }

    public static void setRecentRead(String str, int i) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.setRecentRead(str, i);
        } else {
            MsgDBHelperA.setRecentRead(str, i);
        }
    }

    public static void setRecentStatus(String str, int i, long j) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.setRecentStatus(str, i, j);
        } else {
            MsgDBHelperA.setRecentStatus(str, i, j);
        }
    }

    public static void setSystemMessageRead(long j) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.setSystemMessageRead(j);
        } else {
            MsgDBHelperA.setSystemMessageRead(j);
        }
    }

    public static void setSystemMessageStatus(long j, SystemMessageStatus systemMessageStatus) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.setSystemMessageStatus(j, systemMessageStatus);
        } else {
            MsgDBHelperA.setSystemMessageStatus(j, systemMessageStatus);
        }
    }

    public static void updateAttachStatus(String str, int i) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.updateAttachStatus(str, i);
        } else {
            MsgDBHelperA.updateAttachStatus(str, i);
        }
    }

    public static void updateCollectInfo(a aVar) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.updateCollectInfo(aVar);
        } else {
            MsgDBHelperA.updateCollectInfo(aVar);
        }
    }

    public static void updateMessage(IMMessageImpl iMMessageImpl) {
        updateMessage(iMMessageImpl, null);
    }

    public static void updateMessageCallbackExt(long j, String str) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.updateMessageCallbackExt(j, str);
        } else {
            MsgDBHelperA.updateMessageCallbackExt(j, str);
        }
    }

    public static void updateMessageLocalExt(com.netease.nimlib.v2.i.a.a aVar) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.updateMessageLocalExt(aVar);
        } else {
            MsgDBHelperA.updateMessageLocalExt(aVar);
        }
    }

    public static void updateMessageStatus(IMMessageImpl iMMessageImpl) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.updateMessageStatus(iMMessageImpl);
        } else {
            MsgDBHelperA.updateMessageStatus(iMMessageImpl);
        }
    }

    public static void updateMsgPin(String str, String str2, String str3, long j) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.updateMsgPin(str, str2, str3, j);
        } else {
            MsgDBHelperA.updateMsgPin(str, str2, str3, j);
        }
    }

    public static void updateRecent(RecentContact recentContact) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.updateRecent(recentContact);
        } else {
            MsgDBHelperA.updateRecent(recentContact);
        }
    }

    public static void updateRecentUnreadNum(String str, SessionTypeEnum sessionTypeEnum, int i) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.updateRecentUnreadNum(str, sessionTypeEnum, i);
        } else {
            MsgDBHelperA.updateRecentUnreadNum(str, sessionTypeEnum, i);
        }
    }

    public static void updateRoamMsgHasMoreTime(RoamMsgHasMoreOption roamMsgHasMoreOption) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.updateRoamMsgHasMoreTime(roamMsgHasMoreOption);
        } else {
            MsgDBHelperA.updateRoamMsgHasMoreTime(roamMsgHasMoreOption);
        }
    }

    public static void updateStickTopSession(String str, SessionTypeEnum sessionTypeEnum, String str2, long j) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.updateStickTopSession(str, sessionTypeEnum, str2, j);
        } else {
            MsgDBHelperA.updateStickTopSession(str, sessionTypeEnum, str2, j);
        }
    }

    public static void updateSyncSelfMessageStatus(List<IMMessageImpl> list) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.updateSyncSelfMessageStatus(list);
        } else {
            MsgDBHelperA.updateSyncSelfMessageStatus(list);
        }
    }

    public static void updateSystemMessageStatus(String str, SystemMessageType systemMessageType, SystemMessageStatus systemMessageStatus, SystemMessageStatus systemMessageStatus2) {
        MsgDBHelperUtils.database().a("UPDATE system_msg SET status=? where id=? and type=? and status=?", new Object[]{Integer.valueOf(systemMessageStatus2.getValue()), str, Integer.valueOf(systemMessageType.getValue()), Integer.valueOf(systemMessageStatus.getValue())});
    }

    public static void updateTeamMsgAckCount(String str, int i, int i2) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.updateTeamMsgAckCount(str, i, i2);
        } else {
            MsgDBHelperA.updateTeamMsgAckCount(str, i, i2);
        }
    }

    public static void updateTeamMsgAckDetail(String str, String str2) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.updateTeamMsgAckDetail(str, str2);
        } else {
            MsgDBHelperA.updateTeamMsgAckDetail(str, str2);
        }
    }

    public static void clearSystemMessages(List<SystemMessageType> list) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.clearSystemMessages(list);
        } else {
            MsgDBHelperA.clearSystemMessages(list);
        }
    }

    public static int deleteMessage(com.netease.nimlib.v2.i.a.a aVar, boolean z) {
        return abTestSelectedMsg ? MsgDBHelperB.deleteMessage(aVar, z) : MsgDBHelperA.deleteMessage(aVar, z);
    }

    public static List<RecentContact> queryRecentContacts(int i) {
        return abTestSelectedMsg ? MsgDBHelperB.queryRecentContacts(i) : MsgDBHelperA.queryRecentContacts(i);
    }

    public static void setAllSystemMessageRead(List<SystemMessageType> list) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.setAllSystemMessageRead(list);
        } else {
            MsgDBHelperA.setAllSystemMessageRead(list);
        }
    }

    public static void updateMessage(IMMessageImpl iMMessageImpl, MsgStatusEnum msgStatusEnum) {
        MsgDBHelperUtils.database().f();
        try {
            ContentValues values = MsgDBHelperInternal.toValues(iMMessageImpl);
            values.put("messageid", Long.valueOf(iMMessageImpl.getMessageId()));
            if (msgStatusEnum != null) {
                values.put("status", Integer.valueOf(msgStatusEnum.getValue()));
            }
            MsgDBHelperUtils.database().b("msghistory", null, values);
            iMMessageImpl.deepClone().setStatus(msgStatusEnum);
            MsgDBHelperUtils.database().h();
        } finally {
            MsgDBHelperUtils.database().g();
        }
    }

    public static void deleteMsgPin(String str) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.deleteMsgPin(str);
        } else {
            MsgDBHelperA.deleteMsgPin(str);
        }
    }

    public static void deleteQuickComment(String str) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.deleteQuickComment(str);
        } else {
            MsgDBHelperA.deleteQuickComment(str);
        }
    }

    public static Set<String> hasDeleteTag(Collection<IMMessageImpl> collection) {
        return hasDeleteTagByIds(com.netease.nimlib.o.f.b(collection, true, new f.b<IMMessageImpl, String>() { // from class: com.netease.nimlib.session.MsgDBHelper.1
            @Override // com.netease.nimlib.o.f.b
            public String transform(IMMessageImpl iMMessageImpl) {
                if (iMMessageImpl == null) {
                    return null;
                }
                return iMMessageImpl.getUuid();
            }
        }));
    }

    public static List<IMMessageImpl> queryMessageListByType(MsgTypeEnum msgTypeEnum, Long l, int i) {
        if (abTestSelectedMsg) {
            return MsgDBHelperB.queryMessageListByType(msgTypeEnum, l, i);
        }
        return MsgDBHelperA.queryMessageListByType(msgTypeEnum, l, i);
    }

    public static ArrayList<SystemMessage> querySystemMessage(List<SystemMessageType> list, List<SystemMessageStatus> list2, long j, int i) {
        com.netease.nimlib.log.b.v("querySystemMessage types:" + list + " statuses:" + list2 + " offset:" + j + " limit:" + i);
        if (!com.netease.nimlib.o.f.c((Collection) list) && !com.netease.nimlib.o.f.c((Collection) list2)) {
            String str = "SELECT messageid, serverId, id, fromid, type, time, status, content, attach, unread FROM system_msg WHERE type IN (" + MsgDBHelperB.repeatPlaceholders(list.size()) + ") AND status IN (" + MsgDBHelperB.repeatPlaceholders(list2.size()) + ") ORDER BY time DESC LIMIT ? OFFSET ?";
            ArrayList arrayList = new ArrayList();
            Iterator<SystemMessageType> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(it.next().getValue()));
            }
            Iterator<SystemMessageStatus> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(String.valueOf(it2.next().getValue()));
            }
            arrayList.add(String.valueOf(i));
            arrayList.add(String.valueOf(j));
            Cursor cursorRawQuery = MsgDBHelperUtils.rawQuery(str, (String[]) arrayList.toArray(new String[0]));
            ArrayList<SystemMessage> arrayList2 = new ArrayList<>();
            if (cursorRawQuery != null) {
                while (cursorRawQuery.moveToNext()) {
                    arrayList2.add(MsgDBHelperCursorTransfer.systemMsgFromCursor(cursorRawQuery));
                }
                cursorRawQuery.close();
            }
            return arrayList2;
        }
        return new ArrayList<>(0);
    }

    public static int removeSessionReliableInfo(@NonNull String str, @NonNull SessionTypeEnum sessionTypeEnum) {
        if (abTestSelectedMsg) {
            return MsgDBHelperB.removeSessionReliableInfo(str, sessionTypeEnum);
        }
        return MsgDBHelperA.removeSessionReliableInfo(str, sessionTypeEnum);
    }

    public static void saveStickTopSession(List<StickTopSessionInfo> list) {
        if (abTestSelectedMsg) {
            MsgDBHelperB.saveStickTopSession(list);
        } else {
            MsgDBHelperA.saveStickTopSession(list);
        }
    }

    public static void setSystemMessageStatus(int i, String str, SystemMessageStatus systemMessageStatus) {
        MsgDBHelperUtils.database().a("UPDATE system_msg SET status=?, unread='0' where fromid=? and type=? and status=?", new Object[]{Integer.valueOf(systemMessageStatus.getValue()), str, Integer.valueOf(i), Integer.valueOf(SystemMessageStatus.init.getValue())});
    }

    public static int deleteMessage(List<? extends com.netease.nimlib.v2.i.a.a> list, boolean z) {
        if (abTestSelectedMsg) {
            return MsgDBHelperB.deleteMessage(list, z);
        }
        return MsgDBHelperA.deleteMessage(list, z);
    }

    public static ArrayList<IMMessageImpl> queryMessageListEx(IMMessageImpl iMMessageImpl, long j, long j2, boolean z) {
        if (abTestSelectedMsg) {
            return MsgDBHelperB.queryMessageListEx(iMMessageImpl, j, j2, z);
        }
        return MsgDBHelperA.queryMessageListEx(iMMessageImpl, j, j2, z);
    }

    public static List<RecentContact> queryRecentContacts(RecentContact recentContact, QueryDirectionEnum queryDirectionEnum, int i) {
        if (recentContact == null) {
            return MsgDBHelperInternal.queryRecentContacts(0L, queryDirectionEnum, i);
        }
        long jCheckQueryTime = MsgDBHelperInternal.checkQueryTime(recentContact.getTime(), queryDirectionEnum);
        List<RecentContact> listQueryRecentContacts = MsgDBHelperInternal.queryRecentContacts(jCheckQueryTime, queryDirectionEnum, i + 1);
        if (listQueryRecentContacts.isEmpty()) {
            return listQueryRecentContacts;
        }
        RecentContact recentContact2 = listQueryRecentContacts.get(0);
        if (recentContact2.getTime() != jCheckQueryTime) {
            if (listQueryRecentContacts.size() > i) {
                listQueryRecentContacts.remove(listQueryRecentContacts.size() - 1);
            }
            return listQueryRecentContacts;
        }
        if (MsgDBHelperUtils.isSameRecentContact(recentContact2, recentContact)) {
            if (listQueryRecentContacts.size() == 1) {
                return new ArrayList();
            }
            return listQueryRecentContacts.subList(1, listQueryRecentContacts.size());
        }
        List<RecentContact> listQueryRecentContacts2 = MsgDBHelperInternal.queryRecentContacts(jCheckQueryTime, queryDirectionEnum, MsgDBHelperInternal.querySameTimeRecentContractCount(jCheckQueryTime) + i);
        ArrayList arrayList = new ArrayList();
        int i2 = -1;
        for (RecentContact recentContact3 : listQueryRecentContacts2) {
            if (MsgDBHelperUtils.isSameRecentContact(recentContact3, recentContact)) {
                i2 = 0;
            } else if (i2 >= 0) {
                arrayList.add(recentContact3);
                i2++;
                if (i2 == i) {
                    break;
                }
            } else {
                continue;
            }
        }
        return arrayList;
    }

    public static int querySystemMessageUnreadNum(List<SystemMessageType> list) {
        if (abTestSelectedMsg) {
            return MsgDBHelperB.querySystemMessageUnreadNum(list);
        }
        return MsgDBHelperA.querySystemMessageUnreadNum(list);
    }

    @NonNull
    public static ArrayList<IMMessageImpl> queryMessageListEx(List<MsgTypeEnum> list, IMMessageImpl iMMessageImpl, long j, QueryDirectionEnum queryDirectionEnum, int i, boolean z) {
        if (abTestSelectedMsg) {
            return MsgDBHelperB.queryMessageListEx(list, iMMessageImpl, j, queryDirectionEnum, i, z);
        }
        return MsgDBHelperA.queryMessageListEx(list, iMMessageImpl, j, queryDirectionEnum, i, z);
    }

    public static void saveMessage(IMMessageImpl iMMessageImpl) {
        MsgDBHelperUtils.database().f();
        try {
            iMMessageImpl.setMessageId(MsgDBHelperUtils.database().a("msghistory", (String) null, MsgDBHelperInternal.toValues(iMMessageImpl)));
            MsgDBHelperInternal.updateIndex(iMMessageImpl);
            MsgDBHelperUtils.database().h();
        } finally {
            MsgDBHelperUtils.database().g();
        }
    }
}
