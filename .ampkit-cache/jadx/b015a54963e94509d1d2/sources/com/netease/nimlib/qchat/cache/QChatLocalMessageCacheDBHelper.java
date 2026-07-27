package com.netease.nimlib.qchat.cache;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.core.location.LocationRequestCompat;
import com.netease.nimlib.qchat.model.QChatMessageImpl;
import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import com.netease.nimlib.sdk.qchat.param.QChatGetMessageHistoryParam;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatLocalMessageCacheDBHelper {
    public static final String COLUMN_CHANNEL_ID = "channel_id";
    public static final String COLUMN_MSG_COMMENT_RAW = "msg_comment_raw";
    public static final String COLUMN_MSG_ID = "msg_id";
    public static final String COLUMN_MSG_ID_SERVER = "msg_id_server";
    public static final String COLUMN_MSG_RAW = "msg_raw";
    public static final String COLUMN_MSG_REPLY_ID = "msg_reply_id";
    public static final String COLUMN_MSG_REPLY_RAW = "msg_reply_raw";
    public static final String COLUMN_MSG_THREAD_ID = "msg_thread_id";
    public static final String COLUMN_MSG_THREAD_RAW = "msg_thread_raw";
    public static final String COLUMN_MSG_TIME = "msg_time";
    public static final String COLUMN_SERVER_ID = "server_id";
    public static final String TABLE_NAME = "localMsg";
    private static final String TAG = "QChatLocalMessageCacheDBHelper";

    public interface QChatMsgLocalTag {
        public static final int attachStatus = 99993;
        public static final int localExtensionStr = 99992;
        public static final int sendMsgStatus = 99990;
        public static final int serverStatus = 99991;
    }

    static com.netease.nimlib.qchat.a.b database() {
        return QChatMessageDBHelper.database();
    }

    public static long deleteMessage(QChatMessage qChatMessage) {
        if (qChatMessage == null) {
            com.netease.nimlib.log.c.b.a.d(TAG, "deleteMessage message is null");
            return -1L;
        }
        if (!(qChatMessage instanceof QChatMessageImpl)) {
            com.netease.nimlib.log.c.b.a.d(TAG, "deleteMessage message is not QChatMessageCacheImpl");
            return -1L;
        }
        try {
            return database().a(TABLE_NAME, "msg_id=?", new String[]{String.valueOf(qChatMessage.getUuid())});
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "deleteMessage delete message error", th);
            return -1L;
        }
    }

    private static List<QChatMessage> parseCursorToMessages(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        if (cursor != null) {
            while (cursor.moveToNext()) {
                try {
                    com.netease.nimlib.push.packet.b.c cVarConvertBytesToProperty = QChatMessageDBHelper.convertBytesToProperty(cursor.getBlob(0));
                    if (cVarConvertBytesToProperty != null) {
                        arrayList.add(QChatMessageImpl.fromLocalMsgProperty(cVarConvertBytesToProperty));
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        }
        return arrayList;
    }

    public static List<QChatMessage> rawQuery(QChatGetMessageHistoryParam qChatGetMessageHistoryParam) {
        long jLongValue = qChatGetMessageHistoryParam.getServerId().longValue();
        long jLongValue2 = qChatGetMessageHistoryParam.getChannelId().longValue();
        Long fromTime = qChatGetMessageHistoryParam.getFromTime();
        if (fromTime == null || fromTime.longValue() <= 0) {
            fromTime = 0L;
        }
        Long toTime = qChatGetMessageHistoryParam.getToTime();
        if (toTime == null || toTime.longValue() <= 0) {
            toTime = Long.valueOf(LocationRequestCompat.PASSIVE_INTERVAL);
        }
        Integer limit = qChatGetMessageHistoryParam.getLimit();
        if (limit == null || limit.intValue() <= 0) {
            limit = 100;
        }
        Boolean boolIsReverse = qChatGetMessageHistoryParam.isReverse();
        if (boolIsReverse == null) {
            boolIsReverse = Boolean.FALSE;
        }
        String str = boolIsReverse.booleanValue() ? "ASC" : "DESC";
        try {
            return parseCursorToMessages(database().a("SELECT msg_raw FROM localMsg WHERE server_id=? AND channel_id=? AND " + (boolIsReverse.booleanValue() ? "msg_time>=? AND msg_time<?" : "msg_time>? AND msg_time<=?") + " ORDER BY " + COLUMN_MSG_TIME + " " + str + " LIMIT " + limit, new String[]{String.valueOf(jLongValue), String.valueOf(jLongValue2), String.valueOf(fromTime), String.valueOf(toTime)}));
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "rawQuery when query", th);
            return new ArrayList();
        }
    }

    public static long saveMessage(QChatMessage qChatMessage) {
        if (qChatMessage == null) {
            com.netease.nimlib.log.c.b.a.d(TAG, "saveMessage message is null");
            return -1L;
        }
        if (!(qChatMessage instanceof QChatMessageImpl)) {
            com.netease.nimlib.log.c.b.a.d(TAG, "saveMessage message is not QChatMessageCacheImpl");
            return -1L;
        }
        try {
            Cursor cursorA = null;
            long jA = database().a(TABLE_NAME, (String) null, toValues((QChatMessageImpl) qChatMessage));
            long qChatServerId = qChatMessage.getQChatServerId();
            long qChatChannelId = qChatMessage.getQChatChannelId();
            if (qChatServerId > 0 && qChatChannelId > 0) {
                try {
                    cursorA = database().a("SELECT COUNT(*) FROM localMsg WHERE server_id=? AND channel_id=?", new String[]{String.valueOf(qChatServerId), String.valueOf(qChatChannelId)});
                } catch (Throwable th) {
                    try {
                        com.netease.nimlib.log.c.b.a.d(TAG, "saveMessage select or delete message error", th);
                        if (0 != 0) {
                        }
                        return jA;
                    } finally {
                        if (0 != 0) {
                            cursorA.close();
                        }
                    }
                }
                if (cursorA == null) {
                    com.netease.nimlib.log.c.b.a.e(TAG, "cursor == null");
                    return jA;
                }
                if (cursorA.moveToFirst() && cursorA.getInt(0) > 50) {
                    database().a("DELETE FROM localMsg WHERE server_id=? AND channel_id=? AND msg_time<(SELECT MIN(msg_time)  FROM ( SELECT msg_time FROM localMsg WHERE server_id=? AND channel_id=?  ORDER BY msg_time DESC LIMIT ?) AS subquery)", (Object[]) new String[]{String.valueOf(qChatServerId), String.valueOf(qChatChannelId), String.valueOf(qChatServerId), String.valueOf(qChatChannelId), String.valueOf(50)});
                }
                cursorA.close();
            }
            return jA;
        } catch (Throwable th2) {
            com.netease.nimlib.log.c.b.a.d(TAG, "saveMessage insert message error", th2);
            return -1L;
        }
    }

    protected static ContentValues toValues(QChatMessageImpl qChatMessageImpl) {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.qchat.d.a.a(qChatMessageImpl);
        cVarA.a(7, qChatMessageImpl.getTime());
        if (qChatMessageImpl.getSendMsgStatus() != null) {
            cVarA.a(QChatMsgLocalTag.sendMsgStatus, qChatMessageImpl.getSendMsgStatus().getValue());
        }
        cVarA.a(QChatMsgLocalTag.serverStatus, qChatMessageImpl.getServerStatus());
        cVarA.a(QChatMsgLocalTag.localExtensionStr, qChatMessageImpl.getLocalExtensionStr());
        if (qChatMessageImpl.getAttachStatus() != null) {
            cVarA.a(QChatMsgLocalTag.attachStatus, qChatMessageImpl.getAttachStatus().getValue());
        }
        return QChatMessageDBHelper.toValues(new b(cVarA, null, null, null));
    }
}
