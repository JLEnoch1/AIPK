package com.bytedance.sdk.openadsdk.core.dislike.ui;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.bytedance.sdk.component.utils.tl;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.i.cw.xt.ae;
import com.bytedance.sdk.openadsdk.i.cw.xt.m;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class j extends ae {
    private boolean ae;
    private cw cw;
    private xt g;
    private final Context j;
    private AtomicBoolean m;
    private InterfaceC0332j oq;
    private final List<com.bytedance.sdk.openadsdk.core.dislike.xt.j> qv;
    private com.bytedance.sdk.openadsdk.core.dislike.ui.xt r;
    private SoftReference<View> tl;
    private TTDislikeToast up;
    private com.bytedance.sdk.openadsdk.core.dislike.cw.xt xt;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.dislike.ui.j$j, reason: collision with other inner class name */
    public interface InterfaceC0332j {
        void j();

        void j(int i, String str, boolean z);

        void xt();
    }

    public static class xt extends Handler {
        public WeakReference<Context> j;

        public xt(Context context) {
            this.j = new WeakReference<>(context);
        }
    }

    public j(Context context, com.bytedance.sdk.openadsdk.core.dislike.cw.xt xtVar, String str, boolean z) {
        this.m = new AtomicBoolean(false);
        this.qv = new ArrayList();
        xtVar.xt(str);
        xtVar.j("other");
        this.j = context;
        if (context == null) {
            return;
        }
        if (!(context instanceof Activity)) {
            vl.cw("Dislike 初始化必须使用activity,请在TTAdManager.createAdNative(activity)中传入");
            return;
        }
        this.xt = xtVar;
        this.ae = z;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            r();
        } else {
            tl.xt().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dislike.ui.j.1
                @Override // java.lang.Runnable
                public void run() {
                    j.this.r();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        com.bytedance.sdk.openadsdk.core.dislike.cw.xt xtVar = this.xt;
        if (xtVar == null) {
            return;
        }
        final String strAe = xtVar.ae();
        if ("slide_banner_ad".equals(strAe) || "banner_ad".equals(strAe) || "embeded_ad".equals(strAe)) {
            if (this.tl.get() != null && this.xt.tl()) {
                this.tl.get().setVisibility(8);
            }
            if (this.g == null) {
                this.g = new xt(this.j);
            }
            this.g.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dislike.ui.j.5
                @Override // java.lang.Runnable
                public void run() {
                    j.this.xt.xt("dislike");
                    if (j.this.tl == null || j.this.tl.get() == null || !((View) j.this.tl.get()).isShown()) {
                        com.bytedance.sdk.openadsdk.core.dislike.j.j.j().j(j.this.j, j.this.xt, "close_success");
                    } else {
                        com.bytedance.sdk.openadsdk.core.dislike.j.j.j().j(j.this.j, j.this.xt, "close_fail");
                    }
                    j.this.xt.xt(strAe);
                }
            }, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        ViewGroup viewGroup;
        cw cwVar = new cw(this.j, this.xt);
        this.cw = cwVar;
        cwVar.j(new com.bytedance.sdk.openadsdk.core.dislike.xt.cw() { // from class: com.bytedance.sdk.openadsdk.core.dislike.ui.j.2
            @Override // com.bytedance.sdk.openadsdk.core.dislike.xt.cw
            public void cw() {
                vl.r("TTAdDislikeImpl", "onDislikeHide: ");
                try {
                    if (j.this.oq == null || j.this.cw()) {
                        return;
                    }
                    j.this.oq.xt();
                } catch (Throwable th) {
                    vl.cw("TTAdDislikeImpl", "dislike callback cancel error: ", th);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.dislike.xt.cw
            public void j() {
                j.this.up();
            }

            @Override // com.bytedance.sdk.openadsdk.core.dislike.xt.cw
            public void xt() {
                if (j.this.oq != null) {
                    j.this.oq.j();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.dislike.xt.cw
            public void j(int i, m mVar) {
                try {
                    if (!j.this.qv.isEmpty()) {
                        String strR = j.this.r != null ? j.this.r.r() : "";
                        Iterator it = j.this.qv.iterator();
                        while (it.hasNext()) {
                            ((com.bytedance.sdk.openadsdk.core.dislike.xt.j) it.next()).j(mVar, strR, j.this.r);
                        }
                    }
                    if (!mVar.m()) {
                        if (j.this.oq != null) {
                            j.this.oq.j(i, mVar.xt(), j.this.xt != null ? j.this.xt.tl() : false);
                        }
                        j.this.m.set(true);
                        if (j.this.up != null) {
                            j.this.up.j();
                        }
                        j.this.m();
                    }
                    vl.r("TTAdDislikeImpl", "onDislikeSelected: " + i + ", " + mVar.xt());
                } catch (Throwable th) {
                    vl.cw("TTAdDislikeImpl", "dislike callback selected error: ", th);
                }
            }
        });
        com.bytedance.sdk.openadsdk.core.dislike.ui.xt xtVar = new com.bytedance.sdk.openadsdk.core.dislike.ui.xt(this.j, this.xt);
        this.r = xtVar;
        xtVar.j(new com.bytedance.sdk.openadsdk.core.dislike.xt.xt() { // from class: com.bytedance.sdk.openadsdk.core.dislike.ui.j.3
            @Override // com.bytedance.sdk.openadsdk.core.dislike.xt.xt
            public void j() {
                try {
                    if (j.this.m.get()) {
                        return;
                    }
                    j.this.cw.show();
                    if (j.this.r != null) {
                        String strR = j.this.r.r();
                        if (TextUtils.isEmpty(strR)) {
                            return;
                        }
                        j.this.cw.j(strR);
                    }
                } catch (Throwable th) {
                    vl.cw("TTAdDislikeImpl", "dislike callback selected error: ", th);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.dislike.xt.xt
            public void j(int i, m mVar) {
                try {
                    if (mVar.m()) {
                        return;
                    }
                    if (j.this.oq != null) {
                        j.this.oq.j(i, mVar.xt(), j.this.xt != null ? j.this.xt.tl() : false);
                    }
                    j.this.m.set(true);
                    if (j.this.up != null) {
                        j.this.up.j();
                    }
                    j.this.m();
                } catch (Throwable th) {
                    vl.cw("TTAdDislikeImpl", "comment callback selected error: ", th);
                }
            }
        });
        if ((this.j instanceof Activity) && this.ae) {
            this.up = new TTDislikeToast(this.j);
            Window window = ((Activity) this.j).getWindow();
            if (window == null || (viewGroup = (ViewGroup) window.getDecorView()) == null) {
                return;
            }
            viewGroup.addView(this.up);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void up() {
        if ((this.j instanceof Activity) && (!((Activity) r0).isFinishing()) && !this.r.isShowing()) {
            this.r.show();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ae
    public boolean cw() {
        if (!(this.j instanceof Activity)) {
            return false;
        }
        cw cwVar = this.cw;
        boolean zIsShowing = cwVar != null ? cwVar.isShowing() : false;
        com.bytedance.sdk.openadsdk.core.dislike.ui.xt xtVar = this.r;
        return xtVar != null ? zIsShowing | xtVar.isShowing() : zIsShowing;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ae
    public void j() {
        TTDislikeToast tTDislikeToast;
        Context context = this.j;
        boolean z = (context instanceof Activity) && !((Activity) context).isFinishing();
        if (this.m.get() && this.ae && (tTDislikeToast = this.up) != null) {
            tTDislikeToast.xt();
        } else {
            if (!z || cw()) {
                return;
            }
            this.cw.show();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ae
    public void xt() {
        if (this.j instanceof Activity) {
            cw cwVar = this.cw;
            if (cwVar != null) {
                cwVar.hide();
            }
            com.bytedance.sdk.openadsdk.core.dislike.ui.xt xtVar = this.r;
            if (xtVar != null) {
                xtVar.j();
            }
            TTDislikeToast tTDislikeToast = this.up;
            if (tTDislikeToast != null) {
                tTDislikeToast.cw();
            }
            this.m.set(false);
        }
    }

    public void j(com.bytedance.sdk.openadsdk.core.dislike.cw.xt xtVar) {
        if ((this.j instanceof Activity) && xtVar != null) {
            this.cw.j(xtVar);
            this.r.j(xtVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ae
    public void j(final com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar) {
        this.oq = new InterfaceC0332j() { // from class: com.bytedance.sdk.openadsdk.core.dislike.ui.j.4
            @Override // com.bytedance.sdk.openadsdk.core.dislike.ui.j.InterfaceC0332j
            public void j() {
                com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar2 = jVar;
                if (jVar2 != null) {
                    jVar2.j();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.dislike.ui.j.InterfaceC0332j
            public void xt() {
                com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar2 = jVar;
                if (jVar2 != null) {
                    jVar2.xt();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.dislike.ui.j.InterfaceC0332j
            public void j(int i, String str, boolean z) {
                com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar2 = jVar;
                if (jVar2 != null) {
                    jVar2.j(i, str, z);
                }
            }
        };
    }

    public void j(InterfaceC0332j interfaceC0332j) {
        this.oq = interfaceC0332j;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ae
    public void j(String str) {
        com.bytedance.sdk.openadsdk.core.dislike.cw.xt xtVar = this.xt;
        if (xtVar != null) {
            xtVar.j(str);
        }
    }

    public j(Context context, com.bytedance.sdk.openadsdk.core.dislike.cw.xt xtVar, boolean z) {
        this(context, xtVar, null, z);
    }

    public void j(View view) {
        this.tl = new SoftReference<>(view);
    }

    public void j(com.bytedance.sdk.openadsdk.core.dislike.xt.j jVar) {
        this.qv.add(jVar);
        com.bytedance.sdk.openadsdk.core.dislike.ui.xt xtVar = this.r;
        if (xtVar != null) {
            xtVar.j(jVar);
        }
    }
}
