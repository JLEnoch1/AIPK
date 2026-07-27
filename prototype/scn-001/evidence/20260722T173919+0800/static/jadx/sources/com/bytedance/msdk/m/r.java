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
            To view partially-correct add '--show-bad-code' argument
        */
        public synchronized void j(int r10) {
            /*
                r9 = this;
                monitor-enter(r9)
                android.os.Handler r0 = r9.j     // Catch: java.lang.Throwable -> La5
                r1 = 0
                r0.removeCallbacksAndMessages(r1)     // Catch: java.lang.Throwable -> La5
                boolean r0 = r9.xt     // Catch: java.lang.Throwable -> La5
                if (r0 == 0) goto Ld
                monitor-exit(r9)
                return
            Ld:
                r0 = 1
                r9.xt = r0     // Catch: java.lang.Throwable -> La5
                if (r10 != r0) goto L3e
                java.lang.String r10 = "TMe"
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La5
                java.lang.String r2 = "--==-- 最终上报：eventType:"
                r1.<init>(r2)     // Catch: java.lang.Throwable -> La5
                java.lang.String r2 = r9.cw     // Catch: java.lang.Throwable -> La5
                r1.append(r2)     // Catch: java.lang.Throwable -> La5
                java.lang.String r2 = ", 重试次数："
                r1.append(r2)     // Catch: java.lang.Throwable -> La5
                int r2 = r9.g     // Catch: java.lang.Throwable -> La5
                r1.append(r2)     // Catch: java.lang.Throwable -> La5
                java.lang.String r2 = ", did: "
                r1.append(r2)     // Catch: java.lang.Throwable -> La5
                java.lang.String r2 = com.bytedance.msdk.m.r.r()     // Catch: java.lang.Throwable -> La5
                r1.append(r2)     // Catch: java.lang.Throwable -> La5
                java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> La5
                com.bytedance.msdk.j.up.cw.j(r10, r1)     // Catch: java.lang.Throwable -> La5
                goto L62
            L3e:
                r1 = 2
                if (r10 != r1) goto L62
                java.lang.String r10 = "TMe"
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La5
                java.lang.String r2 = "--==-- 最终上报：eventType:"
                r1.<init>(r2)     // Catch: java.lang.Throwable -> La5
                java.lang.String r2 = r9.cw     // Catch: java.lang.Throwable -> La5
                r1.append(r2)     // Catch: java.lang.Throwable -> La5
                java.lang.String r2 = ", 从applog回调中上报, did: "
                r1.append(r2)     // Catch: java.lang.Throwable -> La5
                java.lang.String r2 = com.bytedance.msdk.m.r.r()     // Catch: java.lang.Throwable -> La5
                r1.append(r2)     // Catch: java.lang.Throwable -> La5
                java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> La5
                com.bytedance.msdk.j.up.cw.j(r10, r1)     // Catch: java.lang.Throwable -> La5
            L62:
                java.lang.String r10 = r9.cw     // Catch: java.lang.Throwable -> La5
                int r1 = r10.hashCode()     // Catch: java.lang.Throwable -> La5
                r2 = -834688111(0xffffffffce3fab91, float:-8.03923E8)
                if (r1 == r2) goto L7d
                r2 = 270071285(0x1018f5f5, float:3.0166193E-29)
                if (r1 == r2) goto L73
                goto L87
            L73:
                java.lang.String r1 = "sdk_init"
                boolean r10 = r10.equals(r1)     // Catch: java.lang.Throwable -> La5
                if (r10 == 0) goto L87
                r10 = 0
                goto L88
            L7d:
                java.lang.String r1 = "sdk_init_end"
                boolean r10 = r10.equals(r1)     // Catch: java.lang.Throwable -> La5
                if (r10 == 0) goto L87
                r10 = 1
                goto L88
            L87:
                r10 = -1
            L88:
                if (r10 == 0) goto L9e
                if (r10 == r0) goto L8d
                goto L9c
            L8d:
                long r1 = r9.r     // Catch: java.lang.Throwable -> La5
                int r3 = r9.up     // Catch: java.lang.Throwable -> La5
                int r4 = r9.m     // Catch: java.lang.Throwable -> La5
                long r5 = r9.tl     // Catch: java.lang.Throwable -> La5
                org.json.JSONObject r7 = r9.ae     // Catch: java.lang.Throwable -> La5
                java.util.Map<java.lang.String, java.lang.Object> r8 = r9.oq     // Catch: java.lang.Throwable -> La5
                com.bytedance.msdk.m.r.j(r1, r3, r4, r5, r7, r8)     // Catch: java.lang.Throwable -> La5
            L9c:
                monitor-exit(r9)
                return
            L9e:
                long r0 = r9.tl     // Catch: java.lang.Throwable -> La5
                com.bytedance.msdk.m.r.xt(r0)     // Catch: java.lang.Throwable -> La5
                monitor-exit(r9)
                return
            La5:
                r10 = move-exception
                monitor-exit(r9)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.msdk.m.r.j.j(int):void");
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
