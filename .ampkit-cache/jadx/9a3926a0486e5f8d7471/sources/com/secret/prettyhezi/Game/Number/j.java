package com.secret.prettyhezi.Game.Number;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Game.ShvRu5E;
import com.secret.prettyhezi.Game.Try.NmszvX;

/* JADX INFO: loaded from: classes.dex */
public class j extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TextView f6450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    TextView f6451c;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ GFccD2FL f6452d;

        a(GFccD2FL gFccD2FL) {
            this.f6452d = gFccD2FL;
        }

        @Override // g4.e
        protected void a(View view) {
            this.f6452d.O0(ShvRu5E.class, 1L);
        }
    }

    class b extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ GFccD2FL f6454d;

        b(GFccD2FL gFccD2FL) {
            this.f6454d = gFccD2FL;
        }

        @Override // g4.e
        protected void a(View view) {
            this.f6454d.O0(NmszvX.class, 0L);
        }
    }

    class c extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ GFccD2FL f6456d;

        c(GFccD2FL gFccD2FL) {
            this.f6456d = gFccD2FL;
        }

        @Override // g4.e
        protected void a(View view) {
            this.f6456d.O0(NmszvX.class, 1L);
        }
    }

    public j(GFccD2FL gFccD2FL) {
        super(gFccD2FL);
        this.f6450b = null;
        this.f6451c = null;
        setOrientation(0);
        setGravity(17);
        View viewC = g4.d.c(gFccD2FL, 14, -1, gFccD2FL.e1() + "记录", 17);
        viewC.setBackground(g4.h.e(g4.h.b(-16777216, 5.0f), g4.h.b(Color.parseColor("#666666"), 5.0f), g4.h.b(Color.parseColor("#666666"), 5.0f)));
        viewC.setOnClickListener(new a(gFccD2FL));
        addView(viewC, new LinearLayout.LayoutParams(g4.h.r(76.0f), g4.h.r(36.0f)));
        TextView textViewC = g4.d.c(gFccD2FL, 14, -1, "试玩日榜", 17);
        this.f6450b = textViewC;
        textViewC.setBackground(g4.h.e(g4.h.b(-65536, 5.0f), g4.h.b(Color.parseColor("#666666"), 5.0f), g4.h.b(Color.parseColor("#666666"), 5.0f)));
        this.f6450b.setOnClickListener(new b(gFccD2FL));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(76.0f), g4.h.r(36.0f));
        layoutParams.leftMargin = g4.h.r(12.0f);
        addView(this.f6450b, layoutParams);
        TextView textViewC2 = g4.d.c(gFccD2FL, 14, -1, "试玩周榜", 17);
        this.f6451c = textViewC2;
        textViewC2.setBackground(g4.h.e(g4.h.b(-65536, 5.0f), g4.h.b(Color.parseColor("#666666"), 5.0f), g4.h.b(Color.parseColor("#666666"), 5.0f)));
        this.f6451c.setOnClickListener(new c(gFccD2FL));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(76.0f), g4.h.r(36.0f));
        layoutParams2.leftMargin = g4.h.r(12.0f);
        addView(this.f6451c, layoutParams2);
        this.f6450b.setVisibility(8);
        this.f6451c.setVisibility(8);
    }
}
