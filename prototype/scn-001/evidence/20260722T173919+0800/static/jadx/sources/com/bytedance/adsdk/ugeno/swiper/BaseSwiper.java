package com.bytedance.adsdk.ugeno.swiper;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.swiper.indicator.BaseIndicator;
import com.bytedance.adsdk.ugeno.swiper.indicator.DotIndicator;
import com.bytedance.adsdk.ugeno.swiper.indicator.RectangleIndicator;
import com.bytedance.adsdk.ugeno.swiper.j.cw;
import com.bytedance.adsdk.ugeno.viewpager.ViewPager;
import com.bytedance.sdk.component.utils.vl;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseSwiper<T> extends FrameLayout implements ViewPager.r {
    private static final Interpolator s = new Interpolator() { // from class: com.bytedance.adsdk.ugeno.swiper.BaseSwiper.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f8062a;
    private int ae;
    private boolean av;
    private boolean az;
    private com.bytedance.adsdk.ugeno.swiper.j ch;
    protected Context cw;
    private FrameLayout f;
    private int g;
    private boolean i;
    protected List<T> j;
    private boolean jy;
    private int kt;
    private final Runnable l;
    private int m;
    private int mi;
    private String oq;
    private float qv;
    private int r;
    private int tj;
    private int tl;
    private int up;
    private BaseIndicator v;
    private boolean vl;
    private int w;
    private boolean ws;
    private j x;
    protected ViewPager xt;

    public class SwiperViewPager extends ViewPager {
        public SwiperViewPager(Context context) {
            super(context);
        }

        private MotionEvent j(MotionEvent motionEvent) {
            float width = getWidth();
            float height = getHeight();
            motionEvent.setLocation((motionEvent.getY() / height) * width, (motionEvent.getX() / width) * height);
            return motionEvent;
        }

        @Override // com.bytedance.adsdk.ugeno.viewpager.ViewPager, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (!BaseSwiper.this.az) {
                return false;
            }
            try {
                if (BaseSwiper.this.tj != 1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(j(motionEvent));
                j(motionEvent);
                return zOnInterceptTouchEvent;
            } catch (IllegalArgumentException e) {
                vl.j(e);
                return false;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.viewpager.ViewPager, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (!BaseSwiper.this.az) {
                return false;
            }
            try {
                return BaseSwiper.this.tj == 1 ? super.onTouchEvent(j(motionEvent)) : super.onTouchEvent(motionEvent);
            } catch (IllegalArgumentException e) {
                vl.j(e);
                return false;
            }
        }
    }

    class j extends com.bytedance.adsdk.ugeno.viewpager.xt {
        j() {
        }

        @Override // com.bytedance.adsdk.ugeno.viewpager.xt
        public int j() {
            if (BaseSwiper.this.ws) {
                return 1024;
            }
            return BaseSwiper.this.j.size();
        }

        @Override // com.bytedance.adsdk.ugeno.viewpager.xt
        public int j(Object obj) {
            return -2;
        }

        @Override // com.bytedance.adsdk.ugeno.viewpager.xt
        public boolean j(View view, Object obj) {
            return view == obj;
        }

        @Override // com.bytedance.adsdk.ugeno.viewpager.xt
        public Object j(ViewGroup viewGroup, int i) {
            View viewJ = BaseSwiper.this.j(i, xt.j(BaseSwiper.this.ws, i, BaseSwiper.this.j.size()));
            viewGroup.addView(viewJ);
            return viewJ;
        }

        @Override // com.bytedance.adsdk.ugeno.viewpager.xt
        public void j(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // com.bytedance.adsdk.ugeno.viewpager.xt
        public float j(int i) {
            if (BaseSwiper.this.qv <= 0.0f) {
                return 1.0f;
            }
            return 1.0f / BaseSwiper.this.qv;
        }
    }

    public BaseSwiper(Context context) {
        super(context);
        this.j = new CopyOnWriteArrayList();
        this.r = 2000;
        this.up = 500;
        this.m = 500;
        this.ae = 0;
        this.tl = -1;
        this.g = -1;
        this.oq = "normal";
        this.qv = 1.0f;
        this.vl = true;
        this.jy = true;
        this.ws = true;
        this.az = true;
        this.w = 0;
        this.mi = 0;
        this.kt = 0;
        this.tj = 0;
        this.f8062a = new Runnable() { // from class: com.bytedance.adsdk.ugeno.swiper.BaseSwiper.2
            @Override // java.lang.Runnable
            public void run() {
                int currentItem = BaseSwiper.this.xt.getCurrentItem() + 1;
                if (BaseSwiper.this.ws) {
                    if (currentItem >= 1024) {
                        BaseSwiper.this.xt.j(512, false);
                        return;
                    } else {
                        BaseSwiper.this.xt.j(currentItem, true);
                        return;
                    }
                }
                com.bytedance.adsdk.ugeno.viewpager.xt adapter = BaseSwiper.this.xt.getAdapter();
                if (adapter != null) {
                    if (currentItem >= adapter.j()) {
                        BaseSwiper.this.xt.j(0, false);
                    } else {
                        BaseSwiper.this.xt.j(currentItem, true);
                    }
                }
            }
        };
        this.l = new Runnable() { // from class: com.bytedance.adsdk.ugeno.swiper.BaseSwiper.3
            @Override // java.lang.Runnable
            public void run() {
                if (BaseSwiper.this.jy) {
                    int currentItem = BaseSwiper.this.xt.getCurrentItem() + 1;
                    if (BaseSwiper.this.ws) {
                        if (currentItem >= 1024) {
                            BaseSwiper.this.xt.j(512, false);
                        } else {
                            BaseSwiper.this.xt.j(currentItem, true);
                        }
                        BaseSwiper baseSwiper = BaseSwiper.this;
                        baseSwiper.postDelayed(baseSwiper.l, BaseSwiper.this.r);
                        return;
                    }
                    com.bytedance.adsdk.ugeno.viewpager.xt adapter = BaseSwiper.this.xt.getAdapter();
                    if (adapter != null) {
                        if (currentItem >= adapter.j()) {
                            BaseSwiper.this.xt.j(0, false);
                            BaseSwiper baseSwiper2 = BaseSwiper.this;
                            baseSwiper2.postDelayed(baseSwiper2.l, BaseSwiper.this.r);
                        } else {
                            BaseSwiper.this.xt.j(currentItem, true);
                            BaseSwiper baseSwiper3 = BaseSwiper.this;
                            baseSwiper3.postDelayed(baseSwiper3.l, BaseSwiper.this.r);
                        }
                    }
                }
            }
        };
        this.cw = context;
        this.f = new FrameLayout(context);
        this.xt = j();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.f.addView(this.xt, layoutParams);
        addView(this.f);
    }

    public abstract View ae(int i);

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.jy) {
            int action = motionEvent.getAction();
            if (action == 1 || action == 3 || action == 4) {
                if (!this.av) {
                    cw();
                }
            } else if (action == 0) {
                r();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.bytedance.adsdk.ugeno.viewpager.ViewPager.r
    public void g(int i) {
        if (i == 1 && this.av) {
            r();
        }
    }

    public com.bytedance.adsdk.ugeno.viewpager.xt getAdapter() {
        return this.xt.getAdapter();
    }

    public int getCurrentItem() {
        return this.xt.getCurrentItem();
    }

    public ViewPager getViewPager() {
        return this.xt;
    }

    public void oq(int i) {
        j(this.oq, this.ae, this.tl, this.g, true);
        if (this.x == null) {
            this.x = new j();
            this.xt.j((ViewPager.r) this);
            this.xt.setAdapter(this.x);
        }
        if (this.ws) {
            if (i >= 1024) {
                this.xt.j(512, false);
                return;
            } else {
                this.xt.j(i, true);
                return;
            }
        }
        if (i < 0 || i >= this.j.size()) {
            return;
        }
        this.xt.j(i, true);
    }

    public void qv(int i) {
        removeCallbacks(this.f8062a);
        postDelayed(this.f8062a, i);
    }

    public void setOnPageChangeListener(com.bytedance.adsdk.ugeno.swiper.j jVar) {
        this.ch = jVar;
    }

    public void setTwoItems(boolean z) {
        this.i = z;
    }

    @Override // com.bytedance.adsdk.ugeno.viewpager.ViewPager.r
    public void tl(int i) {
        if (this.ch != null) {
            int iJ = xt.j(this.ws, i, this.j.size());
            this.ch.j(this.ws, iJ, i, iJ == 0, iJ == this.j.size() - 1);
        }
        if (this.vl) {
            this.v.j(i);
        }
    }

    private boolean ae() {
        return this.j.size() <= 2 && this.ws;
    }

    public BaseSwiper cw(boolean z) {
        this.vl = z;
        return this;
    }

    public ViewPager j() {
        return new SwiperViewPager(getContext());
    }

    public BaseSwiper m(int i) {
        this.g = i;
        j(this.oq, this.ae, this.tl, i, true);
        return this;
    }

    public BaseSwiper r(boolean z) {
        this.v.setLoop(z);
        if (this.ws != z) {
            int iJ = xt.j(z, this.xt.getCurrentItem(), this.j.size());
            this.ws = z;
            j jVar = this.x;
            if (jVar != null) {
                jVar.cw();
                this.xt.setCurrentItem(iJ);
            }
        }
        return this;
    }

    public BaseSwiper<T> up(int i) {
        this.tl = i;
        j(this.oq, this.ae, i, this.g, true);
        return this;
    }

    public BaseSwiper xt(boolean z) {
        this.az = z;
        return this;
    }

    public BaseSwiper cw(int i) {
        this.v.setUnSelectedColor(i);
        return this;
    }

    public BaseSwiper j(String str) {
        if (TextUtils.equals(str, "rectangle")) {
            this.v = new RectangleIndicator(this.cw);
        } else {
            this.v = new DotIndicator(this.cw);
        }
        addView(this.v, new FrameLayout.LayoutParams(-2, -2));
        return this;
    }

    public BaseSwiper xt(int i) {
        this.v.setSelectedColor(i);
        return this;
    }

    public void cw() {
        removeCallbacks(this.l);
        postDelayed(this.l, this.r);
    }

    public void m() {
        removeCallbacks(this.f8062a);
    }

    public void up() {
        int i;
        j(this.oq, this.ae, this.tl, this.g, true);
        if (this.x == null) {
            this.x = new j();
            this.xt.j((ViewPager.r) this);
            this.xt.setAdapter(this.x);
        }
        int i2 = this.w;
        if (i2 < 0 || i2 >= this.j.size()) {
            this.w = 0;
        }
        if (this.ws) {
            i = this.w + 512;
        } else {
            i = this.w;
        }
        this.xt.j(i, true);
    }

    public BaseSwiper xt(String str) {
        this.oq = str;
        j(str, this.ae, this.tl, this.g, true);
        return this;
    }

    public void xt() {
        int i;
        j(this.oq, this.ae, this.tl, this.g, true);
        if (this.x == null) {
            this.x = new j();
            this.xt.j((ViewPager.r) this);
            this.xt.setAdapter(this.x);
        }
        int i2 = this.w;
        if (i2 < 0 || i2 >= this.j.size()) {
            this.w = 0;
        }
        if (this.ws) {
            i = this.w + 512;
        } else {
            i = this.w;
        }
        this.xt.j(i, true);
        if (!this.ws) {
            tl(i);
        }
        if (this.jy) {
            cw();
        }
    }

    public BaseSwiper j(boolean z) {
        this.jy = z;
        cw();
        return this;
    }

    public BaseSwiper j(int i) {
        this.r = i;
        cw();
        return this;
    }

    public BaseSwiper r(int i) {
        this.ae = i;
        j(this.oq, i, this.tl, this.g, true);
        return this;
    }

    public BaseSwiper j(float f) {
        this.qv = f;
        return this;
    }

    public void r() {
        removeCallbacks(this.l);
    }

    public void j(String str, int i, int i2, int i3, boolean z) {
        j jVar = this.x;
        if (jVar != null) {
            jVar.cw();
        }
        this.xt.setPageMargin(i);
        if (i2 > 0 || i3 > 0) {
            if (this.tj == 1) {
                this.xt.setPadding(0, i2 + i, 0, i3 + i);
            } else {
                this.xt.setPadding(i2 + i, 0, i3 + i, 0);
            }
            this.f.setClipChildren(false);
            this.xt.setClipChildren(false);
            this.xt.setClipToPadding(false);
        }
        if (this.tj == 1) {
            cw cwVar = new cw();
            cwVar.j(str);
            this.xt.j(true, (ViewPager.up) cwVar);
            this.xt.setOverScrollMode(2);
        } else if (TextUtils.equals(str, "linear")) {
            this.xt.j(false, (ViewPager.up) new com.bytedance.adsdk.ugeno.swiper.j.xt());
        } else if (TextUtils.equals(str, "cube")) {
            this.xt.j(false, (ViewPager.up) new com.bytedance.adsdk.ugeno.swiper.j.j());
        } else {
            this.xt.j(false, (ViewPager.up) null);
        }
        this.xt.setOffscreenPageLimit((int) this.qv);
    }

    public View j(int i, int i2) {
        if (this.j.size() == 0) {
            return new View(getContext());
        }
        View viewAe = ae(i2);
        FrameLayout frameLayout = new FrameLayout(getContext());
        if (viewAe instanceof ViewGroup) {
            frameLayout.setClipChildren(true);
        }
        if (ae()) {
            viewAe.setTag("two_items_tag");
        }
        if (viewAe.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewAe.getParent()).removeView(viewAe);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.addView(viewAe, layoutParams);
        frameLayout.addView(new View(getContext()), new FrameLayout.LayoutParams(-1, -1));
        if (ae()) {
            frameLayout.setTag(Integer.valueOf(i));
        }
        return frameLayout;
    }

    public BaseSwiper<T> j(T t) {
        if (t != null) {
            this.j.add(t);
            if (this.vl) {
                this.v.j();
            }
        }
        j jVar = this.x;
        if (jVar != null) {
            jVar.cw();
            this.v.j(this.w, this.xt.getCurrentItem());
        }
        return this;
    }

    @Override // com.bytedance.adsdk.ugeno.viewpager.ViewPager.r
    public void j(int i, float f, int i2) {
        if (this.ch != null) {
            xt.j(this.ws, i, this.j.size());
        }
        if (ae()) {
            j(i, findViewWithTag(Integer.valueOf(i)));
            if (f > 0.0f) {
                int i3 = i + 1;
                j(i3, findViewWithTag(Integer.valueOf(i3)));
            }
        }
    }

    private void j(int i, View view) {
        View viewFindViewWithTag;
        if ((view instanceof ViewGroup) && (viewFindViewWithTag = view.findViewWithTag("two_items_tag")) == null) {
            T t = this.j.get(xt.j(true, i, this.j.size()));
            if (t == null) {
                return;
            }
            if (t instanceof com.bytedance.adsdk.ugeno.xt.cw) {
                viewFindViewWithTag = ((com.bytedance.adsdk.ugeno.xt.cw) t).g();
            } else if (t instanceof View) {
                viewFindViewWithTag = (View) t;
            }
            if (viewFindViewWithTag == null) {
                return;
            }
            if (viewFindViewWithTag.getParent() instanceof ViewGroup) {
                ((ViewGroup) viewFindViewWithTag.getParent()).removeView(viewFindViewWithTag);
            }
            ((ViewGroup) view).addView(viewFindViewWithTag);
        }
    }
}
