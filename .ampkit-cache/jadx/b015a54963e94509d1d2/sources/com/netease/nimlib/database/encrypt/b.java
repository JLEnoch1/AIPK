package com.netease.nimlib.database.encrypt;

import android.content.ContentValues;
import android.content.Context;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.n.b.k;
import net.sqlcipher.Cursor;
import net.sqlcipher.DatabaseErrorHandler;
import net.sqlcipher.DefaultDatabaseErrorHandler;
import net.sqlcipher.database.SQLiteDatabase;
import net.sqlcipher.database.SQLiteDatabaseCorruptException;
import net.sqlcipher.database.SQLiteDatabaseHook;
import net.sqlcipher.database.SQLiteException;

/* JADX INFO: loaded from: classes4.dex */
public class b extends com.netease.nimlib.database.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f15048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected SQLiteDatabase f15049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f15050c;
    private String d;
    private String e;
    private boolean f = false;
    private a g;

    private String d(String str) {
        return com.netease.nimlib.database.a.a.a(this.f15050c, str);
    }

    private void j() {
        this.g.a(this.f15049b, this.f15048a);
    }

    @Override // com.netease.nimlib.database.g
    public boolean a() {
        return false;
    }

    @Override // com.netease.nimlib.database.a.a
    public boolean a(Context context, String str, String str2, com.netease.nimlib.database.a.d[] dVarArr, int i) {
        this.f15050c = context;
        this.d = str;
        if (str2 == null) {
            str2 = "";
        }
        this.e = str2;
        this.f15048a = i;
        this.g = new a(dVarArr);
        try {
            SQLiteDatabase.loadLibs(context);
            com.netease.nimlib.log.b.v("open encrypted database: " + str.substring(str.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1));
            a(str, this.f15048a);
            return this.f15049b != null;
        } catch (Throwable th) {
            com.netease.nimlib.n.e.a("sqlcipher", k.kLoad, th.toString(), "load library sqlcipher failed");
            throw th;
        }
    }

    @Override // com.netease.nimlib.database.a.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Cursor b(String str) {
        SQLiteDatabase sQLiteDatabase = this.f15049b;
        if (sQLiteDatabase != null) {
            return SqlcipherDBHelper.rawQuery(this.d, this.f, sQLiteDatabase, str);
        }
        return null;
    }

    @Override // com.netease.nimlib.database.a.a
    public boolean e() {
        return this.f15049b != null;
    }

    @Override // com.netease.nimlib.database.a.a
    public void f() {
        SQLiteDatabase sQLiteDatabase = this.f15049b;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.beginTransaction();
            this.f = true;
        }
    }

    @Override // com.netease.nimlib.database.a.a
    public void g() {
        SQLiteDatabase sQLiteDatabase = this.f15049b;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.endTransaction();
        }
    }

    @Override // com.netease.nimlib.database.a.a
    public void h() {
        SQLiteDatabase sQLiteDatabase = this.f15049b;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.setTransactionSuccessful();
            this.f = false;
        }
    }

    @Override // com.netease.nimlib.database.a.a
    public void i() {
        SQLiteDatabase sQLiteDatabase = this.f15049b;
        if (sQLiteDatabase == null) {
            com.netease.nimlib.log.b.v("close database " + this.d + " is null");
            return;
        }
        try {
            sQLiteDatabase.close();
        } catch (Throwable th) {
            com.netease.nimlib.n.e.a(this.d, com.netease.nimlib.n.b.c.kClose, (String) null, "close EncryptedDatabase error = " + th);
            com.netease.nimlib.log.b.d("close EncryptedDatabase error", th);
        }
        this.f15049b = null;
        com.netease.nimlib.log.b.v("close database " + this.d);
    }

    @Override // com.netease.nimlib.database.a.a
    public long b(String str, String str2, ContentValues contentValues) {
        SQLiteDatabase sQLiteDatabase = this.f15049b;
        if (sQLiteDatabase != null) {
            return SqlcipherDBHelper.replace(this.d, this.f, sQLiteDatabase, str, str2, contentValues);
        }
        return -1L;
    }

    @Override // com.netease.nimlib.database.g
    public boolean d() {
        SQLiteDatabase sQLiteDatabase = this.f15049b;
        return sQLiteDatabase != null && sQLiteDatabase.isOpen();
    }

    @Override // com.netease.nimlib.database.a.a
    public long c(String str, String str2, ContentValues contentValues) {
        SQLiteDatabase sQLiteDatabase = this.f15049b;
        if (sQLiteDatabase != null) {
            return SqlcipherDBHelper.insertWithOnConflict(this.d, this.f, sQLiteDatabase, str, str2, contentValues, 5);
        }
        return -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00e1 A[ORIG_RETURN, RETURN] */
    @Override // com.netease.nimlib.database.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b() throws Throwable {
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabase = this.f15049b;
        if (sQLiteDatabase == null) {
            com.netease.nimlib.log.c.b.a.f("EncryptedDatabase", "enableWal database null");
            return;
        }
        Cursor cursor = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA journal_mode = WAL;", (String[]) null);
            try {
                try {
                    cursorRawQuery.moveToFirst();
                    com.netease.nimlib.log.c.b.a.d("EncryptedDatabase", "enableWal journal_mode:" + cursorRawQuery.getString(0));
                } catch (Exception e) {
                    e = e;
                    com.netease.nimlib.log.c.b.a.b("EncryptedDatabase", "enableWal journal_mode Exception:" + e, e);
                    e.printStackTrace();
                    com.netease.nimlib.n.e.a(this.d, com.netease.nimlib.n.b.c.kWalCheckPoint, "enableWal EncryptedDatabase", "enableWal EncryptedDatabase exception = " + e);
                    if (cursorRawQuery != null) {
                        if (!cursorRawQuery.isClosed()) {
                        }
                        cursorRawQuery = null;
                    }
                    try {
                        cursorRawQuery = this.f15049b.rawQuery("PRAGMA wal_autocheckpoint = 0;", (String[]) null);
                        cursorRawQuery.moveToFirst();
                        com.netease.nimlib.log.c.b.a.d("EncryptedDatabase", "enableWal wal_autocheckpoint:" + cursorRawQuery.getInt(0));
                        if (cursorRawQuery.isClosed()) {
                        }
                    } catch (Exception e2) {
                        com.netease.nimlib.log.c.b.a.b("EncryptedDatabase", "enableWal wal_autocheckpoint Exception:" + e2, e2);
                        e2.printStackTrace();
                        com.netease.nimlib.n.e.a(this.d, com.netease.nimlib.n.b.c.kWalCheckPoint, "enableWal EncryptedDatabase", "enableWal EncryptedDatabase exception = " + e2);
                        if (cursorRawQuery == null || cursorRawQuery.isClosed()) {
                            return;
                        }
                    }
                    cursorRawQuery.close();
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursorRawQuery;
                if (cursor != null && !cursor.isClosed()) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        cursorRawQuery = null;
        try {
            cursorRawQuery = this.f15049b.rawQuery("PRAGMA wal_autocheckpoint = 0;", (String[]) null);
            cursorRawQuery.moveToFirst();
            com.netease.nimlib.log.c.b.a.d("EncryptedDatabase", "enableWal wal_autocheckpoint:" + cursorRawQuery.getInt(0));
            if (cursorRawQuery.isClosed()) {
                return;
            }
            cursorRawQuery.close();
        } catch (Throwable th3) {
            if (cursorRawQuery != null && !cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
            throw th3;
        }
    }

    @Override // com.netease.nimlib.database.g
    public void c() {
        SQLiteDatabase sQLiteDatabase = this.f15049b;
        if (sQLiteDatabase == null) {
            com.netease.nimlib.log.c.b.a.f("EncryptedDatabase", "disableWal database null");
            return;
        }
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA journal_mode = DELETE;", (String[]) null);
                cursorRawQuery.moveToFirst();
                com.netease.nimlib.log.c.b.a.d("EncryptedDatabase", "disableWal journal_mode:" + cursorRawQuery.getString(0));
                if (cursorRawQuery.isClosed()) {
                    return;
                }
            } catch (Exception e) {
                com.netease.nimlib.log.c.b.a.b("EncryptedDatabase", "disableWal journal_mode Exception:" + e, e);
                e.printStackTrace();
                com.netease.nimlib.n.e.a(this.d, com.netease.nimlib.n.b.c.kWalCheckPoint, "disableWal EncryptedDatabase", "disableWal EncryptedDatabase exception = " + e);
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
            this.f15049b = SQLiteDatabase.openOrCreateDatabase(d(str), this.e, (SQLiteDatabase.CursorFactory) null, (SQLiteDatabaseHook) null, new DatabaseErrorHandler() { // from class: is4
            });
        } catch (SQLiteException e) {
            com.netease.nimlib.n.e.a(str, com.netease.nimlib.n.b.c.kOpen, e.getMessage(), "open or upgrade EncryptedDatabase error = " + e);
            if (e instanceof SQLiteDatabaseCorruptException) {
                com.netease.nimlib.log.b.d("open or upgrade error, delete backup", (Throwable) e);
                com.netease.nimlib.database.a.b(this.f15050c, str);
            } else {
                com.netease.nimlib.log.b.d("open or upgrade error=" + e.getLocalizedMessage(), (Throwable) e);
            }
        }
        int version = this.f15049b.getVersion();
        if (version != i) {
            this.f15049b.beginTransaction();
            try {
                try {
                    if (version == 0) {
                        com.netease.nimlib.log.b.v("create database " + str);
                        j();
                    } else if (version < i) {
                        com.netease.nimlib.log.b.v("upgrade database " + str + " from " + version + " to " + i);
                        a(version, i);
                    }
                    this.f15049b.setVersion(i);
                    this.f15049b.setTransactionSuccessful();
                } catch (Exception e2) {
                    com.netease.nimlib.log.b.d("create or upgrade database " + str + " error=" + e2.getMessage(), e2);
                    com.netease.nimlib.n.e.a(str, com.netease.nimlib.n.b.c.kOpen, e2.getMessage(), "create or upgrade EncryptedDatabase error = " + e2);
                }
                this.f15049b.endTransaction();
            } catch (Throwable th) {
                this.f15049b.endTransaction();
                throw th;
            }
        }
    }

    private /* synthetic */ void a(String str, SQLiteDatabase sQLiteDatabase) {
        com.netease.nimlib.n.b.c cVar = this.f15049b == null ? com.netease.nimlib.n.b.c.kOpen : com.netease.nimlib.n.b.c.kExecuteSQL;
        new DefaultDatabaseErrorHandler().onCorruption(sQLiteDatabase);
        com.netease.nimlib.log.b.v(String.format("EncryptedDatabase %s onCorruption restore %s", sQLiteDatabase, Boolean.valueOf(com.netease.nimlib.database.a.a(this.f15050c, str))));
        com.netease.nimlib.n.e.a(str, cVar, "SQLiteDatabaseCorruptException", "DatabaseErrorHandler error");
    }

    @Override // com.netease.nimlib.database.a.a
    public void a(String str) {
        a(str, (Object[]) null);
    }

    @Override // com.netease.nimlib.database.a.a
    public void a(String str, Object[] objArr) {
        SQLiteDatabase sQLiteDatabase = this.f15049b;
        if (sQLiteDatabase != null) {
            SqlcipherDBHelper.exeSQL(this.d, this.f, sQLiteDatabase, str, objArr);
        }
    }

    @Override // com.netease.nimlib.database.a.a
    public int a(String str, String str2) {
        return a(str, str2, (String[]) null);
    }

    @Override // com.netease.nimlib.database.a.a
    public int a(String str, String str2, String[] strArr) {
        SQLiteDatabase sQLiteDatabase = this.f15049b;
        if (sQLiteDatabase == null) {
            return 0;
        }
        return SqlcipherDBHelper.exeDelete(this.d, this.f, sQLiteDatabase, str, str2, strArr);
    }

    @Override // com.netease.nimlib.database.a.a
    public android.database.Cursor a(String str, String[] strArr) {
        SQLiteDatabase sQLiteDatabase = this.f15049b;
        if (sQLiteDatabase != null) {
            return SqlcipherDBHelper.rawQuery(this.d, this.f, sQLiteDatabase, str, strArr);
        }
        return null;
    }

    @Override // com.netease.nimlib.database.a.a
    public long a(String str, String str2, ContentValues contentValues) {
        SQLiteDatabase sQLiteDatabase = this.f15049b;
        if (sQLiteDatabase != null) {
            return SqlcipherDBHelper.insert(this.d, this.f, sQLiteDatabase, str, str2, contentValues);
        }
        return -1L;
    }

    @Override // com.netease.nimlib.database.a.a
    public long a(String str, ContentValues contentValues, String str2, String[] strArr) {
        SQLiteDatabase sQLiteDatabase = this.f15049b;
        if (sQLiteDatabase != null) {
            return SqlcipherDBHelper.updateWithOnConflict(this.d, this.f, sQLiteDatabase, str, contentValues, str2, strArr, 0);
        }
        return -1L;
    }

    private void a(int i, int i2) {
        this.g.a(this.f15049b, i, i2);
    }
}
