package com.bytedance.sdk.openadsdk.core.component.reward.business.insertad;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j;
import com.bytedance.sdk.openadsdk.core.component.reward.layout.RewardFullBaseLayout;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.tj.la;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements j {
    private int ae;
    private LinearLayout av;
    private LinearLayout az;
    private cw cw;
    private int g;
    private TranslateAnimation i;
    private LinearLayout jy;
    private int m;
    private int oq;
    private int qv;
    private int tl;
    private TextView up;
    private TextView vl;
    private SmallSlideView ws;
    private final j.InterfaceC0313j xt;
    protected final AtomicBoolean j = new AtomicBoolean(false);
    private boolean r = true;
    private boolean w = false;
    private boolean mi = false;
    private boolean kt = false;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.xt$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            xt.this.xt.j().j(new RewardFullBaseLayout.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.xt.1.1
                @Override // com.bytedance.sdk.openadsdk.core.component.reward.layout.RewardFullBaseLayout.j
                public void j() {
                    r rVar = new r();
                    rVar.j = false;
                    rVar.cw = true;
                    rVar.r = true;
                    xt.this.xt.j().j();
                    xt.this.xt.getActivity().j(3, rVar);
                }
            });
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) xt.this.av.getLayoutParams();
            layoutParams.bottomMargin = -xt.this.av.getMeasuredHeight();
            xt.this.av.setLayoutParams(layoutParams);
            xt.this.av.setVisibility(0);
            xt.this.i = new TranslateAnimation(0.0f, 0.0f, 0.0f, -xt.this.av.getMeasuredHeight());
            xt.this.i.setDuration(300L);
            xt.this.i.setRepeatCount(3);
            xt.this.i.setRepeatMode(2);
            xt.this.i.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.xt.1.2
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    if (xt.this.w) {
                        xt.this.av.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.xt.1.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (xt.this.w && xt.this.i != null) {
                                    xt.this.xt.j().getSceneFrameContainer().startAnimation(xt.this.i);
                                }
                            }
                        }, 2000L);
                    }
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    xt.this.ws.j();
                }
            });
            if (xt.this.i != null) {
                xt.this.xt.j().getSceneFrameContainer().startAnimation(xt.this.i);
            }
        }
    }

    public xt(j.InterfaceC0313j interfaceC0313j) {
        this.xt = interfaceC0313j;
    }

    private void oq() {
        String str;
        this.ae = this.xt.up() + (la.g() / 1000);
        this.az = new LinearLayout(this.xt.getActivity());
        int iCw = ed.cw(this.xt.getActivity(), 10.0f);
        this.az.setPadding(iCw, iCw, iCw, iCw);
        this.az.setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#242424"));
        gradientDrawable.setCornerRadius(com.bytedance.sdk.openadsdk.core.dislike.j.j.xt().j(this.xt.getActivity(), 12.0f));
        this.az.setBackground(gradientDrawable);
        this.ws = new SmallSlideView(this.xt.getActivity());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ed.cw(this.xt.getActivity(), 80.0f), ed.cw(this.xt.getActivity(), 80.0f));
        layoutParams.gravity = 17;
        this.az.addView(this.ws, layoutParams);
        TextView textView = new TextView(this.xt.getActivity());
        if (la.oq() > 0) {
            str = "上滑继续观看\n提前" + la.oq() + "秒领奖";
        } else {
            str = "上滑继续观看\n才能领奖哦";
        }
        textView.setText(str);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setTextSize(2, 18.0f);
        this.az.addView(textView);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(ed.cw(this.xt.getActivity(), 160.0f), ed.cw(this.xt.getActivity(), 160.0f));
        layoutParams2.gravity = 17;
        this.xt.j().addView(this.az, layoutParams2);
        this.av = new LinearLayout(this.xt.getActivity());
        ImageView imageView = new ImageView(this.xt.getActivity());
        kt.j((Context) this.xt.getActivity(), "tt_ic_back_light", imageView);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = ed.cw(this.xt.getActivity(), 10.0f);
        layoutParams3.bottomMargin = ed.cw(this.xt.getActivity(), 10.0f);
        this.av.addView(imageView, layoutParams3);
        this.xt.j().getSceneFrameContainer().setClipChildren(false);
        this.av.setVisibility(4);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams4.gravity = 80;
        this.xt.j().getSceneFrameContainer().addView(this.av, layoutParams4);
        this.w = true;
        this.av.post(new AnonymousClass1());
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j
    public void ae() {
        int i;
        int i2;
        int i3;
        if (j(3)) {
            return;
        }
        if (this.ae > 0 && this.xt.up() >= this.ae) {
            this.ae = 0;
            r rVar = new r();
            rVar.j = false;
            rVar.cw = false;
            rVar.r = true;
            this.xt.getActivity().j(3, rVar);
        }
        if (this.vl != null && (i3 = this.tl) > 0) {
            this.tl = Math.max(0, i3 - 1);
            TextView textView = this.vl;
            StringBuilder sb = new StringBuilder();
            sb.append(this.tl);
            textView.setText(sb.toString());
            if (this.tl == 0) {
                r rVar2 = new r();
                rVar2.j = false;
                rVar2.cw = false;
                rVar2.r = true;
                this.xt.getActivity().j(1, rVar2);
                m();
            }
        }
        if (this.vl != null && (i2 = this.g) > 0) {
            this.g = Math.max(0, i2 - 1);
            TextView textView2 = this.vl;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.g);
            textView2.setText(sb2.toString());
            if (this.g == 0) {
                r rVar3 = new r();
                rVar3.j = false;
                rVar3.cw = false;
                rVar3.r = true;
                this.xt.getActivity().j(2, rVar3);
                m();
            }
        }
        int i4 = this.qv;
        if (i4 > 0) {
            int iMax = Math.max(0, i4 - 1);
            this.qv = iMax;
            if (iMax == 0) {
                this.xt.j(-1, this.oq);
                return;
            }
            return;
        }
        if (this.vl == null || (i = this.oq) <= 0) {
            return;
        }
        this.oq = Math.max(0, i - 1);
        TextView textView3 = this.vl;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(this.oq);
        textView3.setText(sb3.toString());
        if (this.oq == 0) {
            m();
            this.xt.qv();
        }
    }

    public void g() {
        TextView textView = this.up;
        if (textView == null || textView.getParent() == null) {
            return;
        }
        ((ViewGroup) this.up.getParent()).removeView(this.up);
        this.up = null;
    }

    public void tl() {
        int iM = this.xt.m();
        String strConcat = "继续看" + iM + "秒可领取奖励";
        if (this.cw.cw() > 0) {
            if (iM <= 0) {
                strConcat = "成功加速" + this.cw.cw() + "秒，奖励已下发";
            } else {
                strConcat = "加速成功！".concat(String.valueOf(strConcat));
            }
        } else if (iM <= 0) {
            g();
            return;
        }
        this.up.setText(strConcat);
        int i = this.m;
        if (i <= 0) {
            g();
            return;
        }
        this.m = i - 1;
        TextView textView = this.up;
        if (textView != null) {
            textView.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.xt.3
                @Override // java.lang.Runnable
                public void run() {
                    xt.this.tl();
                }
            }, 500L);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j
    public void m() {
        if (this.jy != null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(300L);
            alphaAnimation.setFillAfter(true);
            alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.xt.4
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    xt.this.jy.removeAllViews();
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }
            });
            this.jy.startAnimation(alphaAnimation);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j
    public boolean r() {
        return this.cw != null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j
    public boolean up() {
        return this.j.get();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j
    public void cw() {
        if (this.w && j(3)) {
            SmallSlideView smallSlideView = this.ws;
            if (smallSlideView != null) {
                smallSlideView.xt();
            }
            TranslateAnimation translateAnimation = this.i;
            if (translateAnimation != null) {
                translateAnimation.cancel();
            }
            LinearLayout linearLayout = this.az;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                this.xt.j().removeView(this.az);
            }
            LinearLayout linearLayout2 = this.av;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
                this.xt.j().getSceneFrameContainer().removeView(this.av);
            }
            this.xt.j().j();
            this.xt.j(3);
            this.w = false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j
    public int xt() {
        cw cwVar = this.cw;
        if (cwVar != null) {
            return cwVar.ae();
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0025, code lost:
    
        r2.remove(r0);
        r3.uf(r2.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002f, code lost:
    
        r1 = r3;
     */
    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(cw cwVar, int i, r rVar) {
        n nVar = null;
        try {
            JSONArray jSONArray = new JSONArray(this.xt.cw().kg());
            int i2 = 0;
            while (true) {
                if (i2 >= jSONArray.length()) {
                    break;
                }
                n nVarJ = com.bytedance.sdk.openadsdk.core.j.j(jSONArray.getJSONObject(i2));
                if (j(nVarJ, i)) {
                    try {
                        break;
                    } catch (JSONException e) {
                        e = e;
                        nVar = nVarJ;
                        vl.j(e);
                    }
                } else {
                    i2++;
                }
            }
        } catch (JSONException e2) {
            e = e2;
        }
        if (nVar != null) {
            if (i == 1 && rVar != null && rVar.j) {
                if (this.mi) {
                    return;
                }
                this.xt.j(i, rVar.xt);
                return;
            }
            if (i == 2 && rVar != null && rVar.j) {
                if (this.kt) {
                    return;
                }
                this.xt.j(i, rVar.xt);
                return;
            }
            if (i == 3 && rVar != null && rVar.j) {
                if (this.w) {
                    return;
                }
                this.xt.j(i, rVar.xt);
                return;
            }
            com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVarJ = com.bytedance.sdk.openadsdk.core.component.reward.j.j.xt.j().j(uf.j(nVar, ""));
            if (this.xt.xt()) {
                com.bytedance.sdk.openadsdk.core.component.reward.cw cwVar2 = new com.bytedance.sdk.openadsdk.core.component.reward.cw(v.getContext(), nVar, xtVarJ);
                cwVar2.j(cwVar);
                cwVar2.j(this.xt.getActivity());
            } else {
                com.bytedance.sdk.openadsdk.core.component.reward.xt xtVar = new com.bytedance.sdk.openadsdk.core.component.reward.xt(v.getContext(), nVar, xtVarJ);
                xtVar.j(cwVar);
                xtVar.j(this.xt.getActivity());
            }
            this.j.set(true);
        }
    }

    private void xt(final int i, int i2, int i3) {
        if (i == 1) {
            this.tl = i2;
        } else if (i == 2) {
            i2++;
            this.g = i2;
        } else if (i == -1) {
            this.oq = i2;
            if (i3 > 0) {
                this.qv = i3;
                return;
            }
            this.qv = 0;
        } else {
            i2 = 0;
        }
        LinearLayout linearLayout = this.jy;
        if (linearLayout == null) {
            LinearLayout linearLayout2 = new LinearLayout(this.xt.getActivity());
            this.jy = linearLayout2;
            linearLayout2.setBackgroundColor(Color.parseColor("#80161823"));
            this.jy.setOrientation(0);
            this.jy.setGravity(16);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 81;
            ((ViewGroup) this.xt.getActivity().getWindow().getDecorView()).addView(this.jy, layoutParams);
        } else {
            linearLayout.removeAllViews();
        }
        TextView textView = new TextView(this.xt.getActivity());
        this.vl = textView;
        textView.setTextColor(Color.parseColor("#FFBA33"));
        this.vl.setText(String.valueOf(i2));
        this.vl.setTypeface(Typeface.DEFAULT_BOLD);
        this.vl.setTextSize(2, 14.0f);
        this.jy.addView(this.vl);
        TextView textView2 = new TextView(this.xt.getActivity());
        textView2.setTextColor(-1);
        textView2.setTypeface(Typeface.DEFAULT_BOLD);
        textView2.setSingleLine();
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(la.m(this.xt.cw()));
        textView2.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
        layoutParams2.setMargins(ed.cw(this.xt.getActivity(), 4.0f), 0, 0, 0);
        layoutParams2.weight = 1.0f;
        this.jy.addView(textView2, layoutParams2);
        TextView textView3 = new TextView(this.xt.getActivity());
        textView3.setText("取消");
        textView3.setTypeface(Typeface.DEFAULT_BOLD);
        textView3.setTextSize(2, 13.0f);
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.xt.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int i4 = i;
                if (i4 == 1) {
                    xt.this.tl = 0;
                } else if (i4 == 2) {
                    xt.this.g = 0;
                } else if (i4 == -1) {
                    xt.this.oq = 0;
                    i4 = 2;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", i4);
                } catch (JSONException unused) {
                }
                ws.j().j(xt.this.xt.cw(), "stats_switch_tip_cancel", jSONObject);
                xt.this.m();
                xt.this.xt.oq();
            }
        });
        this.jy.addView(textView3);
        this.jy.setPadding(ed.cw(this.xt.getActivity(), 20.0f), ed.cw(this.xt.getActivity(), 16.0f), ed.cw(this.xt.getActivity(), 20.0f), ed.w(this.xt.getActivity()));
        this.jy.setClickable(false);
        if (i == 1) {
            this.mi = true;
        } else if (i == 2) {
            this.kt = true;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, ed.cw(this.xt.getActivity(), 100.0f), 0.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        this.jy.startAnimation(translateAnimation);
    }

    private boolean j(n nVar, int i) {
        if (i != 1) {
            return i != 2 ? i == 3 && la.xt(nVar, true) : la.j(nVar, true);
        }
        return la.j(this.xt.xt(), nVar, true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j
    public void j(cw cwVar) {
        this.cw = cwVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j
    public int j() {
        cw cwVar = this.cw;
        if (cwVar != null) {
            return Math.max(0, cwVar.xt() - this.cw.cw());
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j
    public void j(boolean z) {
        this.r = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j
    public int j(int i, boolean z) {
        if (!this.r || j(i)) {
            return 0;
        }
        if (i == 1) {
            if (la.j(this.xt.cw()) != 1) {
                return 0;
            }
            if (!z) {
                if (!la.j(this.xt.xt(), r() ? this.xt.r() : n.xt(this.xt.cw()), this.xt.up())) {
                    return 0;
                }
            }
            return i;
        }
        if (i == 2) {
            if (la.xt(this.xt.cw()) != 1) {
                return 0;
            }
            if (!z && this.xt.ae()) {
                return 0;
            }
            if (z || la.j(this.xt.up(), this.xt.cw(), this.xt.xt())) {
                return i;
            }
            return 0;
        }
        if (i != 3 || la.cw(this.xt.cw()) != 1 || this.xt.tl()) {
            return 0;
        }
        if (z || la.j(this.xt.up(), this.xt.cw())) {
            return i;
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j
    public boolean j(int i) {
        if (this.xt.g()) {
            return e.a(this.xt.cw()) == com.bytedance.sdk.openadsdk.core.tl.r.ae || (e.a(this.xt.cw()) == com.bytedance.sdk.openadsdk.core.tl.r.tl && !this.xt.tl());
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j
    public void xt(boolean z) {
        this.qv = 0;
        if (z) {
            this.oq = 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j
    public void j(FrameLayout frameLayout) {
        if (frameLayout == null) {
            return;
        }
        if (this.up == null) {
            this.up = ed.i(this.xt.getActivity());
        }
        if (this.up.getParent() != null) {
            ((ViewGroup) this.up.getParent()).removeView(this.up);
        }
        this.m = la.tl() * 2;
        frameLayout.addView(this.up);
        tl();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.business.insertad.j
    public void j(int i, int i2, int i3) {
        if (i == -1 || i == 1 || i == 2) {
            xt(i, i2, i3);
        } else {
            if (i != 3) {
                return;
            }
            oq();
        }
    }
}
