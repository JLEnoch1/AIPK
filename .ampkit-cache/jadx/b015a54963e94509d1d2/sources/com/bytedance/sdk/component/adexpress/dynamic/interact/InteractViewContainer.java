package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.CircleLongPressView;
import com.bytedance.sdk.component.adexpress.widget.ClickSlideUpShakeView;
import com.bytedance.sdk.component.adexpress.widget.RippleView;
import com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView;
import com.bytedance.sdk.component.adexpress.widget.WriggleGuideAnimationView;
import com.qq.e.comm.managers.setting.GlobalSetting;
import com.umeng.analytics.pro.ei;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes2.dex */
public class InteractViewContainer extends FrameLayout implements tl {
    private RippleView ae;
    private com.bytedance.sdk.component.adexpress.dynamic.cw.ae cw;
    private int g;
    private Context j;
    private String m;
    private boolean oq;
    private com.bytedance.sdk.component.adexpress.dynamic.cw.oq qv;
    private View r;
    private View.OnTouchListener tl;
    private ae up;
    private com.bytedance.sdk.component.adexpress.xt.jy vl;
    private DynamicBaseWidget xt;

    public InteractViewContainer(Context context, DynamicBaseWidget dynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.cw.ae aeVar) {
        super(context);
        this.j = context;
        this.xt = dynamicBaseWidget;
        this.cw = aeVar;
        ae();
    }

    private void ae() {
        setBackgroundColor(0);
        setClipChildren(false);
        setClipToPadding(false);
        this.m = this.cw.nd();
        this.g = this.cw.hh();
        this.oq = this.cw.sm();
        ae aeVarJ = g.j(this.j, this.xt, this.cw, this.qv, this.vl);
        this.up = aeVarJ;
        if (aeVarJ != null) {
            this.r = aeVarJ.cw();
            if (this.cw.rh()) {
                setBackgroundColor(Color.parseColor("#50000000"));
            }
            if (TextUtils.equals(this.m, GlobalSetting.NATIVE_UNIFIED_AD)) {
                if (!this.cw.xq() || TextUtils.isEmpty(this.cw.k())) {
                    this.ae = new RippleView(this.j, Color.parseColor("#99000000"));
                } else {
                    this.ae = new RippleView(this.j, com.bytedance.sdk.component.adexpress.dynamic.cw.ae.j(this.cw.k()));
                }
                FrameLayout frameLayout = new FrameLayout(this.j);
                frameLayout.addView(this.ae, new FrameLayout.LayoutParams(-1, -1));
                frameLayout.setClipChildren(true);
                addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.interact.InteractViewContainer.1
                    @Override // java.lang.Runnable
                    public void run() {
                        InteractViewContainer.this.ae.xt();
                    }
                });
            }
            if (j(this.m) && com.bytedance.sdk.component.adexpress.r.j()) {
                int color = Color.parseColor("#99000000");
                if (this.cw.xq() && !TextUtils.isEmpty(this.cw.k())) {
                    try {
                        color = com.bytedance.sdk.component.adexpress.dynamic.cw.ae.j(this.cw.k());
                    } catch (Exception unused) {
                    }
                }
                View view = new View(this.j);
                view.setBackgroundColor(color);
                addView(view, new FrameLayout.LayoutParams(-1, -1));
            }
            addView(this.up.cw());
            j(this.up.cw());
            setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.tl != null) {
            setOnClickListener((View.OnClickListener) this.xt.getDynamicClickListener());
            performClick();
            if (this.cw.xp()) {
                return;
            }
            setVisibility(8);
        }
    }

    private boolean tl() {
        return (this.cw.sm() || TextUtils.equals("9", this.m) || TextUtils.equals("16", this.m) || TextUtils.equals("17", this.m) || TextUtils.equals("18", this.m) || TextUtils.equals("20", this.m) || TextUtils.equals("29", this.m) || TextUtils.equals(AgooConstants.ACK_REMOVE_PACKAGE, this.m)) ? false : true;
    }

    public void cw() {
        ae aeVar = this.up;
        if (aeVar != null) {
            aeVar.j();
        }
    }

    public void m() {
        if (this.r != null && TextUtils.equals(this.m, "2")) {
            View view = this.r;
            if (view instanceof CircleLongPressView) {
                ((CircleLongPressView) view).r();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            ae aeVar = this.up;
            if (aeVar != null) {
                aeVar.xt();
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.cw(e.getMessage());
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.tl instanceof com.bytedance.sdk.component.adexpress.dynamic.interact.j.cw) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void r() {
        ae aeVar = this.up;
        if (aeVar != null) {
            aeVar.xt();
        }
    }

    public void up() {
        if (this.r != null && TextUtils.equals(this.m, "2")) {
            View view = this.r;
            if (view instanceof CircleLongPressView) {
                ((CircleLongPressView) view).cw();
            }
        }
    }

    private boolean j(String str) {
        return TextUtils.equals(str, AgooConstants.REPORT_NOT_ENCRYPT) || TextUtils.equals(str, AgooConstants.REPORT_DUPLICATE_FAIL) || TextUtils.equals(str, "25") || TextUtils.equals(str, AgooConstants.REPORT_ENCRYPT_FAIL) || TextUtils.equals(str, "1");
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.tl
    public void xt() {
        if (tl()) {
            setOnClickListener((View.OnClickListener) this.xt.getDynamicClickListener());
            performClick();
            if (this.cw.xp()) {
                return;
            }
            setVisibility(8);
        }
    }

    public InteractViewContainer(Context context, DynamicBaseWidget dynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.cw.ae aeVar, com.bytedance.sdk.component.adexpress.dynamic.cw.oq oqVar, com.bytedance.sdk.component.adexpress.xt.jy jyVar) {
        super(context);
        this.j = context;
        this.xt = dynamicBaseWidget;
        this.cw = aeVar;
        this.qv = oqVar;
        this.vl = jyVar;
        ae();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void j(ViewGroup viewGroup) {
        if (this.r == null) {
            return;
        }
        String str = this.m;
        str.hashCode();
        byte b2 = -1;
        switch (str.hashCode()) {
            case 48:
                if (str.equals("0")) {
                    b2 = 0;
                }
                break;
            case 49:
                if (str.equals("1")) {
                    b2 = 1;
                }
                break;
            case 50:
                if (str.equals("2")) {
                    b2 = 2;
                }
                break;
            case 53:
                if (str.equals("5")) {
                    b2 = 3;
                }
                break;
            case 54:
                if (str.equals(GlobalSetting.NATIVE_UNIFIED_AD)) {
                    b2 = 4;
                }
                break;
            case 55:
                if (str.equals(GlobalSetting.UNIFIED_BANNER_AD)) {
                    b2 = 5;
                }
                break;
            case 56:
                if (str.equals("8")) {
                    b2 = 6;
                }
                break;
            case 57:
                if (str.equals("9")) {
                    b2 = 7;
                }
                break;
            case 1567:
                if (str.equals(AgooConstants.ACK_REMOVE_PACKAGE)) {
                    b2 = 8;
                }
                break;
            case 1568:
                if (str.equals(AgooConstants.ACK_BODY_NULL)) {
                    b2 = 9;
                }
                break;
            case 1569:
                if (str.equals(AgooConstants.ACK_PACK_NULL)) {
                    b2 = 10;
                }
                break;
            case 1570:
                if (str.equals(AgooConstants.ACK_FLAG_NULL)) {
                    b2 = 11;
                }
                break;
            case 1571:
                if (str.equals(AgooConstants.ACK_PACK_NOBIND)) {
                    b2 = 12;
                }
                break;
            case 1573:
                if (str.equals("16")) {
                    b2 = ei.k;
                }
                break;
            case 1574:
                if (str.equals("17")) {
                    b2 = ei.l;
                }
                break;
            case 1575:
                if (str.equals("18")) {
                    b2 = ei.m;
                }
                break;
            case 1598:
                if (str.equals("20")) {
                    b2 = 16;
                }
                break;
            case 1600:
                if (str.equals(AgooConstants.REPORT_ENCRYPT_FAIL)) {
                    b2 = 17;
                }
                break;
            case 1601:
                if (str.equals(AgooConstants.REPORT_DUPLICATE_FAIL)) {
                    b2 = 18;
                }
                break;
            case 1602:
                if (str.equals(AgooConstants.REPORT_NOT_ENCRYPT)) {
                    b2 = 19;
                }
                break;
            case 1603:
                if (str.equals("25")) {
                    b2 = 20;
                }
                break;
            case 1607:
                if (str.equals("29")) {
                    b2 = 21;
                }
                break;
        }
        switch (b2) {
            case 0:
                this.tl = new com.bytedance.sdk.component.adexpress.dynamic.interact.j.up(this, this.g);
                setBackgroundColor(Color.parseColor("#80000000"));
                break;
            case 1:
            case 4:
                if (!this.cw.xq() || TextUtils.isEmpty(this.cw.k())) {
                    setBackgroundColor(Color.parseColor("#80000000"));
                }
                this.tl = new com.bytedance.sdk.component.adexpress.dynamic.interact.j.m(this);
                break;
            case 2:
            case 5:
                setBackgroundColor(Color.parseColor("#80000000"));
                this.tl = new com.bytedance.sdk.component.adexpress.dynamic.interact.j.xt(this, this);
                break;
            case 3:
                if (this.cw.xq() && !TextUtils.isEmpty(this.cw.k())) {
                    setBackgroundColor(com.bytedance.sdk.component.adexpress.dynamic.cw.ae.j(this.cw.k()));
                } else {
                    setBackgroundColor(Color.parseColor("#80000000"));
                }
                this.tl = new com.bytedance.sdk.component.adexpress.dynamic.interact.j.cw(this);
                this.r.setTag(2);
                break;
            case 6:
            case 9:
                this.xt.setClipChildren(false);
                this.xt.setClipChildren(false);
                ViewGroup viewGroup2 = (ViewGroup) this.xt.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.setClipChildren(false);
                    viewGroup2.setClipToPadding(false);
                }
                this.tl = new com.bytedance.sdk.component.adexpress.dynamic.interact.j.m(this);
                break;
            case 7:
            case 14:
                this.r.setTag(2);
                break;
            case 8:
                this.tl = new com.bytedance.sdk.component.adexpress.dynamic.interact.j.r(this, this.g, this.oq);
                break;
            case 10:
                this.tl = new com.bytedance.sdk.component.adexpress.dynamic.interact.j.cw(this);
                this.r.setTag(2);
                break;
            case 11:
            case 19:
                if (this.m.equals(AgooConstants.REPORT_NOT_ENCRYPT) && com.bytedance.sdk.component.adexpress.r.j()) {
                    this.xt.setClipChildren(false);
                    this.tl = new com.bytedance.sdk.component.adexpress.dynamic.interact.j.m(this);
                } else {
                    this.tl = new com.bytedance.sdk.component.adexpress.dynamic.interact.j.up(this, this.g);
                }
                break;
            case 12:
                this.tl = new com.bytedance.sdk.component.adexpress.dynamic.interact.j.xt(this, this);
                break;
            case 13:
                View view = this.r;
                if (view != null && (view instanceof ShakeAnimationView) && ((ShakeAnimationView) view).getShakeLayout() != null) {
                    ((ShakeAnimationView) this.r).getShakeLayout().setTag(2);
                }
                this.r.setTag(2);
                break;
            case 15:
                View view2 = this.r;
                if (view2 != null && (view2 instanceof WriggleGuideAnimationView) && ((WriggleGuideAnimationView) view2).getWriggleLayout() != null) {
                    ((WriggleGuideAnimationView) this.r).getWriggleLayout().setTag(2);
                }
                this.r.setTag(2);
                break;
            case 16:
                this.tl = new com.bytedance.sdk.component.adexpress.dynamic.interact.j.j(this, this.g, viewGroup);
                break;
            case 17:
                if (com.bytedance.sdk.component.adexpress.r.j()) {
                    this.tl = new com.bytedance.sdk.component.adexpress.dynamic.interact.j.tl(this, this.oq);
                } else {
                    this.tl = new com.bytedance.sdk.component.adexpress.dynamic.interact.j.ae(this, this.g, viewGroup);
                }
                break;
            case 18:
                if (com.bytedance.sdk.component.adexpress.r.j()) {
                    this.tl = new com.bytedance.sdk.component.adexpress.dynamic.interact.j.m(this);
                }
                break;
            case 20:
                if (com.bytedance.sdk.component.adexpress.r.j()) {
                    this.tl = new com.bytedance.sdk.component.adexpress.dynamic.interact.j.tl(this, this.oq);
                }
                break;
            case 21:
                View view3 = this.r;
                if (view3 != null && (view3 instanceof ClickSlideUpShakeView) && ((ClickSlideUpShakeView) view3).getShakeView() != null) {
                    ((ClickSlideUpShakeView) this.r).getShakeView().setTag(2);
                }
                this.tl = new com.bytedance.sdk.component.adexpress.dynamic.interact.j.up(this, this.g);
                break;
        }
        View.OnTouchListener onTouchListener = this.tl;
        if (onTouchListener != null) {
            setOnTouchListener(onTouchListener);
        }
        if (tl()) {
            this.r.setTag(2);
            setOnClickListener((View.OnClickListener) this.xt.getDynamicClickListener());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.tl
    public void j() {
        if (TextUtils.equals(this.m, GlobalSetting.NATIVE_UNIFIED_AD)) {
            RippleView rippleView = this.ae;
            if (rippleView != null) {
                rippleView.cw();
                postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.interact.InteractViewContainer.2
                    @Override // java.lang.Runnable
                    public void run() {
                        InteractViewContainer.this.g();
                    }
                }, 300L);
                return;
            }
            return;
        }
        if (TextUtils.equals(this.m, "20")) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.interact.InteractViewContainer.3
                @Override // java.lang.Runnable
                public void run() {
                    InteractViewContainer.this.g();
                }
            }, 400L);
        } else {
            g();
        }
    }
}
