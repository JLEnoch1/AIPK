package com.bytedance.sdk.openadsdk.core.component.splash;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.EmptyView;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.xq;
import com.bytedance.sdk.openadsdk.core.xt.j.j.j;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ae {
    private SoftReference<com.bytedance.sdk.openadsdk.core.component.splash.j> ae;
    private FrameLayout cw;
    private Handler g = new Handler(Looper.getMainLooper());
    private Context j;
    private com.bytedance.sdk.openadsdk.core.qv.xt.cw m;
    private xt r;
    private SoftReference<com.bytedance.sdk.openadsdk.i.cw.j.cw> tl;
    private com.bytedance.sdk.openadsdk.core.xt.j up;
    private n xt;

    public interface j {
        Context getActivity();

        void j();

        void j(long j);

        void xt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw() {
        this.g.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.ae.4
            @Override // java.lang.Runnable
            public void run() {
                if (!com.bytedance.sdk.openadsdk.core.qv.cw.cw.m.j) {
                    ae.this.xt();
                    return;
                }
                com.bytedance.sdk.openadsdk.core.qv.cw.cw.m.j = false;
                if (ae.this.m instanceof com.bytedance.sdk.openadsdk.core.qv.cw.up) {
                    ((com.bytedance.sdk.openadsdk.core.qv.cw.up) ae.this.m).tl().j(new com.bytedance.sdk.openadsdk.core.qv.cw.j.j() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.ae.4.1
                        @Override // com.bytedance.sdk.openadsdk.core.qv.cw.j.j
                        public void j() {
                            ae.this.xt();
                        }
                    });
                }
            }
        }, 100L);
    }

    public void j(Context context, n nVar) {
        this.j = context;
        this.xt = nVar;
        this.cw = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.cw.setLayoutParams(layoutParams);
        xq.xt(this.xt);
    }

    public void xt() {
        xt xtVar = this.r;
        if (xtVar != null) {
            xtVar.xt();
        }
    }

    public ViewGroup j() {
        return this.cw;
    }

    public void j(String str, int i, com.bytedance.sdk.openadsdk.core.component.splash.j jVar, com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar) {
        this.ae = new SoftReference<>(jVar);
        if (cwVar != null) {
            this.tl = new SoftReference<>(cwVar);
        }
        HashMap map = new HashMap();
        map.put("splash_show_type", Integer.valueOf(i));
        com.bytedance.sdk.openadsdk.core.xt.j jVar2 = new com.bytedance.sdk.openadsdk.core.xt.j(this.j, this.xt, str, 4);
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar2.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this);
        ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) jVar2.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).j(map);
        SoftReference<com.bytedance.sdk.openadsdk.i.cw.j.cw> softReference = this.tl;
        if (softReference == null) {
            j(str, this.cw, null);
        } else {
            j(str, this.cw, softReference.get());
        }
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar2.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.m);
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar2.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(new j.InterfaceC0376j() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.ae.1
            @Override // com.bytedance.sdk.openadsdk.core.xt.j.j.j.InterfaceC0376j
            public void j(View view, int i2) {
                if (ae.this.ae != null && ae.this.ae.get() != null) {
                    ((com.bytedance.sdk.openadsdk.core.component.splash.j) ae.this.ae.get()).xt();
                }
                ae.this.cw();
            }
        });
        this.up = jVar2;
        xt xtVar = this.r;
        if (xtVar != null) {
            xtVar.j(jVar2);
        }
    }

    private com.bytedance.sdk.openadsdk.core.qv.xt.cw j(n nVar, String str) {
        if (nVar.jl() == 4) {
            return com.bytedance.sdk.openadsdk.core.qv.tl.j(this.j, nVar, str, false);
        }
        return null;
    }

    private void j(String str, final ViewGroup viewGroup, com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar) {
        n nVar = this.xt;
        if (nVar == null || this.j == null || viewGroup == null) {
            return;
        }
        this.m = j(nVar, str);
        EmptyView emptyView = new EmptyView(this.j, viewGroup, this.xt.at());
        emptyView.j(this.xt, str);
        emptyView.setAdType(3);
        viewGroup.addView(emptyView);
        if (cwVar != null) {
            j(cwVar);
        }
        emptyView.setCallback(new EmptyView.j() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.ae.2
            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.j
            public void j(View view, Map<String, Object> map) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.j
            public void j(boolean z) {
                if (ae.this.m != null && z) {
                    ae.this.m.j();
                }
                ae.this.j(z);
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.j
            public void xt() {
                if (ae.this.m != null) {
                    ae.this.m.xt();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.j
            public void j() {
                ViewGroup viewGroup2;
                Context context;
                if (ae.this.m != null) {
                    ae.this.m.j(false);
                }
                if (ae.this.m == null || (viewGroup2 = viewGroup) == null || viewGroup2.getParent() == null) {
                    return;
                }
                try {
                    context = ((View) viewGroup.getParent()).getContext();
                } catch (Exception unused) {
                    context = null;
                }
                if (context == null || !(context instanceof Activity)) {
                    return;
                }
                ae.this.m.j((Activity) context);
            }
        });
    }

    private void j(final com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar) {
        com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar2 = this.m;
        if (cwVar2 == null) {
            return;
        }
        cwVar2.j(new com.bytedance.sdk.openadsdk.core.qv.xt.j() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.ae.3
            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void cw(long j2, long j3, String str, String str2) {
                com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar3 = cwVar;
                if (cwVar3 != null) {
                    cwVar3.cw(j2, j3, str, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void j() {
                com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar3 = cwVar;
                if (cwVar3 != null) {
                    cwVar3.j();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void xt(long j2, long j3, String str, String str2) {
                com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar3 = cwVar;
                if (cwVar3 != null) {
                    cwVar3.xt(j2, j3, str, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void j(long j2, long j3, String str, String str2) {
                com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar3 = cwVar;
                if (cwVar3 != null) {
                    cwVar3.j(j2, j3, str, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void j(long j2, String str, String str2) {
                com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar3 = cwVar;
                if (cwVar3 != null) {
                    cwVar3.j(j2, str, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void j(String str, String str2) {
                com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar3 = cwVar;
                if (cwVar3 != null) {
                    cwVar3.j(str, str2);
                }
            }
        });
    }

    public void j(int i) {
        if (i == 2 && xq.j(this.xt)) {
            this.r = new cw();
        }
        xt xtVar = this.r;
        if (xtVar != null) {
            xtVar.j(this.j, this.cw, this.xt);
            this.r.j(this.up);
        }
    }

    public void j(com.bytedance.sdk.openadsdk.core.video.nativevideo.r rVar, j jVar) {
        xt xtVar = this.r;
        if (xtVar != null) {
            xtVar.j(rVar, jVar);
        }
    }

    public void j(boolean z) {
        xt xtVar = this.r;
        if (xtVar != null) {
            xtVar.j(z);
        }
    }
}
