package com.bytedance.j.xt.xt;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.j.xt.tl.oq;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static volatile j j;
    private SQLiteDatabase cw;
    private com.bytedance.j.xt.xt.xt.xt xt;

    private j() {
    }

    public static j j() {
        if (j == null) {
            synchronized (j.class) {
                if (j == null) {
                    j = new j();
                }
            }
        }
        return j;
    }

    public void j(Context context) {
        try {
            this.cw = new xt(context).getWritableDatabase();
        } catch (Throwable th) {
            oq.xt(th);
        }
        this.xt = new com.bytedance.j.xt.xt.xt.xt();
    }

    public synchronized void j(com.bytedance.j.xt.xt.j.j jVar) {
        com.bytedance.j.xt.xt.xt.xt xtVar = this.xt;
        if (xtVar != null) {
            xtVar.insert(this.cw, jVar);
        }
    }

    public synchronized boolean j(String str) {
        com.bytedance.j.xt.xt.xt.xt xtVar = this.xt;
        if (xtVar == null) {
            return false;
        }
        return xtVar.j(this.cw, str);
    }
}
