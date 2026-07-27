package com.bytedance.sdk.openadsdk.core.az;

import android.text.TextUtils;
import com.bytedance.sdk.component.g.xt;
import com.bytedance.sdk.component.g.xt.cw;
import com.bytedance.sdk.component.g.xt.r;
import com.bytedance.sdk.component.oq.ae;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.up;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.rn.h;
import com.bytedance.sdk.openadsdk.core.tj.wq;
import com.bytedance.sdk.openadsdk.core.v;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    public static String j = "";
    public static String xt = "";

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.az.j$j, reason: collision with other inner class name */
    public static class RunnableC0311j implements Runnable {
        private WeakReference<Runnable> j;

        public RunnableC0311j(Runnable runnable) {
            if (runnable != null) {
                this.j = new WeakReference<>(runnable);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            WeakReference<Runnable> weakReference = this.j;
            Runnable runnable = weakReference != null ? weakReference.get() : null;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public static void j(final RunnableC0311j runnableC0311j) {
        wq wqVarQb = v.xt().qb();
        final String strJ = wqVarQb == null ? null : wqVarQb.j();
        if (TextUtils.isEmpty(strJ)) {
            return;
        }
        if (TextUtils.isEmpty(xt)) {
            xt = strJ;
        }
        ae.xt(new g("loadPfJs") { // from class: com.bytedance.sdk.openadsdk.core.az.j.1
            @Override // java.lang.Runnable
            public void run() {
                RunnableC0311j runnableC0311j2;
                String str = strJ;
                if (str != null && str.equalsIgnoreCase(j.xt)) {
                    if (TextUtils.isEmpty(j.j)) {
                        j.j = h.j("js_pform").xt(up.xt(strJ), "");
                    }
                    if (!TextUtils.isEmpty(j.j) && (runnableC0311j2 = runnableC0311j) != null) {
                        runnableC0311j2.run();
                        return;
                    }
                }
                cw cwVarCw = com.bytedance.sdk.openadsdk.core.v.up.j().xt().cw();
                cwVarCw.j(strJ);
                HashMap map = new HashMap();
                map.put("content-type", "application/json; charset=utf-8");
                cwVarCw.r(map);
                cwVarCw.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.az.j.1.1
                    @Override // com.bytedance.sdk.component.g.j.j
                    public void j(r rVar, xt xtVar) {
                        try {
                            j.j = xtVar.r();
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            j.xt = strJ;
                            RunnableC0311j runnableC0311j3 = runnableC0311j;
                            if (runnableC0311j3 != null) {
                                runnableC0311j3.run();
                            }
                            h.j("js_pform").j();
                            h.j("js_pform").j(up.xt(strJ), j.j);
                        } catch (Throwable th) {
                            vl.cw("performanceH5", "TTWebViewClient : onPageFinished", th);
                        }
                    }

                    @Override // com.bytedance.sdk.component.g.j.j
                    public void j(r rVar, IOException iOException) {
                    }
                });
            }
        });
    }

    public static void j(StringBuilder sb, String str, String str2) {
        int iIndexOf;
        if (sb == null || TextUtils.isEmpty(str) || (iIndexOf = sb.indexOf(str)) <= 0) {
            return;
        }
        sb.replace(iIndexOf, str.length() + iIndexOf, str2);
    }
}
