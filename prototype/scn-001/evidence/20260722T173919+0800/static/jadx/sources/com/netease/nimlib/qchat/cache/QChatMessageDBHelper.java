package com.netease.nimlib.qchat.cache;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.o.f;
import com.netease.nimlib.o.w;
import com.netease.nimlib.push.packet.c.f;
import com.netease.nimlib.qchat.cache.QChatMessageDBHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class QChatMessageDBHelper {
    private static final String TAG = "QChatMessageDBHelper";

    public static int clearMessages() {
        return database().a("msg", (String) null);
    }

    @Nullable
    public static com.netease.nimlib.push.packet.b.c convertBytesToProperty(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        f fVar = new f(bArr);
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(fVar);
        return cVar;
    }

    @Nullable
    private static byte[] convertPropertyToBytes(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        cVar.a(bVar);
        ByteBuffer byteBufferB = bVar.b();
        if (byteBufferB == null) {
            return null;
        }
        return byteBufferB.array();
    }

    public static com.netease.nimlib.qchat.a.b database() {
        return com.netease.nimlib.qchat.a.a.a().d();
    }

    public static int deleteChannel(long j, long j2) {
        return database().a("msg", String.format("channel_id=%s AND server_id=%s", Long.valueOf(j2), Long.valueOf(j)));
    }

    public static int deleteMessage(String str) {
        return database().a("msg", String.format("msg_id='%s'", str));
    }

    public static int deleteMessages(List<String> list) {
        return database().a("msg", String.format("msg_id IN (%s)", com.netease.nimlib.o.f.a(list, Constants.ACCEPT_TIME_SEPARATOR_SP, new f.b() { // from class: v23
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return QChatMessageDBHelper.lambda$deleteMessages$0((String) obj);
            }
        })));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$deleteMessages$0(String str) {
        return "'" + str + "'";
    }

    public static Map<String, Long> queryChannelsLastTime() {
        Cursor cursorB = database().b("SELECT channel_id,server_id,MAX(msg_time) as msg_time FROM msg GROUP BY channel_id,server_id ORDER BY msg_time DESC");
        if (cursorB == null) {
            return new HashMap(0);
        }
        HashMap map = new HashMap();
        while (cursorB.moveToNext()) {
            long j = cursorB.getLong(0);
            map.put(c.a(cursorB.getLong(1), j), Long.valueOf(cursorB.getLong(2)));
        }
        if (!cursorB.isClosed()) {
            cursorB.close();
        }
        return map;
    }

    @Nullable
    public static b queryMessage(String str) {
        com.netease.nimlib.push.packet.b.c cVarConvertBytesToProperty;
        com.netease.nimlib.push.packet.b.c cVarConvertBytesToProperty2;
        com.netease.nimlib.push.packet.b.c cVarConvertBytesToProperty3;
        com.netease.nimlib.push.packet.b.c cVarConvertBytesToProperty4;
        Cursor cursorRawQuery = rawQuery(String.format("SELECT msg_raw,msg_reply_raw,msg_thread_raw,msg_comment_raw FROM msg WHERE msg_id='%s'", str));
        if (cursorRawQuery == null) {
            return null;
        }
        if (cursorRawQuery.moveToNext()) {
            byte[] blob = cursorRawQuery.getBlob(0);
            byte[] blob2 = cursorRawQuery.getBlob(1);
            byte[] blob3 = cursorRawQuery.getBlob(2);
            byte[] blob4 = cursorRawQuery.getBlob(3);
            cVarConvertBytesToProperty4 = convertBytesToProperty(blob);
            if (cVarConvertBytesToProperty4 == null) {
                com.netease.nimlib.log.c.b.a.e(TAG, String.format("query message with %s, result with null message", str));
                cVarConvertBytesToProperty = null;
                cVarConvertBytesToProperty2 = null;
                cVarConvertBytesToProperty3 = null;
            } else {
                cVarConvertBytesToProperty = convertBytesToProperty(blob2);
                cVarConvertBytesToProperty2 = convertBytesToProperty(blob3);
                cVarConvertBytesToProperty3 = convertBytesToProperty(blob4);
            }
        } else {
            cVarConvertBytesToProperty = null;
            cVarConvertBytesToProperty2 = null;
            cVarConvertBytesToProperty3 = null;
            cVarConvertBytesToProperty4 = null;
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        if (cVarConvertBytesToProperty4 == null) {
            return null;
        }
        return new b(cVarConvertBytesToProperty4, cVarConvertBytesToProperty2, cVarConvertBytesToProperty, cVarConvertBytesToProperty3);
    }

    @NonNull
    public static List<b> queryMessages(long j, long j2) {
        Cursor cursorRawQuery = rawQuery(String.format("SELECT msg_raw,msg_reply_raw,msg_thread_raw,msg_comment_raw FROM msg WHERE channel_id=%s AND server_id=%s ORDER BY msg_time DESC", Long.valueOf(j2), Long.valueOf(j)));
        if (cursorRawQuery == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        while (cursorRawQuery.moveToNext()) {
            byte[] blob = cursorRawQuery.getBlob(0);
            byte[] blob2 = cursorRawQuery.getBlob(1);
            byte[] blob3 = cursorRawQuery.getBlob(2);
            byte[] blob4 = cursorRawQuery.getBlob(3);
            com.netease.nimlib.push.packet.b.c cVarConvertBytesToProperty = convertBytesToProperty(blob);
            if (cVarConvertBytesToProperty == null) {
                com.netease.nimlib.log.c.b.a.e(TAG, String.format("query messages with %s and %s, result with null message", Long.valueOf(j), Long.valueOf(j)));
            } else {
                arrayList.add(new b(cVarConvertBytesToProperty, convertBytesToProperty(blob3), convertBytesToProperty(blob2), convertBytesToProperty(blob4)));
            }
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        com.netease.nimlib.log.b.v(String.format("query qchat messages: size=%s", Integer.valueOf(com.netease.nimlib.o.f.e(arrayList))));
        return arrayList;
    }

    @NonNull
    public static Set<String> queryMissedReplyUuid() {
        Cursor cursorRawQuery = rawQuery("SELECT msg_reply_id FROM msg WHERE msg_reply_id!=null AND msg_reply_raw=null");
        if (cursorRawQuery == null) {
            return new HashSet(0);
        }
        HashSet hashSet = new HashSet();
        while (cursorRawQuery.moveToNext()) {
            hashSet.add(cursorRawQuery.getString(0));
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return hashSet;
    }

    @NonNull
    public static Set<String> queryMissedThreadUuid() {
        Cursor cursorRawQuery = rawQuery("SELECT msg_thread_id FROM msg WHERE msg_thread_id!=null AND msg_thread_raw=null");
        if (cursorRawQuery == null) {
            return new HashSet(0);
        }
        HashSet hashSet = new HashSet();
        while (cursorRawQuery.moveToNext()) {
            hashSet.add(cursorRawQuery.getString(0));
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return hashSet;
    }

    public static int queryUuidAmount(String str) {
        Cursor cursorRawQuery = rawQuery(String.format("SELECT COUNT() FROM msg WHERE msg_id='%s'", str));
        if (cursorRawQuery == null) {
            return 0;
        }
        int i = cursorRawQuery.moveToNext() ? cursorRawQuery.getInt(0) : 0;
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return i;
    }

    static Cursor rawQuery(String str) {
        try {
            return database().b(str);
        } catch (Throwable th) {
            com.netease.nimlib.log.b.d("raw query error", th);
            return null;
        }
    }

    public static long saveMessage(b bVar) {
        return database().a("msg", (String) null, toValues(bVar));
    }

    public static void saveMessages(List<b> list) {
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return;
        }
        database().f();
        try {
            Iterator<b> it = list.iterator();
            while (it.hasNext()) {
                saveMessage(it.next());
            }
            database().h();
        } finally {
            database().g();
        }
    }

    public static ContentValues toValues(b bVar) {
        ContentValues contentValues = new ContentValues(5);
        com.netease.nimlib.push.packet.b.c cVarF = bVar.f();
        contentValues.put("msg_id", cVarF.c(13));
        contentValues.put(QChatLocalMessageCacheDBHelper.COLUMN_MSG_ID_SERVER, Long.valueOf(cVarF.e(14)));
        contentValues.put("channel_id", Long.valueOf(cVarF.e(2)));
        contentValues.put("server_id", Long.valueOf(cVarF.e(1)));
        contentValues.put(QChatLocalMessageCacheDBHelper.COLUMN_MSG_TIME, Long.valueOf(cVarF.e(7)));
        byte[] bArrConvertPropertyToBytes = convertPropertyToBytes(cVarF);
        if (bArrConvertPropertyToBytes != null) {
            contentValues.put(QChatLocalMessageCacheDBHelper.COLUMN_MSG_RAW, bArrConvertPropertyToBytes);
        }
        String strC = bVar.c();
        if (w.b((CharSequence) strC)) {
            contentValues.put(QChatLocalMessageCacheDBHelper.COLUMN_MSG_REPLY_ID, strC);
            byte[] bArrConvertPropertyToBytes2 = convertPropertyToBytes(bVar.h());
            if (bArrConvertPropertyToBytes2 != null) {
                contentValues.put(QChatLocalMessageCacheDBHelper.COLUMN_MSG_REPLY_RAW, bArrConvertPropertyToBytes2);
            }
        }
        String strB = bVar.b();
        if (w.b((CharSequence) strB)) {
            contentValues.put(QChatLocalMessageCacheDBHelper.COLUMN_MSG_THREAD_ID, strB);
            byte[] bArrConvertPropertyToBytes3 = convertPropertyToBytes(bVar.g());
            if (bArrConvertPropertyToBytes3 != null) {
                contentValues.put(QChatLocalMessageCacheDBHelper.COLUMN_MSG_THREAD_RAW, bArrConvertPropertyToBytes3);
            }
        }
        byte[] bArrConvertPropertyToBytes4 = convertPropertyToBytes(bVar.i());
        if (bArrConvertPropertyToBytes4 != null) {
            contentValues.put(QChatLocalMessageCacheDBHelper.COLUMN_MSG_COMMENT_RAW, bArrConvertPropertyToBytes4);
        }
        return contentValues;
    }

    public static long updateMessage(b bVar) {
        return database().b("msg", null, toValues(bVar));
    }

    static Cursor rawQuery(String str, String[] strArr) {
        try {
            return database().a(str, strArr);
        } catch (Throwable th) {
            com.netease.nimlib.log.b.d("raw query error", th);
            return null;
        }
    }
}
