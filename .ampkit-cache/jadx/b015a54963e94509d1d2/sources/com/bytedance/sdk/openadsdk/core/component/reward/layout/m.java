package com.bytedance.sdk.openadsdk.core.component.reward.layout;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.h;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView;
import com.bytedance.sdk.openadsdk.widget.RatioImageView;
import com.bytedance.sdk.openadsdk.widget.TTRatingBar;
import com.bytedance.sdk.openadsdk.widget.TTRoundRectImageView;

/* JADX INFO: loaded from: classes3.dex */
public class m extends xt {
    private TextView av;
    private TextView az;
    private TextView i;
    private RatioImageView jy;
    private UpieImageView kt;
    private TextView mi;
    private TTRatingBar w;
    private TTRoundRectImageView ws;

    public m(TTBaseVideoActivity tTBaseVideoActivity, n nVar, boolean z) {
        super(tTBaseVideoActivity, nVar, z);
    }

    private void cw() {
        TTRatingBar tTRatingBar = this.w;
        if (tTRatingBar == null) {
            return;
        }
        tTRatingBar.setStarEmptyNum(1);
        this.w.setStarFillNum(4);
        this.w.setStarImageWidth(ed.cw(this.xt, 16.0f));
        this.w.setStarImageHeight(ed.cw(this.xt, 16.0f));
        this.w.setStarImagePadding(ed.cw(this.xt, 4.0f));
        this.w.j();
    }

    private void r() {
        String strValueOf;
        if (this.i == null) {
            return;
        }
        int iM = this.cw.by() != null ? this.cw.by().m() : 6870;
        String strJ = kt.j(this.xt, "tt_comment_num_backup");
        if (iM > 10000) {
            strValueOf = (iM / 10000) + "万";
        } else {
            strValueOf = String.valueOf(iM);
        }
        this.i.setText(String.format(strJ, strValueOf));
    }

    private void xt() {
        h hVarIg;
        ed.j((TextView) this.xt.findViewById(2114387664), this.cw);
        if (this.jy != null) {
            int iVe = this.cw.ve();
            if (iVe == 3) {
                this.jy.setRatio(1.91f);
            } else if (iVe != 33) {
                this.jy.setRatio(0.56f);
            } else {
                this.jy.setRatio(1.0f);
            }
            j(this.jy, this.kt);
        }
        if (this.ws != null && (hVarIg = this.cw.ig()) != null) {
            com.bytedance.sdk.openadsdk.g.xt.j(hVarIg).j(this.ws);
        }
        TextView textView = this.az;
        if (textView != null) {
            textView.setText(ws());
        }
        TextView textView2 = this.av;
        if (textView2 != null) {
            textView2.setText(az());
        }
        cw();
        r();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.layout.xt
    public void j() {
        super.j();
        this.g = (FrameLayout) this.ae.findViewById(2114387648);
        this.jy = (RatioImageView) this.ae.findViewById(2114387772);
        this.ws = (TTRoundRectImageView) this.ae.findViewById(2114387728);
        this.az = (TextView) this.ae.findViewById(2114387708);
        this.av = (TextView) this.ae.findViewById(2114387940);
        this.i = (TextView) this.ae.findViewById(2114387795);
        this.mi = (TextView) this.ae.findViewById(2114387962);
        this.w = (TTRatingBar) this.ae.findViewById(2114387793);
        if (com.bytedance.sdk.openadsdk.up.j.r(this.cw)) {
            UpieImageView upieImageView = new UpieImageView(this.jy.getContext(), com.bytedance.sdk.openadsdk.up.j.g(this.cw), com.bytedance.sdk.openadsdk.up.j.oq(this.cw));
            this.kt = upieImageView;
            upieImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        xt();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.layout.xt
    public void j(com.bytedance.sdk.openadsdk.core.xt.xt xtVar, com.bytedance.sdk.openadsdk.core.xt.xt xtVar2) {
        j(this.jy, xtVar, xtVar);
        j(this.ws, xtVar, xtVar);
        j(this.az, xtVar, xtVar);
        j(this.av, xtVar, xtVar);
        j(this.mi, xtVar, xtVar);
        j(this.i, xtVar, xtVar);
        j(this.w, xtVar, xtVar);
        j(this.kt, xtVar, xtVar);
    }

    protected void j(View view, com.bytedance.sdk.openadsdk.core.xt.xt xtVar, View.OnTouchListener onTouchListener) {
        if (view == null || this.xt == null) {
            return;
        }
        view.setOnTouchListener(onTouchListener);
        view.setOnClickListener(xtVar);
    }
}
