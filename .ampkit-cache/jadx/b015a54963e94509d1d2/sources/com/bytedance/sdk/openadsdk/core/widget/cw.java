package com.bytedance.sdk.openadsdk.core.widget;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import anetwork.channel.util.RequestConstant;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.ugeno.component.lottie.UgenLottieView;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.widget.TTRatingBar2;
import com.bytedance.sdk.openadsdk.widget.TTRoundRectImageView;
import java.text.DecimalFormat;
import java.util.Stack;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends AlertDialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONArray f8189a;
    private TextView ae;
    private TextView av;
    private TextView az;
    private String ch;
    private ImageView cw;
    private String f;
    private LinearLayout g;
    private String gq;
    private View h;
    private Button i;
    protected Context j;
    private TextView jy;
    private String kt;
    private float l;
    private j la;
    private TextView m;
    private String mi;
    private TTRatingBar2 oq;
    private RelativeLayout p;
    private TextView qv;
    private TTRoundRectImageView r;
    private String s;
    private String tj;
    private LinearLayout tl;
    private TextView up;
    private String v;
    private TextView vl;
    private com.bytedance.sdk.openadsdk.core.ugeno.component.lottie.xt w;
    private TextView ws;
    private String x;
    Stack<View> xt;

    public interface j {
        void cw(Dialog dialog);

        void j(Dialog dialog);

        void m(Dialog dialog);

        void r(Dialog dialog);

        void up(Dialog dialog);

        void xt(Dialog dialog);
    }

    public cw(Context context) {
        super(context, kt.tl(context, "tt_dialog_full"));
        this.xt = new Stack<>();
        this.j = context;
    }

    private void ae() {
        RelativeLayout relativeLayout;
        if (this.h == null || (relativeLayout = this.p) == null) {
            return;
        }
        final int childCount = relativeLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            this.p.getChildAt(i).setVisibility(4);
        }
        this.h.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.widget.cw.7
            @Override // java.lang.Runnable
            public void run() {
                cw.this.cw(childCount);
            }
        }, 10L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw(int i) {
        try {
            Rect rect = new Rect();
            if (this.j.getResources().getConfiguration().orientation == 1) {
                this.vl.getGlobalVisibleRect(rect);
            } else {
                this.i.getGlobalVisibleRect(rect);
            }
            while (!this.xt.isEmpty()) {
                Rect rect2 = new Rect();
                View viewPop = this.xt.pop();
                if (viewPop != null && viewPop.getVisibility() != 8) {
                    viewPop.getGlobalVisibleRect(rect2);
                    if (rect2.top != 0 && rect.top >= rect2.bottom) {
                        break;
                    }
                    if (viewPop == this.up) {
                        View viewPop2 = this.xt.pop();
                        if (viewPop2 != null) {
                            viewPop2.setVisibility(8);
                        }
                    } else {
                        viewPop.setVisibility(8);
                    }
                }
            }
            if (this.xt.isEmpty()) {
                tl();
            }
        } catch (Throwable unused) {
        }
        this.p.setVisibility(0);
        for (int i2 = 0; i2 < i; i2++) {
            this.p.getChildAt(i2).setVisibility(0);
        }
    }

    private View m() {
        RelativeLayout relativeLayout = new RelativeLayout(this.j);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        relativeLayout.setId(View.generateViewId());
        ImageView imageView = new ImageView(this.j);
        this.cw = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int iCw = ed.cw(this.j, 46.0f);
        this.cw.setMaxHeight(iCw);
        this.cw.setMaxWidth(iCw);
        this.cw.setMinimumHeight(iCw);
        this.cw.setMinimumWidth(iCw);
        com.bytedance.sdk.openadsdk.res.cw cwVar = new com.bytedance.sdk.openadsdk.res.cw(ed.cw(this.j, 14.0f));
        cwVar.j(ViewCompat.MEASURED_STATE_MASK);
        cwVar.j(ed.cw(this.j, 2.0f));
        this.cw.setImageDrawable(cwVar);
        relativeLayout.addView(this.cw);
        TextView textView = new TextView(this.j);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        textView.setGravity(17);
        layoutParams.addRule(15);
        textView.setTextAlignment(4);
        textView.setTextColor(Color.parseColor("#161823"));
        textView.setTextSize(17.0f);
        textView.setTypeface(null, 1);
        textView.setText("应用详情");
        textView.setLayoutParams(layoutParams);
        relativeLayout.addView(textView);
        this.p.addView(relativeLayout);
        return j(relativeLayout);
    }

    private void tl() {
        RelativeLayout.LayoutParams layoutParams;
        Button button = this.i;
        if (button != null) {
            ViewGroup.LayoutParams layoutParams2 = button.getLayoutParams();
            if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                layoutParams3.bottomMargin = layoutParams3.topMargin;
                this.i.setLayoutParams(layoutParams3);
            } else if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams2;
                layoutParams4.bottomMargin = layoutParams4.topMargin;
                this.i.setLayoutParams(layoutParams4);
            }
        }
        com.bytedance.sdk.openadsdk.core.ugeno.component.lottie.xt xtVar = this.w;
        if (xtVar != null) {
            UgenLottieView ugenLottieViewG = xtVar.g();
            if (ugenLottieViewG != null) {
                layoutParams = (RelativeLayout.LayoutParams) ugenLottieViewG.getLayoutParams();
            } else {
                int iCw = ed.cw(this.j, 60.0f);
                layoutParams = new RelativeLayout.LayoutParams(iCw, iCw);
            }
            layoutParams.topMargin = -ed.cw(this.j, 53.0f);
            this.w.j(layoutParams);
        }
    }

    private ImageView up() {
        ImageView imageView = new ImageView(this.j);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ed.cw(this.j, 0.5f), ed.cw(this.j, 9.0f));
        layoutParams.gravity = 17;
        imageView.setLayoutParams(layoutParams);
        imageView.setBackgroundColor(Color.parseColor("#D8D8D8"));
        return imageView;
    }

    private LinearLayout xt(int i, LinearLayout linearLayout, LinearLayout linearLayout2, int i2) {
        this.tl = new LinearLayout(this.j);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.topMargin = ed.cw(this.j, 10.0f);
        this.tl.setLayoutParams(layoutParams);
        this.tl.setOrientation(0);
        linearLayout2.addView(this.tl);
        this.g = new LinearLayout(this.j);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.topMargin = ed.cw(this.j, 10.0f);
        if (i == 0) {
            layoutParams2.topMargin = ed.cw(this.j, 16.0f);
        } else {
            layoutParams2.topMargin = ed.cw(this.j, 10.0f);
        }
        this.g.setLayoutParams(layoutParams2);
        this.g.setOrientation(0);
        this.oq = new TTRatingBar2(this.j, null);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 16;
        this.oq.setLayoutParams(layoutParams3);
        this.g.addView(this.oq);
        this.qv = new TextView(this.j);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 16;
        layoutParams4.leftMargin = ed.cw(this.j, 3.0f);
        this.qv.setTextSize(16.0f);
        this.qv.setTextColor(Color.parseColor("#161823"));
        this.qv.setLayoutParams(layoutParams4);
        this.g.addView(this.qv);
        linearLayout2.addView(this.g);
        return j(i, linearLayout, i2);
    }

    public cw g(String str) {
        this.gq = str;
        return this;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        j jVar = this.la;
        if (jVar != null) {
            jVar.cw(this);
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j();
        setCanceledOnTouchOutside(false);
        xt();
    }

    public cw r(String str) {
        this.tj = str;
        return this;
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        cw();
    }

    public String r() {
        return this.gq;
    }

    public void j() {
        if (this.j == null) {
            this.j = v.getContext();
        }
        if (this.j.getResources().getConfiguration().orientation == 1) {
            this.h = j(1);
        } else {
            this.h = j(0);
        }
        setContentView(this.h);
    }

    public cw ae(String str) {
        this.x = str;
        return this;
    }

    public cw up(String str) {
        this.f = str;
        return this;
    }

    private View j(int i) {
        int iCw;
        LinearLayout linearLayoutXt = xt(i);
        LinearLayout linearLayout = new LinearLayout(this.j);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        if (i == 0) {
            iCw = ed.cw(this.j, 40.0f);
        } else {
            layoutParams.addRule(3, m().getId());
            iCw = ed.cw(this.j, 16.0f);
        }
        layoutParams.leftMargin = iCw;
        layoutParams.rightMargin = iCw;
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        this.p.addView(linearLayout);
        this.r = new TTRoundRectImageView(this.j);
        int iCw2 = ed.cw(this.j, 64.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iCw2, iCw2);
        layoutParams2.gravity = 1;
        if (i == 0) {
            layoutParams2.topMargin = ed.cw(this.j, 40.0f);
        } else {
            layoutParams2.topMargin = ed.cw(this.j, 36.0f);
        }
        this.r.setMaxHeight(iCw2);
        this.r.setMaxWidth(iCw2);
        this.r.setMinimumHeight(iCw2);
        this.r.setMinimumWidth(iCw2);
        this.r.setLayoutParams(layoutParams2);
        linearLayout.addView(this.r);
        return j(i, linearLayoutXt, linearLayout, iCw);
    }

    public cw tl(String str) {
        this.ch = str;
        return this;
    }

    protected void cw() {
        String str;
        int iR;
        if (this.j == null) {
            this.j = v.getContext();
        }
        int i = this.j.getResources().getConfiguration().orientation;
        TextView textView = this.up;
        if (textView != null) {
            textView.setText(this.mi);
        } else {
            TTRoundRectImageView tTRoundRectImageView = this.r;
            if (tTRoundRectImageView != null) {
                tTRoundRectImageView.setVisibility(8);
            }
        }
        if (this.r != null && !TextUtils.isEmpty(this.kt)) {
            com.bytedance.sdk.openadsdk.g.xt.j(this.kt).j(this.r);
        } else {
            TTRoundRectImageView tTRoundRectImageView2 = this.r;
            if (tTRoundRectImageView2 != null) {
                tTRoundRectImageView2.setVisibility(8);
            }
        }
        if (this.m != null) {
            if (TextUtils.isEmpty(this.tj)) {
                this.m.setVisibility(8);
            } else {
                this.m.setText(this.tj);
            }
        }
        if (this.tl != null) {
            JSONArray jSONArray = this.f8189a;
            if (jSONArray != null && jSONArray.length() > 0) {
                WindowManager windowManager = (WindowManager) this.j.getSystemService("window");
                Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
                if (defaultDisplay != null) {
                    int width = defaultDisplay.getWidth();
                    if (width > defaultDisplay.getHeight()) {
                        double dR = ed.r(this.j, width);
                        iR = ((int) (dR - (0.38d * dR))) - 80;
                    } else {
                        iR = ed.r(this.j, width) - 36;
                    }
                } else {
                    iR = 0;
                }
                int length = this.f8189a.length() <= 3 ? this.f8189a.length() : 3;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    String strOptString = this.f8189a.optString(i2);
                    if (!TextUtils.isEmpty(strOptString)) {
                        TextView textView2 = new TextView(this.j);
                        textView2.setText(strOptString);
                        textView2.setTextSize(12.0f);
                        textView2.setTextColor(Color.parseColor("#161823"));
                        textView2.setAlpha(0.75f);
                        textView2.setBackgroundColor(Color.parseColor("#0F161823"));
                        int iCw = ed.cw(this.j, 6.0f);
                        textView2.setPadding(iCw, 0, iCw, 0);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        int iCw2 = ed.cw(this.j, 3.0f);
                        layoutParams.leftMargin = iCw2;
                        layoutParams.rightMargin = iCw2;
                        textView2.setLayoutParams(layoutParams);
                        textView2.getPaint().getTextBounds(strOptString, 0, strOptString.length(), new Rect());
                        iR -= ed.r(this.j, r10.width()) + 20;
                        if (iR >= 0) {
                            this.tl.addView(textView2);
                        } else if (this.tl.getChildCount() <= 0) {
                            this.tl.setVisibility(8);
                        }
                    }
                    i2++;
                }
            } else {
                this.tl.setVisibility(8);
            }
        }
        if (this.oq != null && this.qv != null) {
            float f = this.l;
            if (f <= 0.0f) {
                LinearLayout linearLayout = this.g;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                this.oq.setVisibility(8);
                this.qv.setVisibility(8);
            } else {
                if (f > 5.0f) {
                    f = 5.0f;
                }
                this.l = f;
                this.qv.setText(new DecimalFormat(".0").format(this.l));
                this.oq.setRating(this.l);
                this.oq.j(ed.cw(this.j, 16.0f), ed.cw(this.j, 15.0f));
                this.oq.j(ed.cw(this.j, 3.0f), 0, ed.cw(this.j, 3.0f), 0);
                this.oq.j();
            }
        }
        if (this.vl != null) {
            str = TextUtils.isEmpty(this.f) ? String.format("版本号：%1$s", "暂无") : String.format("版本号：%1$s", this.f);
            if (i == 2) {
                TextPaint paint = this.vl.getPaint();
                Rect rect = new Rect();
                paint.getTextBounds(str, 0, str.length(), rect);
                double dOq = ed.oq(this.j);
                int iWidth = (((int) (dOq - (0.4d * dOq))) - rect.width()) - ed.cw(this.j, 106.0f);
                TextView textView3 = this.ws;
                if (textView3 != null) {
                    TextPaint paint2 = textView3.getPaint();
                    String string = this.ws.getText().toString();
                    paint2.getTextBounds(string, 0, string.length(), rect);
                    iWidth -= rect.width();
                }
                TextView textView4 = this.ae;
                if (textView4 != null) {
                    TextPaint paint3 = textView4.getPaint();
                    String string2 = this.ae.getText().toString();
                    paint3.getTextBounds(string2, 0, string2.length(), rect);
                    iWidth -= rect.width();
                }
                TextView textView5 = this.av;
                if (textView5 != null) {
                    TextPaint paint4 = textView5.getPaint();
                    String string3 = this.av.getText().toString();
                    paint4.getTextBounds(string3, 0, string3.length(), rect);
                    iWidth -= rect.width();
                }
                if (this.az != null && !TextUtils.isEmpty(this.x)) {
                    TextPaint paint5 = this.az.getPaint();
                    String string4 = this.az.getText().toString();
                    paint5.getTextBounds(string4, 0, TextUtils.isEmpty(string4) ? 0 : string4.length(), rect);
                    iWidth -= rect.width();
                }
                if (iWidth <= 0) {
                    ((LinearLayout.LayoutParams) this.vl.getLayoutParams()).weight = 1.0f;
                }
            }
            if (i == 1) {
                this.vl.setText(str);
            }
        } else {
            str = "";
        }
        TextView textView6 = this.jy;
        if (textView6 != null) {
            textView6.setSelected(true);
            String str2 = TextUtils.isEmpty(this.ch) ? String.format("开发者：%1$s", "补充中，可于应用官网查看") : String.format("开发者：%1$s", this.ch);
            if (i == 2) {
                str2 = str2 + "  " + str;
            }
            this.jy.setText(str2);
        }
    }

    public cw m(String str) {
        this.v = str;
        return this;
    }

    private LinearLayout xt(int i, LinearLayout linearLayout, int i2, LinearLayout linearLayout2, View view) {
        if (i == 0) {
            j(i, (ViewGroup) linearLayout2);
            if (!TextUtils.isEmpty(this.v)) {
                View imageView = new ImageView(this.j);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ed.cw(this.j, 0.5f), ed.cw(this.j, 9.0f));
                layoutParams.leftMargin = ed.cw(this.j, 8.0f);
                layoutParams.gravity = 17;
                imageView.setLayoutParams(layoutParams);
                imageView.setBackgroundColor(Color.parseColor("#D8D8D8"));
                linearLayout2.addView(imageView);
            }
        }
        int iCw = ed.cw(this.j, 8.0f);
        j(linearLayout2, iCw);
        xt(linearLayout2, iCw);
        return j(i, linearLayout, i2, linearLayout2, view, iCw);
    }

    private LinearLayout j(int i, LinearLayout linearLayout, LinearLayout linearLayout2, int i2) {
        this.up = new TextView(this.j);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 49;
        if (i == 0) {
            layoutParams.topMargin = ed.cw(this.j, 16.0f);
            int iCw = ed.cw(this.j, 25.0f);
            layoutParams.leftMargin = iCw;
            layoutParams.rightMargin = iCw;
        } else {
            layoutParams.topMargin = ed.cw(this.j, 14.0f);
        }
        this.up.setLayoutParams(layoutParams);
        this.up.setEllipsize(TextUtils.TruncateAt.END);
        this.up.setTextColor(Color.parseColor("#161823"));
        this.up.setTextSize(18.0f);
        this.up.setGravity(17);
        this.up.setTypeface(null, 1);
        linearLayout2.addView(this.up);
        this.m = new TextView(this.j);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.topMargin = ed.cw(this.j, 5.0f);
        this.m.setLayoutParams(layoutParams2);
        this.m.setEllipsize(TextUtils.TruncateAt.END);
        this.m.setSingleLine(true);
        this.m.setAlpha(0.5f);
        this.m.setTextColor(Color.parseColor("#161823"));
        this.m.setTextSize(14.0f);
        this.m.setGravity(17);
        linearLayout2.addView(this.m);
        return xt(i, linearLayout, linearLayout2, i2);
    }

    private void xt(LinearLayout linearLayout, int i) {
        linearLayout.addView(up());
        this.ae = new TextView(this.j);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = i;
        layoutParams.rightMargin = i;
        this.ae.setLayoutParams(layoutParams);
        this.ae.setAlpha(0.75f);
        this.ae.setTextColor(Color.parseColor("#66161823"));
        if (this.j.getResources().getConfiguration().orientation == 2) {
            this.ae.setTextSize(10.0f);
        } else {
            this.ae.setTextSize(12.0f);
        }
        this.ae.setText("权限");
        linearLayout.addView(this.ae);
    }

    private LinearLayout xt(int i) {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout linearLayout = new LinearLayout(this.j);
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(i);
        linearLayout.setBackgroundColor(Color.parseColor("#99000000"));
        linearLayout.setLayoutParams(layoutParams3);
        View view = new View(this.j);
        if (i == 0) {
            layoutParams = new LinearLayout.LayoutParams(0, -1);
        } else {
            layoutParams = new LinearLayout.LayoutParams(-1, 0);
        }
        layoutParams.weight = 0.38f;
        view.setLayoutParams(layoutParams);
        linearLayout.addView(view);
        this.p = new RelativeLayout(this.j);
        if (i == 0) {
            layoutParams2 = new LinearLayout.LayoutParams(0, -1);
        } else {
            layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        }
        layoutParams2.weight = 0.62f;
        layoutParams2.gravity = 1;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(ed.cw(this.j, 8.0f));
        this.p.setBackground(gradientDrawable);
        this.p.setLayoutParams(layoutParams2);
        linearLayout.addView(this.p);
        return j(i, linearLayout);
    }

    private LinearLayout j(int i, LinearLayout linearLayout, int i2) {
        Button button = new Button(this.j);
        this.i = button;
        button.setId(View.generateViewId());
        LinearLayout linearLayout2 = new LinearLayout(this.j);
        linearLayout2.setId(View.generateViewId());
        View view = new View(this.j);
        view.setId(View.generateViewId());
        TextView textView = new TextView(this.j);
        this.jy = textView;
        textView.setId(View.generateViewId());
        if (i == 1) {
            j(i, this.p);
        } else {
            j(ed.cw(this.j, 89.0f), i);
        }
        return j(i, linearLayout, i2, linearLayout2, view);
    }

    private LinearLayout j(int i, LinearLayout linearLayout, int i2, LinearLayout linearLayout2, View view) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(2, linearLayout2.getId());
        if (i == 1) {
            layoutParams.leftMargin = i2;
            layoutParams.rightMargin = i2;
        } else {
            int iCw = ed.cw(this.j, 16.0f);
            layoutParams.leftMargin = iCw;
            layoutParams.rightMargin = iCw;
        }
        layoutParams.topMargin = ed.cw(this.j, 3.0f);
        this.jy.setEllipsize(TextUtils.TruncateAt.END);
        this.jy.setGravity(17);
        this.jy.setTextColor(Color.parseColor("#4D161823"));
        if (i == 0) {
            this.jy.setTextSize(10.0f);
        } else {
            this.jy.setTextSize(12.0f);
        }
        this.jy.setLayoutParams(layoutParams);
        this.p.addView(this.jy);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.leftMargin = i2;
        layoutParams2.rightMargin = i2;
        if (i == 1) {
            layoutParams2.topMargin = ed.cw(this.j, 9.0f);
        } else {
            layoutParams2.topMargin = ed.cw(this.j, 2.0f);
            layoutParams2.bottomMargin = ed.cw(this.j, 20.0f);
        }
        if (i == 1) {
            layoutParams2.addRule(2, view.getId());
        } else {
            layoutParams2.addRule(12);
            layoutParams2.addRule(14);
        }
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(layoutParams2);
        linearLayout2.setGravity(1);
        return xt(i, linearLayout, i2, linearLayout2, view);
    }

    protected void xt() {
        if (this.j == null) {
            this.j = v.getContext();
        }
        this.xt.clear();
        this.xt.push(this.r);
        this.xt.push(this.up);
        this.xt.push(this.m);
        this.xt.push(this.tl);
        this.xt.push(this.g);
        ae();
        this.av.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.cw.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (cw.this.la == null) {
                    return;
                }
                cw.this.la.up(cw.this);
            }
        });
        if (this.az != null && !TextUtils.isEmpty(this.x)) {
            this.az.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.cw.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (cw.this.la != null) {
                        cw.this.la.m(cw.this);
                    }
                }
            });
        }
        this.ae.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.cw.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (cw.this.la != null) {
                    cw.this.la.xt(cw.this);
                }
            }
        });
        this.cw.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.cw.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (cw.this.la != null) {
                    cw.this.la.cw(cw.this);
                }
            }
        });
        this.ws.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.cw.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (cw.this.la != null) {
                    cw.this.la.r(cw.this);
                }
            }
        });
        this.i.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.cw.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (cw.this.la != null) {
                    cw.this.la.j(cw.this);
                }
            }
        });
    }

    public cw xt(String str) {
        this.kt = str;
        return this;
    }

    private void j(LinearLayout linearLayout, int i) {
        this.av = new TextView(this.j);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = i;
        layoutParams.rightMargin = i;
        this.av.setLayoutParams(layoutParams);
        this.av.setAlpha(0.75f);
        this.av.setTextColor(Color.parseColor("#66161823"));
        if (this.j.getResources().getConfiguration().orientation == 2) {
            this.av.setTextSize(10.0f);
        } else {
            this.av.setTextSize(12.0f);
        }
        this.av.setText("功能");
        linearLayout.addView(this.av);
    }

    private LinearLayout j(int i, LinearLayout linearLayout, int i2, LinearLayout linearLayout2, View view, int i3) {
        linearLayout2.addView(up());
        this.ws = new TextView(this.j);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = i3;
        layoutParams.rightMargin = i3;
        this.ws.setLayoutParams(layoutParams);
        this.ws.setAlpha(0.75f);
        this.ws.setTextColor(Color.parseColor("#66161823"));
        if (this.j.getResources().getConfiguration().orientation == 2) {
            this.ws.setTextSize(10.0f);
        } else {
            this.ws.setTextSize(12.0f);
        }
        this.ws.setText("隐私");
        linearLayout2.addView(this.ws);
        if (!TextUtils.isEmpty(this.x)) {
            linearLayout2.addView(up());
            this.az = new TextView(this.j);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.leftMargin = i3;
            layoutParams2.rightMargin = i3;
            this.az.setLayoutParams(layoutParams2);
            this.az.setAlpha(0.75f);
            this.az.setTextColor(Color.parseColor("#66161823"));
            if (this.j.getResources().getConfiguration().orientation == 2) {
                this.az.setTextSize(10.0f);
            } else {
                this.az.setTextSize(12.0f);
            }
            this.az.setText("备案");
            linearLayout2.addView(this.az);
        }
        this.p.addView(linearLayout2);
        if (i == 0) {
            return linearLayout;
        }
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, ed.cw(this.j, 1.0f));
        layoutParams3.topMargin = ed.cw(this.j, 12.0f);
        layoutParams3.addRule(2, this.i.getId());
        view.setLayoutParams(layoutParams3);
        view.setBackgroundColor(Color.parseColor("#E8E8E8"));
        this.p.addView(view);
        j(i2, i);
        return linearLayout;
    }

    public cw cw(String str) {
        this.s = str;
        return this;
    }

    private LinearLayout j(int i, LinearLayout linearLayout) {
        if (i == 0) {
            this.cw = new ImageView(this.j);
            int iCw = ed.cw(this.j, 28.0f);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iCw, iCw);
            int iCw2 = ed.cw(this.j, 36.0f);
            layoutParams.topMargin = iCw2;
            layoutParams.rightMargin = iCw2;
            layoutParams.leftMargin = iCw2;
            layoutParams.bottomMargin = iCw2;
            layoutParams.addRule(10);
            layoutParams.addRule(21);
            layoutParams.addRule(11);
            this.cw.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.cw.setLayoutParams(layoutParams);
            this.cw.setMaxHeight(iCw);
            this.cw.setMaxWidth(iCw);
            this.cw.setMinimumHeight(iCw);
            this.cw.setMinimumWidth(iCw);
            com.bytedance.sdk.openadsdk.res.xt xtVar = new com.bytedance.sdk.openadsdk.res.xt(ed.cw(this.j, 28.0f));
            xtVar.j(Color.parseColor("#66161823"));
            float fCw = ed.cw(this.j, 2.0f);
            xtVar.j(fCw);
            com.bytedance.sdk.openadsdk.res.cw cwVar = new com.bytedance.sdk.openadsdk.res.cw(ed.cw(this.j, 12.0f));
            cwVar.j(-1);
            cwVar.j(fCw);
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{xtVar, cwVar});
            layerDrawable.setLayerInset(0, 0, 0, 0, 0);
            int iCw3 = ed.cw(this.j, 8.0f);
            layerDrawable.setLayerInset(1, iCw3, iCw3, iCw3, iCw3);
            this.cw.setImageDrawable(layerDrawable);
            this.p.addView(this.cw);
        }
        return linearLayout;
    }

    private void j(int i, ViewGroup viewGroup) {
        this.vl = new TextView(this.j);
        if (i == 1) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(14);
            layoutParams.addRule(2, this.jy.getId());
            int iCw = ed.cw(this.j, 16.0f);
            layoutParams.leftMargin = iCw;
            layoutParams.rightMargin = iCw;
            layoutParams.topMargin = ed.cw(this.j, 30.0f);
            this.vl.setLayoutParams(layoutParams);
            this.vl.setGravity(17);
        } else {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = GravityCompat.START;
            this.vl.setLayoutParams(layoutParams2);
        }
        this.vl.setEllipsize(TextUtils.TruncateAt.END);
        this.vl.setTextColor(Color.parseColor("#57161823"));
        if (i == 0) {
            this.vl.setTextSize(10.0f);
        } else {
            this.vl.setTextSize(12.0f);
        }
        viewGroup.addView(this.vl);
    }

    private void j(int i, int i2) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = i;
        layoutParams.rightMargin = i;
        if (i2 == 1) {
            layoutParams.topMargin = ed.cw(this.j, 14.0f);
            layoutParams.bottomMargin = ed.cw(this.j, 46.0f);
            layoutParams.addRule(12);
        } else {
            layoutParams.topMargin = ed.cw(this.j, 10.0f);
            layoutParams.bottomMargin = ed.cw(this.j, 24.0f);
            layoutParams.addRule(2, this.jy.getId());
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#F93F3F"));
        gradientDrawable.setCornerRadius(ed.cw(this.j, 3.0f));
        this.i.setBackground(gradientDrawable);
        this.i.setGravity(17);
        this.i.setText("立即下载");
        int iCw = ed.cw(this.j, 13.0f);
        this.i.setPadding(0, iCw, 0, iCw);
        this.i.setTextColor(-1);
        this.i.setLayoutParams(layoutParams);
        this.i.setTextSize(15.0f);
        this.p.addView(this.i);
        if (i2 != 1 || TextUtils.isEmpty(this.s)) {
            return;
        }
        int iCw2 = ed.cw(this.j, 60.0f);
        com.bytedance.sdk.openadsdk.core.ugeno.component.lottie.xt xtVar = new com.bytedance.sdk.openadsdk.core.ugeno.component.lottie.xt(this.j);
        this.w = xtVar;
        xtVar.j(MapBundleKey.MapObjKey.OBJ_SRC, this.s);
        this.w.j("loop", RequestConstant.TRUE);
        this.w.j("autoPlay", RequestConstant.TRUE);
        this.w.j(MediaFormat.KEY_WIDTH, String.valueOf(iCw2));
        this.w.j(MediaFormat.KEY_HEIGHT, String.valueOf(iCw2));
        this.w.j("scaleType", "fitXY");
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iCw2, iCw2);
        layoutParams2.addRule(11);
        layoutParams2.addRule(3, this.i.getId());
        layoutParams2.rightMargin = ed.cw(this.j, 73.0f);
        layoutParams2.topMargin = -ed.cw(this.j, 85.0f);
        this.w.j(layoutParams2);
        UgenLottieView ugenLottieViewG = this.w.g();
        if (ugenLottieViewG == null) {
            return;
        }
        this.w.xt();
        this.p.addView(ugenLottieViewG);
    }

    private View j(RelativeLayout relativeLayout) {
        View view = new View(this.j);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, ed.cw(this.j, 1.0f));
        layoutParams.addRule(3, relativeLayout.getId());
        view.setLayoutParams(layoutParams);
        view.setBackgroundColor(Color.parseColor("#E8E8E8"));
        view.setId(View.generateViewId());
        this.p.addView(view);
        return view;
    }

    public cw j(String str) {
        this.mi = str;
        return this;
    }

    public cw j(JSONArray jSONArray) {
        this.f8189a = jSONArray;
        return this;
    }

    public cw j(float f) {
        this.l = f;
        return this;
    }

    public cw j(j jVar) {
        this.la = jVar;
        return this;
    }
}
