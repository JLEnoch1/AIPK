package com.bytedance.msdk.ae.xt;

import android.text.TextUtils;
import com.bytedance.msdk.j.up.cw;
import com.bytedance.msdk.tl.l;
import com.bytedance.sdk.component.utils.vl;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static volatile j xt;
    private String m;
    private long r;
    private long up;
    private final String j = j.class.getSimpleName();
    private l cw = com.bytedance.msdk.ae.j.up();

    private j() {
    }

    public static j j() {
        if (xt == null) {
            synchronized (j.class) {
                if (xt == null) {
                    xt = new j();
                }
            }
        }
        return xt;
    }

    public void ae() {
        this.up = System.currentTimeMillis();
    }

    public synchronized void cw() {
        this.cw.j("discard_num", this.cw.xt("discard_num", 0) + 1);
    }

    public long g() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.r;
        cw.xt(this.j, "SplashRequestDuration = ".concat(String.valueOf(jCurrentTimeMillis)));
        return jCurrentTimeMillis;
    }

    public void m() {
        this.r = System.currentTimeMillis();
    }

    public long oq() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.r;
        cw.xt(this.j, "SplashFillDuration = ".concat(String.valueOf(jCurrentTimeMillis)));
        return jCurrentTimeMillis;
    }

    public boolean qv() {
        return TextUtils.isEmpty(this.m);
    }

    public synchronized int r() {
        return this.cw.xt("discard_num", 0);
    }

    public long tl() {
        long j = this.up - this.r;
        cw.xt(this.j, "InitMethodDuration = ".concat(String.valueOf(j)));
        return j;
    }

    public synchronized void up() {
        this.cw.j("discard_num", 0);
    }

    public boolean vl() {
        String str = this.m;
        String str2 = com.bytedance.msdk.up.j.cw;
        boolean zEquals = TextUtils.equals(str, str2);
        cw.xt(this.j, "canUploadInitDuration = " + zEquals + " 当sessionId = " + str2 + " 存储的sessionId = " + this.m);
        return !zEquals;
    }

    public long xt() {
        try {
            long jXt = this.cw.xt("first_install_time", -1L);
            if (jXt == -1) {
                jXt = com.bytedance.msdk.ae.j.j().xt("first_install_time", -1L);
                if (jXt == -1) {
                    jXt = System.currentTimeMillis();
                }
                this.cw.j("first_install_time", jXt);
            }
            return jXt;
        } catch (Throwable th) {
            vl.j(th);
            return 0L;
        }
    }

    public void j(long j) {
        try {
            if (this.cw.xt("first_install_time", -1L) == -1) {
                long jXt = com.bytedance.msdk.ae.j.j().xt("first_install_time", -1L);
                if (jXt != -1) {
                    j = jXt;
                }
                this.cw.j("first_install_time", j);
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    public void j(String str) {
        this.m = str;
    }
}
