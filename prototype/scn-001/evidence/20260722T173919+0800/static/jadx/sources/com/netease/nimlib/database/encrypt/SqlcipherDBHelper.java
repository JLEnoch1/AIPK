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
        To view partially-correct add '--show-bad-code' argument
    */
    public static final net.sqlcipher.Cursor rawQuery(java.lang.String r8, boolean r9, net.sqlcipher.database.SQLiteDatabase r10, java.lang.String r11, java.lang.String[] r12) {
        /*
            java.lang.String r9 = "db"
            r0 = 0
            r1 = 0
            r2 = 0
        L5:
            r3 = 3
            if (r2 >= r3) goto L5f
            net.sqlcipher.Cursor r0 = r10.rawQuery(r11, r12)     // Catch: java.lang.Throwable -> Le
        Lc:
            r3 = 0
            goto L50
        Le:
            r3 = move-exception
            r3.printStackTrace()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "exec sql exception: "
            r4.append(r5)
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            com.netease.nimlib.log.c.b.a.d(r9, r4)
            if (r12 != 0) goto L2b
            java.lang.String r4 = "NULL"
            goto L33
        L2b:
            java.util.List r4 = java.util.Arrays.asList(r12)
            java.lang.String r4 = com.netease.nimlib.o.f.f(r4)
        L33:
            com.netease.nimlib.n.b.c r5 = com.netease.nimlib.n.b.c.kExecuteSQL
            r6 = 2
            java.lang.Object[] r6 = new java.lang.Object[r6]
            r6[r1] = r3
            r7 = 1
            r6[r7] = r4
            java.lang.String r4 = "rawQuery exception: %s selectionArgs: %s"
            java.lang.String r4 = java.lang.String.format(r4, r6)
            com.netease.nimlib.n.e.a(r8, r5, r11, r4)
            boolean r4 = r3 instanceof net.sqlcipher.database.SQLiteException
            if (r4 == 0) goto Lc
            net.sqlcipher.database.SQLiteException r3 = (net.sqlcipher.database.SQLiteException) r3
            boolean r3 = isSQLiteDatabaseLockedException(r3)
        L50:
            if (r3 == 0) goto L57
            java.lang.String r4 = "locked"
            com.netease.nimlib.log.c.b.a.e(r9, r4)
        L57:
            if (r0 != 0) goto L5f
            if (r3 != 0) goto L5c
            goto L5f
        L5c:
            int r2 = r2 + 1
            goto L5
        L5f:
            com.netease.nimlib.database.encrypt.e r8 = com.netease.nimlib.database.encrypt.e.a(r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.database.encrypt.SqlcipherDBHelper.rawQuery(java.lang.String, boolean, net.sqlcipher.database.SQLiteDatabase, java.lang.String, java.lang.String[]):net.sqlcipher.Cursor");
    }
}
