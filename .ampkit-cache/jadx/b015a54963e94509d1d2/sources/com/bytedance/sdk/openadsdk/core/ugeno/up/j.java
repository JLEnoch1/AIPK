package com.bytedance.sdk.openadsdk.core.ugeno.up;

import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.j.cw.j;
import com.bytedance.sdk.component.adexpress.j.xt.cw;
import com.bytedance.sdk.component.adexpress.j.xt.r;
import com.bytedance.sdk.component.adexpress.r.oq;
import com.bytedance.sdk.component.adexpress.up.up;
import com.bytedance.sdk.component.oq.ae;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.m;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.tj;
import com.bytedance.sdk.openadsdk.core.ugeno.m.xt;
import com.bytedance.sdk.openadsdk.core.v;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j extends cw {
    private static volatile File cw;
    private static volatile j j;
    private static AtomicReference<xt> up = new AtomicReference<>(null);
    private AtomicBoolean xt = new AtomicBoolean(false);
    private AtomicBoolean r = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        FileInputStream fileInputStream;
        Throwable th;
        FileInputStream fileInputStream2 = null;
        try {
            if (up.get() != null) {
                return;
            }
            File file = new File(j(), "package_ugen_temp.json");
            Long lValueOf = Long.valueOf(file.length());
            if (lValueOf.longValue() > 0 && file.exists() && file.isFile()) {
                byte[] bArr = new byte[lValueOf.intValue()];
                fileInputStream = new FileInputStream(file);
                try {
                    fileInputStream.read(bArr);
                    up.set(xt.xt(new JSONObject(new String(bArr, "utf-8"))));
                    fileInputStream2 = fileInputStream;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                    return;
                } catch (IOException e) {
                    vl.j(e);
                    return;
                }
            }
            return;
        } catch (Throwable th3) {
            fileInputStream = null;
            th = th3;
        }
        try {
            vl.cw("PlayComponentEngineCacheManager", "version init error", th);
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e2) {
                    vl.j(e2);
                }
            }
        } catch (Throwable th4) {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e3) {
                    vl.j(e3);
                }
            }
            throw th4;
        }
    }

    public static j xt() {
        if (j == null) {
            synchronized (j.class) {
                if (j == null) {
                    j = new j();
                }
            }
        }
        return j;
    }

    public void ae() {
        xt xtVar = up.get();
        if (xtVar == null || !xtVar.m()) {
            return;
        }
        boolean zJ = j(xtVar.getResources());
        if (!zJ) {
            up();
        }
        this.r.set(zJ);
    }

    public void cw() {
        ae.j(new g("enginecache-init") { // from class: com.bytedance.sdk.openadsdk.core.ugeno.up.j.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    j.this.g();
                    j.this.ae();
                    j.this.r();
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void m() {
        try {
            up();
            File fileJ = j();
            if (fileJ == null || !fileJ.exists()) {
                return;
            }
            if (fileJ.getParentFile() != null) {
                m.cw(fileJ.getParentFile());
            } else {
                m.cw(fileJ);
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    public void r() {
        try {
            if (this.xt.get()) {
                return;
            }
            boolean z = true;
            this.xt.set(true);
            xt xtVar = new xt(v.j().j(2));
            xt xtVar2 = up.get();
            if (!xtVar.m()) {
                this.xt.set(false);
                return;
            }
            if (!cw.j(xtVar2, xtVar.cw())) {
                this.xt.set(false);
                return;
            }
            tj.m().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.up.j.2
                @Override // java.lang.Runnable
                public void run() {
                    up.j().xt();
                }
            });
            List<j.C0274j> listXt = xt(xtVar, xtVar2);
            if (listXt == null) {
                z = false;
            }
            if (listXt == null) {
                this.xt.set(false);
            }
            if (z && j(xtVar.getResources())) {
                up.set(xtVar);
                cw.j(j(), up.get(), "package_ugen_temp.json");
                xt(listXt);
            }
            ae();
            this.xt.set(false);
        } catch (Throwable unused) {
        }
    }

    public boolean tl() {
        AtomicBoolean atomicBoolean = this.r;
        return atomicBoolean != null && atomicBoolean.get();
    }

    public void up() {
        cw.xt(j(), up.get(), "package_ugen_temp.json");
        up.set(null);
    }

    @Override // com.bytedance.sdk.component.adexpress.j.xt.cw
    public File j() {
        if (cw == null) {
            try {
                File file = new File(new File(r.j(), "tt_ugen_pkg"), "engine");
                file.mkdirs();
                cw = file;
            } catch (Throwable th) {
                vl.cw("PlayComponentEngineCacheManager", "ge", th);
            }
        }
        return cw;
    }

    private File xt(String str) {
        xt xtVar;
        if (!tl() || (xtVar = up.get()) == null) {
            return null;
        }
        for (j.C0274j c0274j : xtVar.getResources()) {
            if (c0274j.j() != null && c0274j.j().equals(str)) {
                File file = new File(j(), com.bytedance.sdk.component.utils.up.xt(c0274j.j()));
                String strJ = com.bytedance.sdk.component.utils.up.j(file);
                if (c0274j.xt() == null || !c0274j.xt().equals(strJ)) {
                    return null;
                }
                return file;
            }
        }
        return null;
    }

    public WebResourceResponse j(WebView webView, oq.j jVar, String str) {
        File fileXt;
        try {
            if (TextUtils.isEmpty(str) || jVar == oq.j.IMAGE || (fileXt = xt(str)) == null) {
                return null;
            }
            return new WebResourceResponse(jVar.getType(), "utf-8", new FileInputStream(fileXt));
        } catch (Throwable th) {
            vl.cw("PlayComponentEngineCacheManager", "grwe", th);
            return null;
        }
    }
}
