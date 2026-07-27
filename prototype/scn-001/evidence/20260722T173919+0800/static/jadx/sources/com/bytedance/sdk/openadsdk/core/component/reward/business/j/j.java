package com.bytedance.sdk.openadsdk.core.component.reward.business.j;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.r.tl;
import com.bytedance.sdk.component.m.av;
import com.bytedance.sdk.component.m.qv;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.video.xt.xt;
import com.bytedance.sdk.openadsdk.l.ae;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private TextView ae;
    private ImageView cw;
    private ObjectAnimator g;
    private final TTBaseVideoActivity j;
    private LinearLayout m;
    private final xt oq;
    private ViewGroup r;
    private ObjectAnimator tl;
    private View up;
    private final n xt;

    public j(TTBaseVideoActivity tTBaseVideoActivity, n nVar, xt xtVar) {
        this.j = tTBaseVideoActivity;
        this.xt = nVar;
        this.oq = xtVar;
    }

    public void cw() {
        r();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.up, "alpha", 1.0f, 0.3f);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.business.j.j.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                j.this.up.setAlpha(1.0f);
                j.this.oq.g();
            }
        });
        objectAnimatorOfFloat.start();
    }

    public void j(ViewGroup viewGroup, View view) {
        this.r = viewGroup;
        this.up = view;
        this.cw = new ImageView(this.j);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ed.cw(this.j, 76.0f));
        layoutParams.gravity = 80;
        this.cw.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.r.addView(this.cw, layoutParams);
    }

    public void r() {
        ObjectAnimator objectAnimator = this.tl;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.tl.cancel();
            this.tl = null;
        }
        ObjectAnimator objectAnimator2 = this.g;
        if (objectAnimator2 != null && objectAnimator2.isRunning()) {
            this.g.cancel();
            this.g = null;
        }
        LinearLayout linearLayout = this.m;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        View view = this.up;
        if (view != null) {
            view.setTranslationY(0.0f);
        }
        ImageView imageView = this.cw;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        this.oq.tl();
    }

    public int xt() {
        int identifier = this.j.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return this.j.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public void j() {
        int iW;
        LinearLayout linearLayout = new LinearLayout(this.j);
        this.m = linearLayout;
        linearLayout.setGravity(1);
        this.m.setPadding(0, ed.cw(this.j, 16.0f), 0, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ed.cw(this.j, 76.0f));
        TextView textView = new TextView(this.j);
        this.ae = textView;
        textView.setTextSize(12.0f);
        this.ae.setTextColor(-1);
        this.ae.setSingleLine();
        this.ae.setEllipsize(TextUtils.TruncateAt.START);
        this.ae.setGravity(5);
        this.ae.setMaxWidth(ed.cw(this.j, 260.0f));
        this.m.addView(this.ae);
        TextView textView2 = new TextView(this.j);
        textView2.setTextSize(12.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(Typeface.DEFAULT_BOLD);
        textView2.setGravity(17);
        textView2.setSingleLine();
        textView2.setText("取消");
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.business.j.j.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                j.this.r();
            }
        });
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = ed.cw(this.j, 10.0f);
        this.m.addView(textView2, layoutParams2);
        j(25, ln.xt(this.xt));
        int iCw = ed.cw(this.j, 76.0f);
        this.r.addView(this.m, layoutParams);
        try {
            int iXt = tl.xt(this.j);
            if (ed.r((Activity) this.j)) {
                iW = (tl.cw(this.j) - iXt) - xt();
            } else {
                iW = ed.w(this.j);
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.m, "translationY", iXt, (iXt - iCw) + iW);
            this.tl = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(300L);
            this.tl.start();
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.up, "translationY", 0.0f, -iCw);
            this.g = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(300L);
            this.g.start();
        } catch (Throwable th) {
            vl.r(ResIdentify.RES_TYPE_LAYOUT, th.getMessage());
        }
    }

    public void j(final int i, String str) {
        com.bytedance.sdk.openadsdk.g.xt.j(str).cw(2).j(Bitmap.Config.ARGB_8888).j(new av<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.business.j.j.2
            @Override // com.bytedance.sdk.component.m.av
            @ATSMethod(2)
            public void j(int i2, String str2, Throwable th) {
            }

            @Override // com.bytedance.sdk.component.m.av
            @ATSMethod(1)
            public void j(qv<Bitmap> qvVar) {
                try {
                    Bitmap bitmapCw = qvVar.cw();
                    if (bitmapCw == null) {
                        return;
                    }
                    if (bitmapCw.getConfig() == Bitmap.Config.RGB_565) {
                        bitmapCw = bitmapCw.copy(Bitmap.Config.ARGB_8888, true);
                    }
                    Bitmap bitmapJ = com.bytedance.sdk.component.adexpress.r.xt.j(j.this.j, bitmapCw, i);
                    if (bitmapJ == null) {
                        return;
                    }
                    final BitmapDrawable bitmapDrawable = new BitmapDrawable(j.this.j.getResources(), bitmapJ);
                    ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.business.j.j.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (j.this.m != null) {
                                j.this.m.setBackgroundColor(Color.parseColor("#66000000"));
                            }
                            if (j.this.cw != null) {
                                j.this.cw.setImageDrawable(bitmapDrawable);
                            }
                        }
                    });
                } catch (Throwable th) {
                    vl.r(ResIdentify.RES_TYPE_LAYOUT, th.getMessage());
                }
            }
        }, 4);
    }

    public void j(com.bytedance.sdk.openadsdk.core.xt.xt xtVar) {
        com.bytedance.sdk.openadsdk.core.tj.qv qvVar = new com.bytedance.sdk.openadsdk.core.tj.qv();
        qvVar.xt(true);
        if (xtVar != null) {
            xtVar.j(qvVar);
            xtVar.j(null, qvVar);
        }
    }

    public void j(long j) {
        TextView textView = this.ae;
        if (textView != null) {
            textView.setText("已为您加载更多详情，" + j + "秒后拉起展示");
        }
    }
}
