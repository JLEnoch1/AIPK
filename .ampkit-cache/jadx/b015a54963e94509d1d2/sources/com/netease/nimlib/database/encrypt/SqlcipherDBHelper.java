package com.netease.nimlib.database.encrypt;

import android.content.ContentValues;
import android.text.TextUtils;
import com.netease.nimlib.o.f;
import java.util.Arrays;
import net.sqlcipher.Cursor;
import net.sqlcipher.database.SQLiteDatabase;
import net.sqlcipher.database.SQLiteException;

/* JADX INFO: loaded from: classes4.dex */
public class SqlcipherDBHelper {
    private static final int LOCK_RETRY_CHANCES = 3;
    private static final String TAG = "db";

    public static boolean checkIntegrity(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorRawQuery;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen() && (cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA quick_check", (String[]) null)) != null && cursorRawQuery.moveToFirst()) {
            zEqualsIgnoreCase = cursorRawQuery.getCount() == 1 ? cursorRawQuery.getString(0).equalsIgnoreCase("ok") : false;
            cursorRawQuery.close();
        }
        return zEqualsIgnoreCase;
    }

    public static int exeDelete(String str, boolean z, SQLiteDatabase sQLiteDatabase, String str2, String str3) {
        return exeDelete(str, z, sQLiteDatabase, str2, str3, null);
    }

    public static void exeSQL(String str, boolean z, SQLiteDatabase sQLiteDatabase, String str2, Object[] objArr) {
        boolean zIsSQLiteDatabaseLockedException;
        boolean z2;
        for (int i = 0; i < 3; i++) {
            if (objArr == null) {
                try {
                    sQLiteDatabase.execSQL(str2);
                } catch (Throwable th) {
                    th.printStackTrace();
                    com.netease.nimlib.log.c.b.a.d(TAG, "exec sql exception: " + th);
                    String strF = objArr == null ? "NULL" : f.f(Arrays.asList(objArr));
                    if (z) {
                        com.netease.nimlib.n.e.a(str, com.netease.nimlib.n.b.c.kTransaction, str2, String.format("exeSQL exception: %s bindArgs: %s", th, strF));
                    } else {
                        com.netease.nimlib.n.e.a(str, com.netease.nimlib.n.b.c.kExecuteSQL, str2, String.format("exeSQL exception: %s bindArgs: %s", th, strF));
                    }
                    zIsSQLiteDatabaseLockedException = th instanceof SQLiteException ? isSQLiteDatabaseLockedException(th) : false;
                    z2 = false;
                }
            } else {
                sQLiteDatabase.execSQL(str2, objArr);
            }
            zIsSQLiteDatabaseLockedException = false;
            z2 = true;
            if (zIsSQLiteDatabaseLockedException) {
                com.netease.nimlib.log.c.b.a.e(TAG, "locked");
            }
            if (z2 || !zIsSQLiteDatabaseLockedException) {
                return;
            }
        }
    }

    public static long insert(String str, boolean z, SQLiteDatabase sQLiteDatabase, String str2, String str3, ContentValues contentValues) {
        boolean zIsSQLiteDatabaseLockedException;
        boolean z2;
        long jInsert = -1;
        for (int i = 0; i < 3; i++) {
            try {
                jInsert = sQLiteDatabase.insert(str2, str3, contentValues);
                zIsSQLiteDatabaseLockedException = false;
                z2 = true;
            } catch (Throwable th) {
                th.printStackTrace();
                com.netease.nimlib.log.c.b.a.d(TAG, "exec sql exception: " + th);
                String strF = contentValues == null ? "NULL" : f.f(contentValues.keySet());
                String strF2 = contentValues != null ? f.f(contentValues.valueSet()) : "NULL";
                if (z) {
                    com.netease.nimlib.n.e.a(str, com.netease.nimlib.n.b.c.kTransaction, "insert table = " + str2 + ",nullColumnHack = " + str3, String.format("insert exception: %s ContentValues: %s %s", th, strF, strF2));
                } else {
                    com.netease.nimlib.n.e.a(str, com.netease.nimlib.n.b.c.kExecuteSQL, "insert table = " + str2 + ",nullColumnHack = " + str3, String.format("insert exception: %s ContentValues: %s %s", th, strF, strF2));
                }
                zIsSQLiteDatabaseLockedException = th instanceof SQLiteException ? isSQLiteDatabaseLockedException(th) : false;
                z2 = false;
            }
            if (zIsSQLiteDatabaseLockedException) {
                com.netease.nimlib.log.c.b.a.e(TAG, "locked");
            }
            if (z2 || !zIsSQLiteDatabaseLockedException) {
                break;
            }
        }
        return jInsert;
    }

    public static long insertWithOnConflict(String str, boolean z, SQLiteDatabase sQLiteDatabase, String str2, String str3, ContentValues contentValues, int i) {
        boolean zIsSQLiteDatabaseLockedException;
        boolean z2;
        long jInsertWithOnConflict = -1;
        for (int i2 = 0; i2 < 3; i2++) {
            try {
                jInsertWithOnConflict = sQLiteDatabase.insertWithOnConflict(str2, str3, contentValues, i);
                zIsSQLiteDatabaseLockedException = false;
                z2 = true;
            } catch (Throwable th) {
                th.printStackTrace();
                com.netease.nimlib.log.c.b.a.d(TAG, "exec sql exception: " + th);
                String strF = contentValues == null ? "NULL" : f.f(contentValues.keySet());
                String strF2 = contentValues != null ? f.f(contentValues.valueSet()) : "NULL";
                if (z) {
                    com.netease.nimlib.n.e.a(str, com.netease.nimlib.n.b.c.kTransaction, "insertWithOnConflict table = " + str2 + ",nullColumnHack = " + str3, String.format("insertWithOnConflict %s exception: %s ContentValues: %s %s", Integer.valueOf(i), th, strF, strF2));
                } else {
                    com.netease.nimlib.n.e.a(str, com.netease.nimlib.n.b.c.kExecuteSQL, "insertWithOnConflict table = " + str2 + ",nullColumnHack = " + str3, String.format("insertWithOnConflict %s exception: %s ContentValues: %s %s", Integer.valueOf(i), th, strF, strF2));
                }
                zIsSQLiteDatabaseLockedException = th instanceof SQLiteException ? isSQLiteDatabaseLockedException(th) : false;
                z2 = false;
            }
            if (zIsSQLiteDatabaseLockedException) {
                com.netease.nimlib.log.c.b.a.e(TAG, "locked");
            }
            if (z2 || !zIsSQLiteDatabaseLockedException) {
                break;
            }
        }
        return jInsertWithOnConflict;
    }

    public static final boolean isSQLiteDatabaseLockedException(SQLiteException sQLiteException) {
        String message = sQLiteException.getMessage();
        return !TextUtils.isEmpty(message) && message.contains("lock");
    }

    public static boolean isTableExists(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorRawQuery;
        if (str == null || sQLiteDatabase == null || !sQLiteDatabase.isOpen() || (cursorRawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM sqlite_master WHERE type=? AND name=?", new String[]{"table", str})) == null || !cursorRawQuery.moveToFirst()) {
            return false;
        }
        int i = cursorRawQuery.getInt(0);
        cursorRawQuery.close();
        return i > 0;
    }

    public static final Cursor rawQuery(String str, boolean z, SQLiteDatabase sQLiteDatabase, String str2) {
        return rawQuery(str, z, sQLiteDatabase, str2, null);
    }

    public static long replace(String str, boolean z, SQLiteDatabase sQLiteDatabase, String str2, String str3, ContentValues contentValues) {
        boolean zIsSQLiteDatabaseLockedException;
        boolean z2;
        long jReplace = -1;
        for (int i = 0; i < 3; i++) {
            try {
                jReplace = sQLiteDatabase.replace(str2, str3, contentValues);
                zIsSQLiteDatabaseLockedException = false;
                z2 = true;
            } catch (Throwable th) {
                th.printStackTrace();
                com.netease.nimlib.log.c.b.a.d(TAG, "exec sql exception: " + th);
                String strF = contentValues == null ? "NULL" : f.f(contentValues.keySet());
                String strF2 = contentValues != null ? f.f(contentValues.valueSet()) : "NULL";
                if (z) {
                    com.netease.nimlib.n.e.a(str, com.netease.nimlib.n.b.c.kTransaction, "replace table = " + str2 + ",nullColumnHack = " + str3, String.format("replace exception: %s ContentValues: %s %s", th, strF, strF2));
                } else {
                    com.netease.nimlib.n.e.a(str, com.netease.nimlib.n.b.c.kExecuteSQL, "replace table = " + str2 + ",nullColumnHack = " + str3, String.format("replace exception: %s ContentValues: %s %s", th, strF, strF2));
                }
                zIsSQLiteDatabaseLockedException = th instanceof SQLiteException ? isSQLiteDatabaseLockedException(th) : false;
                z2 = false;
            }
            if (zIsSQLiteDatabaseLockedException) {
                com.netease.nimlib.log.c.b.a.e(TAG, "locked");
            }
            if (z2 || !zIsSQLiteDatabaseLockedException) {
                break;
            }
        }
        return jReplace;
    }

    public static long updateWithOnConflict(String str, boolean z, SQLiteDatabase sQLiteDatabase, String str2, ContentValues contentValues, String str3, String[] strArr, int i) {
        boolean zIsSQLiteDatabaseLockedException;
        long jUpdateWithOnConflict = -1;
        for (int i2 = 0; i2 < 3; i2++) {
            boolean z2 = true;
            try {
                jUpdateWithOnConflict = sQLiteDatabase.updateWithOnConflict(str2, contentValues, str3, strArr, i);
                zIsSQLiteDatabaseLockedException = false;
            } catch (Throwable th) {
                th.printStackTrace();
                com.netease.nimlib.log.c.b.a.d(TAG, "exec sql exception: " + th);
                String strF = contentValues == null ? "NULL" : f.f(contentValues.keySet());
                String strF2 = contentValues != null ? f.f(contentValues.valueSet()) : "NULL";
                if (z) {
                    com.netease.nimlib.n.e.a(str, com.netease.nimlib.n.b.c.kTransaction, "updateWithOnConflict table = " + str2, String.format("updateWithOnConflict exception: %s ContentValues: %s %s", th, strF, strF2));
                } else {
                    com.netease.nimlib.n.e.a(str, com.netease.nimlib.n.b.c.kExecuteSQL, "updateWithOnConflict table = " + str2, String.format("updateWithOnConflict exception: %s ContentValues: %s %s", th, strF, strF2));
                }
                zIsSQLiteDatabaseLockedException = th instanceof SQLiteException ? isSQLiteDatabaseLockedException(th) : false;
                z2 = false;
            }
            if (zIsSQLiteDatabaseLockedException) {
                com.netease.nimlib.log.c.b.a.e(TAG, "locked");
            }
            if (z2 || !zIsSQLiteDatabaseLockedException) {
                break;
            }
        }
        return jUpdateWithOnConflict;
    }

    public static int exeDelete(String str, boolean z, SQLiteDatabase sQLiteDatabase, String str2, String str3, String[] strArr) {
        for (int i = 0; i < 3; i++) {
            try {
                return sQLiteDatabase.delete(str2, str3, strArr);
            } catch (Throwable th) {
                th.printStackTrace();
                com.netease.nimlib.log.c.b.a.d(TAG, "exec delete exception: " + th);
                String strF = str3 == null ? "NULL" : f.f(Arrays.asList(strArr));
                com.netease.nimlib.n.e.a(str, com.netease.nimlib.n.b.c.kExecuteSQL, "exeDelete table = " + str2 + ",whereClause = " + str3, String.format("exec delete exception: %s whereArgsLog: %s", th, strF));
                boolean zIsSQLiteDatabaseLockedException = th instanceof SQLiteException ? isSQLiteDatabaseLockedException(th) : false;
                if (zIsSQLiteDatabaseLockedException) {
                    com.netease.nimlib.log.c.b.a.e(TAG, "locked");
                }
                if (!zIsSQLiteDatabaseLockedException) {
                    break;
                }
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Cursor rawQuery(String str, boolean z, SQLiteDatabase sQLiteDatabase, String str2, String[] strArr) {
        boolean zIsSQLiteDatabaseLockedException;
        Cursor cursorRawQuery = null;
        for (int i = 0; i < 3; i++) {
            try {
                cursorRawQuery = sQLiteDatabase.rawQuery(str2, strArr);
            } catch (Throwable th) {
                th.printStackTrace();
                com.netease.nimlib.log.c.b.a.d(TAG, "exec sql exception: " + th);
                com.netease.nimlib.n.e.a(str, com.netease.nimlib.n.b.c.kExecuteSQL, str2, String.format("rawQuery exception: %s selectionArgs: %s", th, strArr == null ? "NULL" : f.f(Arrays.asList(strArr))));
                zIsSQLiteDatabaseLockedException = th instanceof SQLiteException ? isSQLiteDatabaseLockedException(th) : false;
                if (zIsSQLiteDatabaseLockedException) {
                }
                if (cursorRawQuery != null) {
                    break;
                }
                break;
                return e.a(cursorRawQuery);
            }
            if (zIsSQLiteDatabaseLockedException) {
                com.netease.nimlib.log.c.b.a.e(TAG, "locked");
            }
            if (cursorRawQuery != null || !zIsSQLiteDatabaseLockedException) {
                break;
                break;
            }
        }
        return e.a(cursorRawQuery);
    }
}
