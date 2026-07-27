package com.bytedance.sdk.component.tl.xt.j.j.j;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.sdk.component.tl.j.m;
import com.bytedance.sdk.component.tl.xt.j.j.xt.ae;
import com.bytedance.sdk.component.tl.xt.j.j.xt.r;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class j extends SQLiteOpenHelper {
    final Context j;
    private m xt;

    public j(Context context, m mVar) {
        super(new com.bytedance.sdk.openadsdk.api.plugin.j(context), "ttadlog.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.j = context;
        this.xt = mVar;
    }

    private ArrayList<String> cw(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", null);
            if (cursorRawQuery != null) {
                while (cursorRawQuery.moveToNext()) {
                    String string = cursorRawQuery.getString(0);
                    if (!string.equals("android_metadata") && !string.equals("sqlite_sequence")) {
                        arrayList.add(string);
                    }
                }
                cursorRawQuery.close();
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    private void j(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.tl.xt.j.j.xt.m.r(this.xt.xt()));
        sQLiteDatabase.execSQL(r.xt(this.xt.j()));
        sQLiteDatabase.execSQL(ae.r(this.xt.r()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.tl.xt.j.j.xt.j.xt(this.xt.up()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.tl.xt.m.m.xt());
    }

    private void xt(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayListCw = cw(sQLiteDatabase);
        if (arrayListCw == null || arrayListCw.size() <= 0) {
            return;
        }
        Iterator<String> it = arrayListCw.iterator();
        while (it.hasNext()) {
            sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it.next()));
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            j(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        try {
            if (i <= i2) {
                j(sQLiteDatabase);
            } else {
                xt(sQLiteDatabase);
                j(sQLiteDatabase);
            }
        } catch (Throwable unused) {
        }
    }
}
