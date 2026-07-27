package com.bytedance.sdk.component.tl.xt.j.j.j;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.sdk.component.tl.j.m;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements m {
    public static final xt j = new xt();
    private volatile SQLiteDatabase xt;

    @Override // com.bytedance.sdk.component.tl.j.m
    public String cw() {
        return null;
    }

    @Override // com.bytedance.sdk.component.tl.j.m
    public SQLiteDatabase j(Context context) {
        if (this.xt == null) {
            synchronized (this) {
                if (this.xt == null) {
                    this.xt = new j(context, this).getWritableDatabase();
                }
            }
        }
        return this.xt;
    }

    @Override // com.bytedance.sdk.component.tl.j.m
    public String j() {
        return "loghighpriority";
    }

    @Override // com.bytedance.sdk.component.tl.j.m
    public String m() {
        return null;
    }

    @Override // com.bytedance.sdk.component.tl.j.m
    public String r() {
        return "logstats";
    }

    @Override // com.bytedance.sdk.component.tl.j.m
    public String up() {
        return "logstatsbatch";
    }

    @Override // com.bytedance.sdk.component.tl.j.m
    public String xt() {
        return "adevent";
    }
}
