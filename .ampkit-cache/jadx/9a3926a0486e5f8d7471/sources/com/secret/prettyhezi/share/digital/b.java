package com.secret.prettyhezi.share.digital;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.Registration.l;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.f;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.t;
import g4.h;

/* JADX INFO: loaded from: classes.dex */
class b extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.secret.prettyhezi.share.digital.a f9108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    CMaRR f9109c;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        protected void a(View view) {
            b.this.a();
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.share.digital.b$b, reason: collision with other inner class name */
    class C0145b extends g4.e {
        C0145b() {
        }

        @Override // g4.e
        protected void a(View view) {
            Intent intent = new Intent(b.this.f9109c, (Class<?>) CExiNYJkS.class);
            Bundle bundle = new Bundle();
            bundle.putString("extra", f.e(b.this.f9108b));
            intent.putExtras(bundle);
            b.this.f9109c.startActivity(intent);
        }
    }

    class c extends Yclh4J3zF.s {

        class a implements a.g {

            /* JADX INFO: renamed from: com.secret.prettyhezi.share.digital.b$c$a$a, reason: collision with other inner class name */
            class C0146a implements t.f {
                C0146a() {
                }

                @Override // com.secret.prettyhezi.t.f
                public void a(String str) {
                    b.this.f9109c.A("取消成功");
                    b.this.f9109c.W0();
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.Device.a.g
            public void a(String str) {
                b.this.f9109c.J0();
                j.r(v.f7323a + "tron/json", new d(b.this.f9108b.id), true, new t.e(b.this.f9109c, new C0146a()));
            }
        }

        c() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            com.secret.prettyhezi.Device.a.h();
            com.secret.prettyhezi.Device.a.b(b.this.f9109c, new a());
        }
    }

    static class d extends l {
        public long xb;

        public d(long j6) {
            super("i");
            this.xb = j6;
        }
    }

    b(CMaRR cMaRR, com.secret.prettyhezi.share.digital.a aVar) {
        StringBuilder sb;
        double d6;
        ViewGroup viewGroup;
        String strStatus;
        super(cMaRR);
        this.f9108b = aVar;
        this.f9109c = cMaRR;
        setPadding(h.r(6.0f), h.r(2.0f), h.r(6.0f), h.r(2.0f));
        setOrientation(0);
        setGravity(16);
        setBackground(h.d(h.b(-1, 5.0f), h.b(Color.parseColor("#dddddd"), 5.0f)));
        LinearLayout linearLayout = new LinearLayout(cMaRR);
        addView(linearLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = new LinearLayout(cMaRR);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, h.r(30.0f)));
        TextView textViewB = g4.d.b(cMaRR, 12.0f, -16777216, "预兑 " + aVar.amount + "USDT");
        StringBuilder sb2 = new StringBuilder();
        if (aVar.status == 2) {
            sb = new StringBuilder();
            sb.append("消耗 ");
            d6 = aVar.score2;
        } else {
            sb = new StringBuilder();
            sb.append("冻结 ");
            d6 = aVar.score1;
        }
        sb.append(h.F(d6));
        sb2.append(sb.toString());
        sb2.append("积分");
        TextView textViewB2 = g4.d.b(cMaRR, 12.0f, -16777216, sb2.toString());
        linearLayout2.addView(textViewB, new LinearLayout.LayoutParams(h.r(120.0f), -2));
        linearLayout2.addView(textViewB2, new LinearLayout.LayoutParams(h.r(130.0f), -2));
        if (aVar.fee > 0.0d) {
            LinearLayout linearLayout3 = new LinearLayout(cMaRR);
            linearLayout3.setOrientation(0);
            linearLayout3.setGravity(16);
            linearLayout.addView(linearLayout3, new LinearLayout.LayoutParams(-1, h.r(22.0f)));
            StringBuilder sb3 = new StringBuilder();
            sb3.append(aVar.status == 2 ? "到账 " : "预到账 ");
            viewGroup = linearLayout;
            sb3.append(h.C(aVar.actual_amount));
            sb3.append("USDT");
            TextView textViewB3 = g4.d.b(cMaRR, 12.0f, -65536, sb3.toString());
            TextView textViewB4 = g4.d.b(cMaRR, 12.0f, -65536, "手续费 " + h.C(aVar.fee) + "USDT");
            linearLayout3.addView(textViewB3, new LinearLayout.LayoutParams(h.r(120.0f), -2));
            linearLayout3.addView(textViewB4, new LinearLayout.LayoutParams(h.r(130.0f), -2));
        } else {
            viewGroup = linearLayout;
        }
        LinearLayout linearLayout4 = new LinearLayout(cMaRR);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        viewGroup.addView(linearLayout4, new LinearLayout.LayoutParams(-1, h.r(30.0f)));
        linearLayout4.addView(g4.d.b(cMaRR, 12.0f, Color.parseColor("#666666"), "申请: " + h.v(aVar.created_at)), new LinearLayout.LayoutParams(h.r(120.0f), -2));
        TextView textViewA = g4.d.a(cMaRR, 12.0f, Color.parseColor("#666666"));
        linearLayout4.addView(textViewA, new LinearLayout.LayoutParams(h.r(130.0f), -2));
        if (aVar.status != 0) {
            strStatus = "更新: " + h.v(aVar.updated_at);
        } else {
            strStatus = aVar.Status();
        }
        textViewA.setText(strStatus);
        TextView textViewC = g4.d.c(cMaRR, 14, -1, aVar.status != 0 ? aVar.Status() : "取消", 17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h.r(70.0f), h.r(40.0f));
        layoutParams.rightMargin = h.r(6.0f);
        addView(textViewC, layoutParams);
        int i6 = aVar.status;
        if (i6 == 0) {
            textViewC.setBackground(h.d(h.b(Color.parseColor("#333333"), 5.0f), h.b(Color.parseColor("#aaaaaa"), 5.0f)));
            textViewC.setTextColor(-65536);
            textViewC.setOnClickListener(new a());
        } else if (i6 != 2) {
            textViewC.setTextColor(-1);
            textViewC.setBackground(h.b(Color.parseColor("#666666"), 5.0f));
        } else {
            textViewC.setBackground(h.d(h.b(Color.parseColor("#333333"), 5.0f), h.b(-1, 5.0f)));
            textViewC.setTextColor(-65536);
        }
        setOnClickListener(new C0145b());
    }

    void a() {
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - this.f9108b.created_at;
        CMaRR cMaRR = this.f9109c;
        if (jCurrentTimeMillis < 600) {
            cMaRR.z("挂单10分钟后才能取消");
        } else {
            cMaRR.D("取消会影响诚信值，多次取消可能导致取消数字货币权限", new String[]{"暂不取消", "取消兑换"}, new c(), true);
        }
    }
}
