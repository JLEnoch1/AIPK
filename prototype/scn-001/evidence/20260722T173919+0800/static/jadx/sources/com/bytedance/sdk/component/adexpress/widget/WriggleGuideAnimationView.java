package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.adsdk.lottie.LottieAnimationView;
import com.bytedance.sdk.component.adexpress.dynamic.cw.oq;
import com.bytedance.sdk.component.utils.f;

/* JADX INFO: loaded from: classes2.dex */
public class WriggleGuideAnimationView extends LinearLayout {
    private LottieAnimationView ae;
    private f cw;
    private boolean g;
    public int j;
    private LinearLayout m;
    private TextView r;
    private oq tl;
    private j up;
    private TextView xt;

    public interface j {
        void j();
    }

    public WriggleGuideAnimationView(Context context, View view, oq oqVar, boolean z, int i) {
        super(context);
        this.tl = oqVar;
        this.g = z;
        this.j = i;
        j(context, view);
    }

    public TextView getTopTextView() {
        return this.xt;
    }

    public LinearLayout getWriggleLayout() {
        return this.m;
    }

    public View getWriggleProgressIv() {
        return this.ae;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            if (this.cw == null) {
                this.cw = new f(getContext().getApplicationContext(), 2, this.g);
            }
            this.cw.j(new f.j() { // from class: com.bytedance.sdk.component.adexpress.widget.WriggleGuideAnimationView.2
                @Override // com.bytedance.sdk.component.utils.f.j
                public void j(int i) {
                    if (i == 2 && WriggleGuideAnimationView.this.isShown() && WriggleGuideAnimationView.this.up != null) {
                        WriggleGuideAnimationView.this.up.j();
                    }
                }
            });
            if (this.tl != null) {
                this.cw.xt(r0.cw());
                this.cw.m(this.tl.up());
                this.cw.j(this.tl.m());
                this.cw.xt(this.tl.tl());
            }
            this.cw.j(this.j);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f fVar = this.cw;
        if (fVar != null) {
            fVar.xt(this.j);
        }
        try {
            LottieAnimationView lottieAnimationView = this.ae;
            if (lottieAnimationView != null) {
                lottieAnimationView.m();
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        f fVar = this.cw;
        if (fVar != null) {
            if (z) {
                fVar.j(this.j);
            } else {
                fVar.xt(this.j);
            }
        }
    }

    public void setOnShakeViewListener(j jVar) {
        this.up = jVar;
    }

    public void setShakeText(String str) {
        this.r.setText(str);
    }

    private void j(Context context, View view) {
        setClipChildren(false);
        addView(view);
        this.m = (LinearLayout) findViewById(2097610722);
        this.xt = (TextView) findViewById(2097610719);
        this.r = (TextView) findViewById(2097610718);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(2097610706);
        this.ae = lottieAnimationView;
        lottieAnimationView.setAnimation("lottie_json/twist_multi_angle.json");
        this.ae.setImageAssetsFolder("images/");
        this.ae.j(true);
    }

    public void j() {
        postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.widget.WriggleGuideAnimationView.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WriggleGuideAnimationView.this.ae.j();
                } catch (Throwable unused) {
                }
            }
        }, 500L);
    }
}
