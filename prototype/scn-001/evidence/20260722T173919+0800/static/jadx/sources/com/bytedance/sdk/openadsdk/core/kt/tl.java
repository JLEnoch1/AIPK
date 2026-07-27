package com.bytedance.sdk.openadsdk.core.kt;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.sdk.openadsdk.core.tl;
import com.bytedance.sdk.openadsdk.core.v;

/* JADX INFO: loaded from: classes3.dex */
public class tl implements com.bytedance.sdk.component.tl.j.m {
    public static final tl j = new tl();
    private volatile SQLiteDatabase xt;

    @Override // com.bytedance.sdk.component.tl.j.m
    public String cw() {
        return null;
    }

    @Override // com.bytedance.sdk.component.tl.j.m
    public SQLiteDatabase j(Context context) {
        if (this.xt == null) {
            synchronized (tl.class) {
                if (this.xt == null) {
                    tl.cw cwVarJ = com.bytedance.sdk.openadsdk.core.ae.j(v.getContext()).j();
                    cwVarJ.j();
                    this.xt = cwVarJ.xt();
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
