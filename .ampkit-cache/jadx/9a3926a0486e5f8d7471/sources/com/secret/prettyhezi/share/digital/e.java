package com.secret.prettyhezi.share.digital;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Server.n;
import com.secret.prettyhezi.View.u;
import com.secret.prettyhezi.Yclh4J3zF;
import g4.h;

/* JADX INFO: loaded from: classes.dex */
public class e extends u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    b f9115m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    TextView f9116n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    TextView f9117o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    TextView f9118p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    TextView f9119q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    TextView f9120r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f9121s;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f9122d;

        a(Yclh4J3zF yclh4J3zF) {
            this.f9122d = yclh4J3zF;
        }

        @Override // g4.e
        public void a(View view) {
            d dVar = (d) ((u) e.this).f8165i;
            int i6 = dVar.status;
            if (i6 == 0 || i6 == 1) {
                this.f9122d.O0(TXtUFIZ.class, dVar.id);
            }
        }
    }

    public static class b extends LinearLayout {
        public b(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
            setOrientation(0);
            setGravity(16);
        }

        public void a(d dVar) {
            Context context;
            StringBuilder sb;
            String str;
            removeAllViews();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h.r(130.0f), -2);
            layoutParams.rightMargin = h.r(2.0f);
            addView(g4.d.b(getContext(), 10.0f, -7829368, "下单：" + h.v(dVar.created_at)), layoutParams);
            ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(h.r(120.0f), -2);
            long j6 = dVar.updated_at;
            if (j6 > 0 && dVar.status == 1) {
                context = getContext();
                sb = new StringBuilder();
                str = "成交：";
            } else {
                if (j6 <= 0 || dVar.status != -1) {
                    return;
                }
                context = getContext();
                sb = new StringBuilder();
                str = "失败：";
            }
            sb.append(str);
            sb.append(h.v(dVar.updated_at));
            addView(g4.d.b(context, 10.0f, -7829368, sb.toString()), layoutParams2);
        }
    }

    public e(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF, 0);
        setPadding(h.r(6.0f), h.r(2.0f), h.r(6.0f), h.r(2.0f));
        setOrientation(0);
        setGravity(16);
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        addView(linearLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = new LinearLayout(yclh4J3zF);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, h.r(30.0f)));
        this.f9117o = g4.d.a(yclh4J3zF, 12.0f, -16777216);
        this.f9118p = g4.d.a(yclh4J3zF, 12.0f, -65536);
        linearLayout2.addView(this.f9117o, new LinearLayout.LayoutParams(h.r(130.0f), -2));
        linearLayout2.addView(this.f9118p, new LinearLayout.LayoutParams(h.r(120.0f), -2));
        LinearLayout linearLayout3 = new LinearLayout(yclh4J3zF);
        this.f9121s = linearLayout3;
        linearLayout3.setOrientation(0);
        this.f9121s.setGravity(16);
        linearLayout.addView(this.f9121s, new LinearLayout.LayoutParams(-1, h.r(30.0f)));
        this.f9119q = g4.d.a(yclh4J3zF, 12.0f, -16777216);
        this.f9120r = g4.d.a(yclh4J3zF, 12.0f, -65536);
        this.f9121s.addView(this.f9119q, new LinearLayout.LayoutParams(h.r(130.0f), -2));
        this.f9121s.addView(this.f9120r, new LinearLayout.LayoutParams(h.r(120.0f), -2));
        b bVar = new b(yclh4J3zF);
        this.f9115m = bVar;
        linearLayout.addView(bVar, new LinearLayout.LayoutParams(-1, h.r(30.0f)));
        this.f9116n = g4.d.c(yclh4J3zF, 14, -1, "操作", 17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h.r(70.0f), h.r(40.0f));
        layoutParams.rightMargin = h.r(6.0f);
        addView(this.f9116n, layoutParams);
        setOnClickListener(new a(yclh4J3zF));
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(n nVar) {
        d dVar = (d) nVar;
        this.f9115m.a(dVar);
        this.f9117o.setText("预兑" + h.C(dVar.score0) + "积分");
        this.f9118p.setText("约需" + h.C(dVar.amount0) + "USDT");
        if (dVar.status == 1) {
            this.f9121s.setVisibility(0);
            this.f9119q.setText("实兑" + h.C(dVar.score1) + "积分");
            this.f9120r.setText("实付" + h.C(dVar.amount1) + "USDT");
        } else {
            this.f9121s.setVisibility(8);
        }
        this.f9116n.setText(dVar.StatusName());
        int i6 = dVar.status;
        if (i6 != -2 && i6 != -1) {
            if (i6 == 0) {
                this.f9116n.setBackground(h.d(h.b(Color.parseColor("#333333"), 5.0f), h.b(Color.parseColor("#aaaaaa"), 5.0f)));
                this.f9116n.setEnabled(true);
                this.f9116n.setTextColor(-65536);
                return;
            } else if (i6 != 1) {
                return;
            }
        }
        this.f9116n.setEnabled(false);
        this.f9116n.setTextColor(-1);
        this.f9116n.setBackground(h.b(Color.parseColor("#666666"), 5.0f));
    }
}
