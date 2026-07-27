package com.bytedance.embedapplog;

import android.os.Bundle;
import com.bytedance.embedapplog.ki;
import com.umeng.analytics.pro.bi;

/* JADX INFO: loaded from: classes2.dex */
public class oy extends ki.j {
    private volatile String j = "";

    @Override // com.bytedance.embedapplog.ki
    public void j(int i, long j, boolean z, float f, double d, String str) {
    }

    @Override // com.bytedance.embedapplog.ki
    public void j(int i, Bundle bundle) {
        if (i != 0 || bundle == null) {
            return;
        }
        this.j = bundle.getString(bi.c.f18285b);
    }

    public String xt() {
        return this.j;
    }
}
