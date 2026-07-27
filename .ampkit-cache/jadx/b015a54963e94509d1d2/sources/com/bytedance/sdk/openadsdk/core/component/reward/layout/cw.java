package com.bytedance.sdk.openadsdk.core.component.reward.layout;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.h;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.widget.vl;
import com.bytedance.sdk.openadsdk.widget.TTRatingBar;
import com.bytedance.sdk.openadsdk.widget.TTRoundRectImageView;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends xt {
    private TextView av;
    private TTRoundRectImageView az;
    private TextView i;
    protected int jy;
    private FrameLayout kt;
    private TTRatingBar mi;
    private FrameLayout tj;
    private TextView w;
    protected final AtomicBoolean ws;

    public cw(TTBaseVideoActivity tTBaseVideoActivity, n nVar, boolean z) {
        super(tTBaseVideoActivity, nVar, z);
        this.jy = 0;
        this.ws = new AtomicBoolean(false);
    }

    private void ae() {
        if (this.cw.kc() == 3) {
            int[] iArr = {Color.parseColor("#0070FF")};
            vl.j((LinearLayout) this.xt.findViewById(2114387904), new vl.j().j(iArr[0]).xt(Color.parseColor("#80000000")).j(iArr).cw(ed.cw(this.xt, 17.0f)).r(0).up(ed.cw(this.xt, 3.0f)));
        }
    }

    private void cw() {
        if (this.az != null) {
            h hVarIg = this.cw.ig();
            if (hVarIg == null || TextUtils.isEmpty(hVarIg.j())) {
                kt.j((Context) this.xt, "tt_ad_logo_small", (ImageView) this.az);
            } else {
                com.bytedance.sdk.openadsdk.g.xt.j(hVarIg).j(this.az);
            }
        }
        if (this.av != null) {
            if (this.r != 1 || this.cw.by() == null || TextUtils.isEmpty(this.cw.by().cw())) {
                this.av.setText(this.cw.hw());
            } else {
                this.av.setText(this.cw.by().cw());
            }
        }
    }

    private void m() {
        if (this.r == 1) {
            TextView textView = this.av;
            if (textView != null) {
                textView.setMaxWidth(ed.cw(this.xt, 153.0f));
            }
        } else {
            TextView textView2 = this.av;
            if (textView2 != null) {
                textView2.setMaxWidth(ed.cw(this.xt, 404.0f));
            }
        }
        if (this.m) {
            return;
        }
        ed.j((View) this.tl, 0);
    }

    private void r() {
        String strValueOf;
        if (this.i == null) {
            return;
        }
        int iM = this.cw.by() != null ? this.cw.by().m() : 6870;
        if (iM > 10000) {
            strValueOf = (iM / 10000) + "万";
        } else {
            strValueOf = String.valueOf(iM);
        }
        this.i.setText(String.format("%1$s个评分", strValueOf));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String tl() {
        boolean z;
        boolean zEquals;
        String strJ = uf.j(this.xt);
        if (strJ == null) {
            strJ = "";
        }
        try {
            if (strJ.equals(Locale.CHINESE.getLanguage()) || strJ.equals(Locale.CHINA.getLanguage())) {
                z = true;
                try {
                    zEquals = strJ.equals(Locale.ENGLISH.getLanguage());
                } catch (Throwable unused) {
                    zEquals = false;
                }
            } else {
                if (!strJ.equals(Locale.TRADITIONAL_CHINESE.getLanguage())) {
                    z = false;
                }
                zEquals = strJ.equals(Locale.ENGLISH.getLanguage());
            }
        } catch (Throwable unused2) {
            z = true;
        }
        String strSf = "下载";
        if (!z && zEquals) {
            strSf = "Install";
        }
        n nVar = this.cw;
        if (nVar == null) {
            return strSf;
        }
        if (!TextUtils.isEmpty(nVar.sf())) {
            strSf = this.cw.sf();
            if (strSf != null) {
                if (!uf.ae(strSf) || strSf.length() <= 2) {
                    if (!uf.ae(strSf) && strSf.length() > 7) {
                        if (z) {
                            strSf = j(true);
                        } else if (zEquals) {
                            strSf = j(false);
                        }
                    }
                } else if (z) {
                    strSf = j(true);
                } else if (zEquals) {
                    strSf = j(false);
                }
            }
        } else if (this.cw.jl() != 4) {
            if (z) {
                strSf = "查看";
            } else if (zEquals) {
                strSf = "View";
            }
        }
        if (zEquals && !uf.ae(strSf)) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.w.getLayoutParams();
            layoutParams.bottomMargin = ed.cw(this.xt, 4.0f);
            this.w.setLayoutParams(layoutParams);
        }
        return strSf;
    }

    private void up() {
        TextView textView = this.w;
        if (textView != null) {
            textView.setText(this.cw.kc() == 3 ? tl() : xt());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.layout.xt
    public void j() {
        FrameLayout frameLayout;
        super.j();
        this.tl = (RelativeLayout) this.xt.findViewById(2114387655);
        this.az = (TTRoundRectImageView) this.xt.findViewById(2114387799);
        this.av = (TextView) this.xt.findViewById(2114387881);
        this.i = (TextView) this.xt.findViewById(2114387636);
        this.w = (TextView) this.xt.findViewById(2114387836);
        TTRatingBar tTRatingBar = (TTRatingBar) this.xt.findViewById(2114387615);
        this.mi = tTRatingBar;
        if (tTRatingBar != null) {
            tTRatingBar.setStarEmptyNum(1);
            this.mi.setStarFillNum(4);
            this.mi.setStarImageWidth(ed.cw(this.xt, 15.0f));
            this.mi.setStarImageHeight(ed.cw(this.xt, 14.0f));
            this.mi.setStarImagePadding(ed.cw(this.xt, 4.0f));
            this.mi.j();
        }
        this.oq = (TextView) this.xt.findViewById(2114387664);
        this.g = (FrameLayout) this.xt.findViewById(2114387648);
        this.kt = (FrameLayout) this.xt.findViewById(2114387964);
        this.tj = (FrameLayout) this.xt.findViewById(2114387931);
        ed.j(this.oq, this.cw);
        try {
            if (this.r == 2 && this.cw.kc() == 1 && (this.w.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.w.getLayoutParams();
                layoutParams.height = ed.cw(this.xt, 55.0f);
                layoutParams.topMargin = ed.cw(this.xt, 20.0f);
                this.w.setLayoutParams(layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.tl.getLayoutParams();
                layoutParams2.bottomMargin = ed.cw(this.xt, 12.0f);
                this.tl.setLayoutParams(layoutParams2);
            }
        } catch (Throwable unused) {
        }
        if (this.cw.kc() == 1 && (frameLayout = this.g) != null && (frameLayout.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.g.getLayoutParams();
            int iR = ed.r((Context) this.xt);
            layoutParams3.width = iR;
            int i = (iR * 9) / 16;
            layoutParams3.height = i;
            this.g.setLayoutParams(layoutParams3);
            this.jy = (ed.up((Context) this.xt) - i) / 2;
        }
        cw();
        r();
        up();
        m();
        ae();
        qv();
    }

    protected String xt() {
        n nVar = this.cw;
        return nVar == null ? "立即下载" : TextUtils.isEmpty(nVar.sf()) ? this.cw.jl() != 4 ? "查看详情" : "立即下载" : this.cw.sf();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.layout.xt
    public void xt(int i) {
        int i2;
        if (this.tl == null || (i2 = this.vl) == -1 || i != i2 || this.ws.getAndSet(true)) {
            return;
        }
        ed.j((View) this.tl, 0);
        Keyframe keyframeOfFloat = Keyframe.ofFloat(0.0f, 0.0f);
        Keyframe keyframeOfFloat2 = Keyframe.ofFloat(0.65f, 1.0f);
        Keyframe keyframeOfFloat3 = Keyframe.ofFloat(0.765f, 0.9f);
        Keyframe keyframeOfFloat4 = Keyframe.ofFloat(0.88f, 1.0f);
        Keyframe keyframeOfFloat5 = Keyframe.ofFloat(0.95f, 0.95f);
        Keyframe keyframeOfFloat6 = Keyframe.ofFloat(1.0f, 1.0f);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.tl, PropertyValuesHolder.ofKeyframe("scaleX", keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4, keyframeOfFloat5, keyframeOfFloat6), PropertyValuesHolder.ofKeyframe("scaleY", keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4, keyframeOfFloat5, keyframeOfFloat6));
        objectAnimatorOfPropertyValuesHolder.setDuration(1000L);
        objectAnimatorOfPropertyValuesHolder.start();
    }

    private String j(boolean z) {
        n nVar = this.cw;
        if (nVar == null) {
            return null;
        }
        return z ? nVar.jl() == 4 ? "下载" : "查看" : nVar.jl() == 4 ? "Install" : "View";
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.layout.xt
    public void j(com.bytedance.sdk.openadsdk.core.xt.xt xtVar, com.bytedance.sdk.openadsdk.core.xt.xt xtVar2) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        n nVar = this.cw;
        if (nVar != null && nVar.aq() != null) {
            if (this.cw.aq().up) {
                ed.j((View) this.w, (View.OnClickListener) xtVar, (String) null);
                ed.j((View) this.w, (View.OnTouchListener) xtVar, (String) null);
            } else {
                ed.j((View) this.w, (View.OnClickListener) xtVar2, (String) null);
                ed.j((View) this.w, (View.OnTouchListener) xtVar2, (String) null);
            }
            if (this.cw.kc() == 1) {
                if (this.cw.aq().j) {
                    j((View.OnTouchListener) xtVar);
                    j((View.OnClickListener) xtVar);
                } else {
                    j((View.OnTouchListener) xtVar2);
                    j((View.OnClickListener) xtVar2);
                }
            } else if (this.cw.aq().cw) {
                ed.j((View) this.tl, (View.OnClickListener) xtVar, "TTBaseVideoActivity#mRlDownloadBar");
                ed.j((View) this.tl, (View.OnTouchListener) xtVar, "TTBaseVideoActivity#mRlDownloadBar");
            } else {
                ed.j((View) this.tl, (View.OnClickListener) xtVar2, "TTBaseVideoActivity#mRlDownloadBar");
                ed.j((View) this.tl, (View.OnTouchListener) xtVar2, (String) null);
            }
        }
        n nVar2 = this.cw;
        if (nVar2 != null && nVar2.aq() != null) {
            if (this.cw.aq().m) {
                ed.j((View) this.g, (View.OnClickListener) xtVar, "TTBaseVideoActivity#mVideoNativeFrame");
                ed.j((View) this.g, (View.OnTouchListener) xtVar, "TTBaseVideoActivity#mVideoNativeFrame");
            } else {
                ed.j((View) this.g, (View.OnClickListener) xtVar2, "TTBaseVideoActivity#mVideoNativeFrame");
                ed.j((View) this.g, (View.OnTouchListener) xtVar2, "TTBaseVideoActivity#mVideoNativeFrame");
            }
        }
        n nVar3 = this.cw;
        if (nVar3 == null || nVar3.kc() != 1) {
            return;
        }
        if (this.cw.aq() != null && (frameLayout2 = this.kt) != null) {
            ed.j((View) frameLayout2, 0);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.kt.getLayoutParams();
            layoutParams.height = this.jy;
            this.kt.setLayoutParams(layoutParams);
            if (this.cw.aq().xt) {
                this.kt.setOnClickListener(xtVar);
                this.kt.setOnTouchListener(xtVar);
            } else {
                this.kt.setOnClickListener(xtVar2);
                this.kt.setOnTouchListener(xtVar2);
            }
        }
        if (this.cw.aq() == null || (frameLayout = this.tj) == null) {
            return;
        }
        ed.j((View) frameLayout, 0);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.tj.getLayoutParams();
        layoutParams2.height = this.jy;
        this.tj.setLayoutParams(layoutParams2);
        if (this.cw.aq().r) {
            this.tj.setOnClickListener(xtVar);
            this.tj.setOnTouchListener(xtVar);
        } else {
            this.tj.setOnClickListener(xtVar2);
            this.tj.setOnTouchListener(xtVar2);
        }
    }

    private void j(View.OnTouchListener onTouchListener) {
        ed.j(this.tl, onTouchListener, "TTBaseVideoActivity#mRlDownloadBar");
        ed.j(this.av, onTouchListener, (String) null);
        ed.j(this.az, onTouchListener, (String) null);
        ed.j(this.i, onTouchListener, (String) null);
        ed.j(this.mi, onTouchListener, (String) null);
    }

    private void j(View.OnClickListener onClickListener) {
        ed.j(this.tl, onClickListener, "TTBaseVideoActivity#mRlDownloadBar");
        ed.j(this.av, onClickListener, (String) null);
        ed.j(this.az, onClickListener, (String) null);
        ed.j(this.i, onClickListener, (String) null);
        ed.j(this.mi, onClickListener, (String) null);
    }
}
