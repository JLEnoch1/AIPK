package com.netease.nimlib.database.plain;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.netease.nimlib.n.e;
import com.netease.nimlib.o.f;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class PlainDBHelper {
    private static final int LOCK_RETRY_CHANCES = 3;
    private static final String TAG = "db";

    public static int exeDelete(String str, SQLiteDatabase sQLiteDatabase, String str2, String str3) {
        return exeDelete(str, sQLiteDatabase, str2, str3, null);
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
                        e.a(str, com.netease.nimlib.n.b.c.kTransaction, str2, String.format("exeSQL exception: %s bindArgs: %s", th, strF));
                    } else {
                        e.a(str, com.netease.nimlib.n.b.c.kExecuteSQL, str2, String.format("exeSQL exception: %s bindArgs: %s", th, strF));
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
                    e.a(str, com.netease.nimlib.n.b.c.kTransaction, "table = " + str2 + ",nullColumnHack = " + str3, String.format("insert exception: %s ContentValues: %s %s", th, strF, strF2));
                } else {
                    e.a(str, com.netease.nimlib.n.b.c.kExecuteSQL, "table = " + str2 + ",nullColumnHack = " + str3, String.format("insert exception: %s ContentValues: %s %s", th, strF, strF2));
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
                    e.a(str, com.netease.nimlib.n.b.c.kTransaction, "insertWithOnConflict table = " + str2 + ",nullColumnHack = " + str3, String.format("insertWithOnConflict %s exception: %s ContentValues: %s %s", Integer.valueOf(i), th, strF, strF2));
                } else {
                    e.a(str, com.netease.nimlib.n.b.c.kExecuteSQL, "insertWithOnConflict table = " + str2 + ",nullColumnHack = " + str3, String.format("insertWithOnConflict %s exception: %s ContentValues: %s %s", Integer.valueOf(i), th, strF, strF2));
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

    public static final Cursor rawQuery(String str, SQLiteDatabase sQLiteDatabase, String str2) {
        return rawQuery(str, sQLiteDatabase, str2, null);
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
                    e.a(str, com.netease.nimlib.n.b.c.kTransaction, "replace table = " + str2 + ",nullColumnHack = " + str3, String.format("replace exception: %s ContentValues: %s %s", th, strF, strF2));
                } else {
                    e.a(str, com.netease.nimlib.n.b.c.kExecuteSQL, "replace table = " + str2 + ",nullColumnHack = " + str3, String.format("replace exception: %s ContentValues: %s %s", th, strF, strF2));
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
                    e.a(str, com.netease.nimlib.n.b.c.kTransaction, "updateWithOnConflict table = " + str2, String.format("updateWithOnConflict exception: %s ContentValues: %s %s", th, strF, strF2));
                } else {
                    e.a(str, com.netease.nimlib.n.b.c.kExecuteSQL, "updateWithOnConflict table = " + str2, String.format("updateWithOnConflict exception: %s ContentValues: %s %s", th, strF, strF2));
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

    public static int exeDelete(String str, SQLiteDatabase sQLiteDatabase, String str2, String str3, String[] strArr) {
        for (int i = 0; i < 3; i++) {
            try {
                return sQLiteDatabase.delete(str2, str3, strArr);
            } catch (Throwable th) {
                th.printStackTrace();
                com.netease.nimlib.log.c.b.a.d(TAG, "exec delete exception: " + th);
                String strF = str3 == null ? "NULL" : f.f(Arrays.asList(strArr));
                e.a(str, com.netease.nimlib.n.b.c.kExecuteSQL, "exeDelete table = " + str2 + ",whereClause = " + str3, String.format("exec delete exception: %s whereArgsLog: %s", th, strF));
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
    public static final android.database.Cursor rawQuery(java.lang.String r9, android.database.sqlite.SQLiteDatabase r10, java.lang.String r11, java.lang.String[] r12) {
        /*
            java.lang.String r0 = "db"
            r1 = 0
            r2 = 0
            r3 = 0
        L5:
            r4 = 3
            if (r3 >= r4) goto L5f
            android.database.Cursor r1 = r10.rawQuery(r11, r12)     // Catch: java.lang.Throwable -> Le
        Lc:
            r4 = 0
            goto L50
        Le:
            r4 = move-exception
            r4.printStackTrace()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "exec sql exception: "
            r5.append(r6)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            com.netease.nimlib.log.c.b.a.d(r0, r5)
            if (r12 != 0) goto L2b
            java.lang.String r5 = "NULL"
            goto L33
        L2b:
            java.util.List r5 = java.util.Arrays.asList(r12)
            java.lang.String r5 = com.netease.nimlib.o.f.f(r5)
        L33:
            com.netease.nimlib.n.b.c r6 = com.netease.nimlib.n.b.c.kExecuteSQL
            r7 = 2
            java.lang.Object[] r7 = new java.lang.Object[r7]
            r7[r2] = r4
            r8 = 1
            r7[r8] = r5
            java.lang.String r5 = "rawQuery exception: %s selectionArgs: %s"
            java.lang.String r5 = java.lang.String.format(r5, r7)
            com.netease.nimlib.n.e.a(r9, r6, r11, r5)
            boolean r5 = r4 instanceof android.database.sqlite.SQLiteException
            if (r5 == 0) goto Lc
            android.database.sqlite.SQLiteException r4 = (android.database.sqlite.SQLiteException) r4
            boolean r4 = isSQLiteDatabaseLockedException(r4)
        L50:
            if (r4 == 0) goto L57
            java.lang.String r5 = "locked"
            com.netease.nimlib.log.c.b.a.e(r0, r5)
        L57:
            if (r1 != 0) goto L5f
            if (r4 != 0) goto L5c
            goto L5f
        L5c:
            int r3 = r3 + 1
            goto L5
        L5f:
            com.netease.nimlib.database.plain.b r9 = com.netease.nimlib.database.plain.b.a(r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.database.plain.PlainDBHelper.rawQuery(java.lang.String, android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String[]):android.database.Cursor");
    }
}
