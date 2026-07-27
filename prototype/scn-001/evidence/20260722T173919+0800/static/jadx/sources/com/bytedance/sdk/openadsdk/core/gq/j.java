package com.bytedance.sdk.openadsdk.core.gq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Network;
import android.text.TextUtils;
import android.util.Pair;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.utils.tl;
import com.bytedance.sdk.openadsdk.core.cw.r;
import com.bytedance.sdk.openadsdk.core.gq.j.cw;
import com.bytedance.sdk.openadsdk.core.gq.j.xt;
import com.bytedance.sdk.openadsdk.core.rn.oq;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.st;
import com.qq.e.comm.managers.setting.GlobalSetting;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile j j;
    private static final List<String> jy = Arrays.asList("-10001", "-10008", "103111", "105002", "-5", "-2", "-15", "-10", "-11");
    private final cw cw;
    private final st r;
    private String[] tl;
    private final r up;
    private final Context xt;
    private final AtomicBoolean ae = new AtomicBoolean(false);
    private long g = 0;
    private long oq = 0;
    private long qv = 0;
    private long vl = 0;
    private boolean m = true;

    private j(Context context) {
        this.xt = context;
        this.cw = cw.j(context);
        r rVarJ = r.j();
        this.up = rVarJ;
        if (rVarJ == null) {
            this.r = new st("", "-1", "", "");
            return;
        }
        String strCw = rVarJ.cw("cr", 3300000L);
        if (TextUtils.isEmpty(strCw)) {
            this.r = new st("", "", "", "");
        } else {
            this.r = new st(rVarJ.cw("vd", j(strCw)), rVarJ.cw(NotificationCompat.CATEGORY_ERROR, j(strCw)), rVarJ.cw("tk", j(strCw)), rVarJ.cw("cr", j(strCw)));
        }
        cw();
    }

    private void cw() {
        r rVar = this.up;
        if (rVar != null) {
            this.oq = rVar.xt("uni_fir_ts", 0L);
            if (uf.j(System.currentTimeMillis(), this.oq)) {
                this.qv = this.up.xt("uni_times", 0L);
                this.vl = this.up.xt("uni_ts", 0L);
            } else {
                this.qv = 0L;
                this.vl = 0L;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        this.ae.set(false);
        this.cw.xt();
    }

    private boolean xt() {
        r rVar = this.up;
        if (rVar != null) {
            String strCw = rVar.cw("cr", 3300000L);
            if (!TextUtils.isEmpty(strCw) && !TextUtils.isEmpty(this.up.cw("tk", j(strCw)))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private long j(java.lang.String r3) {
        /*
            r2 = this;
            int r0 = r3.hashCode()
            switch(r0) {
                case 49: goto L1c;
                case 50: goto L12;
                case 51: goto L8;
                default: goto L7;
            }
        L7:
            goto L26
        L8:
            java.lang.String r0 = "3"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L26
            r3 = 2
            goto L27
        L12:
            java.lang.String r0 = "2"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L26
            r3 = 0
            goto L27
        L1c:
            java.lang.String r0 = "1"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L26
            r3 = 1
            goto L27
        L26:
            r3 = -1
        L27:
            if (r3 == 0) goto L2d
            r0 = 3300000(0x325aa0, double:1.6304166E-317)
            return r0
        L2d:
            r0 = 50000(0xc350, double:2.47033E-319)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.gq.j.j(java.lang.String):long");
    }

    public static j j(Context context) {
        if (j == null) {
            synchronized (j.class) {
                if (j == null) {
                    j = new j(context);
                }
            }
        }
        return j;
    }

    public st j() {
        if (!xt() && this.m) {
            if (!this.ae.compareAndSet(false, true)) {
                return this.r;
            }
            tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.gq.j.1
                /* JADX WARN: Removed duplicated region for block: B:53:0x00cf  */
                /* JADX WARN: Removed duplicated region for block: B:55:0x00e2  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void run() {
                    /*
                        Method dump skipped, instruction units count: 294
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.gq.j.AnonymousClass1.run():void");
                }
            });
            return this.r;
        }
        return this.r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010b A[ADDED_TO_REGION, EDGE_INSN: B:76:0x010b->B:58:0x010b BREAK  A[LOOP:0: B:3:0x0007->B:79:0x0007], REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j(android.net.Network r16, java.util.List<java.lang.String> r17) {
        /*
            Method dump skipped, instruction units count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.gq.j.j(android.net.Network, java.util.List):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void j(android.net.Network r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.gq.j.j(android.net.Network, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    private Pair<String, String> j(Network network, String str, String str2, String str3) {
        String string;
        JSONObject jSONObjectJ = xt.j(network, str, null);
        String string2 = GlobalSetting.NATIVE_UNIFIED_AD;
        try {
            if (jSONObjectJ == null) {
                this.r.j(str3, GlobalSetting.NATIVE_UNIFIED_AD, "", str2);
                return new Pair<>(GlobalSetting.NATIVE_UNIFIED_AD, "");
            }
            if (jSONObjectJ.has("err_code")) {
                string2 = jSONObjectJ.getString("err_code");
            }
            if (this.tl == null || System.currentTimeMillis() - this.g > 3600000) {
                this.tl = oq.g();
                this.g = System.currentTimeMillis();
            }
            String[] strArr = this.tl;
            if (strArr.length == 2 && !TextUtils.isEmpty(strArr[1])) {
                this.r.j(this.tl[1]);
            }
            if (jSONObjectJ.has("province")) {
                this.r.xt(jSONObjectJ.getString("province"));
            }
            if (jSONObjectJ.has("code")) {
                string2 = "0";
                string = jSONObjectJ.getString("code");
            } else {
                string = "";
            }
            return new Pair<>(string2, string);
        } catch (Throwable unused) {
            return new Pair<>(GlobalSetting.NATIVE_UNIFIED_AD, "");
        }
    }
}
