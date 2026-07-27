package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.av.j;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class xt extends com.bytedance.sdk.openadsdk.i.cw.xt.ws {
    protected Dialog g;
    private Integer[] j;
    protected j tl;

    protected static class j implements com.bytedance.sdk.openadsdk.core.qv.xt.j {
        private WeakReference<com.bytedance.sdk.openadsdk.core.qv.xt.j> j;
        private String xt;

        public j(com.bytedance.sdk.openadsdk.core.qv.xt.j jVar, String str) {
            this.xt = "";
            this.j = new WeakReference<>(jVar);
            this.xt = str;
        }

        @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
        public void cw(long j, long j2, String str, String str2) {
            WeakReference<com.bytedance.sdk.openadsdk.core.qv.xt.j> weakReference = this.j;
            if (weakReference != null && weakReference.get() != null) {
                this.j.get().cw(j, j2, str, str2);
            }
            if (j > 0) {
                j.C0308j.j(this.xt, 4, (int) ((j2 * 100) / j));
            }
        }

        public void j(com.bytedance.sdk.openadsdk.core.qv.xt.j jVar) {
            this.j = new WeakReference<>(jVar);
        }

        @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
        public void xt(long j, long j2, String str, String str2) {
            WeakReference<com.bytedance.sdk.openadsdk.core.qv.xt.j> weakReference = this.j;
            if (weakReference != null && weakReference.get() != null) {
                this.j.get().xt(j, j2, str, str2);
            }
            if (j > 0) {
                j.C0308j.j(this.xt, 2, (int) ((j2 * 100) / j));
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
        public void j() {
            WeakReference<com.bytedance.sdk.openadsdk.core.qv.xt.j> weakReference = this.j;
            if (weakReference != null && weakReference.get() != null) {
                this.j.get().j();
            }
            j.C0308j.j(this.xt, 1, 0);
        }

        @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
        public void j(long j, long j2, String str, String str2) {
            WeakReference<com.bytedance.sdk.openadsdk.core.qv.xt.j> weakReference = this.j;
            if (weakReference != null && weakReference.get() != null) {
                this.j.get().j(j, j2, str, str2);
            }
            if (j > 0) {
                j.C0308j.j(this.xt, 3, (int) ((j2 * 100) / j));
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
        public void j(long j, String str, String str2) {
            WeakReference<com.bytedance.sdk.openadsdk.core.qv.xt.j> weakReference = this.j;
            if (weakReference != null && weakReference.get() != null) {
                this.j.get().j(j, str, str2);
            }
            j.C0308j.j(this.xt, 5, 100);
        }

        @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
        public void j(String str, String str2) {
            WeakReference<com.bytedance.sdk.openadsdk.core.qv.xt.j> weakReference = this.j;
            if (weakReference != null && weakReference.get() != null) {
                this.j.get().j(str, str2);
            }
            j.C0308j.j(this.xt, 6, 100);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public int cw() {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public View j() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public com.bytedance.sdk.openadsdk.i.cw.xt.ae j(Activity activity) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public void j(int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public void j(Activity activity, com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar) {
    }

    protected void j(Dialog dialog) {
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public void j(Dialog dialog, Integer[] numArr) {
        this.g = dialog;
        this.j = numArr;
        try {
            dialog.getWindow().getDecorView().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.xt.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    if (xt.this.oq() != null) {
                        xt xtVar = xt.this;
                        xtVar.j(xtVar.oq().gs());
                    }
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                }
            });
        } catch (Throwable unused) {
        }
        j(this.g);
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public void j(com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public void j(com.bytedance.sdk.openadsdk.s.j.xt.j.cw cwVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public void j(com.bytedance.sdk.openadsdk.s.j.xt.j.j jVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public void j(com.bytedance.sdk.openadsdk.s.j.xt.j.xt xtVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void j(Double d) {
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void j(Double d, String str, String str2) {
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public void j(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public com.bytedance.sdk.openadsdk.i.cw.xt.r m() {
        return null;
    }

    public abstract n oq();

    public com.bytedance.sdk.openadsdk.core.multipro.xt.j qv() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public void r() {
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public Map<String, Object> tl() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public void up() {
        if (oq() != null) {
            com.bytedance.sdk.openadsdk.core.x.j(oq().uv());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public int xt() {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void xt(Double d) {
    }

    protected void j(com.bytedance.sdk.openadsdk.core.dislike.cw.xt xtVar) {
        Dialog dialog;
        if (xtVar == null || (dialog = this.g) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.dislike.j.xt.j(xtVar, dialog, this.j);
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void j(com.bytedance.sdk.openadsdk.i.cw.j.xt xtVar) {
        if (oq() != null) {
            com.bytedance.sdk.openadsdk.core.x.j(oq().uv(), xtVar, com.bytedance.sdk.openadsdk.i.cw.j.xt.class);
        }
    }
}
