package com.baidu.mshield.rp.c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Base64;
import androidx.webkit.ProxyConfig;
import com.baidu.mshield.ac.F;
import com.umeng.analytics.pro.bt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.android.agoo.message.MessageService;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f5552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0106a f5553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SQLiteDatabase f5554c;
    public Context d;

    /* JADX INFO: renamed from: com.baidu.mshield.rp.c.a$a, reason: collision with other inner class name */
    public class C0106a extends SQLiteOpenHelper {
        public C0106a(a aVar, Context context) {
            super(context, "msre.db", (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL("create table if not exists r(a integer primary key autoincrement, b text, c integer, e integer,f integer,h text, g integer, i integer, j text, d long);");
            sQLiteDatabase.execSQL("create table if not exists c(a integer primary key autoincrement, b text); ");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }
    }

    public a(Context context) {
        this.d = context;
        this.f5553b = new C0106a(this, context);
        com.baidu.mshield.sharedpreferences.a.a(context);
        d();
    }

    public static synchronized a a(Context context) {
        if (f5552a == null) {
            f5552a = new a(context);
        }
        return f5552a;
    }

    public boolean b(String str) {
        boolean z = true;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.f5554c.query(bt.aD, null, "b=?", new String[]{str}, null, null, null);
                if (cursorQuery != null) {
                    if (cursorQuery.getCount() > 0) {
                        z = false;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th) {
                try {
                    com.baidu.mshield.utility.a.a(th);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (Throwable th2) {
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable th3) {
                            com.baidu.mshield.utility.a.a(th3);
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th4) {
            com.baidu.mshield.utility.a.a(th4);
        }
        return z;
    }

    public List<com.baidu.mshield.rp.d.a> c() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.f5554c.query("r", null, "i=5", null, null, null, "d desc", MessageService.MSG_DB_COMPLETE);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        com.baidu.mshield.rp.d.a aVar = new com.baidu.mshield.rp.d.a();
                        aVar.f5555a = cursorQuery.getInt(cursorQuery.getColumnIndex(bt.at));
                        aVar.f5556b = cursorQuery.getString(cursorQuery.getColumnIndex("b"));
                        aVar.f5557c = cursorQuery.getInt(cursorQuery.getColumnIndex(bt.aD));
                        aVar.e = cursorQuery.getLong(cursorQuery.getColumnIndex("d"));
                        aVar.f = cursorQuery.getInt(cursorQuery.getColumnIndex("g"));
                        aVar.g = cursorQuery.getInt(cursorQuery.getColumnIndex("e"));
                        aVar.h = cursorQuery.getInt(cursorQuery.getColumnIndex("f"));
                        aVar.i = cursorQuery.getInt(cursorQuery.getColumnIndex(bt.aA));
                        aVar.j = cursorQuery.getString(cursorQuery.getColumnIndex("j"));
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("h"));
                        try {
                            string = new String(F.getInstance().ad(Base64.decode(string, 0), "xVOTuxgN3lkRN2v4".getBytes("utf-8")));
                        } catch (Exception e) {
                            com.baidu.mshield.utility.a.a(e);
                        }
                        aVar.d = string;
                        arrayList.add(aVar);
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th) {
                com.baidu.mshield.utility.a.a(th);
            }
        } catch (Throwable th2) {
            try {
                com.baidu.mshield.utility.a.a(th2);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th3) {
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable th4) {
                        com.baidu.mshield.utility.a.a(th4);
                    }
                }
                throw th3;
            }
        }
        return arrayList;
    }

    public final void d() {
        try {
            this.f5554c = this.f5553b.getWritableDatabase();
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }

    public long a(com.baidu.mshield.rp.d.a aVar) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("b", aVar.f5556b);
            contentValues.put(bt.aD, Integer.valueOf(aVar.f5557c));
            contentValues.put("d", Long.valueOf(aVar.e));
            contentValues.put("e", Integer.valueOf(aVar.g));
            contentValues.put("g", Integer.valueOf(aVar.f));
            contentValues.put("f", Integer.valueOf(aVar.h));
            contentValues.put(bt.aA, Integer.valueOf(aVar.i));
            contentValues.put("j", aVar.j);
            String strEncodeToString = aVar.d;
            try {
                strEncodeToString = Base64.encodeToString(F.getInstance().ae(strEncodeToString.getBytes(), "xVOTuxgN3lkRN2v4".getBytes("utf-8")), 0);
            } catch (Exception e) {
                com.baidu.mshield.utility.a.a(e);
            }
            contentValues.put("h", strEncodeToString);
            try {
                return this.f5554c.insert("r", null, contentValues);
            } catch (Throwable th) {
                com.baidu.mshield.utility.a.a(th);
                return -1L;
            }
        } catch (Throwable th2) {
            com.baidu.mshield.utility.a.a(th2);
            return -1L;
        }
    }

    public List<com.baidu.mshield.rp.d.a> b(int i) {
        String str;
        Cursor cursor;
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.baidu.mshield.sharedpreferences.a aVarA = com.baidu.mshield.sharedpreferences.a.a(this.d);
            int iF = aVarA.F() * 3600000;
            if (i == 2) {
                str = "(d <= (" + jCurrentTimeMillis + Constants.ACCEPT_TIME_SEPARATOR_SERVER + "e" + ProxyConfig.MATCH_ALL_SCHEMES + "3600000) or e=0 )";
            } else {
                str = "(d <= (" + jCurrentTimeMillis + Constants.ACCEPT_TIME_SEPARATOR_SERVER + "e" + ProxyConfig.MATCH_ALL_SCHEMES + "3600000) or e=0 ) and (g!=2 or d<=" + (jCurrentTimeMillis - ((long) iF)) + ")";
            }
            String str2 = str;
            try {
                try {
                    if (i == 2) {
                        cursorQuery = this.f5554c.query("r", null, str2, null, null, null, "d desc", Integer.toString(100));
                    } else {
                        cursorQuery = this.f5554c.query("r", null, str2, null, null, null, "d desc", Integer.toString(aVarA.h()));
                    }
                    cursor = cursorQuery;
                    if (cursor != null) {
                        while (cursor.moveToNext()) {
                            try {
                                com.baidu.mshield.rp.d.a aVar = new com.baidu.mshield.rp.d.a();
                                aVar.f5555a = cursor.getInt(cursor.getColumnIndex(bt.at));
                                aVar.f5556b = cursor.getString(cursor.getColumnIndex("b"));
                                aVar.f5557c = cursor.getInt(cursor.getColumnIndex(bt.aD));
                                aVar.e = cursor.getLong(cursor.getColumnIndex("d"));
                                aVar.f = cursor.getInt(cursor.getColumnIndex("g"));
                                aVar.g = cursor.getInt(cursor.getColumnIndex("e"));
                                aVar.h = cursor.getInt(cursor.getColumnIndex("f"));
                                aVar.i = cursor.getInt(cursor.getColumnIndex(bt.aA));
                                aVar.j = cursor.getString(cursor.getColumnIndex("j"));
                                String string = cursor.getString(cursor.getColumnIndex("h"));
                                try {
                                    string = new String(F.getInstance().ad(Base64.decode(string, 0), "xVOTuxgN3lkRN2v4".getBytes("utf-8")));
                                } catch (Exception e) {
                                    com.baidu.mshield.utility.a.a(e);
                                }
                                aVar.d = string;
                                arrayList.add(aVar);
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    com.baidu.mshield.utility.a.a(th);
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    return arrayList;
                                } finally {
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    com.baidu.mshield.utility.a.a(th2);
                }
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (Throwable th4) {
            com.baidu.mshield.utility.a.a(th4);
        }
        return arrayList;
    }

    public long a(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("b", str);
        try {
            return this.f5554c.insert(bt.aD, null, contentValues);
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return -1L;
        }
    }

    public int a(int i) {
        try {
            return this.f5554c.delete("r", "a=?", new String[]{i + ""});
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return -1;
        }
    }

    public int a(List<Integer> list) {
        int iA = -1;
        try {
            this.f5554c.beginTransaction();
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                iA = a(it.next().intValue());
                if (iA <= 0) {
                    com.baidu.mshield.rp.f.a.f5562a = System.currentTimeMillis();
                }
            }
            this.f5554c.setTransactionSuccessful();
            try {
                this.f5554c.endTransaction();
            } catch (Throwable th) {
                com.baidu.mshield.utility.a.a(th);
                com.baidu.mshield.rp.f.a.f5562a = System.currentTimeMillis();
            }
        } catch (Throwable th2) {
            try {
                com.baidu.mshield.utility.a.a(th2);
                com.baidu.mshield.rp.f.a.f5562a = System.currentTimeMillis();
            } finally {
                try {
                    this.f5554c.endTransaction();
                } catch (Throwable th3) {
                    com.baidu.mshield.utility.a.a(th3);
                    com.baidu.mshield.rp.f.a.f5562a = System.currentTimeMillis();
                }
            }
        }
        return iA;
    }

    public List<com.baidu.mshield.rp.d.a> a(boolean z, int i) {
        String str;
        Cursor cursor;
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z) {
                str = "(d < (" + jCurrentTimeMillis + Constants.ACCEPT_TIME_SEPARATOR_SERVER + "f" + ProxyConfig.MATCH_ALL_SCHEMES + "3600000) and f!= 0)";
            } else {
                str = "d<=" + (jCurrentTimeMillis - 259200000);
            }
            String str2 = str;
            try {
                try {
                    if (i == 2) {
                        cursorQuery = this.f5554c.query("r", null, str2, null, null, null, "d desc", MessageService.MSG_DB_COMPLETE);
                    } else {
                        int iH = com.baidu.mshield.sharedpreferences.a.a(this.d).h();
                        com.baidu.mshield.b.c.a.b("sj-trigger report 3g limit" + Integer.toString(iH));
                        cursorQuery = this.f5554c.query("r", null, str2, null, null, null, "d desc", Integer.toString(iH));
                    }
                    cursor = cursorQuery;
                    if (cursor != null) {
                        while (cursor.moveToNext()) {
                            try {
                                com.baidu.mshield.rp.d.a aVar = new com.baidu.mshield.rp.d.a();
                                aVar.f5555a = cursor.getInt(cursor.getColumnIndex(bt.at));
                                aVar.f5556b = cursor.getString(cursor.getColumnIndex("b"));
                                aVar.f5557c = cursor.getInt(cursor.getColumnIndex(bt.aD));
                                aVar.e = cursor.getLong(cursor.getColumnIndex("d"));
                                aVar.f = cursor.getInt(cursor.getColumnIndex("g"));
                                aVar.g = cursor.getInt(cursor.getColumnIndex("e"));
                                aVar.h = cursor.getInt(cursor.getColumnIndex("f"));
                                aVar.i = cursor.getInt(cursor.getColumnIndex(bt.aA));
                                aVar.j = cursor.getString(cursor.getColumnIndex("j"));
                                String string = cursor.getString(cursor.getColumnIndex("h"));
                                try {
                                    string = new String(F.getInstance().ad(Base64.decode(string, 0), "xVOTuxgN3lkRN2v4".getBytes("utf-8")));
                                } catch (Exception e) {
                                    com.baidu.mshield.utility.a.a(e);
                                }
                                aVar.d = string;
                                arrayList.add(aVar);
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    com.baidu.mshield.utility.a.a(th);
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    return arrayList;
                                } finally {
                                    return arrayList;
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = null;
                }
                if (cursor != null) {
                    cursor.close();
                }
            } catch (Throwable th3) {
                com.baidu.mshield.utility.a.a(th3);
            }
        } catch (Throwable th4) {
            com.baidu.mshield.utility.a.a(th4);
        }
        return arrayList;
    }

    public int b() {
        Cursor cursorQuery = null;
        int count = 0;
        try {
            try {
                cursorQuery = this.f5554c.query("r", null, null, null, null, null, null, null);
                if (cursorQuery != null) {
                    count = cursorQuery.getCount();
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th) {
                com.baidu.mshield.utility.a.a(th);
            }
        } catch (Throwable th2) {
            try {
                com.baidu.mshield.utility.a.a(th2);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th3) {
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable th4) {
                        com.baidu.mshield.utility.a.a(th4);
                    }
                }
                throw th3;
            }
        }
        return count;
    }

    public int a() {
        com.baidu.mshield.sharedpreferences.a aVarA = com.baidu.mshield.sharedpreferences.a.a(this.d);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            return this.f5554c.delete("r", "(d <= ? or (d < (" + jCurrentTimeMillis + Constants.ACCEPT_TIME_SEPARATOR_SERVER + "f" + ProxyConfig.MATCH_ALL_SCHEMES + "3600000) and f!= 0)) and b != '1001001'and " + bt.aA + " != 5 ", new String[]{String.valueOf(jCurrentTimeMillis - ((long) (aVarA.I() * 86400000)))});
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return -1;
        }
    }
}
