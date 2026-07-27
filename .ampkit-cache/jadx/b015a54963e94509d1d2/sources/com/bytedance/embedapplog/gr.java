package com.bytedance.embedapplog;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes2.dex */
final class gr {
    private final SharedPreferences j;

    @WorkerThread
    gr(Context context) {
        this.j = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(context, "device_register_oaid_refine", 0);
    }

    @WorkerThread
    void j(@Nullable na naVar) {
        if (naVar == null) {
            return;
        }
        this.j.edit().putString("oaid", naVar.xt().toString()).apply();
    }

    @Nullable
    @WorkerThread
    na j() {
        return na.j(this.j.getString("oaid", ""));
    }
}
