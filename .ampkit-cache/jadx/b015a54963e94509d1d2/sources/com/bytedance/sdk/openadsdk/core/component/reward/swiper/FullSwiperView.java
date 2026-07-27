package com.bytedance.sdk.openadsdk.core.component.reward.swiper;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.swiper.BaseSwiper;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.swiper.FullSwiperItemView;
import com.bytedance.sdk.openadsdk.core.tj.l;
import com.bytedance.sdk.openadsdk.core.tj.la;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.ws.r;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class FullSwiperView extends FrameLayout {
    private boolean ae;
    private AtomicBoolean az;
    private TTBaseVideoActivity cw;
    private List<Integer> g;
    private BaseSwiper<ViewGroup> j;
    private boolean jy;
    private String m;
    private List<Long> oq;
    private List<FullSwiperItemView> qv;
    private float r;
    private List<Integer> tl;
    private float up;
    private int vl;
    private boolean ws;
    private List<j> xt;

    public FullSwiperView(TTBaseVideoActivity tTBaseVideoActivity) {
        super(tTBaseVideoActivity);
        this.ae = false;
        this.jy = true;
        this.ws = true;
        this.az = new AtomicBoolean(false);
        this.cw = tTBaseVideoActivity;
        this.tl = new ArrayList();
        this.g = new ArrayList();
        this.oq = new ArrayList();
        this.j = new SwiperView(tTBaseVideoActivity);
        this.qv = new ArrayList();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.j, layoutParams);
    }

    public int getCurrentPosition() {
        return this.vl;
    }

    public void ae() {
        BaseSwiper<ViewGroup> baseSwiper = this.j;
        if (baseSwiper != null) {
            baseSwiper.oq(this.vl + 1);
        }
    }

    public void m() {
        BaseSwiper<ViewGroup> baseSwiper = this.j;
        if (baseSwiper != null) {
            baseSwiper.m();
        }
    }

    public void r() {
        m();
    }

    public void up() {
        for (FullSwiperItemView fullSwiperItemView : this.qv) {
            if (fullSwiperItemView != null) {
                fullSwiperItemView.mi();
            }
        }
    }

    public void cw() {
        FullSwiperItemView fullSwiperItemViewCw = cw(this.vl);
        if (fullSwiperItemViewCw != null) {
            fullSwiperItemViewCw.i();
        }
        if (this.vl == this.qv.size() - 1) {
            return;
        }
        this.j.oq(this.vl);
        List<Integer> list = this.g;
        if (list == null || this.vl >= list.size()) {
            return;
        }
        if (!this.jy && !this.az.get()) {
            j(this.g.get(this.vl).intValue());
        }
        this.jy = false;
    }

    public FullSwiperView j(List<j> list) {
        this.xt = list;
        return this;
    }

    public FullSwiperView xt(float f) {
        this.up = f;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(int i) {
        FullSwiperItemView fullSwiperItemViewCw = cw(i);
        if (fullSwiperItemViewCw != null) {
            fullSwiperItemViewCw.ws();
        }
    }

    public FullSwiperView j(float f) {
        this.r = f;
        return this;
    }

    public FullSwiperView j(String str) {
        this.m = str;
        return this;
    }

    public void j() {
        l lVarNg;
        List<j> list = this.xt;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.j.j(false).j("dot").r(false).cw(false).xt(false);
        this.j.setOnPageChangeListener(new com.bytedance.adsdk.ugeno.swiper.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.swiper.FullSwiperView.1
            @Override // com.bytedance.adsdk.ugeno.swiper.j
            public void j(boolean z, int i, int i2, boolean z2, boolean z3) {
                if (FullSwiperView.this.ws && i == 1) {
                    return;
                }
                FullSwiperView.this.ws = false;
                FullSwiperView.this.vl = i;
                FullSwiperItemView fullSwiperItemViewCw = FullSwiperView.this.cw(i);
                if (fullSwiperItemViewCw != null && FullSwiperView.this.vl != 0) {
                    fullSwiperItemViewCw.xt(false);
                }
                FullSwiperItemView fullSwiperItemViewCw2 = FullSwiperView.this.cw(i - 1);
                if (fullSwiperItemViewCw2 != null) {
                    fullSwiperItemViewCw2.av();
                    fullSwiperItemViewCw2.w();
                }
                FullSwiperView.this.xt(i + 1);
                if (!FullSwiperView.this.ae && i > 0) {
                    FullSwiperView.this.ae = true;
                    r.xt(FullSwiperView.this.m);
                }
                int iIntValue = ((Integer) FullSwiperView.this.tl.get(i)).intValue();
                if (iIntValue > 0 && i != FullSwiperView.this.qv.size() - 1) {
                    FullSwiperView.this.oq.add(i, Long.valueOf(System.currentTimeMillis()));
                    int i3 = iIntValue / 1000;
                    int iMin = Math.min(la.xt(false), i3);
                    int iMax = Math.max(i3 - la.xt(false), 0);
                    if (iMin > 0) {
                        FullSwiperView.this.az.set(false);
                        FullSwiperView.this.cw.j(-1, iMin, iMax);
                    } else {
                        if (FullSwiperView.this.az.get()) {
                            return;
                        }
                        FullSwiperView.this.j(iIntValue);
                    }
                }
            }
        });
        for (j jVar : this.xt) {
            n nVarJ = jVar.j();
            if (nVarJ != null && (lVarNg = nVarJ.ng()) != null) {
                this.tl.add(Integer.valueOf((int) lVarNg.xt()));
                this.g.add(0);
                this.oq.add(Long.valueOf(System.currentTimeMillis()));
                FullSwiperItemView fullSwiperItemView = new FullSwiperItemView(this.cw, jVar, this.r, this.up);
                fullSwiperItemView.setOnSwiperItemInteractListener(new FullSwiperItemView.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.swiper.FullSwiperView.2
                    @Override // com.bytedance.sdk.openadsdk.core.component.reward.swiper.FullSwiperItemView.j
                    public void j() {
                        FullSwiperView.this.m();
                        FullSwiperView.this.az.set(true);
                        FullSwiperView.this.cw.ff();
                    }
                });
                this.j.j(fullSwiperItemView);
                this.qv.add(fullSwiperItemView);
            }
        }
        final FullSwiperItemView fullSwiperItemView2 = this.qv.get(0);
        fullSwiperItemView2.setOnSwiperItemRenderResultListener(new FullSwiperItemView.xt() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.swiper.FullSwiperView.3
            @Override // com.bytedance.sdk.openadsdk.core.component.reward.swiper.FullSwiperItemView.xt
            public void j(View view, float f, float f2) {
                int iIntValue = ((Integer) FullSwiperView.this.tl.get(0)).intValue();
                if (iIntValue <= 0) {
                    FullSwiperView.this.j.up();
                } else {
                    FullSwiperView.this.oq.add(0, Long.valueOf(System.currentTimeMillis()));
                    FullSwiperView.this.j.up();
                    if (FullSwiperView.this.qv.size() > 1) {
                        int i = iIntValue / 1000;
                        int iMin = Math.min(la.xt(false), i);
                        int iMax = Math.max(i - la.xt(false), 0);
                        if (iMin > 0) {
                            FullSwiperView.this.cw.j(-1, iMin, iMax);
                        } else {
                            FullSwiperView.this.j(iIntValue);
                        }
                    }
                }
                fullSwiperItemView2.xt(true);
                FullSwiperView.this.xt(1);
            }
        });
        fullSwiperItemView2.ws();
    }

    public void xt() {
        FullSwiperItemView fullSwiperItemViewCw = cw(this.vl);
        if (fullSwiperItemViewCw != null) {
            fullSwiperItemViewCw.av();
        }
        List<Long> list = this.oq;
        if (list != null && this.vl < list.size()) {
            this.g.add(this.vl, Integer.valueOf(this.tl.get(this.vl).intValue() - ((int) (System.currentTimeMillis() - this.oq.get(this.vl).longValue()))));
        }
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FullSwiperItemView cw(int i) {
        List<FullSwiperItemView> list = this.qv;
        if (list == null || i < 0 || i >= list.size()) {
            return null;
        }
        return this.qv.get(i);
    }

    public void j(int i) {
        BaseSwiper<ViewGroup> baseSwiper;
        if (Math.min(la.xt(false), i / 1000) <= 0 && (baseSwiper = this.j) != null) {
            baseSwiper.qv(i);
        }
    }
}
