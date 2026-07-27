package com.bytedance.msdk.cw.r;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.msdk.core.views.RefreshableBannerView;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class qv {
    private final Handler ae;
    private final Runnable av;
    private final com.bytedance.msdk.api.r.j.j.j az;
    private com.bytedance.msdk.api.j.xt cw;
    private com.bytedance.msdk.api.r.j.j.j g;
    private RefreshableBannerView m;
    private com.bytedance.msdk.api.r.j.j.r oq;
    private m r;
    private final Handler tl;
    private m up;
    private final View.OnAttachStateChangeListener ws;
    private final SoftReference<Context> xt;
    private int j = 0;
    private SoftReference<Activity> qv = new SoftReference<>(null);
    private SoftReference<com.bytedance.sdk.openadsdk.kt.j.xt.j.j> vl = new SoftReference<>(null);
    private SoftReference<Map<String, Object>> jy = new SoftReference<>(null);

    /* JADX INFO: renamed from: com.bytedance.msdk.cw.r.qv$3, reason: invalid class name */
    class AnonymousClass3 implements Runnable {
        AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            qv.this.tl.post(new Runnable() { // from class: com.bytedance.msdk.cw.r.qv.3.1
                @Override // java.lang.Runnable
                public void run() {
                    if (qv.this.j == 0 || qv.this.up == null) {
                        return;
                    }
                    View viewJ = qv.this.up.j((Context) qv.this.xt.get());
                    if (viewJ != null) {
                        qv qvVar = qv.this;
                        qvVar.j(qvVar.up);
                        if (qv.this.m != null) {
                            qv.this.m.j(viewJ);
                        }
                        qv.this.tl.postDelayed(new Runnable() { // from class: com.bytedance.msdk.cw.r.qv.3.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (qv.this.r != null) {
                                    qv.this.r.j();
                                }
                                qv qvVar2 = qv.this;
                                qvVar2.r = qvVar2.up;
                                qv.this.i();
                            }
                        }, 250L);
                    } else {
                        if (qv.this.up != null) {
                            qv.this.up.j();
                        }
                        qv.this.i();
                    }
                    qv.this.az();
                }
            });
        }
    }

    public qv(Context context) {
        View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.bytedance.msdk.cw.r.qv.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                if (qv.this.j == 0) {
                    return;
                }
                qv.this.i();
                qv.this.az();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                qv.this.av();
            }
        };
        this.ws = onAttachStateChangeListener;
        this.az = new com.bytedance.msdk.api.r.j.j.j() { // from class: com.bytedance.msdk.cw.r.qv.2
            @Override // com.bytedance.msdk.api.r.j.j.j
            public void f_() {
                qv.this.av();
                if (qv.this.g != null) {
                    qv.this.g.f_();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.j.j
            public void j(View view) {
                if (qv.this.g != null) {
                    qv.this.g.j(view);
                }
            }

            @Override // com.bytedance.msdk.api.r.j.j.j
            public void xt(View view) {
                if (qv.this.g != null) {
                    qv.this.g.xt(view);
                }
            }

            @Override // com.bytedance.msdk.api.r.j.j.j
            public void j(com.bytedance.msdk.api.j jVar) {
                if (qv.this.g != null) {
                    qv.this.g.j(jVar);
                }
            }
        };
        this.av = new AnonymousClass3();
        this.xt = new SoftReference<>(context);
        this.r = new m(context);
        if (context != null) {
            RefreshableBannerView refreshableBannerView = new RefreshableBannerView(context);
            this.m = refreshableBannerView;
            refreshableBannerView.addOnAttachStateChangeListener(onAttachStateChangeListener);
            this.m.setVisibilityChangeListener(new RefreshableBannerView.j() { // from class: com.bytedance.msdk.cw.r.qv.4
                @Override // com.bytedance.msdk.core.views.RefreshableBannerView.j
                public void j(boolean z) {
                    if (!z) {
                        qv.this.av();
                    } else {
                        if (qv.this.j == 0) {
                            return;
                        }
                        qv.this.az();
                    }
                }
            });
        }
        this.ae = new Handler(com.bytedance.msdk.j.up.m.xt());
        this.tl = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void av() {
        this.ae.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void az() {
        this.ae.removeCallbacksAndMessages(null);
        this.ae.postDelayed(this.av, this.j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        Context context;
        SoftReference<Context> softReference = this.xt;
        if (softReference == null || (context = softReference.get()) == null) {
            return;
        }
        m mVar = new m(context);
        this.up = mVar;
        mVar.j(this.az);
        this.up.j(this.oq);
        j(this.cw);
        this.up.j(this.cw, (com.bytedance.msdk.api.r.j.j.xt) null);
    }

    public int jy() {
        m mVar = this.r;
        if (mVar != null) {
            return mVar.i();
        }
        return -1;
    }

    public List<com.bytedance.msdk.api.cw> qv() {
        m mVar = this.r;
        if (mVar != null) {
            return mVar.vl();
        }
        return null;
    }

    public com.bytedance.msdk.api.cw vl() {
        m mVar = this.r;
        if (mVar != null) {
            return mVar.az();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.i.cw.xt.r ws() {
        m mVar = this.r;
        if (mVar != null) {
            return mVar.tj();
        }
        return null;
    }

    public Map<String, Object> ae() {
        m mVar = this.r;
        return mVar != null ? mVar.w() : new HashMap();
    }

    public void cw() {
        this.tl.removeCallbacksAndMessages(null);
        av();
        RefreshableBannerView refreshableBannerView = this.m;
        if (refreshableBannerView != null) {
            refreshableBannerView.removeOnAttachStateChangeListener(this.ws);
        }
        m mVar = this.r;
        if (mVar != null) {
            mVar.j();
        }
        m mVar2 = this.up;
        if (mVar2 != null) {
            mVar2.j();
        }
    }

    public List<com.bytedance.msdk.api.cw> g() {
        m mVar = this.r;
        if (mVar != null) {
            return mVar.qv();
        }
        return null;
    }

    public int m() {
        m mVar = this.r;
        if (mVar != null) {
            return mVar.r();
        }
        return 0;
    }

    public com.bytedance.msdk.api.cw oq() {
        m mVar = this.r;
        if (mVar != null) {
            return mVar.av();
        }
        return null;
    }

    public boolean r() {
        m mVar = this.r;
        if (mVar != null) {
            return mVar.cw();
        }
        return false;
    }

    public List<com.bytedance.msdk.api.xt> tl() {
        m mVar = this.r;
        return mVar != null ? mVar.oq() : new ArrayList();
    }

    @Nullable
    public View up() {
        m mVar = this.r;
        if (mVar == null) {
            return null;
        }
        View viewJ = mVar.j(this.xt.get());
        m mVar2 = this.r;
        mVar2.j(mVar2.r);
        if (viewJ == null || this.m == null) {
            return null;
        }
        viewJ.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.bytedance.msdk.cw.r.qv.5
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (view.getVisibility() == 0) {
                    qv qvVar = qv.this;
                    qvVar.j(qvVar.r);
                    view.removeOnLayoutChangeListener(this);
                }
            }
        });
        this.m.removeAllViews();
        ViewParent parent = viewJ.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            ((ViewGroup) parent).removeView(viewJ);
        }
        this.m.addView(viewJ);
        return this.m;
    }

    private void j(com.bytedance.msdk.api.j.xt xtVar) {
        com.bytedance.msdk.core.oq.xt xtVarJ;
        if (xtVar == null || (xtVarJ = com.bytedance.msdk.core.xt.xt().j(xtVar.v(), 1, 100)) == null) {
            return;
        }
        int iG = xtVarJ.g(1);
        if (iG >= 10000 && iG <= 180000) {
            this.j = iG;
            com.bytedance.msdk.j.up.cw.j("TMe", "---==-----banner轮播时间：" + this.j);
            return;
        }
        com.bytedance.msdk.j.up.cw.j("TMe", "---==-----banner轮播时间下发不在10*1000～180*1000范围内：" + iG + "，禁止banner轮播");
    }

    public void xt() {
        m mVar = this.r;
        if (mVar != null) {
            mVar.m();
        }
    }

    public void j(com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.api.r.j.j.xt xtVar2) {
        SoftReference<Context> softReference;
        if (this.r == null || (softReference = this.xt) == null || softReference.get() == null) {
            return;
        }
        this.cw = xtVar;
        j(xtVar);
        if (!com.bytedance.msdk.core.xt.xt().j(xtVar.v(), 1) && xtVar2 != null) {
            xtVar2.j(new com.bytedance.msdk.api.j(840031, com.bytedance.msdk.api.j.j(840031)));
        } else if (com.bytedance.msdk.core.xt.xt().az()) {
            this.r.j(this.cw, xtVar2);
        } else if (xtVar2 != null) {
            xtVar2.j(new com.bytedance.msdk.api.j(840032, com.bytedance.msdk.api.j.j(840032)));
        }
    }

    public void j(com.bytedance.msdk.api.r.j.j.j jVar) {
        this.g = jVar;
        m mVar = this.r;
        if (mVar != null) {
            mVar.j(this.az);
        }
    }

    public void j(com.bytedance.msdk.api.r.j.j.r rVar) {
        this.oq = rVar;
        m mVar = this.r;
        if (mVar != null) {
            mVar.j(rVar);
        }
    }

    public void j() {
        m mVar = this.r;
        if (mVar != null) {
            mVar.up();
        }
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar) {
        m mVar = this.r;
        if (mVar != null) {
            mVar.j(cwVar);
        }
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.j.xt xtVar) {
        m mVar = this.r;
        if (mVar != null) {
            mVar.xt(xtVar);
        }
    }

    public void j(com.bytedance.sdk.openadsdk.s.j.xt.j.cw cwVar) {
        m mVar = this.r;
        if (mVar != null) {
            mVar.j(cwVar);
        }
    }

    public void j(Activity activity, com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar) {
        this.qv = new SoftReference<>(activity);
        this.vl = new SoftReference<>(jVar);
    }

    public void j(Dialog dialog, Integer[] numArr) {
        HashMap map = new HashMap();
        map.put("dislike_dialog", dialog);
        map.put("dislike_ids", numArr);
        this.jy = new SoftReference<>(map);
    }

    public com.bytedance.sdk.openadsdk.i.cw.xt.ae j(Activity activity) {
        m mVar = this.r;
        if (mVar != null) {
            return mVar.j(activity);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(@NonNull m mVar) {
        Map<String, Object> map = this.jy.get();
        if (map != null) {
            Dialog dialog = (Dialog) map.get("dislike_dialog");
            Integer[] numArr = (Integer[]) map.get("dislike_ids");
            if (dialog != null && numArr != null) {
                mVar.j(dialog, numArr);
            }
        }
        Activity activity = this.qv.get();
        com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar = this.vl.get();
        if (activity == null || jVar == null) {
            return;
        }
        mVar.j(activity, jVar);
    }

    public void j(String str) {
        m mVar = this.r;
        if (mVar != null) {
            mVar.r(str);
        }
    }
}
