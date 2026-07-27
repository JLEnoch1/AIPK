package com.secret.prettyhezi.Game;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class d0 extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TextView f6648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    TextView f6649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    TextView f6650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    TextView f6651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    TextView f6652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f6653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    View f6654h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    TextView f6655i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    TextView f6656j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    LinearLayout f6657k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    TextView f6658l;

    public d0(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF);
        setPadding(g4.h.r(12.0f), g4.h.r(6.0f), g4.h.r(12.0f), g4.h.r(6.0f));
        setOrientation(1);
        setBackgroundColor(-1);
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewB = g4.d.b(yclh4J3zF, 18.0f, -16777216, HttpUrl.FRAGMENT_ENCODE_SET);
        this.f6648b = textViewB;
        linearLayout.addView(textViewB, new LinearLayout.LayoutParams(-2, -2));
        TextView textViewC = g4.d.c(yclh4J3zF, 14, -65536, "金币/注", 5);
        this.f6649c = textViewC;
        linearLayout.addView(textViewC, new LinearLayout.LayoutParams(0, -2, 1.0f));
        LinearLayout linearLayout2 = new LinearLayout(yclh4J3zF);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = g4.h.r(4.0f);
        addView(linearLayout2, layoutParams);
        TextView textViewB2 = g4.d.b(yclh4J3zF, 14.0f, Color.parseColor("#666666"), "当期编号");
        this.f6650d = textViewB2;
        linearLayout2.addView(textViewB2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewB3 = g4.d.b(yclh4J3zF, 14.0f, -16777216, HttpUrl.FRAGMENT_ENCODE_SET);
        this.f6651e = textViewB3;
        linearLayout2.addView(textViewB3, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout3 = new LinearLayout(yclh4J3zF);
        this.f6657k = linearLayout3;
        linearLayout3.setOrientation(1);
        this.f6657k.setGravity(16);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(g4.h.r(1.0f), Color.parseColor("#cccccc"), g4.h.r(4.0f), g4.h.r(4.0f));
        this.f6657k.setBackground(gradientDrawable);
        this.f6657k.setPadding(g4.h.r(10.0f), g4.h.r(10.0f), g4.h.r(10.0f), g4.h.r(10.0f));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = g4.h.r(6.0f);
        addView(this.f6657k, layoutParams2);
        TextView textViewA = g4.d.a(yclh4J3zF, 14.0f, Color.parseColor("#333333"));
        this.f6658l = textViewA;
        this.f6657k.addView(textViewA, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout4 = new LinearLayout(yclh4J3zF);
        linearLayout4.setOrientation(1);
        linearLayout4.setGravity(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = g4.h.r(10.0f);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setStroke(g4.h.r(1.0f), Color.parseColor("#cccccc"), g4.h.r(4.0f), g4.h.r(4.0f));
        linearLayout4.setBackground(gradientDrawable2);
        linearLayout4.setPadding(g4.h.r(10.0f), g4.h.r(10.0f), g4.h.r(10.0f), g4.h.r(10.0f));
        addView(linearLayout4, layoutParams3);
        TextView textViewB4 = g4.d.b(yclh4J3zF, 14.0f, -16777216, HttpUrl.FRAGMENT_ENCODE_SET);
        this.f6652f = textViewB4;
        linearLayout4.addView(textViewB4, new LinearLayout.LayoutParams(-1, -2));
        this.f6653g = yclh4J3zF.o().x - g4.h.r(48.0f);
        LinearLayout linearLayout5 = new LinearLayout(yclh4J3zF);
        linearLayout5.setBackground(g4.h.b(Color.parseColor("#cccccc"), 6.0f));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, g4.h.r(12.0f));
        int iR = g4.h.r(4.0f);
        layoutParams4.bottomMargin = iR;
        layoutParams4.topMargin = iR;
        linearLayout4.addView(linearLayout5, layoutParams4);
        View view = new View(yclh4J3zF);
        this.f6654h = view;
        view.setBackground(g4.h.b(Color.parseColor("#ffff00"), 6.0f));
        linearLayout5.addView(this.f6654h, new LinearLayout.LayoutParams(g4.h.r(1.0f), -1));
        LinearLayout linearLayout6 = new LinearLayout(yclh4J3zF);
        linearLayout6.setOrientation(0);
        linearLayout4.addView(linearLayout6, new LinearLayout.LayoutParams(-1, -2));
        this.f6655i = g4.d.a(yclh4J3zF, 12.0f, Color.parseColor("#333333"));
        this.f6656j = g4.d.a(yclh4J3zF, 12.0f, Color.parseColor("#333333"));
        linearLayout6.addView(this.f6655i, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout6.addView(this.f6656j, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout7 = new LinearLayout(yclh4J3zF);
        linearLayout6.setOrientation(0);
        linearLayout4.addView(linearLayout7, new LinearLayout.LayoutParams(-1, -2));
        linearLayout7.addView(g4.d.b(yclh4J3zF, 12.0f, Color.parseColor("#666666"), "已下注"), new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout7.addView(g4.d.b(yclh4J3zF, 12.0f, Color.parseColor("#666666"), "可下注"), new LinearLayout.LayoutParams(-2, -2));
    }

    public void a(c0 c0Var) {
        this.f6648b.setText(c0Var.title);
        if (c0Var.Price() > 0) {
            this.f6649c.setText(c0Var.Price() + "金币/注");
            this.f6649c.setVisibility(0);
        } else {
            this.f6649c.setVisibility(8);
        }
        this.f6650d.setText("本期编号:" + c0Var.order_no);
        this.f6651e.setText("价值:" + c0Var.integral + "金币");
        this.f6652f.setText("总需:" + c0Var.share + "注");
        String str = c0Var.ct;
        if (str == null || str.isEmpty()) {
            this.f6657k.setVisibility(8);
        } else {
            this.f6657k.setVisibility(0);
            this.f6658l.setText(c0Var.ct);
        }
        b(c0Var);
    }

    public void b(c0 c0Var) {
        int i6 = c0Var.share - c0Var.sy_share;
        this.f6655i.setText(HttpUrl.FRAGMENT_ENCODE_SET + i6);
        this.f6656j.setText(c0Var.sy_share + HttpUrl.FRAGMENT_ENCODE_SET);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f6654h.getLayoutParams();
        int i7 = c0Var.sy_share;
        int i8 = i7 == 0 ? -1 : (this.f6653g * i6) / c0Var.share;
        layoutParams.width = i8;
        if (i7 > 0 && i6 > 0) {
            int i9 = this.f6653g;
            if (i8 < i9 / 100) {
                layoutParams.width = i9 / 100;
            }
        }
        this.f6654h.setLayoutParams(layoutParams);
    }
}
