package com.bytedance.sdk.openadsdk.core.component.reward.layout;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.m.av;
import com.bytedance.sdk.component.m.qv;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.h;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView;
import com.bytedance.sdk.openadsdk.widget.TTRoundRectImageView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class ae extends xt {
    private TextView av;
    private TextView az;
    private TextView i;
    private ImageView jy;
    private UpieImageView w;
    private TTRoundRectImageView ws;

    public ae(TTBaseVideoActivity tTBaseVideoActivity, n nVar, boolean z) {
        super(tTBaseVideoActivity, nVar, z);
    }

    private void cw() {
        TextView textView;
        this.jy = (ImageView) this.xt.findViewById(2114387718);
        this.ws = (TTRoundRectImageView) this.xt.findViewById(2114387728);
        this.az = (TextView) this.xt.findViewById(2114387708);
        this.av = (TextView) this.xt.findViewById(2114387962);
        this.i = (TextView) this.xt.findViewById(2114387725);
        if (com.bytedance.sdk.openadsdk.up.j.r(this.cw)) {
            UpieImageView upieImageView = new UpieImageView(this.jy.getContext(), com.bytedance.sdk.openadsdk.up.j.g(this.cw), com.bytedance.sdk.openadsdk.up.j.oq(this.cw));
            this.w = upieImageView;
            upieImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        if (!TextUtils.isEmpty(this.cw.sf()) && (textView = this.av) != null) {
            textView.setText(this.cw.sf());
        }
        if (ln.ws(this.cw) == null || !n.xt(this.cw)) {
            j(this.jy, this.w);
            ed.j((View) this.jy, 0);
            ed.j((View) this.g, 8);
        } else {
            ed.j((View) this.jy, 8);
            ed.j((View) this.g, 0);
        }
        h hVarIg = this.cw.ig();
        if (hVarIg != null) {
            com.bytedance.sdk.openadsdk.g.xt.j(hVarIg).j(this.ws);
        }
        TextView textView2 = this.az;
        if (textView2 != null) {
            textView2.setText(ws());
        }
        TextView textView3 = this.i;
        if (textView3 != null) {
            textView3.setText(az());
        }
        ed.j((TextView) this.xt.findViewById(2114387664), this.cw);
    }

    private float m() {
        return ed.r(this.xt, ed.oq((Context) this.xt));
    }

    private void r() {
        this.qv = (RelativeLayout) this.xt.findViewById(2114387850);
        if (com.bytedance.sdk.openadsdk.core.tj.ed.j(this.cw)) {
            String strTl = com.bytedance.sdk.openadsdk.core.tj.ed.tl(this.cw);
            if (TextUtils.isEmpty(strTl)) {
                return;
            }
            com.bytedance.sdk.openadsdk.g.xt.j(strTl).j(Bitmap.Config.ARGB_4444).cw(2).j(new av<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.layout.ae.2
                @Override // com.bytedance.sdk.component.m.av
                @ATSMethod(2)
                public void j(int i, String str, Throwable th) {
                }

                @Override // com.bytedance.sdk.component.m.av
                @ATSMethod(1)
                public void j(qv<Bitmap> qvVar) {
                    Bitmap bitmapJ = com.bytedance.sdk.component.adexpress.r.xt.j(ae.this.xt, qvVar.cw(), 25);
                    if (bitmapJ == null) {
                        return;
                    }
                    final BitmapDrawable bitmapDrawable = new BitmapDrawable(ae.this.xt.getResources(), bitmapJ);
                    com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.layout.ae.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ViewGroup viewGroup = ae.this.ae;
                            if (viewGroup != null) {
                                viewGroup.setBackground(bitmapDrawable);
                            }
                        }
                    });
                }
            }, 4);
        }
    }

    private float up() {
        return ed.r(this.xt, ed.g((Context) this.xt));
    }

    private void xt() {
        int i = (int) (this.up * 1000.0f);
        if (i == 666 || i == 1500 || i == 1777 || i == 562 || i == 1000) {
            return;
        }
        j(this.r == 1 ? 0.562f : 1.777f);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.layout.xt
    public void j() {
        super.j();
        this.g = (FrameLayout) this.xt.findViewById(2114387921);
        j(this.ae);
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.cw)) {
            r();
        } else {
            cw();
            xt();
        }
    }

    private void j(View view) {
        n nVar = this.cw;
        if (nVar == null || view == null) {
            return;
        }
        final float fRf = nVar.rf();
        if (fRf <= 0.0f) {
            return;
        }
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.layout.ae.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view2, Outline outline) {
                if (outline == null) {
                    return;
                }
                outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), ed.cw(v.getContext(), fRf));
            }
        });
        view.setClipToOutline(true);
    }

    private void j(float f) {
        float fMin;
        float fMax;
        int iMax;
        float fUp = up();
        float fM = m();
        if (this.r == 2) {
            fMin = Math.max(fUp, fM);
            fMax = Math.min(fUp, fM);
        } else {
            fMin = Math.min(fUp, fM);
            fMax = Math.max(fUp, fM);
        }
        int iMin = (int) (Math.min(fMin, fMax) * this.cw.bh());
        if (this.r != 2) {
            TTBaseVideoActivity tTBaseVideoActivity = this.xt;
            fMax -= ed.r(tTBaseVideoActivity, ed.qv((Context) tTBaseVideoActivity));
        }
        if (this.r != 2) {
            float f2 = iMin;
            iMin = (int) Math.max((fMax - (((fMin - f2) - f2) / f)) / 2.0f, 0.0f);
            iMax = iMin;
        } else {
            float f3 = iMin;
            iMax = (int) Math.max((fMin - (((fMax - f3) - f3) * f)) / 2.0f, 0.0f);
        }
        float f4 = iMin;
        float f5 = iMax;
        try {
            this.xt.getWindow().getDecorView().setPadding(ed.cw(this.xt, f5), ed.cw(this.xt, f4), ed.cw(this.xt, f5), ed.cw(this.xt, f4));
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.layout.xt
    public void j(com.bytedance.sdk.openadsdk.core.xt.xt xtVar, com.bytedance.sdk.openadsdk.core.xt.xt xtVar2) {
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.cw)) {
            TTBaseVideoActivity tTBaseVideoActivity = this.xt;
            n nVar = this.cw;
            String str = this.j;
            final com.bytedance.sdk.openadsdk.core.xt.j jVar = new com.bytedance.sdk.openadsdk.core.xt.j(tTBaseVideoActivity, nVar, str, uf.xt(str));
            FrameLayout frameLayout = this.g;
            if (frameLayout != null) {
                TTBaseVideoActivity tTBaseVideoActivity2 = this.xt;
                n nVar2 = this.cw;
                String str2 = this.j;
                frameLayout.setOnClickListener(new com.bytedance.sdk.openadsdk.core.xt.xt(tTBaseVideoActivity2, nVar2, str2, uf.xt(str2)) { // from class: com.bytedance.sdk.openadsdk.core.component.reward.layout.ae.3
                    @Override // com.bytedance.sdk.openadsdk.core.xt.xt, com.bytedance.sdk.openadsdk.core.xt.r
                    public void j(View view, com.bytedance.sdk.openadsdk.core.tj.qv qvVar) {
                        HashMap map = new HashMap();
                        map.put("click_live_element", "click_live_feed");
                        ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).j(map);
                        jVar.j(view, qvVar);
                    }
                });
            }
        } else {
            j(this.g, xtVar, xtVar);
        }
        j(this.jy, xtVar, xtVar);
        j(this.ws, xtVar, xtVar);
        j(this.az, xtVar, xtVar);
        j(this.av, xtVar, xtVar);
        j(this.i, xtVar, xtVar);
        j(this.ae, xtVar, xtVar);
        j(this.w, xtVar, xtVar);
    }

    private void j(View view, com.bytedance.sdk.openadsdk.core.xt.xt xtVar, View.OnTouchListener onTouchListener) {
        if (view == null) {
            return;
        }
        view.setOnTouchListener(onTouchListener);
        view.setOnClickListener(xtVar);
    }
}
