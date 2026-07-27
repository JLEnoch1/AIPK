package com.bytedance.msdk.m;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.msdk.tl.x;
import com.bytedance.msdk.up.m;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    private static volatile j cw;
    private static Context j;
    private static volatile j xt;

    private static class j {
        private final JSONObject ae;
        private final String cw;
        private final Handler j;
        private final int m;
        private Map<String, Object> oq;
        private final long r;
        private final long tl;
        private final int up;
        private volatile boolean xt = false;
        private int g = 0;

        public j(String str, long j, long j2, int i, int i2, JSONObject jSONObject, Map<String, Object> map) {
            this.tl = j == -1 ? System.currentTimeMillis() : j;
            this.cw = str;
            this.r = j2;
            this.up = i;
            this.m = i2;
            this.ae = jSONObject;
            this.oq = map;
            this.j = new Handler(Looper.getMainLooper());
        }

        static /* synthetic */ int xt(j jVar) {
            int i = jVar.g;
            jVar.g = i + 1;
            return i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j() {
            this.j.postDelayed(new Runnable() { // from class: com.bytedance.msdk.m.r.j.1
                @Override // java.lang.Runnable
                public void run() {
                    j.xt(j.this);
                    if (j.this.g >= 5 || r.j()) {
                        j.this.j(1);
                        return;
                    }
                    com.bytedance.msdk.j.up.cw.j("TMe", "--==-- 重试一次 eventType:" + j.this.cw + ", 重试次数：" + j.this.g);
                    j.this.j();
                }
            }, 500L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0087  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public synchronized void j(int i) {
            byte b2;
            this.j.removeCallbacksAndMessages(null);
            if (this.xt) {
                return;
            }
            this.xt = true;
            if (i == 1) {
                com.bytedance.msdk.j.up.cw.j("TMe", "--==-- 最终上报：eventType:" + this.cw + ", 重试次数：" + this.g + ", did: " + r.up());
            } else if (i == 2) {
                com.bytedance.msdk.j.up.cw.j("TMe", "--==-- 最终上报：eventType:" + this.cw + ", 从applog回调中上报, did: " + r.up());
            }
            String str = this.cw;
            int iHashCode = str.hashCode();
            if (iHashCode != -834688111) {
                b2 = (iHashCode == 270071285 && str.equals("sdk_init")) ? (byte) 0 : (byte) -1;
            } else if (str.equals("sdk_init_end")) {
                b2 = 1;
            }
            if (b2 == 0) {
                r.xt(this.tl);
            } else {
                if (b2 == 1) {
                    r.j(this.r, this.up, this.m, this.tl, this.ae, this.oq);
                }
            }
        }
    }

    public static void cw() {
        new com.bytedance.sdk.openadsdk.core.r.xt("track_mediation_sdk_init").xt(new Runnable() { // from class: com.bytedance.msdk.m.r.2
            @Override // java.lang.Runnable
            public void run() {
                m.j();
            }
        });
    }

    public static void j(Context context) {
        j = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String up() {
        return x.j();
    }

    public static void xt() {
        new com.bytedance.sdk.openadsdk.core.r.xt("track_start_up").xt(new Runnable() { // from class: com.bytedance.msdk.m.r.1
            @Override // java.lang.Runnable
            public void run() {
                m.xt();
            }
        });
    }

    public static void j(long j2) {
        j jVar = new j("sdk_init", j2, 0L, 0, 0, null, null);
        xt = jVar;
        jVar.j();
    }

    public static void xt(final long j2) {
        new com.bytedance.sdk.openadsdk.core.r.xt("track_sdk_init").xt(new Runnable() { // from class: com.bytedance.msdk.m.r.3
            @Override // java.lang.Runnable
            public void run() {
                m.j(j2);
            }
        });
    }

    public static void j(long j2, int i, int i2, JSONObject jSONObject, Map<String, Object> map) {
        j jVar = new j("sdk_init_end", -1L, j2, i, i2, jSONObject, map);
        cw = jVar;
        jVar.j();
    }

    public static boolean j() {
        return !TextUtils.isEmpty(x.j());
    }

    public static void j(final long j2, final int i, final int i2, final long j3, final JSONObject jSONObject, final Map<String, Object> map) {
        new com.bytedance.sdk.openadsdk.core.r.xt("track_sdk_init_end").xt(new Runnable() { // from class: com.bytedance.msdk.m.r.4
            @Override // java.lang.Runnable
            public void run() {
                m.j(j2, i, i2, j3, jSONObject, (Map<String, Object>) map);
            }
        });
    }

    public static void j(final boolean z) {
        new com.bytedance.sdk.openadsdk.core.r.xt("track_get_config_start").xt(new Runnable() { // from class: com.bytedance.msdk.m.r.5
            @Override // java.lang.Runnable
            public void run() {
                m.j(z);
            }
        });
    }

    public static void j(final int i, final int i2, final long j2, final boolean z, final boolean z2, final JSONObject jSONObject, final long j3, final JSONObject jSONObject2) {
        new com.bytedance.sdk.openadsdk.core.r.xt("track_get_config_final").xt(new Runnable() { // from class: com.bytedance.msdk.m.r.6
            @Override // java.lang.Runnable
            public void run() {
                m.j(i, i2, j2, z, z2, jSONObject, j3, jSONObject2);
            }
        });
    }
}
