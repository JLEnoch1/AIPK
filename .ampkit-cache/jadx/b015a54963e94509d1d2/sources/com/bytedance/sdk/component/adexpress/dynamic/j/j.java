package com.bytedance.sdk.component.adexpress.dynamic.j;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.cw;
import com.bytedance.sdk.component.adexpress.dynamic.cw.m;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.r.up;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.adexpress.xt.ae;
import com.bytedance.sdk.component.adexpress.xt.jy;
import com.bytedance.sdk.component.adexpress.xt.qv;
import com.bytedance.sdk.component.adexpress.xt.r;
import com.bytedance.sdk.component.adexpress.xt.tl;
import com.bytedance.sdk.component.adexpress.xt.ws;
import com.bytedance.sdk.component.utils.vl;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j implements qv, r<DynamicRootView> {
    private ScheduledFuture<?> ae;
    private Context cw;
    private DynamicRootView j;
    private jy m;
    private ae r;
    private tl up;
    private com.bytedance.sdk.component.adexpress.dynamic.r.tl xt;
    private AtomicBoolean tl = new AtomicBoolean(false);
    private volatile boolean g = false;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.j.j$j, reason: collision with other inner class name */
    private class RunnableC0272j implements Runnable {
        private int xt;

        public RunnableC0272j(int i) {
            this.xt = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.xt == 2) {
                j.this.j.j(j.this.xt instanceof com.bytedance.sdk.component.adexpress.dynamic.r.ae ? 127 : 117, (String) null);
            }
        }
    }

    public j(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, com.bytedance.sdk.component.adexpress.dynamic.r.tl tlVar, jy jyVar, com.bytedance.sdk.component.adexpress.dynamic.up.j jVar) {
        this.cw = context;
        DynamicRootView dynamicRootView = new DynamicRootView(context, themeStatusBroadcastReceiver, z, jyVar, jVar);
        this.j = dynamicRootView;
        this.xt = tlVar;
        this.m = jyVar;
        dynamicRootView.setRenderListener(this);
        this.m = jyVar;
    }

    private boolean g() {
        DynamicRootView dynamicRootView = this.j;
        return (dynamicRootView == null || dynamicRootView.getChildCount() == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq() {
        try {
            ScheduledFuture<?> scheduledFuture = this.ae;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.ae.cancel(false);
            this.ae = null;
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tl() {
        this.m.ae().xt(cw());
        JSONObject jSONObjectUp = this.m.up();
        if (com.bytedance.sdk.component.adexpress.j.xt.xt.j(jSONObjectUp)) {
            this.xt.j(new com.bytedance.sdk.component.adexpress.dynamic.up.xt() { // from class: com.bytedance.sdk.component.adexpress.dynamic.j.j.3
                @Override // com.bytedance.sdk.component.adexpress.dynamic.up.xt
                public void j(final com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar) {
                    j.this.oq();
                    j.this.m.ae().cw(j.this.cw());
                    j.this.j(tlVar);
                    j.this.xt(tlVar);
                    if (j.this.g) {
                        j.this.cw(tlVar);
                    } else {
                        com.bytedance.sdk.component.utils.tl.xt().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.j.j.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                j.this.cw(tlVar);
                            }
                        });
                    }
                    if (j.this.j == null || tlVar == null) {
                        return;
                    }
                    j.this.j.setBgColor(tlVar.j());
                    j.this.j.setBgMaterialCenterCalcColor(tlVar.xt());
                }
            });
            this.xt.j(this.m);
            return;
        }
        int i = this.xt instanceof com.bytedance.sdk.component.adexpress.dynamic.r.ae ? 123 : 113;
        DynamicRootView dynamicRootView = this.j;
        StringBuilder sb = new StringBuilder("data null is ");
        sb.append(jSONObjectUp == null);
        dynamicRootView.j(i, sb.toString());
    }

    public DynamicRootView m() {
        return this.j;
    }

    public void r() {
        this.j.j();
    }

    public void up() {
        this.j.xt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar) {
        float fAe;
        float fM;
        List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> listQv;
        if (tlVar == null) {
            return;
        }
        List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> listQv2 = tlVar.qv();
        if (listQv2 == null || listQv2.size() <= 0) {
            fAe = 0.0f;
        } else {
            fAe = 0.0f;
            for (com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar2 : listQv2) {
                if (tlVar2.ae() > tlVar.ae() - tlVar2.g() || (listQv = tlVar2.qv()) == null || listQv.size() <= 0) {
                    fM = 0.0f;
                } else {
                    fM = 0.0f;
                    for (com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar3 : listQv) {
                        if (tlVar3.oq().getType().equals("logo-union")) {
                            fM = tlVar3.oq().m();
                            fAe = (((-fM) + tlVar.ae()) - tlVar2.ae()) + tlVar2.oq().up().px();
                        }
                    }
                }
                xt(tlVar2);
                if (fM <= -15.0f) {
                    tlVar2.m(tlVar2.g() - fM);
                    tlVar2.r(tlVar2.ae() + fM);
                    for (com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar4 : tlVar2.qv()) {
                        tlVar4.r(tlVar4.ae() - fM);
                    }
                }
            }
        }
        com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVarVl = tlVar.vl();
        if (tlVarVl == null) {
            return;
        }
        float fM2 = tlVar.m() - tlVarVl.m();
        float fAe2 = tlVar.ae() - tlVarVl.ae();
        tlVar.cw(fM2);
        tlVar.r(fAe2);
        if (fAe > 0.0f) {
            tlVar.r(tlVar.ae() - fAe);
            tlVar.m(tlVar.g() + fAe);
            for (com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar5 : tlVar.qv()) {
                tlVar5.r(tlVar5.ae() + fAe);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.r
    public int cw() {
        return this.xt instanceof com.bytedance.sdk.component.adexpress.dynamic.r.ae ? 3 : 2;
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.r
    public void j(ae aeVar) {
        this.r = aeVar;
        int iTl = this.m.tl();
        if (iTl < 0) {
            int i = this.xt instanceof com.bytedance.sdk.component.adexpress.dynamic.r.ae ? 127 : 117;
            this.j.j(i, "time is " + iTl);
            return;
        }
        this.ae = up.j(new RunnableC0272j(2), iTl, TimeUnit.MILLISECONDS);
        if (this.g) {
            com.bytedance.sdk.component.utils.tl.cw().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.j.j.1
                @Override // java.lang.Runnable
                public void run() {
                    j.this.tl();
                }
            }, this.m.vl());
        } else if (Looper.getMainLooper() == Looper.myLooper() && this.m.vl() <= 0) {
            tl();
        } else {
            com.bytedance.sdk.component.utils.tl.xt().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.j.j.2
                @Override // java.lang.Runnable
                public void run() {
                    j.this.tl();
                }
            }, this.m.vl());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw(com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar) {
        if (tlVar == null) {
            this.j.j(this.xt instanceof com.bytedance.sdk.component.adexpress.dynamic.r.ae ? 123 : 113, "layoutUnit is null");
            return;
        }
        this.m.ae().r(cw());
        try {
            this.j.j(tlVar, cw());
        } catch (Exception e) {
            int i = this.xt instanceof com.bytedance.sdk.component.adexpress.dynamic.r.ae ? 128 : 118;
            this.j.j(i, "exception is " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar) {
        List<com.bytedance.sdk.component.adexpress.dynamic.cw.tl> listQv;
        if (tlVar == null || (listQv = tlVar.qv()) == null || listQv.size() <= 0) {
            return;
        }
        Collections.sort(listQv, new Comparator<com.bytedance.sdk.component.adexpress.dynamic.cw.tl>() { // from class: com.bytedance.sdk.component.adexpress.dynamic.j.j.4
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public int compare(com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar2, com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar3) {
                m mVarUp = tlVar2.oq().up();
                m mVarUp2 = tlVar3.oq().up();
                if (mVarUp == null || mVarUp2 == null) {
                    return 0;
                }
                return mVarUp.ri() >= mVarUp2.ri() ? 1 : -1;
            }
        });
        for (com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar2 : listQv) {
            if (tlVar2 != null) {
                j(tlVar2);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.r
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public DynamicRootView ae() {
        return m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void j(View view) {
        if (view == 0) {
            return;
        }
        if (view instanceof ViewGroup) {
            int i = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i >= viewGroup.getChildCount()) {
                    break;
                }
                j(viewGroup.getChildAt(i));
                i++;
            }
        }
        if (view instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.up) {
            ((com.bytedance.sdk.component.adexpress.dynamic.dynamicview.up) view).xt();
        }
    }

    public void xt() {
        j(ae());
    }

    public void xt(boolean z) {
        this.g = z;
    }

    public void j(boolean z) {
        this.j.setSoundMute(z);
    }

    public void j(tl tlVar) {
        this.up = tlVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.qv
    public void j(ws wsVar) {
        if (this.tl.get()) {
            return;
        }
        this.tl.set(true);
        if (wsVar.cw() && g()) {
            this.j.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.r.j(ae(), wsVar);
            return;
        }
        this.r.j(wsVar.qv(), wsVar.oq());
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.qv
    public void j(View view, int i, cw cwVar) {
        tl tlVar = this.up;
        if (tlVar != null) {
            tlVar.j(view, i, cwVar);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.qv
    public void j(View view, int i, cw cwVar, int i2) {
        tl tlVar = this.up;
        if (tlVar != null) {
            tlVar.j(view, i, cwVar, i2);
        }
    }
}
