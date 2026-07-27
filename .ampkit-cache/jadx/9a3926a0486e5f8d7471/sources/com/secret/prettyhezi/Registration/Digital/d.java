package com.secret.prettyhezi.Registration.Digital;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Yclh4J3zF;
import g4.e;
import g4.h;

/* JADX INFO: loaded from: classes.dex */
public class d extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    b f7117b;

    class a extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f7118d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f7119e;

        a(c cVar, Yclh4J3zF yclh4J3zF) {
            this.f7118d = cVar;
            this.f7119e = yclh4J3zF;
        }

        @Override // g4.e
        public void a(View view) {
            c cVar = this.f7118d;
            int i6 = cVar.status;
            if (i6 == 0 || i6 == 1) {
                this.f7119e.O0(Mh056S.class, cVar.id);
            }
        }
    }

    static class b extends LinearLayout {
        public b(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
            setOrientation(0);
            setGravity(16);
        }

        public void a(c cVar) {
            removeAllViews();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h.r(130.0f), -2);
            layoutParams.rightMargin = h.r(2.0f);
            addView(g4.d.b(getContext(), 10.0f, -7829368, "下单：" + h.v(cVar.created_at)), layoutParams);
            if (cVar.updated_at > cVar.created_at) {
                int i6 = cVar.status;
                String str = i6 == 1 ? "成交：" : i6 == 2 ? "失败：" : "更新：";
                addView(g4.d.b(getContext(), 10.0f, -7829368, str + h.v(cVar.updated_at)), new LinearLayout.LayoutParams(h.r(120.0f), -2));
            }
        }
    }

    public d(Yclh4J3zF yclh4J3zF, c cVar) {
        super(yclh4J3zF);
        setPadding(h.r(6.0f), h.r(2.0f), h.r(6.0f), h.r(2.0f));
        setOrientation(0);
        setGravity(16);
        setBackground(h.d(h.b(-1, 5.0f), h.b(Color.parseColor("#dddddd"), 5.0f)));
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        addView(linearLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = new LinearLayout(yclh4J3zF);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, h.r(30.0f)));
        linearLayout2.addView(g4.d.b(yclh4J3zF, 16.0f, -16777216, "注册码价格："), new LinearLayout.LayoutParams(-2, -2));
        linearLayout2.addView(g4.d.b(yclh4J3zF, 18.0f, -65536, h.H(cVar.usdt) + "USDT"), new LinearLayout.LayoutParams(-2, -2));
        b bVar = new b(yclh4J3zF);
        this.f7117b = bVar;
        linearLayout.addView(bVar, new LinearLayout.LayoutParams(-1, h.r(30.0f)));
        this.f7117b.a(cVar);
        TextView textViewC = g4.d.c(yclh4J3zF, 14, -1, cVar.Status(), 17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h.r(70.0f), h.r(40.0f));
        layoutParams.rightMargin = h.r(6.0f);
        addView(textViewC, layoutParams);
        if (cVar.status == 0) {
            textViewC.setBackground(h.d(h.b(Color.parseColor("#333333"), 5.0f), h.b(Color.parseColor("#aaaaaa"), 5.0f)));
            textViewC.setTextColor(-65536);
        } else {
            textViewC.setTextColor(-1);
            textViewC.setBackground(h.b(Color.parseColor("#666666"), 5.0f));
        }
        setOnClickListener(new a(cVar, yclh4J3zF));
    }
}
