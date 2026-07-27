package cn.sharesdk.framework.b.a;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import cn.sharesdk.framework.utils.SSDKLog;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f2688b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f2689a = new a();

    private b() {
    }

    public static synchronized b a() {
        if (f2688b == null) {
            f2688b = new b();
        }
        return f2688b;
    }

    public Cursor a(String str, String[] strArr, String str2, String[] strArr2, String str3) {
        SQLiteDatabase writableDatabase = this.f2689a.getWritableDatabase();
        SSDKLog.b().d("Query table: %s", str);
        try {
            return writableDatabase.query(str, strArr, str2, strArr2, null, null, str3);
        } catch (Exception e) {
            SSDKLog.b().w(e, "when query database occur error table:%s,", str);
            return null;
        }
    }

    public long a(String str, ContentValues contentValues) {
        try {
            return this.f2689a.getWritableDatabase().replace(str, null, contentValues);
        } catch (Exception e) {
            SSDKLog.b().w(e, "when insert database occur error table:%s,", str);
            return -1L;
        }
    }

    public int a(String str, String str2, String[] strArr) {
        int iDelete;
        try {
            iDelete = this.f2689a.getWritableDatabase().delete(str, str2, strArr);
        } catch (Exception e) {
            e = e;
            iDelete = 0;
        }
        try {
            SSDKLog.b().d("Deleted %d rows from table: %s", Integer.valueOf(iDelete), str);
        } catch (Exception e2) {
            e = e2;
            SSDKLog.b().w(e, "when delete database occur error table:%s,", str);
        }
        return iDelete;
    }

    public int a(String str) {
        int i = 0;
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = this.f2689a.getWritableDatabase().rawQuery("select count(*) from " + str, null);
                if (cursorRawQuery.moveToNext()) {
                    i = cursorRawQuery.getInt(0);
                }
            } catch (Exception e) {
                SSDKLog.b().w(e);
            }
            return i;
        } finally {
            cursorRawQuery.close();
        }
    }
}
