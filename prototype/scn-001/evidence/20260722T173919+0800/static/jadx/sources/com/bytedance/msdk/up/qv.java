package com.bytedance.msdk.up;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes2.dex */
public class qv implements com.bytedance.sdk.component.tl.j.m {
    public static final qv j = new qv();
    private volatile SQLiteDatabase xt;

    @Override // com.bytedance.sdk.component.tl.j.m
    public String cw() {
        return "adevent_applog";
    }

    @Override // com.bytedance.sdk.component.tl.j.m
    public SQLiteDatabase j(Context context) {
        if (this.xt == null) {
            synchronized (this) {
                if (this.xt == null) {
                    this.xt = com.bytedance.msdk.up.j.m.j(context).j().j();
                    com.bytedance.msdk.j.up.cw.j("---------------DB CREATE  SUCCESS new------------");
                }
            }
        }
        return this.xt;
    }

    @Override // com.bytedance.sdk.component.tl.j.m
    public String j() {
        return null;
    }

    @Override // com.bytedance.sdk.component.tl.j.m
    public String m() {
        return null;
    }

    @Override // com.bytedance.sdk.component.tl.j.m
    public String r() {
        return null;
    }

    @Override // com.bytedance.sdk.component.tl.j.m
    public String up() {
        return null;
    }

    @Override // com.bytedance.sdk.component.tl.j.m
    public String xt() {
        return "adevent";
    }
}
