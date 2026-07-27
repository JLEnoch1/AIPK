package com.bytedance.sdk.openadsdk.core.component.reward.layout;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.hl;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.qv;
import com.bytedance.sdk.openadsdk.widget.RoundImageView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class tl extends xt {
    private TextView av;
    private TextView az;
    private boolean f;
    private ImageView i;
    private RoundImageView jy;
    private RelativeLayout kt;
    private TextView mi;
    private RelativeLayout tj;
    private TextView w;
    private RelativeLayout ws;

    public tl(TTBaseVideoActivity tTBaseVideoActivity, n nVar, boolean z) {
        super(tTBaseVideoActivity, nVar, z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.layout.xt
    public void cw(int i) {
        ed.j((View) this.kt, i);
        ed.j((View) this.tj, i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.layout.xt
    public void j() {
        String strValueOf;
        String strValueOf2;
        super.j();
        this.tl = (RelativeLayout) this.xt.findViewById(2114387668);
        this.g = (FrameLayout) this.xt.findViewById(2114387760);
        this.oq = (TextView) this.xt.findViewById(2114387664);
        this.jy = (RoundImageView) this.xt.findViewById(2114387888);
        this.ws = (RelativeLayout) this.xt.findViewById(2114387917);
        this.az = (TextView) this.xt.findViewById(2114387927);
        this.av = (TextView) this.xt.findViewById(2114387856);
        this.i = (ImageView) this.xt.findViewById(2114387887);
        this.w = (TextView) this.xt.findViewById(2114387787);
        this.mi = (TextView) this.xt.findViewById(2114387646);
        this.kt = (RelativeLayout) this.xt.findViewById(2114387669);
        this.tj = (RelativeLayout) this.xt.findViewById(2114387841);
        this.qv = (RelativeLayout) this.xt.findViewById(2114387723);
        ed.j(this.oq, this.cw);
        qv();
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.cw)) {
            String strG = com.bytedance.sdk.openadsdk.core.tj.ed.g(this.cw);
            if (TextUtils.isEmpty(strG) || this.jy == null) {
                ed.j((View) this.ws, 8);
            } else {
                ed.j((View) this.ws, 0);
                com.bytedance.sdk.openadsdk.g.xt.j(strG).j(this.jy);
            }
            if (this.az != null) {
                this.az.setText(com.bytedance.sdk.openadsdk.core.tj.ed.cw(this.cw));
            }
            if (this.av != null) {
                int iR = com.bytedance.sdk.openadsdk.core.tj.ed.r(this.cw);
                if (iR < 0) {
                    this.av.setVisibility(4);
                    ed.j((View) this.i, 4);
                } else {
                    String strJ = kt.j(this.xt, "tt_live_fans_text");
                    if (iR > 10000) {
                        strValueOf2 = (iR / 10000.0f) + "w";
                    } else {
                        strValueOf2 = String.valueOf(iR);
                    }
                    this.av.setText(String.format(strJ, strValueOf2));
                }
            }
            if (this.w != null) {
                int iUp = com.bytedance.sdk.openadsdk.core.tj.ed.up(this.cw);
                if (iUp < 0) {
                    this.w.setVisibility(4);
                    ed.j((View) this.i, 4);
                } else {
                    String strJ2 = kt.j(this.xt, "tt_live_watch_text");
                    if (iUp > 10000) {
                        strValueOf = (iUp / 10000.0f) + "w";
                    } else {
                        strValueOf = String.valueOf(iUp);
                    }
                    this.w.setText(String.format(strJ2, strValueOf));
                }
            }
            if (this.mi != null) {
                this.mi.setText(com.bytedance.sdk.openadsdk.core.tj.ed.m(this.cw));
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.layout.xt
    public void r(int i) {
        if (this.f) {
            return;
        }
        ed.j((View) this.qv, i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.layout.xt
    public void j(com.bytedance.sdk.openadsdk.core.xt.xt xtVar, com.bytedance.sdk.openadsdk.core.xt.xt xtVar2) {
        j(xtVar);
        j((View.OnTouchListener) xtVar);
    }

    private void j(View.OnTouchListener onTouchListener) {
        ed.j(this.tl, onTouchListener, "TTBaseVideoActivity#mRlDownloadBar");
        ed.j(this.g, onTouchListener, "TTBaseVideoActivity#mVideoNativeFrame");
        ed.j(this.mi, onTouchListener, (String) null);
        ed.j(this.av, onTouchListener, (String) null);
        ed.j(this.w, onTouchListener, (String) null);
        ed.j(this.az, onTouchListener, (String) null);
        ed.j(this.jy, onTouchListener, (String) null);
        ed.j(this.qv, onTouchListener, "TTBaseVideoActivity#mLiveBtnLayout");
    }

    private void j(com.bytedance.sdk.openadsdk.core.xt.xt xtVar) {
        j(this.g, xtVar, "click_live_feed");
        j(this.mi, xtVar, "click_live_author_description");
        j(this.av, xtVar, "click_live_author_follower_count");
        j(this.w, xtVar, "click_live_author_following_count");
        j(this.az, xtVar, "click_live_author_nickname");
        j(this.jy, xtVar, "click_live_avata");
        j(this.tl, xtVar, "click_live_button");
        j(this.qv, xtVar, "click_live_btn_layout");
    }

    private void j(View view, final com.bytedance.sdk.openadsdk.core.xt.xt xtVar, final String str) {
        if (view == null || xtVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        TTBaseVideoActivity tTBaseVideoActivity = this.xt;
        n nVar = this.cw;
        boolean z = this.m;
        view.setOnClickListener(new com.bytedance.sdk.openadsdk.core.xt.xt(tTBaseVideoActivity, nVar, z ? "rewarded_video" : "fullscreen_interstitial_ad", z ? 7 : 5) { // from class: com.bytedance.sdk.openadsdk.core.component.reward.layout.tl.1
            @Override // com.bytedance.sdk.openadsdk.core.xt.xt, com.bytedance.sdk.openadsdk.core.xt.r
            public void j(View view2, qv qvVar) {
                HashMap map = new HashMap();
                map.put("click_live_element", str);
                ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) xtVar.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).j(map);
                xtVar.j(view2, qvVar);
            }
        });
    }

    public void j(int i, int i2) {
        TextView textView;
        if (i != 0) {
            this.f = true;
            ed.j((View) this.qv, 8);
            return;
        }
        ed.j((View) this.qv, 0);
        if (i2 >= 0 && com.bytedance.sdk.openadsdk.core.live.xt.j().xt(this.cw) && hl.j(this.cw) && hl.up(this.cw) == 3 && (textView = (TextView) this.xt.findViewById(2114387722)) != null) {
            textView.setText(String.format(kt.j(this.xt, "tt_reward_auto_jump_live"), i2 + "s"));
        }
    }
}
