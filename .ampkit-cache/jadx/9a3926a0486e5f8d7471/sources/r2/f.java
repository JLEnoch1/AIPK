package r2;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f13200c = {"name", "length", "last_touch_timestamp"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z0.b f13201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f13202b;

    public f(z0.b bVar) {
        this.f13201a = bVar;
    }

    private static void a(SQLiteDatabase sQLiteDatabase, String str) {
        String strValueOf = String.valueOf(str);
        sQLiteDatabase.execSQL(strValueOf.length() != 0 ? "DROP TABLE IF EXISTS ".concat(strValueOf) : new String("DROP TABLE IF EXISTS "));
    }

    private Cursor c() {
        com.google.android.exoplayer2.util.a.e(this.f13202b);
        return this.f13201a.getReadableDatabase().query(this.f13202b, f13200c, null, null, null, null, null);
    }

    private static String d(String str) {
        String strValueOf = String.valueOf(str);
        return strValueOf.length() != 0 ? "ExoPlayerCacheFileMetadata".concat(strValueOf) : new String("ExoPlayerCacheFileMetadata");
    }

    public Map b() throws z0.a {
        try {
            Cursor cursorC = c();
            try {
                HashMap map = new HashMap(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    map.put(cursorC.getString(0), new e(cursorC.getLong(1), cursorC.getLong(2)));
                }
                cursorC.close();
                return map;
            } finally {
            }
        } catch (SQLException e6) {
            throw new z0.a(e6);
        }
    }

    public void e(long j6) throws z0.a {
        try {
            String hexString = Long.toHexString(j6);
            this.f13202b = d(hexString);
            if (z0.d.b(this.f13201a.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = this.f13201a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    z0.d.d(writableDatabase, 2, hexString, 1);
                    a(writableDatabase, this.f13202b);
                    String str = this.f13202b;
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 108);
                    sb.append("CREATE TABLE ");
                    sb.append(str);
                    sb.append(" ");
                    sb.append("(name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.execSQL(sb.toString());
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
        } catch (SQLException e6) {
            throw new z0.a(e6);
        }
    }

    public void f(String str) throws z0.a {
        com.google.android.exoplayer2.util.a.e(this.f13202b);
        try {
            this.f13201a.getWritableDatabase().delete(this.f13202b, "name = ?", new String[]{str});
        } catch (SQLException e6) {
            throw new z0.a(e6);
        }
    }

    public void g(Set set) throws z0.a {
        com.google.android.exoplayer2.util.a.e(this.f13202b);
        try {
            SQLiteDatabase writableDatabase = this.f13201a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete(this.f13202b, "name = ?", new String[]{(String) it.next()});
                }
                writableDatabase.setTransactionSuccessful();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e6) {
            throw new z0.a(e6);
        }
    }

    public void h(String str, long j6, long j7) throws z0.a {
        com.google.android.exoplayer2.util.a.e(this.f13202b);
        try {
            SQLiteDatabase writableDatabase = this.f13201a.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j6));
            contentValues.put("last_touch_timestamp", Long.valueOf(j7));
            writableDatabase.replaceOrThrow(this.f13202b, null, contentValues);
        } catch (SQLException e6) {
            throw new z0.a(e6);
        }
    }
}
