package com.baidu.liantian.c;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Base64;
import com.baidu.liantian.ac.F;
import com.baidu.liantian.e;
import com.umeng.analytics.pro.bt;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f3881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C0062a f3882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f3883c;
    private SQLiteDatabase d;
    private Context e;

    /* JADX INFO: renamed from: com.baidu.liantian.c.a$a, reason: collision with other inner class name */
    class C0062a extends SQLiteOpenHelper {
        public C0062a(Context context) {
            super(context, "liantian_d.db", (SQLiteDatabase.CursorFactory) null, 3);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL("create table if not exists r(a integer primary key autoincrement, b text, c integer, e integer,f integer,h text, g integer, i integer, j text, d long);");
            sQLiteDatabase.execSQL("create table if not exists c(a integer primary key autoincrement, b text); ");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            if (i <= 1) {
                sQLiteDatabase.execSQL("alter table r add i integer default 0;");
            }
            if (i <= 2) {
                sQLiteDatabase.execSQL("ALTER TABLE r ADD COLUMN j TEXT");
            }
        }
    }

    private a(Context context) {
        this.e = context;
        this.f3882b = new C0062a(context);
        this.f3883c = new e(context);
        try {
            this.d = this.f3882b.getWritableDatabase();
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
    }

    public static synchronized a a(Context context) {
        if (f3881a == null) {
            f3881a = new a(context);
        }
        return f3881a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x001f A[EXC_TOP_SPLITTER, PHI: r0 r11
      0x001f: PHI (r0v2 boolean) = (r0v0 boolean), (r0v5 boolean) binds: [B:14:0x002b, B:8:0x001d] A[DONT_GENERATE, DONT_INLINE]
      0x001f: PHI (r11v3 android.database.Cursor) = (r11v2 android.database.Cursor), (r11v4 android.database.Cursor) binds: [B:14:0x002b, B:8:0x001d] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(java.lang.String r11) {
        /*
            r10 = this;
            r0 = 1
            java.lang.String r4 = "b=?"
            java.lang.String[] r5 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L27
            r9 = 0
            r5[r9] = r11     // Catch: java.lang.Throwable -> L27
            android.database.sqlite.SQLiteDatabase r1 = r10.d     // Catch: java.lang.Throwable -> L27
            java.lang.String r2 = "c"
            r3 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r11 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L27
            if (r11 == 0) goto L1d
            int r1 = r11.getCount()     // Catch: java.lang.Throwable -> L28
            if (r1 <= 0) goto L1d
            r0 = 0
        L1d:
            if (r11 == 0) goto L2e
        L1f:
            r11.close()     // Catch: java.lang.Exception -> L23
            goto L2e
        L23:
            com.baidu.liantian.g.e.a()
            goto L2e
        L27:
            r11 = 0
        L28:
            com.baidu.liantian.g.e.a()     // Catch: java.lang.Throwable -> L2f
            if (r11 == 0) goto L2e
            goto L1f
        L2e:
            return r0
        L2f:
            r0 = move-exception
            if (r11 == 0) goto L39
            r11.close()     // Catch: java.lang.Exception -> L36
            goto L39
        L36:
            com.baidu.liantian.g.e.a()
        L39:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.liantian.c.a.b(java.lang.String):boolean");
    }

    public final int c() {
        e eVar = new e(this.e);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            return this.d.delete("r", "(d <= ? or (d < (" + jCurrentTimeMillis + "-f*3600000) and f!= 0)) and b != '1001001'and i != 5 ", new String[]{String.valueOf(jCurrentTimeMillis - ((long) (eVar.e.getInt("re_net_over", 7) * 86400000)))});
        } catch (Exception unused) {
            com.baidu.liantian.g.e.a();
            return -1;
        }
    }

    public final long a(com.baidu.liantian.d.a aVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("b", aVar.f3929b);
        contentValues.put(bt.aD, Integer.valueOf(aVar.f3930c));
        contentValues.put("d", Long.valueOf(aVar.e));
        contentValues.put("e", Integer.valueOf(aVar.g));
        contentValues.put("g", Integer.valueOf(aVar.f));
        contentValues.put("f", Integer.valueOf(aVar.h));
        contentValues.put(bt.aA, Integer.valueOf(aVar.i));
        contentValues.put("j", aVar.j);
        String strEncodeToString = aVar.d;
        try {
            strEncodeToString = Base64.encodeToString(F.getInstance().ae(strEncodeToString.getBytes(), "xVOTuxgN3lkRN2v4".getBytes("utf-8")), 0);
        } catch (Exception unused) {
            com.baidu.liantian.g.e.a();
        }
        contentValues.put("h", strEncodeToString);
        try {
            return this.d.insert("r", null, contentValues);
        } catch (Throwable unused2) {
            com.baidu.liantian.g.e.a();
            return -1L;
        }
    }

    private int b(int i) {
        try {
            return this.d.delete("r", "a=?", new String[]{String.valueOf(i)});
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0019 A[EXC_TOP_SPLITTER, PHI: r0 r1
      0x0019: PHI (r0v3 android.database.Cursor) = (r0v1 android.database.Cursor), (r0v4 android.database.Cursor) binds: [B:13:0x0026, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x0019: PHI (r1v3 int) = (r1v0 int), (r1v5 int) binds: [B:13:0x0026, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int b() {
        /*
            r11 = this;
            r0 = 0
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r11.d     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            java.lang.String r3 = "r"
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            android.database.Cursor r0 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            if (r0 == 0) goto L17
            int r1 = r0.getCount()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
        L17:
            if (r0 == 0) goto L29
        L19:
            r0.close()     // Catch: java.lang.Exception -> L1d
            goto L29
        L1d:
            com.baidu.liantian.g.e.a()
            goto L29
        L21:
            r1 = move-exception
            goto L2a
        L23:
            com.baidu.liantian.g.e.a()     // Catch: java.lang.Throwable -> L21
            if (r0 == 0) goto L29
            goto L19
        L29:
            return r1
        L2a:
            if (r0 == 0) goto L33
            r0.close()     // Catch: java.lang.Exception -> L30
            goto L33
        L30:
            com.baidu.liantian.g.e.a()
        L33:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.liantian.c.a.b():int");
    }

    public final long a(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("b", str);
        try {
            return this.d.insert(bt.aD, null, contentValues);
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
            return -1L;
        }
    }

    public final int a(List<Integer> list) {
        int iB = -1;
        try {
        } catch (Throwable unused) {
            return iB;
        }
        try {
            try {
                try {
                    this.d.beginTransaction();
                    Iterator<Integer> it = list.iterator();
                    while (it.hasNext()) {
                        iB = b(it.next().intValue());
                        if (iB <= 0) {
                            com.baidu.liantian.f.a.f3938c = System.currentTimeMillis();
                        }
                    }
                    this.d.setTransactionSuccessful();
                } catch (Throwable unused2) {
                    com.baidu.liantian.f.a.f3938c = System.currentTimeMillis();
                    com.baidu.liantian.g.e.a();
                    try {
                        this.d.endTransaction();
                    } catch (Throwable unused3) {
                        com.baidu.liantian.f.a.f3938c = System.currentTimeMillis();
                    }
                    return iB;
                }
            } catch (Throwable unused4) {
                com.baidu.liantian.g.e.a();
                com.baidu.liantian.g.e.a();
                this.d.endTransaction();
                return iB;
            }
            return iB;
        } finally {
            try {
                try {
                    this.d.endTransaction();
                } catch (Throwable unused5) {
                    com.baidu.liantian.f.a.f3938c = System.currentTimeMillis();
                    com.baidu.liantian.g.e.a();
                }
            } catch (Throwable unused6) {
                com.baidu.liantian.g.e.a();
                com.baidu.liantian.g.e.a();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0138 A[EXC_TOP_SPLITTER, PHI: r3
      0x0138: PHI (r3v8 android.database.Cursor) = (r3v6 android.database.Cursor), (r3v9 android.database.Cursor) binds: [B:25:0x0136, B:20:0x012e] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.baidu.liantian.d.a> a(int r19) {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.liantian.c.a.a(int):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00cd A[EXC_TOP_SPLITTER, PHI: r10
      0x00cd: PHI (r10v3 android.database.Cursor) = (r10v1 android.database.Cursor), (r10v4 android.database.Cursor) binds: [B:18:0x00cb, B:13:0x00c3] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.baidu.liantian.d.a> a() {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.liantian.c.a.a():java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x011f A[EXC_TOP_SPLITTER, PHI: r10
      0x011f: PHI (r10v3 android.database.Cursor) = (r10v2 android.database.Cursor), (r10v4 android.database.Cursor) binds: [B:25:0x011d, B:20:0x0115] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.baidu.liantian.d.a> a(boolean r12, int r13) {
        /*
            Method dump skipped, instruction units count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.liantian.c.a.a(boolean, int):java.util.List");
    }
}
