package com.bytedance.embedapplog;

import android.os.Bundle;
import com.bytedance.embedapplog.ki;

/* JADX INFO: loaded from: classes2.dex */
public class yl extends ki.j {
    private volatile boolean j = false;

    @Override // com.bytedance.embedapplog.ki
    public void j(int i, long j, boolean z, float f, double d, String str) {
    }

    @Override // com.bytedance.embedapplog.ki
    public void j(int i, Bundle bundle) {
        if (i != 0 || bundle == null) {
            return;
        }
        this.j = bundle.getBoolean("oa_id_limit_state");
    }

    public boolean xt() {
        return this.j;
    }
}
