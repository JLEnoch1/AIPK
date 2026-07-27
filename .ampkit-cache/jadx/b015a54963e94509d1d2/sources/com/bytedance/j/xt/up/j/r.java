package com.bytedance.j.xt.up.j;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.baidu.platform.comapi.map.MapBundleKey;

/* JADX INFO: loaded from: classes2.dex */
class r {
    private int j;

    private class j extends BroadcastReceiver {
        private j() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                    r.this.j = (int) ((intent.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, 0) * 100.0f) / intent.getIntExtra("scale", 100));
                }
            } catch (Throwable unused) {
            }
        }
    }

    r(Context context) {
        try {
            j(context);
        } catch (Throwable unused) {
        }
    }

    private void j(Context context) {
        context.registerReceiver(new j(), new IntentFilter("android.intent.action.BATTERY_CHANGED"));
    }

    public int j() {
        return this.j;
    }
}
