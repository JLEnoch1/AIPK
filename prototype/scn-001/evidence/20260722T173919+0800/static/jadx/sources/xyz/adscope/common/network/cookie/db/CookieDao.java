package xyz.adscope.common.network.cookie.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.webkit.ProxyConfig;
import anetwork.channel.util.RequestConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xyz.adscope.common.network.cookie.Cookie;

/* JADX INFO: loaded from: classes6.dex */
public class CookieDao implements Field {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SQLHelper f28125a;

    public CookieDao(Context context) {
        this.f28125a = new SQLHelper(context);
    }

    protected final SQLiteDatabase a() {
        return this.f28125a.getReadableDatabase();
    }

    public int count() {
        return count("SELECT COUNT(_ID) FROM COOKIES_TABLE");
    }

    public boolean delete(List<Cookie> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<Cookie> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(it.next().getId()));
        }
        return delete(Where.newBuilder().in(Field.ID, arrayList).build().toString());
    }

    public boolean deleteAll() {
        return delete("1=1");
    }

    public List<Cookie> getAll() {
        return getList(null, null, null, null);
    }

    public List<Cookie> getList(String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder("SELECT ");
        sb.append(ProxyConfig.MATCH_ALL_SCHEMES);
        sb.append(" FROM ");
        sb.append(Field.TABLE_NAME);
        if (!TextUtils.isEmpty(str)) {
            sb.append(" WHERE ");
            sb.append(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(" ORDER BY ");
            sb.append(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append(" LIMIT ");
            sb.append(str3);
            if (!TextUtils.isEmpty(str4)) {
                sb.append(" OFFSET ");
                sb.append(str4);
            }
        }
        return getList(sb.toString());
    }

    public long replace(Cookie cookie) {
        SQLiteDatabase sQLiteDatabaseA = a();
        sQLiteDatabaseA.beginTransaction();
        ContentValues contentValues = new ContentValues();
        contentValues.put(Field.URL, cookie.getUrl());
        contentValues.put(Field.NAME, cookie.getName());
        contentValues.put(Field.VALUE, cookie.getValue());
        contentValues.put(Field.COMMENT, cookie.getComment());
        contentValues.put(Field.COMMENT_URL, cookie.getCommentURL());
        contentValues.put(Field.DISCARD, String.valueOf(cookie.isDiscard()));
        contentValues.put(Field.DOMAIN, cookie.getDomain());
        contentValues.put(Field.EXPIRY, Long.valueOf(cookie.getExpiry()));
        contentValues.put(Field.PATH, cookie.getPath());
        contentValues.put(Field.PORT_LIST, cookie.getPortList());
        contentValues.put(Field.SECURE, String.valueOf(cookie.isSecure()));
        contentValues.put(Field.VERSION, Integer.valueOf(cookie.getVersion()));
        try {
            long jReplace = sQLiteDatabaseA.replace(Field.TABLE_NAME, null, contentValues);
            sQLiteDatabaseA.setTransactionSuccessful();
            sQLiteDatabaseA.endTransaction();
            a(sQLiteDatabaseA);
            return jReplace;
        } catch (Exception unused) {
            sQLiteDatabaseA.endTransaction();
            a(sQLiteDatabaseA);
            return -1L;
        } catch (Throwable th) {
            sQLiteDatabaseA.endTransaction();
            a(sQLiteDatabaseA);
            throw th;
        }
    }

    protected final void a(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            return;
        }
        sQLiteDatabase.close();
    }

    public int count(String str) {
        SQLiteDatabase sQLiteDatabaseA = a();
        Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery(str, null);
        try {
            return cursorRawQuery.moveToNext() ? cursorRawQuery.getInt(0) : 0;
        } finally {
            a(cursorRawQuery);
            a(sQLiteDatabaseA);
        }
    }

    protected final void a(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }

    public boolean delete(String str) {
        SQLiteDatabase sQLiteDatabaseA = a();
        String str2 = "DELETE FROM COOKIES_TABLE WHERE " + str;
        sQLiteDatabaseA.beginTransaction();
        try {
            sQLiteDatabaseA.execSQL(str2);
            sQLiteDatabaseA.setTransactionSuccessful();
            sQLiteDatabaseA.endTransaction();
            a(sQLiteDatabaseA);
            return true;
        } catch (SQLException unused) {
            sQLiteDatabaseA.endTransaction();
            a(sQLiteDatabaseA);
            return false;
        } catch (Throwable th) {
            sQLiteDatabaseA.endTransaction();
            a(sQLiteDatabaseA);
            throw th;
        }
    }

    public List<Cookie> getList(String str) {
        SQLiteDatabase sQLiteDatabaseA = a();
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery(str, null);
        while (cursorRawQuery.moveToNext()) {
            Cookie cookie = new Cookie();
            cookie.setId(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(Field.ID)));
            cookie.setUrl(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(Field.URL)));
            cookie.setName(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(Field.NAME)));
            cookie.setValue(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(Field.VALUE)));
            cookie.setComment(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(Field.COMMENT)));
            cookie.setCommentURL(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(Field.COMMENT_URL)));
            cookie.setDiscard(RequestConstant.TRUE.equals(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(Field.DISCARD))));
            cookie.setDomain(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(Field.DOMAIN)));
            cookie.setExpiry(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex(Field.EXPIRY)));
            cookie.setPath(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(Field.PATH)));
            cookie.setPortList(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(Field.PORT_LIST)));
            cookie.setSecure(RequestConstant.TRUE.equals(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(Field.SECURE))));
            cookie.setVersion(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(Field.VERSION)));
            arrayList.add(cookie);
        }
        a(cursorRawQuery);
        a(sQLiteDatabaseA);
        return arrayList;
    }
}
