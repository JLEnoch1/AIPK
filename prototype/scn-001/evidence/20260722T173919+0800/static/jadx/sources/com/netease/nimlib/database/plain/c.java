package com.netease.nimlib.database.plain;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.DefaultDatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteException;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.database.a.d;
import com.netease.nimlib.n.e;

/* JADX INFO: loaded from: classes4.dex */
public class c extends com.netease.nimlib.database.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f15059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected SQLiteDatabase f15060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f15061c;
    private String d;
    private boolean e = false;
    private a f;

    private String c(String str) {
        return com.netease.nimlib.database.a.a.a(this.f15061c, str);
    }

    private void j() {
        this.f.a(this.f15060b, this.f15059a);
    }

    @Override // com.netease.nimlib.database.g
    public boolean a() {
        return true;
    }

    @Override // com.netease.nimlib.database.a.a
    public boolean a(Context context, String str, String str2, d[] dVarArr, int i) {
        this.f15061c = context;
        this.d = str;
        this.f15059a = i;
        this.f = new a(dVarArr);
        com.netease.nimlib.log.b.v("open plain database: " + str.substring(str.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1));
        a(str, this.f15059a);
        return this.f15060b != null;
    }

    @Override // com.netease.nimlib.database.a.a
    public Cursor b(String str) {
        SQLiteDatabase sQLiteDatabase = this.f15060b;
        if (sQLiteDatabase != null) {
            return PlainDBHelper.rawQuery(this.d, sQLiteDatabase, str);
        }
        return null;
    }

    @Override // com.netease.nimlib.database.g
    public boolean d() {
        SQLiteDatabase sQLiteDatabase = this.f15060b;
        return sQLiteDatabase != null && sQLiteDatabase.isOpen();
    }

    @Override // com.netease.nimlib.database.a.a
    public boolean e() {
        return this.f15060b != null;
    }

    @Override // com.netease.nimlib.database.a.a
    public void f() {
        SQLiteDatabase sQLiteDatabase = this.f15060b;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.beginTransaction();
            this.e = true;
        }
    }

    @Override // com.netease.nimlib.database.a.a
    public void g() {
        SQLiteDatabase sQLiteDatabase = this.f15060b;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.endTransaction();
        }
    }

    @Override // com.netease.nimlib.database.a.a
    public void h() {
        SQLiteDatabase sQLiteDatabase = this.f15060b;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.setTransactionSuccessful();
            this.e = false;
        }
    }

    @Override // com.netease.nimlib.database.a.a
    public void i() {
        SQLiteDatabase sQLiteDatabase = this.f15060b;
        if (sQLiteDatabase == null) {
            com.netease.nimlib.log.b.v("close database " + this.d + " is null");
            return;
        }
        try {
            sQLiteDatabase.close();
        } catch (Throwable th) {
            e.a(this.d, com.netease.nimlib.n.b.c.kClose, (String) null, "close PlainDatabase error = " + th);
            com.netease.nimlib.log.b.d("close PlainDatabase error", th);
        }
        this.f15060b = null;
        com.netease.nimlib.log.b.v("close database " + this.d);
    }

    @Override // com.netease.nimlib.database.a.a
    public long c(String str, String str2, ContentValues contentValues) {
        SQLiteDatabase sQLiteDatabase = this.f15060b;
        if (sQLiteDatabase != null) {
            return PlainDBHelper.insertWithOnConflict(this.d, this.e, sQLiteDatabase, str, str2, contentValues, 5);
        }
        return -1L;
    }

    @Override // com.netease.nimlib.database.a.a
    public long b(String str, String str2, ContentValues contentValues) {
        SQLiteDatabase sQLiteDatabase = this.f15060b;
        if (sQLiteDatabase != null) {
            return PlainDBHelper.replace(this.d, this.e, sQLiteDatabase, str, str2, contentValues);
        }
        return -1L;
    }

    @Override // com.netease.nimlib.database.g
    public void c() {
        if (this.f15060b == null) {
            com.netease.nimlib.log.c.b.a.f("PlainDatabase", "disableWal database null");
            return;
        }
        int i = 0;
        boolean z = false;
        while (true) {
            if (i >= 3) {
                break;
            }
            try {
                this.f15060b.disableWriteAheadLogging();
                z = true;
            } catch (Throwable th) {
                th.printStackTrace();
                com.netease.nimlib.log.c.b.a.d("PlainDatabase", "disableWal Throwable:" + th, th);
            }
            if (z) {
                break;
            } else {
                i++;
            }
        }
        if (z) {
            return;
        }
        for (int i2 = 0; i2 < 3; i2++) {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = this.f15060b.rawQuery("PRAGMA wal_autocheckpoint = 100;", null);
                cursorRawQuery.moveToFirst();
                com.netease.nimlib.log.c.b.a.d("PlainDatabase", "disableWal wal_autocheckpoint:" + cursorRawQuery.getInt(0));
                if (!cursorRawQuery.isClosed()) {
                    cursorRawQuery.close();
                }
                z = true;
            } finally {
                try {
                } finally {
                }
            }
            if (z) {
                return;
            }
        }
    }

    @Override // com.netease.nimlib.database.g
    public void b() {
        SQLiteDatabase sQLiteDatabase = this.f15060b;
        if (sQLiteDatabase == null) {
            com.netease.nimlib.log.c.b.a.f("PlainDatabase", "enableWal database null");
            return;
        }
        sQLiteDatabase.enableWriteAheadLogging();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = this.f15060b.rawQuery("PRAGMA wal_autocheckpoint = 0;", null);
                cursorRawQuery.moveToFirst();
                com.netease.nimlib.log.c.b.a.d("PlainDatabase", "enableWal wal_autocheckpoint:" + cursorRawQuery.getInt(0));
                if (cursorRawQuery.isClosed()) {
                    return;
                }
            } catch (Exception e) {
                com.netease.nimlib.log.c.b.a.b("PlainDatabase", "enableWal wal_autocheckpoint Exception:" + e, e);
                e.printStackTrace();
                e.a(this.d, com.netease.nimlib.n.b.c.kWalCheckPoint, "enableWal PlainDatabase", "enableWal PlainDatabase exception = " + e);
                if (cursorRawQuery == null || cursorRawQuery.isClosed()) {
                    return;
                }
            }
            cursorRawQuery.close();
        } catch (Throwable th) {
            if (cursorRawQuery != null && !cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    private void a(final String str, int i) {
        try {
            this.f15060b = SQLiteDatabase.openOrCreateDatabase(c(str), null, new DatabaseErrorHandler() { // from class: zu4
                @Override // android.database.DatabaseErrorHandler
                public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    this.f28791a.a(str, sQLiteDatabase);
                }
            });
        } catch (SQLiteException e) {
            e.a(str, com.netease.nimlib.n.b.c.kOpen, e.getMessage(), "open or upgrade PlainDatabase error = " + e);
            if (e instanceof SQLiteDatabaseCorruptException) {
                com.netease.nimlib.log.b.d("open or upgrade error, delete backup", e);
                com.netease.nimlib.database.a.b(this.f15061c, str);
            } else {
                com.netease.nimlib.log.b.d("open or upgrade error=" + e.getLocalizedMessage(), e);
            }
        }
        int version = this.f15060b.getVersion();
        if (version != i) {
            this.f15060b.beginTransaction();
            try {
                try {
                    if (version == 0) {
                        com.netease.nimlib.log.b.v("create database " + str);
                        j();
                    } else if (version < i) {
                        com.netease.nimlib.log.b.v("upgrade database " + str + " from " + version + " to " + i);
                        a(version, i);
                    }
                    this.f15060b.setVersion(i);
                    this.f15060b.setTransactionSuccessful();
                } catch (Exception e2) {
                    com.netease.nimlib.log.b.d("create or upgrade database " + str + " error=" + e2.getMessage(), e2);
                    e.a(str, com.netease.nimlib.n.b.c.kOpen, e2.getMessage(), "create or upgrade PlainDatabase error = " + e2);
                }
                this.f15060b.endTransaction();
            } catch (Throwable th) {
                this.f15060b.endTransaction();
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, SQLiteDatabase sQLiteDatabase) {
        com.netease.nimlib.n.b.c cVar = this.f15060b == null ? com.netease.nimlib.n.b.c.kOpen : com.netease.nimlib.n.b.c.kExecuteSQL;
        new DefaultDatabaseErrorHandler().onCorruption(sQLiteDatabase);
        com.netease.nimlib.log.b.v(String.format("PlainDatabase %s onCorruption restore %s", sQLiteDatabase, Boolean.valueOf(com.netease.nimlib.database.a.a(this.f15061c, str))));
        e.a(str, cVar, "SQLiteDatabaseCorruptException", "DatabaseErrorHandler error");
    }

    @Override // com.netease.nimlib.database.a.a
    public void a(String str) {
        a(str, (Object[]) null);
    }

    @Override // com.netease.nimlib.database.a.a
    public void a(String str, Object[] objArr) {
        SQLiteDatabase sQLiteDatabase = this.f15060b;
        if (sQLiteDatabase != null) {
            PlainDBHelper.exeSQL(this.d, this.e, sQLiteDatabase, str, objArr);
        }
    }

    @Override // com.netease.nimlib.database.a.a
    public int a(String str, String str2) {
        return a(str, str2, (String[]) null);
    }

    @Override // com.netease.nimlib.database.a.a
    public int a(String str, String str2, String[] strArr) {
        SQLiteDatabase sQLiteDatabase = this.f15060b;
        if (sQLiteDatabase == null) {
            return 0;
        }
        return PlainDBHelper.exeDelete(this.d, sQLiteDatabase, str, str2, strArr);
    }

    @Override // com.netease.nimlib.database.a.a
    public Cursor a(String str, String[] strArr) {
        SQLiteDatabase sQLiteDatabase = this.f15060b;
        if (sQLiteDatabase != null) {
            return PlainDBHelper.rawQuery(this.d, sQLiteDatabase, str, strArr);
        }
        return null;
    }

    @Override // com.netease.nimlib.database.a.a
    public long a(String str, String str2, ContentValues contentValues) {
        SQLiteDatabase sQLiteDatabase = this.f15060b;
        if (sQLiteDatabase != null) {
            return PlainDBHelper.insert(this.d, this.e, sQLiteDatabase, str, str2, contentValues);
        }
        return -1L;
    }

    @Override // com.netease.nimlib.database.a.a
    public long a(String str, ContentValues contentValues, String str2, String[] strArr) {
        SQLiteDatabase sQLiteDatabase = this.f15060b;
        if (sQLiteDatabase != null) {
            return PlainDBHelper.updateWithOnConflict(this.d, this.e, sQLiteDatabase, str, contentValues, str2, strArr, 0);
        }
        return -1L;
    }

    private void a(int i, int i2) {
        this.f.a(this.f15060b, i, i2);
    }
}
