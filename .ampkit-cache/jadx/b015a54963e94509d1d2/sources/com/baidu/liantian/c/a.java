package com.baidu.liantian.c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Base64;
import com.baidu.liantian.ac.F;
import com.baidu.liantian.b;
import com.baidu.liantian.e;
import com.umeng.analytics.pro.bt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.android.agoo.message.MessageService;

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
    */
    public final boolean b(String str) {
        Cursor cursorQuery;
        boolean z = true;
        try {
            cursorQuery = this.d.query(bt.aD, null, "b=?", new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        z = false;
                    }
                } catch (Throwable unused) {
                    try {
                        com.baidu.liantian.g.e.a();
                        if (cursorQuery != null) {
                        }
                    } finally {
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Exception unused2) {
                                com.baidu.liantian.g.e.a();
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused3) {
            cursorQuery = null;
        }
        return z;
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
    */
    public final int b() {
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.d.query("r", null, null, null, null, null, null, null);
                count = cursorQuery != null ? cursorQuery.getCount() : 0;
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Exception unused) {
                        com.baidu.liantian.g.e.a();
                    }
                }
                throw th;
            }
        } catch (Exception unused2) {
            com.baidu.liantian.g.e.a();
            if (cursorQuery != null) {
            }
        }
        if (cursorQuery != null) {
            try {
                cursorQuery.close();
            } catch (Exception unused3) {
                com.baidu.liantian.g.e.a();
            }
        }
        return count;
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
    */
    public final List<com.baidu.liantian.d.a> a(int i) {
        String str;
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        e eVar = new e(this.e);
        int i2 = eVar.e.getInt("re_net_wt", 3) * 3600000;
        if (i == 2) {
            str = "(d <= (" + jCurrentTimeMillis + "-e*3600000) or e=0 )";
        } else {
            str = "(d <= (" + jCurrentTimeMillis + "-e*3600000) or e=0 ) and (g!=2 or d<=" + (jCurrentTimeMillis - ((long) i2)) + ")";
        }
        String str2 = str;
        Cursor cursor = null;
        try {
            try {
                if (i == 2) {
                    cursorQuery = this.d.query("r", null, str2, null, null, null, "d desc", Integer.toString(100));
                } else {
                    cursorQuery = this.d.query("r", null, str2, null, null, null, "d desc", Integer.toString(eVar.z()));
                }
                cursor = cursorQuery;
                if (cursor != null) {
                    while (cursor.moveToNext()) {
                        com.baidu.liantian.d.a aVar = new com.baidu.liantian.d.a();
                        aVar.f3928a = cursor.getInt(cursor.getColumnIndex(bt.at));
                        aVar.f3929b = cursor.getString(cursor.getColumnIndex("b"));
                        aVar.f3930c = cursor.getInt(cursor.getColumnIndex(bt.aD));
                        aVar.e = cursor.getLong(cursor.getColumnIndex("d"));
                        aVar.f = cursor.getInt(cursor.getColumnIndex("g"));
                        aVar.g = cursor.getInt(cursor.getColumnIndex("e"));
                        aVar.h = cursor.getInt(cursor.getColumnIndex("f"));
                        aVar.i = cursor.getInt(cursor.getColumnIndex(bt.aA));
                        aVar.j = cursor.getString(cursor.getColumnIndex("j"));
                        String string = cursor.getString(cursor.getColumnIndex("h"));
                        try {
                            string = new String(F.getInstance().ad(Base64.decode(string, 0), "xVOTuxgN3lkRN2v4".getBytes("utf-8")));
                        } catch (Exception unused) {
                            com.baidu.liantian.g.e.a();
                        }
                        aVar.d = string;
                        arrayList.add(aVar);
                    }
                }
            } catch (Throwable th) {
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (Exception unused2) {
                        com.baidu.liantian.g.e.a();
                    }
                }
                throw th;
            }
        } catch (Exception unused3) {
            com.baidu.liantian.g.e.a();
            if (cursor != null) {
            }
        }
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Exception unused4) {
                com.baidu.liantian.g.e.a();
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00cd A[EXC_TOP_SPLITTER, PHI: r10
      0x00cd: PHI (r10v3 android.database.Cursor) = (r10v1 android.database.Cursor), (r10v4 android.database.Cursor) binds: [B:18:0x00cb, B:13:0x00c3] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<com.baidu.liantian.d.a> a() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.d.query("r", null, "i=5", null, null, null, "d desc", MessageService.MSG_DB_COMPLETE);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        com.baidu.liantian.d.a aVar = new com.baidu.liantian.d.a();
                        aVar.f3928a = cursorQuery.getInt(cursorQuery.getColumnIndex(bt.at));
                        aVar.f3929b = cursorQuery.getString(cursorQuery.getColumnIndex("b"));
                        aVar.f3930c = cursorQuery.getInt(cursorQuery.getColumnIndex(bt.aD));
                        aVar.e = cursorQuery.getLong(cursorQuery.getColumnIndex("d"));
                        aVar.f = cursorQuery.getInt(cursorQuery.getColumnIndex("g"));
                        aVar.g = cursorQuery.getInt(cursorQuery.getColumnIndex("e"));
                        aVar.h = cursorQuery.getInt(cursorQuery.getColumnIndex("f"));
                        aVar.i = cursorQuery.getInt(cursorQuery.getColumnIndex(bt.aA));
                        aVar.j = cursorQuery.getString(cursorQuery.getColumnIndex("j"));
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("h"));
                        try {
                            string = new String(F.getInstance().ad(Base64.decode(string, 0), "xVOTuxgN3lkRN2v4".getBytes("utf-8")));
                        } catch (Exception unused) {
                            com.baidu.liantian.g.e.a();
                        }
                        aVar.d = string;
                        arrayList.add(aVar);
                    }
                }
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Exception unused2) {
                        com.baidu.liantian.g.e.a();
                    }
                }
                throw th;
            }
        } catch (Exception unused3) {
            com.baidu.liantian.g.e.a();
            if (cursorQuery != null) {
            }
        }
        if (cursorQuery != null) {
            try {
                cursorQuery.close();
            } catch (Exception unused4) {
                com.baidu.liantian.g.e.a();
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x011f A[EXC_TOP_SPLITTER, PHI: r10
      0x011f: PHI (r10v3 android.database.Cursor) = (r10v2 android.database.Cursor), (r10v4 android.database.Cursor) binds: [B:25:0x011d, B:20:0x0115] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<com.baidu.liantian.d.a> a(boolean z, int i) {
        String str;
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z) {
            str = "(d < (" + jCurrentTimeMillis + "-f*3600000) and f!= 0)";
        } else {
            str = "d<=" + (jCurrentTimeMillis - 259200000);
        }
        String str2 = str;
        Cursor cursor = null;
        try {
            try {
                if (i == 2) {
                    cursorQuery = this.d.query("r", null, str2, null, null, null, "d desc", MessageService.MSG_DB_COMPLETE);
                } else {
                    int iZ = new e(this.e).z();
                    Integer.toString(iZ);
                    b.a();
                    cursorQuery = this.d.query("r", null, str2, null, null, null, "d desc", Integer.toString(iZ));
                }
                cursor = cursorQuery;
                if (cursor != null) {
                    while (cursor.moveToNext()) {
                        com.baidu.liantian.d.a aVar = new com.baidu.liantian.d.a();
                        aVar.f3928a = cursor.getInt(cursor.getColumnIndex(bt.at));
                        aVar.f3929b = cursor.getString(cursor.getColumnIndex("b"));
                        aVar.f3930c = cursor.getInt(cursor.getColumnIndex(bt.aD));
                        aVar.e = cursor.getLong(cursor.getColumnIndex("d"));
                        aVar.f = cursor.getInt(cursor.getColumnIndex("g"));
                        aVar.g = cursor.getInt(cursor.getColumnIndex("e"));
                        aVar.h = cursor.getInt(cursor.getColumnIndex("f"));
                        aVar.i = cursor.getInt(cursor.getColumnIndex(bt.aA));
                        aVar.j = cursor.getString(cursor.getColumnIndex("j"));
                        String string = cursor.getString(cursor.getColumnIndex("h"));
                        try {
                            string = new String(F.getInstance().ad(Base64.decode(string, 0), "xVOTuxgN3lkRN2v4".getBytes("utf-8")));
                        } catch (Exception unused) {
                            com.baidu.liantian.g.e.a();
                        }
                        aVar.d = string;
                        arrayList.add(aVar);
                    }
                }
            } catch (Exception unused2) {
                com.baidu.liantian.g.e.a();
                if (cursor != null) {
                }
            }
            if (cursor != null) {
                try {
                    cursor.close();
                } catch (Exception unused3) {
                    com.baidu.liantian.g.e.a();
                }
            }
            return arrayList;
        } catch (Throwable th) {
            if (cursor != null) {
                try {
                    cursor.close();
                } catch (Exception unused4) {
                    com.baidu.liantian.g.e.a();
                }
            }
            throw th;
        }
    }
}
