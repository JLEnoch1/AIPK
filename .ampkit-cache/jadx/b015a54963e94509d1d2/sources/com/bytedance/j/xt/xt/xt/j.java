package com.bytedance.j.xt.xt.xt;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.j.xt.tl.oq;
import com.bytedance.sdk.component.utils.vl;
import com.umeng.analytics.pro.bx;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j<T> {
    protected final String j = bx.d;
    protected final String xt;

    protected j(String str) {
        this.xt = str;
    }

    public void insert(SQLiteDatabase sQLiteDatabase, T t) {
        if (sQLiteDatabase == null || t == null) {
            return;
        }
        try {
            sQLiteDatabase.insert(this.xt, null, j(t));
        } catch (Exception e) {
            oq.xt(e);
        }
    }

    protected abstract ContentValues j(T t);

    protected abstract HashMap<String, String> j();

    public void j(SQLiteDatabase sQLiteDatabase) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("CREATE TABLE ");
            sb.append(this.xt);
            sb.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, ");
            HashMap<String, String> mapJ = j();
            if (mapJ != null) {
                for (String str : mapJ.keySet()) {
                    sb.append(str);
                    sb.append(" ");
                    sb.append(mapJ.get(str));
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.delete(sb.length() - 1, sb.length());
                sb.append(")");
                sQLiteDatabase.execSQL(sb.toString());
            }
        } catch (Exception e) {
            vl.j(e);
        }
    }
}
