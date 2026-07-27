package com.bytedance.sdk.openadsdk.core.component.reward.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.h;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.widget.TTRatingBar;
import com.bytedance.sdk.openadsdk.widget.TTRoundRectImageView;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    TextView ae;
    TextView cw;
    private n g;
    LinearLayout j;
    TextView m;
    private int oq;
    private boolean qv;
    TTRatingBar r;
    private final TTBaseVideoActivity tl;
    TextView up;
    TTRoundRectImageView xt;

    public j(TTBaseVideoActivity tTBaseVideoActivity) {
        this.tl = tTBaseVideoActivity;
    }

    private void m() {
        TTRoundRectImageView tTRoundRectImageView;
        if (this.oq == 1 && (tTRoundRectImageView = this.xt) != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) tTRoundRectImageView.getLayoutParams();
            layoutParams.setMargins(0, ed.cw(this.tl, 50.0f), 0, 0);
            this.xt.setLayoutParams(layoutParams);
        }
    }

    private void up() {
        this.j = (LinearLayout) this.tl.findViewById(2114387745);
        this.xt = (TTRoundRectImageView) this.tl.findViewById(2114387779);
        this.cw = (TextView) this.tl.findViewById(2114387651);
        this.r = (TTRatingBar) this.tl.findViewById(2114387785);
        this.up = (TextView) this.tl.findViewById(2114387788);
        this.m = (TextView) this.tl.findViewById(2114387870);
        this.ae = (TextView) this.tl.findViewById(2114387715);
        TTRatingBar tTRatingBar = this.r;
        if (tTRatingBar != null) {
            tTRatingBar.setStarEmptyNum(1);
            this.r.setStarFillNum(4);
            this.r.setStarImageWidth(ed.cw(this.tl, 16.0f));
            this.r.setStarImageHeight(ed.cw(this.tl, 16.0f));
            this.r.setStarImagePadding(ed.cw(this.tl, 4.0f));
            this.r.j();
        }
    }

    public void cw() {
        ed.j((View) this.j, 8);
    }

    public void j(n nVar) {
        if (this.qv) {
            return;
        }
        this.qv = true;
        this.g = nVar;
        this.oq = nVar.zw();
        up();
        xt();
        j(r());
        m();
    }

    protected String r() {
        n nVar = this.g;
        return nVar == null ? "立即下载" : TextUtils.isEmpty(nVar.sf()) ? this.g.jl() != 4 ? "查看详情" : "立即下载" : this.g.sf();
    }

    public void xt() {
        String strValueOf;
        if (this.xt != null) {
            h hVarIg = this.g.ig();
            if (hVarIg == null || TextUtils.isEmpty(hVarIg.j())) {
                kt.j((Context) this.tl, "tt_ad_logo_small", (ImageView) this.xt);
            } else {
                com.bytedance.sdk.openadsdk.g.xt.j(hVarIg).j(this.xt);
            }
        }
        if (this.cw != null) {
            if (this.g.by() == null || TextUtils.isEmpty(this.g.by().cw())) {
                this.cw.setText(this.g.hw());
            } else {
                this.cw.setText(this.g.by().cw());
            }
        }
        if (this.up != null) {
            int iM = this.g.by() != null ? this.g.by().m() : 6870;
            String strJ = kt.j(this.tl, "tt_comment_num_backup");
            if (iM > 10000) {
                strValueOf = (iM / 10000) + "万";
            } else {
                strValueOf = String.valueOf(iM);
            }
            this.up.setText(String.format(strJ, strValueOf));
        }
        TextView textView = this.ae;
        if (textView != null) {
            ed.j(textView, this.g);
        }
    }

    public void j(com.bytedance.sdk.openadsdk.core.xt.xt xtVar) {
        ed.j(this.j, new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.view.j.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        }, "TTBaseVideoActivity#mLLEndCardBackup");
        TextView textView = this.m;
        if (textView != null) {
            textView.setOnClickListener(xtVar);
            this.m.setOnTouchListener(xtVar);
        }
    }

    public void j() {
        ed.j((View) this.j, 0);
    }

    public void j(String str) {
        TextView textView;
        if (TextUtils.isEmpty(str) || (textView = this.m) == null) {
            return;
        }
        textView.setText(str);
    }
}
