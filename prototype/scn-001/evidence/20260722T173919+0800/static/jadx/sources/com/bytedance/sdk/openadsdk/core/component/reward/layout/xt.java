package com.bytedance.sdk.openadsdk.core.component.reward.layout;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.h;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    protected ViewGroup ae;
    protected final n cw;
    protected FrameLayout g;
    protected final String j;
    protected final boolean m;
    protected TextView oq;
    protected RelativeLayout qv;
    protected final int r;
    protected RelativeLayout tl;
    protected final float up;
    protected int vl = 3;
    protected final TTBaseVideoActivity xt;

    public xt(TTBaseVideoActivity tTBaseVideoActivity, n nVar, boolean z) {
        this.xt = tTBaseVideoActivity;
        this.cw = nVar;
        this.r = nVar.zw();
        this.up = nVar.uo();
        this.m = z;
        this.j = z ? "rewarded_video" : "fullscreen_interstitial_ad";
    }

    public void av() {
        n nVar = this.cw;
        String strEk = nVar != null ? nVar.ek() : null;
        if (this.oq == null || !TextUtils.isEmpty(strEk)) {
            return;
        }
        kt.j(this.xt, "tt_ad_logo_backup", this.oq);
    }

    protected String az() {
        return uf.w(this.cw);
    }

    public void cw(int i) {
    }

    public void cw(boolean z) {
        this.xt.gq().getWidgetFrameContainer().setVisibility(z ? 0 : 8);
    }

    public void j() {
        ViewGroup viewGroup = (ViewGroup) this.xt.findViewById(2114387959);
        this.ae = viewGroup;
        if (viewGroup != null) {
            viewGroup.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        }
    }

    public void j(DownloadListener downloadListener) {
    }

    public void j(com.bytedance.sdk.openadsdk.core.xt.xt xtVar, com.bytedance.sdk.openadsdk.core.xt.xt xtVar2) {
    }

    public RelativeLayout jy() {
        return this.tl;
    }

    public void m(int i) {
        ed.j((View) this.tl, i);
    }

    public void oq() {
    }

    protected void qv() {
        if (this.m) {
            int iQa = this.cw.qa();
            this.vl = iQa;
            if (iQa == -200) {
                com.bytedance.sdk.openadsdk.core.p.oq oqVarXt = v.xt();
                StringBuilder sb = new StringBuilder();
                sb.append(uf.g(this.cw));
                this.vl = oqVarXt.vl(sb.toString());
            }
            if (this.vl == -1) {
                ed.j((View) this.tl, 0);
            }
        }
    }

    public void r(int i) {
    }

    public void up(int i) {
        ed.j((View) this.oq, i);
    }

    public FrameLayout vl() {
        return this.g;
    }

    protected String ws() {
        return uf.i(this.cw);
    }

    public void xt(int i) {
    }

    protected void j(ImageView imageView, UpieImageView upieImageView) {
        List<h> listFp = this.cw.fp();
        if (listFp == null || listFp.size() <= 0) {
            return;
        }
        com.bytedance.sdk.openadsdk.g.xt.j(listFp.get(0)).j(imageView);
        if (com.bytedance.sdk.openadsdk.up.j.r(this.cw)) {
            com.bytedance.sdk.openadsdk.up.j.j(imageView, upieImageView);
        }
    }
}
