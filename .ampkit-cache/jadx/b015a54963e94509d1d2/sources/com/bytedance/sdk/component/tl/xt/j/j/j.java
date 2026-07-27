package com.bytedance.sdk.component.tl.xt.j.j;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.bytedance.sdk.component.tl.j.up;
import com.bytedance.sdk.component.utils.vl;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class j {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile j cw;
    private xt j;
    private Context xt;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.tl.xt.j.j.j$j, reason: collision with other inner class name */
    private class C0295j extends AbstractCursor {
        private C0295j() {
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[0];
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getCount() {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public double getDouble(int i) {
            return 0.0d;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public float getFloat(int i) {
            return 0.0f;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getInt(int i) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public long getLong(int i) {
            return 0L;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public short getShort(int i) {
            return (short) 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String getString(int i) {
            return null;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public boolean isNull(int i) {
            return true;
        }
    }

    private j(Context context) {
        try {
            this.xt = context.getApplicationContext();
            if (this.j == null) {
                this.j = new xt();
            }
        } catch (Throwable unused) {
        }
    }

    private Context getContext() {
        return this.xt;
    }

    public static j j(Context context) {
        if (cw == null) {
            synchronized (j.class) {
                if (cw == null) {
                    cw = new j(context);
                }
            }
        }
        return cw;
    }

    public class xt {
        public xt() {
        }

        private SQLiteDatabase j(up upVar) {
            boolean zXt;
            try {
                SQLiteDatabase sQLiteDatabaseJ = upVar.xt().j(upVar.getContext());
                if (sQLiteDatabaseJ == null || !sQLiteDatabaseJ.isOpen()) {
                    return null;
                }
                sQLiteDatabaseJ.setLockingEnabled(false);
                return sQLiteDatabaseJ;
            } finally {
                if (!zXt) {
                }
            }
        }

        private boolean xt(up upVar) {
            SQLiteDatabase sQLiteDatabaseJ = j(upVar);
            return sQLiteDatabaseJ != null && sQLiteDatabaseJ.inTransaction();
        }

        public int delete(up upVar, String str, String str2, String[] strArr) throws Exception {
            try {
                SQLiteDatabase sQLiteDatabaseJ = j(upVar);
                if (sQLiteDatabaseJ != null) {
                    return sQLiteDatabaseJ.delete(str, str2, strArr);
                }
                return 0;
            } catch (Exception e) {
                vl.j(e);
                if (xt(upVar)) {
                    throw e;
                }
                return 0;
            }
        }

        public long insert(up upVar, String str, String str2, ContentValues contentValues) throws Exception {
            try {
                SQLiteDatabase sQLiteDatabaseJ = j(upVar);
                if (sQLiteDatabaseJ != null) {
                    return sQLiteDatabaseJ.insert(str, str2, contentValues);
                }
                return -1L;
            } catch (Exception e) {
                vl.j(e);
                if (xt(upVar)) {
                    throw e;
                }
                return -1L;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Cursor query(up upVar, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            Object[] objArr = 0;
            try {
                SQLiteDatabase sQLiteDatabaseJ = j(upVar);
                return sQLiteDatabaseJ != null ? sQLiteDatabaseJ.query(str, strArr, str2, strArr2, str3, str4, str5) : null;
            } catch (Throwable th) {
                vl.j(th);
                C0295j c0295j = new C0295j();
                if (xt(upVar)) {
                    throw th;
                }
                return c0295j;
            }
        }

        public int update(up upVar, String str, ContentValues contentValues, String str2, String[] strArr) throws Exception {
            try {
                SQLiteDatabase sQLiteDatabaseJ = j(upVar);
                if (sQLiteDatabaseJ != null) {
                    return sQLiteDatabaseJ.update(str, contentValues, str2, strArr);
                }
                return 0;
            } catch (Exception e) {
                vl.j(e);
                if (xt(upVar)) {
                    throw e;
                }
                return 0;
            }
        }

        public synchronized void insert(up upVar, String str, String str2, List<com.bytedance.sdk.component.tl.j.xt> list) {
            JSONObject jSONObjectAe;
            SQLiteDatabase sQLiteDatabaseJ = null;
            try {
                try {
                    sQLiteDatabaseJ = j(upVar);
                    if (sQLiteDatabaseJ != null) {
                        sQLiteDatabaseJ.beginTransaction();
                        ContentValues contentValues = new ContentValues();
                        for (int i = 0; i < list.size(); i++) {
                            com.bytedance.sdk.component.tl.j.xt xtVar = list.get(i);
                            if (xtVar != null && (jSONObjectAe = xtVar.ae()) != null) {
                                contentValues.put("id", xtVar.cw());
                                String strXt = upVar.r().xt(jSONObjectAe.toString());
                                if (!TextUtils.isEmpty(strXt)) {
                                    contentValues.put("value", strXt);
                                    contentValues.put("gen_time", Long.valueOf(System.currentTimeMillis()));
                                    contentValues.put("retry", (Integer) 0);
                                    contentValues.put("encrypt", (Integer) 1);
                                    sQLiteDatabaseJ.insert(str, str2, contentValues);
                                }
                                contentValues.clear();
                            }
                        }
                        sQLiteDatabaseJ.setTransactionSuccessful();
                        com.bytedance.sdk.component.tl.xt.cw.cw.j("DBHelper", str + " insert list size=" + list.size(), upVar);
                    }
                    if (sQLiteDatabaseJ != null) {
                        sQLiteDatabaseJ.endTransaction();
                    }
                } catch (Exception e) {
                    com.bytedance.sdk.component.tl.xt.cw.cw.j("DBHelper", str + " insert list error=" + list.size(), upVar);
                    vl.j(e);
                    if (xt(upVar)) {
                        throw e;
                    }
                    if (sQLiteDatabaseJ != null) {
                        sQLiteDatabaseJ.endTransaction();
                    }
                }
            } catch (Throwable th) {
                if (sQLiteDatabaseJ != null) {
                    sQLiteDatabaseJ.endTransaction();
                }
                throw th;
            }
        }

        public void j(up upVar, String str) throws SQLException {
            try {
                SQLiteDatabase sQLiteDatabaseJ = j(upVar);
                if (sQLiteDatabaseJ != null) {
                    sQLiteDatabaseJ.execSQL(str);
                }
            } catch (Throwable th) {
                if (xt(upVar)) {
                    throw th;
                }
            }
        }
    }

    public xt j() {
        return this.j;
    }
}
