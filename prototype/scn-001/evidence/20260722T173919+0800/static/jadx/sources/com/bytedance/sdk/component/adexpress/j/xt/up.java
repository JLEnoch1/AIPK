package com.bytedance.sdk.component.adexpress.j.xt;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.j.cw.j;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.i;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public class up extends cw {
    private static File j;
    private static volatile up xt;
    private AtomicBoolean cw = new AtomicBoolean(true);
    private AtomicBoolean r = new AtomicBoolean(false);
    private boolean up = false;
    private AtomicBoolean m = new AtomicBoolean(false);
    private AtomicInteger ae = new AtomicInteger(0);
    private AtomicLong tl = new AtomicLong();

    private up() {
        tl();
    }

    public static File ae() {
        if (j == null) {
            try {
                File file = new File(new File(r.j(), "tt_tmpl_pkg"), "template");
                file.mkdirs();
                j = file;
            } catch (Throwable th) {
                vl.cw("TemplateManager", "getTemplateDir error", th);
            }
        }
        return j;
    }

    private void g() {
        if (this.ae.getAndSet(0) <= 0 || System.currentTimeMillis() - this.tl.get() <= TTAdConstant.AD_MAX_EVENT_TIME) {
            return;
        }
        m();
    }

    private void tl() {
        com.bytedance.sdk.component.adexpress.r.up.xt(new g("init") { // from class: com.bytedance.sdk.component.adexpress.j.xt.up.1
            @Override // java.lang.Runnable
            public void run() {
                tl.j();
                up.this.cw.set(false);
                up.this.cw();
                up.this.m();
                if (com.bytedance.sdk.component.adexpress.j.j.j.j().cw() == null || !i.j(com.bytedance.sdk.component.adexpress.j.j.j.j().cw().getContext())) {
                    return;
                }
                com.bytedance.sdk.component.adexpress.j.j.j.j().cw().xt().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.j.xt.up.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (com.bytedance.sdk.component.adexpress.j.j.j.j().cw() != null) {
                            com.bytedance.sdk.component.adexpress.j.j.j.j();
                        }
                    }
                });
            }
        }, 10);
    }

    public static up xt() {
        if (xt == null) {
            synchronized (up.class) {
                if (xt == null) {
                    xt = new up();
                }
            }
        }
        return xt;
    }

    public void cw() {
        com.bytedance.sdk.component.adexpress.j.cw.j jVarXt = tl.xt();
        if (jVarXt == null || !jVarXt.m()) {
            return;
        }
        boolean zJ = j(jVarXt);
        if (!zJ) {
            tl.r();
        }
        this.up = zJ;
    }

    public void m() {
        j(false);
    }

    public boolean r() {
        return this.up;
    }

    public com.bytedance.sdk.component.adexpress.j.cw.j up() {
        return tl.xt();
    }

    public boolean j(com.bytedance.sdk.component.adexpress.j.cw.j jVar) {
        if (jVar == null) {
            return false;
        }
        return j(jVar.j()) || j(jVar.up()) || j(jVar.getResources());
    }

    @Override // com.bytedance.sdk.component.adexpress.j.xt.cw
    public File j() {
        return ae();
    }

    public void j(boolean z) {
        List<j.C0274j> listJ;
        boolean z2;
        if (this.cw.get()) {
            return;
        }
        try {
            if (this.r.get()) {
                if (z) {
                    this.ae.getAndIncrement();
                    return;
                }
                return;
            }
            boolean z3 = true;
            this.r.set(true);
            com.bytedance.sdk.component.adexpress.j.cw.j jVarCw = com.bytedance.sdk.component.adexpress.j.j.j.j().cw().cw();
            com.bytedance.sdk.component.adexpress.j.cw.j jVarXt = tl.xt();
            if (jVarCw != null && jVarCw.m()) {
                if (!tl.xt(jVarCw)) {
                    this.r.set(false);
                    this.tl.set(System.currentTimeMillis());
                    return;
                }
                if (com.bytedance.sdk.component.adexpress.j.j.j.j().cw() != null) {
                    com.bytedance.sdk.component.adexpress.j.j.j.j().cw().xt().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.j.xt.up.2
                        @Override // java.lang.Runnable
                        public void run() {
                            com.bytedance.sdk.component.adexpress.up.up.j().xt();
                        }
                    });
                }
                tl.j(jVarCw);
                boolean zJ = (jVarCw.up() == null || TextUtils.isEmpty(jVarCw.up().j())) ? false : j(jVarCw.up().j());
                if (jVarCw.j().size() != 0) {
                    listJ = j(jVarCw, jVarXt);
                    z2 = listJ != null;
                } else {
                    listJ = null;
                    z2 = zJ;
                }
                if (!zJ) {
                    List<j.C0274j> listXt = xt(jVarCw, jVarXt);
                    if (listJ == null || listXt == null) {
                        listJ = listXt;
                    } else {
                        listJ.addAll(listXt);
                    }
                    if (listXt == null) {
                        z3 = false;
                    }
                    if (listXt == null) {
                        this.r.set(false);
                    }
                    z2 = z3;
                }
                if (z2 && j(jVarCw)) {
                    tl.j(jVarCw);
                    tl.cw();
                    xt(listJ);
                }
                cw();
                this.r.set(false);
                this.tl.set(System.currentTimeMillis());
                g();
                return;
            }
            this.r.set(false);
            j(109);
        } catch (Throwable unused) {
        }
    }
}
