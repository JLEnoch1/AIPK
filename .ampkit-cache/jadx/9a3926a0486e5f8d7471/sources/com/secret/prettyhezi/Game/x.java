package com.secret.prettyhezi.Game;

import android.graphics.Color;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class x extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TextView f6749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    TextView f6750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    TextView f6751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    TextView f6752e;

    public x(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF);
        setOrientation(0);
        setGravity(16);
        this.f6749b = g4.d.a(yclh4J3zF, 12.0f, Color.parseColor("#666666"));
        this.f6750c = g4.d.a(yclh4J3zF, 12.0f, Color.parseColor("#333333"));
        this.f6751d = g4.d.a(yclh4J3zF, 12.0f, Color.parseColor("#333333"));
        this.f6752e = g4.d.a(yclh4J3zF, 12.0f, Color.parseColor("#333333"));
        addView(this.f6749b, new LinearLayout.LayoutParams(0, -2, 3.0f));
        addView(this.f6750c, new LinearLayout.LayoutParams(0, -2, 1.0f));
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setOrientation(0);
        linearLayout.addView(this.f6751d, new LinearLayout.LayoutParams(-2, -2));
        addView(linearLayout, new LinearLayout.LayoutParams(0, -2, 3.0f));
        addView(this.f6752e, new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.f6751d.setBackground(g4.h.b(Color.parseColor("#f0f0f0"), 5.0f));
        this.f6751d.setPadding(g4.h.r(5.0f), g4.h.r(6.0f), g4.h.r(5.0f), g4.h.r(6.0f));
    }

    public static LinearLayout a(Yclh4J3zF yclh4J3zF) {
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        TextView textViewB = g4.d.b(yclh4J3zF, 12.0f, Color.parseColor("#333333"), "时间");
        TextView textViewB2 = g4.d.b(yclh4J3zF, 12.0f, Color.parseColor("#333333"), "数量");
        TextView textViewB3 = g4.d.b(yclh4J3zF, 12.0f, Color.parseColor("#333333"), "号码");
        TextView textViewB4 = g4.d.b(yclh4J3zF, 12.0f, Color.parseColor("#333333"), "中奖");
        linearLayout.addView(textViewB, new LinearLayout.LayoutParams(0, -2, 3.0f));
        linearLayout.addView(textViewB2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(textViewB3, new LinearLayout.LayoutParams(0, -2, 3.0f));
        linearLayout.addView(textViewB4, new LinearLayout.LayoutParams(0, -2, 1.0f));
        return linearLayout;
    }

    public void b(w wVar) {
        TextView textView;
        int color;
        this.f6749b.setText(g4.h.w(wVar.created_at_hm / 1000));
        this.f6750c.setText(HttpUrl.FRAGMENT_ENCODE_SET + wVar.num);
        String str = wVar.lucky_number;
        if (wVar.num > 1) {
            int i6 = Integer.parseInt(str);
            str = (str + " - ") + ((i6 + wVar.num) - 1);
        }
        this.f6751d.setText(str);
        this.f6752e.setText(wVar.bonus_state == 0 ? "未开奖" : wVar.bonus > 0 ? "已中奖" : "未中奖");
        if (wVar.bonus > 0) {
            textView = this.f6752e;
            color = -65536;
        } else {
            textView = this.f6752e;
            color = Color.parseColor("#666666");
        }
        textView.setTextColor(color);
    }
}
