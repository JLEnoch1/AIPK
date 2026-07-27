package com.mob.tools.gui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes4.dex */
public class PullToRequestView extends RelativeLayout {
    private static final int FAULT_TOLERANCE_RANGE = 10;
    private static final long MIN_REF_TIME = 1000;
    private PullToRequestAdatper adapter;
    private View bodyView;
    private float downY;
    private int footerHeight;
    private View footerView;
    private int headerHeight;
    private View headerView;
    private long pullTime;
    private boolean pullingDownLock;
    private boolean pullingUpLock;
    private int state;
    private Runnable stopAct;
    private int top;

    public PullToRequestView(Context context) {
        super(context);
        init();
    }

    private boolean canPullDown() {
        return !this.pullingDownLock && this.adapter.isPullDownReady() && this.state == 0;
    }

    private boolean canPullUp() {
        return !this.pullingUpLock && this.adapter.isPullUpReady() && this.state == 0;
    }

    private MotionEvent getCancelEvent(MotionEvent motionEvent) {
        return MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), 3, motionEvent.getX(), motionEvent.getY(), motionEvent.getMetaState());
    }

    private void init() {
        this.stopAct = new Runnable() { // from class: com.mob.tools.gui.PullToRequestView.1
            @Override // java.lang.Runnable
            public void run() {
                PullToRequestView.this.reversePulling();
            }
        };
    }

    private void performRequestNext() {
        this.pullTime = System.currentTimeMillis();
        this.state = -1;
        PullToRequestAdatper pullToRequestAdatper = this.adapter;
        if (pullToRequestAdatper != null) {
            pullToRequestAdatper.onRequestNext();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reversePulling() {
        this.top = 0;
        scrollTo(0, 0);
        this.state = 0;
        PullToRequestAdatper pullToRequestAdatper = this.adapter;
        if (pullToRequestAdatper != null) {
            pullToRequestAdatper.onReversed();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x011c  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        int i4;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.downY = motionEvent.getY();
        } else if (action == 1) {
            int i5 = this.state;
            if (i5 == -1) {
                int i6 = -this.footerHeight;
                this.top = i6;
                scrollTo(0, -i6);
            } else if (i5 == 0) {
                int i7 = this.top;
                int i8 = this.headerHeight;
                if (i7 > i8) {
                    this.top = i8;
                    scrollTo(0, -i8);
                    PullToRequestAdatper pullToRequestAdatper = this.adapter;
                    if (pullToRequestAdatper != null) {
                        pullToRequestAdatper.onPullDown(100);
                    }
                    performFresh();
                    motionEvent = getCancelEvent(motionEvent);
                } else {
                    int i9 = this.footerHeight;
                    if (i7 < (-i9)) {
                        int i10 = -i9;
                        this.top = i10;
                        scrollTo(0, -i10);
                        PullToRequestAdatper pullToRequestAdatper2 = this.adapter;
                        if (pullToRequestAdatper2 != null) {
                            pullToRequestAdatper2.onPullUp(100);
                        }
                        performRequestNext();
                        motionEvent = getCancelEvent(motionEvent);
                    } else if (i7 != 0) {
                        scrollTo(0, 0);
                        PullToRequestAdatper pullToRequestAdatper3 = this.adapter;
                        if (pullToRequestAdatper3 != null) {
                            if (this.top > 0) {
                                pullToRequestAdatper3.onPullDown(0);
                            } else {
                                pullToRequestAdatper3.onPullUp(0);
                            }
                        }
                        this.top = 0;
                    }
                }
            } else if (i5 == 1) {
                int i11 = this.headerHeight;
                this.top = i11;
                scrollTo(0, -i11);
            }
        } else if (action == 2) {
            float y = motionEvent.getY();
            int i12 = this.state;
            if (i12 == -1) {
                int i13 = (int) (this.top + ((y - this.downY) / 2.0f));
                this.top = i13;
                if (i13 > 0) {
                    this.top = 0;
                }
                scrollTo(0, -this.top);
                motionEvent = getCancelEvent(motionEvent);
            } else if (i12 != 1) {
                int i14 = this.top;
                if (i14 > 0) {
                    int i15 = (int) (i14 + ((y - this.downY) / 2.0f));
                    this.top = i15;
                    if (i15 < 0) {
                        this.top = 0;
                    }
                    scrollTo(0, -this.top);
                    PullToRequestAdatper pullToRequestAdatper4 = this.adapter;
                    if (pullToRequestAdatper4 != null && (i4 = this.headerHeight) != 0) {
                        pullToRequestAdatper4.onPullDown((this.top * 100) / i4);
                    }
                    motionEvent = getCancelEvent(motionEvent);
                } else if (i14 < 0) {
                    int i16 = (int) (i14 + ((y - this.downY) / 2.0f));
                    this.top = i16;
                    if (i16 > 0) {
                        this.top = 0;
                    }
                    scrollTo(0, -this.top);
                    PullToRequestAdatper pullToRequestAdatper5 = this.adapter;
                    if (pullToRequestAdatper5 != null && (i3 = this.footerHeight) != 0) {
                        pullToRequestAdatper5.onPullUp(((-this.top) * 100) / i3);
                    }
                    motionEvent = getCancelEvent(motionEvent);
                } else {
                    float f = this.downY;
                    if (y - f > 10.0f) {
                        if (canPullDown()) {
                            int i17 = (int) (this.top + ((y - this.downY) / 2.0f));
                            this.top = i17;
                            scrollTo(0, -i17);
                            PullToRequestAdatper pullToRequestAdatper6 = this.adapter;
                            if (pullToRequestAdatper6 != null && (i2 = this.headerHeight) != 0) {
                                pullToRequestAdatper6.onPullUp(((-this.top) * 100) / i2);
                            }
                            motionEvent = getCancelEvent(motionEvent);
                        }
                    } else if (f - y > 10.0f && canPullUp()) {
                        int i18 = (int) (this.top + ((y - this.downY) / 2.0f));
                        this.top = i18;
                        scrollTo(0, -i18);
                        PullToRequestAdatper pullToRequestAdatper7 = this.adapter;
                        if (pullToRequestAdatper7 != null && (i = this.footerHeight) != 0) {
                            pullToRequestAdatper7.onPullUp(((-this.top) * 100) / i);
                        }
                        motionEvent = getCancelEvent(motionEvent);
                    }
                }
            } else {
                int i19 = (int) (this.top + ((y - this.downY) / 2.0f));
                this.top = i19;
                if (i19 < 0) {
                    this.top = 0;
                }
                scrollTo(0, -this.top);
                motionEvent = getCancelEvent(motionEvent);
            }
            this.downY = y;
        } else if (action == 3) {
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void lockPullingDown() {
        this.pullingDownLock = true;
    }

    public void lockPullingUp() {
        this.pullingUpLock = true;
    }

    protected void performFresh() {
        this.pullTime = System.currentTimeMillis();
        this.state = 1;
        PullToRequestAdatper pullToRequestAdatper = this.adapter;
        if (pullToRequestAdatper != null) {
            pullToRequestAdatper.onRefresh();
        }
    }

    public void performPullingDown(boolean z) {
        int i = this.headerHeight;
        this.top = i;
        scrollTo(0, -i);
        if (z) {
            performFresh();
        }
    }

    public void performPullingUp(boolean z) {
        int i = -this.footerHeight;
        this.top = i;
        scrollTo(0, -i);
        if (z) {
            performRequestNext();
        }
    }

    public void releasePullingDownLock() {
        this.pullingDownLock = false;
    }

    public void releasePullingUpLock() {
        this.pullingUpLock = false;
    }

    public void setAdapter(PullToRequestAdatper pullToRequestAdatper) {
        this.adapter = pullToRequestAdatper;
        removeAllViews();
        this.bodyView = (View) pullToRequestAdatper.getBodyView();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(9);
        layoutParams.addRule(11);
        layoutParams.addRule(10);
        addView(this.bodyView, layoutParams);
        View headerView = pullToRequestAdatper.getHeaderView();
        this.headerView = headerView;
        headerView.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.headerView.measure(0, 0);
        this.headerHeight = this.headerView.getMeasuredHeight();
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, this.headerHeight);
        layoutParams2.addRule(9);
        layoutParams2.addRule(11);
        layoutParams2.addRule(10);
        layoutParams2.topMargin = -this.headerHeight;
        addView(this.headerView, layoutParams2);
        View footerView = pullToRequestAdatper.getFooterView();
        this.footerView = footerView;
        footerView.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.footerView.measure(0, 0);
        this.footerHeight = this.footerView.getMeasuredHeight();
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, this.headerHeight);
        layoutParams3.addRule(9);
        layoutParams3.addRule(11);
        layoutParams3.addRule(12);
        layoutParams3.bottomMargin = -this.headerHeight;
        addView(this.footerView, layoutParams3);
    }

    public void stopPulling() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.pullTime;
        if (jCurrentTimeMillis < 1000) {
            postDelayed(this.stopAct, 1000 - jCurrentTimeMillis);
        } else {
            post(this.stopAct);
        }
    }

    public PullToRequestView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public PullToRequestView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }
}
