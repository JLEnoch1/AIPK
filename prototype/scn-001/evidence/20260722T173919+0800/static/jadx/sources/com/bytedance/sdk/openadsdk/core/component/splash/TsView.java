package com.bytedance.sdk.openadsdk.core.component.splash;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.av;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.component.splash.countdown.TTCountdownViewForBtn;
import com.bytedance.sdk.openadsdk.core.component.splash.countdown.TTCountdownViewForCircle;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.k;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.zz;
import com.bytedance.sdk.openadsdk.core.v;
import com.google.android.material.badge.BadgeDrawable;

/* JADX INFO: loaded from: classes3.dex */
public class TsView extends FrameLayout {
    private NativeExpressView ae;
    private FrameLayout az;
    private ImageView cw;
    private TextView g;
    private final Context j;
    private j jy;
    private SplashClickBar m;
    private FrameLayout oq;
    private n qv;
    private FrameLayout r;
    private String tl;
    private TextView up;
    private boolean vl;
    private boolean ws;
    private com.bytedance.sdk.openadsdk.core.component.splash.countdown.r xt;

    public interface j {
        void g();

        void j(boolean z);

        void tl();
    }

    public TsView(Context context, String str, n nVar) {
        super(context);
        this.vl = false;
        this.ws = false;
        this.j = context;
        this.tl = str;
        this.qv = nVar;
        cw();
    }

    private void cw() {
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        try {
            View viewJ = j(this.j);
            if (viewJ == null) {
                return;
            }
            addView(viewJ);
            SplashClickBar splashClickBar = new SplashClickBar(getContext(), this.qv);
            this.m = splashClickBar;
            addView(splashClickBar);
            FrameLayout frameLayoutXt = xt(this.qv);
            this.oq = frameLayoutXt;
            if (frameLayoutXt != null) {
                addView(frameLayoutXt);
            }
        } catch (Throwable unused) {
        }
    }

    private View getCountDownLayout() {
        com.bytedance.sdk.openadsdk.core.component.splash.countdown.r rVar = this.xt;
        if (rVar == null) {
            return null;
        }
        return rVar.getView();
    }

    private void setComplianceBarLayout(n nVar) {
        k kVarVi;
        if (this.g == null || !cw(nVar) || (kVarVi = nVar.vi()) == null) {
            return;
        }
        int iJ = kVarVi.j();
        int iXt = kVarVi.xt();
        int iCw = kVarVi.cw();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = ed.cw(v.getContext(), 25.0f);
        layoutParams.rightMargin = ed.cw(v.getContext(), 25.0f);
        this.g.setPadding(20, 20, 20, 20);
        this.g.setHighlightColor(0);
        if (iJ == 2) {
            layoutParams.gravity = 80;
            if (r()) {
                layoutParams.bottomMargin = ed.cw(v.getContext(), iCw);
            } else {
                layoutParams.bottomMargin = ed.cw(v.getContext(), iXt);
            }
        } else {
            layoutParams.gravity = 48;
            if (r()) {
                layoutParams.topMargin = ed.cw(v.getContext(), iCw);
            } else {
                layoutParams.topMargin = ed.cw(v.getContext(), iXt);
            }
        }
        this.oq.setLayoutParams(layoutParams);
    }

    private boolean up() {
        n nVar = this.qv;
        return nVar != null && nVar.zw() == 2;
    }

    public com.bytedance.sdk.openadsdk.core.component.splash.countdown.r getCountDownView() {
        return this.xt;
    }

    public View getDislikeView() {
        return getCountDownLayout();
    }

    public FrameLayout getEasyPlayableLayout() {
        return this.az;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!up() && !this.ws) {
            ed.j(this, getCountDownLayout());
            ed.j(this, this.cw);
        }
        j jVar = this.jy;
        if (jVar != null) {
            jVar.tl();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j jVar = this.jy;
        if (jVar != null) {
            jVar.g();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.vl) {
            return;
        }
        SplashClickBar splashClickBar = this.m;
        if (splashClickBar != null) {
            splashClickBar.setBtnLayout(!r());
        }
        setComplianceBarLayout(this.qv);
        this.vl = true;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        j jVar = this.jy;
        if (jVar != null) {
            jVar.j(z);
        }
    }

    public void r(n nVar, Context context, String str) {
        if (nVar == null || context == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.rn.m.xt(nVar, context, str);
    }

    public void setAdlogoViewVisibility(int i) {
        ed.j((View) this.up, i);
    }

    public void setAttachedToWindowListener(j jVar) {
        this.jy = jVar;
    }

    public void setComplianceBarVisibility(int i) {
        if (i == 8) {
            ed.j((View) this.m, i);
        }
        ed.j((View) this.oq, i);
    }

    public void setCountDownTime(int i) {
        com.bytedance.sdk.openadsdk.core.component.splash.countdown.r rVar = this.xt;
        if (rVar != null) {
            rVar.setCountDownTime(i);
        }
    }

    public void setCountDownViewPosition(n nVar) {
        com.bytedance.sdk.openadsdk.core.component.splash.countdown.r rVar = this.xt;
        if (rVar == null || rVar.getView() == null || nVar == null) {
            return;
        }
        View view = this.xt.getView();
        zz zzVarPq = nVar.pq();
        if (zzVarPq == null) {
            return;
        }
        int iJ = zzVarPq.j();
        int iCw = ed.cw(this.j, zzVarPq.xt());
        int iCw2 = ed.cw(this.j, zzVarPq.cw());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (iJ == 1) {
            layoutParams.gravity = BadgeDrawable.TOP_START;
            layoutParams.leftMargin = iCw;
            layoutParams.topMargin = iCw2;
        } else if (iJ == 3) {
            layoutParams.gravity = BadgeDrawable.BOTTOM_START;
            layoutParams.leftMargin = iCw;
            layoutParams.bottomMargin = iCw2;
        } else if (iJ != 4) {
            layoutParams.gravity = BadgeDrawable.TOP_END;
            layoutParams.rightMargin = iCw;
            layoutParams.topMargin = iCw2;
        } else {
            layoutParams.gravity = BadgeDrawable.BOTTOM_END;
            layoutParams.rightMargin = iCw;
            layoutParams.bottomMargin = iCw2;
        }
        view.setLayoutParams(layoutParams);
    }

    public void setExpressView(NativeExpressView nativeExpressView) {
        if (nativeExpressView == null) {
            return;
        }
        this.ae = nativeExpressView;
        if (nativeExpressView.getParent() != null) {
            ((ViewGroup) this.ae.getParent()).removeView(this.ae);
        }
        this.r.addView(this.ae);
        setExpressViewVisibility(0);
    }

    void setExpressViewVisibility(int i) {
        ed.j((View) this.r, i);
    }

    public void setIsShowSuccess(boolean z) {
        this.ws = z;
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        av.j("不允许在Splash广告中注册OnClickListener");
    }

    final void setOnClickListenerInternal(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public final void setOnTouchListener(View.OnTouchListener onTouchListener) {
        av.j("不允许在Splash广告中注册OnTouchListener");
    }

    @SuppressLint({"ClickableViewAccessibility"})
    final void setOnTouchListenerInternal(View.OnTouchListener onTouchListener) {
        super.setOnTouchListener(onTouchListener);
    }

    public void setSkipIconVisibility(int i) {
        ed.j(getCountDownLayout(), i);
    }

    public final void setSkipListener(View.OnClickListener onClickListener) {
        com.bytedance.sdk.openadsdk.core.component.splash.countdown.r rVar = this.xt;
        if (rVar == null || rVar.getView() == null) {
            return;
        }
        this.xt.getView().setOnClickListener(onClickListener);
    }

    public void setSlideUpTouchListener(View.OnTouchListener onTouchListener) {
        setOnTouchListenerInternal(onTouchListener);
    }

    public void setVideoViewVisibility(int i) {
        ed.j((View) this.cw, i);
    }

    void setVideoVoiceVisibility(int i) {
        ed.j((View) this.cw, i);
    }

    public final void setVoiceViewImageDrawable(Drawable drawable) {
        ImageView imageView = this.cw;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    public final void setVoiceViewListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.cw;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }

    private View j(Context context) {
        if (context == null) {
            return null;
        }
        Resources resources = context.getResources();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(2114387588);
        this.r = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.r.setId(2114387587);
        this.r.setLayoutParams(layoutParams);
        frameLayout.addView(this.r);
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.az = frameLayout2;
        frameLayout.addView(frameLayout2);
        this.cw = new ImageView(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 30.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 30.0f, resources.getDisplayMetrics()));
        layoutParams2.gravity = BadgeDrawable.TOP_START;
        layoutParams2.topMargin = ed.cw(this.j, 16.0f);
        layoutParams2.leftMargin = ed.cw(this.j, 16.0f);
        this.cw.setId(2114387586);
        this.cw.setLayoutParams(layoutParams2);
        kt.j(this.j, "tt_splash_mute", this.cw);
        ed.j((View) this.cw, 8);
        frameLayout.addView(this.cw);
        this.xt = j(frameLayout, context);
        this.up = new TextView(context);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        this.up.setId(2114387584);
        this.up.setGravity(17);
        layoutParams3.gravity = BadgeDrawable.BOTTOM_START;
        layoutParams3.bottomMargin = ed.cw(this.j, 40.0f);
        layoutParams3.leftMargin = ed.cw(this.j, 20.0f);
        kt.j(this.j, "tt_ad_logo_new", this.up);
        this.up.setLayoutParams(layoutParams3);
        frameLayout.addView(this.up);
        return frameLayout;
    }

    public FrameLayout xt(final n nVar) {
        com.bytedance.sdk.openadsdk.core.tj.m mVarEt;
        k kVarVi;
        if (nVar == null || nVar.jl() != 4 || (mVarEt = nVar.et()) == null || (kVarVi = nVar.vi()) == null || kVarVi.j() == 0) {
            return null;
        }
        String strWs = mVarEt.ws();
        if (TextUtils.isEmpty(strWs)) {
            strWs = "暂无";
        }
        String strUp = mVarEt.up();
        if (TextUtils.isEmpty(strUp)) {
            strUp = "补充中，可于应用官网查看";
        }
        String strAe = mVarEt.ae();
        String str = TextUtils.isEmpty(strAe) ? "补充中，可于应用官网查看" : strAe;
        StringBuilder sb = new StringBuilder();
        sb.append("应用名：");
        sb.append(strWs);
        sb.append("；版本号：");
        sb.append(strUp);
        sb.append("；开发者：");
        sb.append(str);
        String strQv = mVarEt.qv();
        if (TextUtils.isEmpty(strQv)) {
            sb.append("；功能 | 权限 | 隐私  ");
        } else {
            sb.append("；功能 | 权限 | 隐私 | 备案  ");
        }
        SpannableString spannableString = new SpannableString(sb.toString());
        int iIndexOf = sb.indexOf("功能");
        int i = iIndexOf + 2;
        int iIndexOf2 = sb.indexOf("隐私");
        int i2 = iIndexOf2 + 2;
        int iIndexOf3 = sb.indexOf("权限");
        int i3 = iIndexOf3 + 2;
        if (!TextUtils.isEmpty(strQv)) {
            int iIndexOf4 = sb.indexOf("备案");
            spannableString.setSpan(new ClickableSpan() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.TsView.1
                @Override // android.text.style.ClickableSpan
                public void onClick(@NonNull View view) {
                    TsView tsView = TsView.this;
                    tsView.j(nVar, tsView.j, TsView.this.tl);
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(@NonNull TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    if (textPaint != null) {
                        textPaint.setColor(-1);
                    }
                }
            }, iIndexOf4, iIndexOf4 + 2, 34);
        }
        spannableString.setSpan(new ClickableSpan() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.TsView.2
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                TsView tsView = TsView.this;
                tsView.xt(nVar, tsView.j, TsView.this.tl);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                if (textPaint != null) {
                    textPaint.setColor(-1);
                }
            }
        }, iIndexOf, i, 34);
        spannableString.setSpan(new ClickableSpan() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.TsView.3
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                TsView tsView = TsView.this;
                tsView.r(nVar, tsView.j, TsView.this.tl);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                if (textPaint != null) {
                    textPaint.setColor(-1);
                }
            }
        }, iIndexOf2, i2, 34);
        spannableString.setSpan(new ClickableSpan() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.TsView.4
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                TsView tsView = TsView.this;
                tsView.cw(nVar, tsView.j, TsView.this.tl);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                if (textPaint != null) {
                    textPaint.setColor(-1);
                }
            }
        }, iIndexOf3, i3, 34);
        this.g = new TextView(this.j);
        this.oq = new FrameLayout(this.j);
        this.g.setMovementMethod(LinkMovementMethod.getInstance());
        this.g.setTextColor(-1);
        this.g.setTextSize(11.0f);
        this.g.setText(spannableString);
        this.oq.addView(this.g);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#66000000"));
        gradientDrawable.setCornerRadius(ed.cw(this.j, 6.0f));
        this.oq.setBackground(gradientDrawable);
        return this.oq;
    }

    private boolean r() {
        return getHeight() < ed.xt(v.getContext())[1];
    }

    private boolean cw(n nVar) {
        k kVarVi;
        return (nVar == null || nVar.jl() != 4 || nVar.et() == null || (kVarVi = nVar.vi()) == null || kVarVi.j() == 0) ? false : true;
    }

    public void cw(n nVar, Context context, String str) {
        if (nVar == null || context == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.rn.m.cw(nVar, context, str);
    }

    public void j(n nVar) {
        SplashClickBar splashClickBar = this.m;
        if (splashClickBar == null) {
            return;
        }
        try {
            splashClickBar.j(nVar);
            ed.j(this.up, nVar);
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    public void j(int i, com.bytedance.sdk.openadsdk.core.xt.j jVar) {
        SplashClickBar splashClickBar = this.m;
        if (splashClickBar != null) {
            splashClickBar.j(jVar);
        }
        if (i == 1) {
            jVar.j(this);
            setOnClickListenerInternal(jVar);
            setOnTouchListenerInternal(jVar);
        }
    }

    public void xt(n nVar, Context context, String str) {
        if (nVar == null || context == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.rn.m.j(context, nVar, str);
    }

    public void xt() {
        TextView textView = this.up;
        if (textView != null) {
            textView.setVisibility(8);
        }
        com.bytedance.sdk.openadsdk.core.component.splash.countdown.r rVar = this.xt;
        if (rVar == null || rVar.getView() == null) {
            return;
        }
        this.xt.j(true);
        this.xt.getView().setVisibility(8);
    }

    public void j(n nVar, Context context, String str) {
        if (nVar == null || context == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.rn.m.j(nVar, context, str);
    }

    public void j() {
        TextView textView = this.up;
        if (textView != null) {
            kt.j(this.j, "tt_ad_logo_backup", textView);
        }
    }

    public com.bytedance.sdk.openadsdk.core.component.splash.countdown.r j(FrameLayout frameLayout, Context context) {
        com.bytedance.sdk.openadsdk.core.component.splash.countdown.r tTCountdownViewForBtn;
        FrameLayout.LayoutParams layoutParams;
        Resources resources = context.getResources();
        n nVar = this.qv;
        zz zzVarPq = nVar == null ? null : nVar.pq();
        if ((zzVarPq == null ? 1 : zzVarPq.r()) == 1) {
            tTCountdownViewForBtn = new TTCountdownViewForCircle(context);
            layoutParams = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 40.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 40.0f, resources.getDisplayMetrics()));
        } else {
            tTCountdownViewForBtn = new TTCountdownViewForBtn(context);
            layoutParams = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 76.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 26.0f, resources.getDisplayMetrics()));
        }
        if (tTCountdownViewForBtn.getView() != null) {
            tTCountdownViewForBtn.getView().setId(2114387585);
            layoutParams.gravity = BadgeDrawable.TOP_END;
            layoutParams.topMargin = ed.cw(this.j, 16.0f);
            layoutParams.rightMargin = ed.cw(this.j, 16.0f);
            tTCountdownViewForBtn.getView().setLayoutParams(layoutParams);
            frameLayout.addView(tTCountdownViewForBtn.getView());
        }
        return tTCountdownViewForBtn;
    }
}
