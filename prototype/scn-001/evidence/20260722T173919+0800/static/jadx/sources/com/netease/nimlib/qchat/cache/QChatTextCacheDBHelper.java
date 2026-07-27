package com.netease.nimlib.qchat.cache;

import android.content.ContentValues;
import android.database.Cursor;

/* JADX INFO: loaded from: classes4.dex */
public class QChatTextCacheDBHelper {
    public static final String COLUMN_CHANNEL_ID = "channel_id";
    public static final String COLUMN_SERVER_ID = "server_id";
    public static final String COLUMN_VALUE = "value";
    public static final String TABLE_NAME = "text_cache";
    private static final String TAG = "QChatTextCacheDBHelper";

    public static boolean deleteTextCache(com.netease.nimlib.qchat.a.b bVar, long j, long j2) {
        String[] strArr;
        String str;
        if (j > 0 && j2 > 0) {
            strArr = new String[]{String.valueOf(j), String.valueOf(j2)};
            str = "server_id=? AND channel_id=?";
        } else if (j > 0 && j2 == 0) {
            strArr = new String[]{String.valueOf(j)};
            str = "server_id=?";
        } else if (j == 0 && j2 > 0) {
            strArr = new String[]{String.valueOf(j2)};
            str = "channel_id=?";
        } else {
            if (j != 0 || j2 != 0) {
                return false;
            }
            strArr = null;
            str = null;
        }
        bVar.a(TABLE_NAME, str, strArr);
        return true;
    }

    public static boolean insertOrReplaceTextCache(com.netease.nimlib.qchat.a.b bVar, long j, long j2, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("server_id", Long.valueOf(j));
        contentValues.put("channel_id", Long.valueOf(j2));
        contentValues.put("value", str);
        return bVar.c(TABLE_NAME, null, contentValues) != -1;
    }

    public static String queryTextCache(com.netease.nimlib.qchat.a.b bVar, long j, long j2) {
        Cursor cursorRawQuery;
        try {
            cursorRawQuery = rawQuery(bVar, "SELECT value FROM text_cache WHERE server_id=? AND channel_id=?", new String[]{String.valueOf(j), String.valueOf(j2)});
            try {
            } catch (Throwable th) {
                th = th;
                try {
                    com.netease.nimlib.log.c.b.a.d(TAG, "queryTextCache", th);
                    if (cursorRawQuery != null) {
                    }
                    return null;
                } finally {
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursorRawQuery = null;
        }
        if (cursorRawQuery == null) {
            com.netease.nimlib.log.c.b.a.e(TAG, "cursor == null");
            return null;
        }
        if (cursorRawQuery.moveToFirst()) {
            String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("value"));
            cursorRawQuery.close();
            return string;
        }
        cursorRawQuery.close();
        return null;
    }

    static Cursor rawQuery(com.netease.nimlib.qchat.a.b bVar, String str, String[] strArr) {
        try {
            return bVar.a(str, strArr);
        } catch (Throwable th) {
            com.netease.nimlib.log.b.d("raw query error", th);
            return null;
        }
    }
}
