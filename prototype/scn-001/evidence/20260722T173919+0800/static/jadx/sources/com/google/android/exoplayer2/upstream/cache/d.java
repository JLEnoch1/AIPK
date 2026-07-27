package com.google.android.exoplayer2.upstream.cache;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.database.DatabaseIOException;
import defpackage.k64;
import defpackage.mf;
import defpackage.o80;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f10154c = {"name", "length", "last_touch_timestamp"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o80 f10155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f10156b;

    public d(o80 o80Var) {
        this.f10155a = o80Var;
    }

    private static void a(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
    }

    private Cursor c() {
        mf.e(this.f10156b);
        return this.f10155a.getReadableDatabase().query(this.f10156b, f10154c, null, null, null, null, null);
    }

    private static String d(String str) {
        return "ExoPlayerCacheFileMetadata" + str;
    }

    @WorkerThread
    public static void delete(o80 o80Var, long j) throws DatabaseIOException {
        String hexString = Long.toHexString(j);
        try {
            String strD = d(hexString);
            SQLiteDatabase writableDatabase = o80Var.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                k64.c(writableDatabase, 2, hexString);
                a(writableDatabase, strD);
                writableDatabase.setTransactionSuccessful();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @WorkerThread
    public Map<String, c> b() throws DatabaseIOException {
        try {
            Cursor cursorC = c();
            try {
                HashMap map = new HashMap(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    map.put((String) mf.e(cursorC.getString(0)), new c(cursorC.getLong(1), cursorC.getLong(2)));
                }
                cursorC.close();
                return map;
            } finally {
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @WorkerThread
    public void e(long j) throws DatabaseIOException {
        try {
            String hexString = Long.toHexString(j);
            this.f10156b = d(hexString);
            if (k64.b(this.f10155a.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = this.f10155a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    k64.d(writableDatabase, 2, hexString, 1);
                    a(writableDatabase, this.f10156b);
                    writableDatabase.execSQL("CREATE TABLE " + this.f10156b + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @WorkerThread
    public void f(String str) throws DatabaseIOException {
        mf.e(this.f10156b);
        try {
            this.f10155a.getWritableDatabase().delete(this.f10156b, "name = ?", new String[]{str});
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @WorkerThread
    public void g(Set<String> set) throws DatabaseIOException {
        mf.e(this.f10156b);
        try {
            SQLiteDatabase writableDatabase = this.f10155a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete(this.f10156b, "name = ?", new String[]{it.next()});
                }
                writableDatabase.setTransactionSuccessful();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @WorkerThread
    public void h(String str, long j, long j2) throws DatabaseIOException {
        mf.e(this.f10156b);
        try {
            SQLiteDatabase writableDatabase = this.f10155a.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j));
            contentValues.put("last_touch_timestamp", Long.valueOf(j2));
            writableDatabase.replaceOrThrow(this.f10156b, null, contentValues);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }
}
