package com.bytedance.sdk.openadsdk.j.j;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.av.r;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.f;
import com.bytedance.sdk.openadsdk.core.v;
import com.volcengine.mobsecBiz.metasec.listener.PglITokenObserver;
import defpackage.ut2;
import defpackage.vt2;
import defpackage.wt2;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private static volatile r g = null;
    private static volatile j j = null;
    private static volatile String m = "";
    private final AtomicBoolean ae = new AtomicBoolean(false);
    private volatile boolean cw;
    private final String r;
    private volatile int tl;
    private volatile String up;
    private vt2 xt;

    private j(String str) {
        this.tl = 99999;
        String strF = oq.i().f();
        com.bytedance.sdk.openadsdk.i.cw.cw.r rVarW = oq.i().w();
        if (rVarW != null) {
            if (!rVarW.cw() || !rVarW.r() || !rVarW.up()) {
                this.tl = MediaPlayer.MEDIA_PLAYER_OPTION_HTTP_AUTO_RANGE_OFFSET;
            } else if (!rVarW.xt()) {
                this.tl = MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STAT_INFO;
            }
            if (h.xt >= 4600 && !rVarW.m()) {
                this.tl = MediaPlayer.MEDIA_PLAYER_OPTION_HTTP_AUTO_RANGE_OFFSET;
            }
        }
        this.up = null;
        this.r = strF;
        this.cw = up(str);
    }

    public static j j() {
        return j;
    }

    private static j r(String str) {
        if (j == null) {
            synchronized (j.class) {
                if (j == null) {
                    j = new j(str);
                }
            }
        }
        return j;
    }

    private boolean up(String str) {
        try {
            Context context = v.getContext();
            ut2.a aVar = new ut2.a("1371", this.r, "THYFfhd167Y/Etj/JFI+OYhGnAsIhCvIXKQbbKuslfRMO6XQmCuZImqOyljyF6dQ900Hy8ecQzUcHu72ks7Xvvncqt7BZjf4VSth/OzZbJlDJqtayy2lcb5mqCQUzE5fIvFXAZkyxl+SRzGnzUojBcyqITZ3bGRvteMi+qu/15oKM3BWY0IDJ9Ry5FUGfzt+FyCqvZI8PFQNAzvZXcWHlJoRXydZUjUbtEy/AFUvusIO1HDx", this.tl);
            aVar.d(new PglITokenObserver() { // from class: com.bytedance.sdk.openadsdk.j.j.j.1
                @Override // com.volcengine.mobsecBiz.metasec.listener.PglITokenObserver
                public void onTokenLoaded(String str2) {
                    String unused = j.m = str2;
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.cw.r.j().az(str2);
                }
            });
            if (!oq.i().tl()) {
                aVar.h("kOA1", "1");
            } else if (!oq.i().qv()) {
                aVar.l(str);
            }
            if (!oq.i().up()) {
                aVar.h("kS1", "1");
            }
            if (!oq.i().jy()) {
                aVar.h("kDisableBlueToothCollection", "1");
            }
            wt2.b(context, aVar.k(this.up).j(1).i());
            wt2.c("1371");
            cw();
            return true;
        } catch (Throwable th) {
            vl.xt("MSSdkImpl", "appid 为空，初始化失败！", th);
            return false;
        }
    }

    public void xt(String str) {
        if (this.cw) {
            cw();
            vt2 vt2Var = this.xt;
            if (vt2Var != null) {
                vt2Var.b(str);
            }
        }
    }

    private void cw() {
        if (this.xt == null) {
            this.xt = wt2.a("1371");
        }
    }

    public void j(String str) {
        if (this.cw) {
            cw();
            if (TextUtils.isEmpty(str) || str.equals(this.up) || this.xt == null) {
                return;
            }
            this.up = str;
            this.xt.c(str);
        }
    }

    public static String xt() {
        if (TextUtils.isEmpty(m)) {
            m = com.bytedance.sdk.openadsdk.core.cw.r.j().tj();
        }
        return m;
    }

    public Map<String, String> j(String str, byte[] bArr) {
        if (!this.cw) {
            return new HashMap();
        }
        cw();
        vt2 vt2Var = this.xt;
        if (vt2Var != null) {
            return vt2Var.a(str, bArr);
        }
        return new HashMap();
    }

    public static void j(r rVar) {
        g = rVar;
        j(true);
    }

    public static j j(boolean z) {
        if (oq.i().oq()) {
            if (g != null) {
                if (j == null) {
                    return r(f.cw(g));
                }
                return j;
            }
            if (z) {
                return r("error");
            }
            return null;
        }
        return r(null);
    }
}
