package com.secret.prettyhezi.share.digital2;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.t;
import g4.h;

/* JADX INFO: loaded from: classes.dex */
public class a extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    d f9194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ED3oPN f9195c;

    /* JADX INFO: renamed from: com.secret.prettyhezi.share.digital2.a$a, reason: collision with other inner class name */
    class C0149a extends g4.e {
        C0149a() {
        }

        @Override // g4.e
        protected void a(View view) {
            a.this.a();
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        protected void a(View view) {
            a aVar = a.this;
            aVar.f9195c.O0(WuiXR4N.class, aVar.f9194b.id);
        }
    }

    class c extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: com.secret.prettyhezi.share.digital2.a$c$a, reason: collision with other inner class name */
        class C0150a implements t.f {
            C0150a() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                a.this.f9195c.A("取消成功");
                a.this.f9195c.a1();
            }
        }

        c() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            a.this.f9195c.J0();
            j.o(v.f7323a + "shop/score/withdraw/cancel?id=" + a.this.f9194b.id, true, new t.e(a.this.f9195c, new C0150a()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0290  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    a(ED3oPN eD3oPN, d dVar) {
        String str;
        StringBuilder sb;
        double d6;
        String str2;
        String string;
        Context context;
        int color;
        StringBuilder sb2;
        String str3;
        int i6;
        super(eD3oPN);
        this.f9194b = dVar;
        this.f9195c = eD3oPN;
        setPadding(h.r(6.0f), h.r(2.0f), h.r(6.0f), h.r(2.0f));
        setOrientation(0);
        setGravity(16);
        setBackground(h.d(h.b(-1, 5.0f), h.b(Color.parseColor("#dddddd"), 5.0f)));
        LinearLayout linearLayout = new LinearLayout(eD3oPN);
        addView(linearLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = new LinearLayout(eD3oPN);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, h.r(30.0f)));
        TextView textViewB = g4.d.b(eD3oPN, 12.0f, -16777216, "预兑 " + h.G(dVar.usdt0 + dVar.fee) + "USDT");
        StringBuilder sb3 = new StringBuilder();
        if (dVar.status == 1) {
            sb = new StringBuilder();
            sb.append("消耗 ");
            str = "USDT";
            d6 = dVar.score1;
        } else {
            str = "USDT";
            sb = new StringBuilder();
            sb.append("冻结 ");
            d6 = dVar.score0;
        }
        sb.append(h.F(d6));
        sb3.append(sb.toString());
        sb3.append("积分");
        TextView textViewB2 = g4.d.b(eD3oPN, 12.0f, -16777216, sb3.toString());
        linearLayout2.addView(textViewB, new LinearLayout.LayoutParams(h.r(120.0f), -2));
        linearLayout2.addView(textViewB2, new LinearLayout.LayoutParams(h.r(130.0f), -2));
        LinearLayout linearLayout3 = new LinearLayout(eD3oPN);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        linearLayout.addView(linearLayout3, new LinearLayout.LayoutParams(-1, h.r(22.0f)));
        if (dVar.status == 1) {
            string = "到账 " + h.G(dVar.usdt1);
            str2 = str;
        } else {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("预到账 ");
            sb4.append(h.G(dVar.usdt0));
            str2 = str;
            sb4.append(str2);
            string = sb4.toString();
        }
        TextView textViewB3 = g4.d.b(eD3oPN, 12.0f, -65536, string);
        TextView textViewB4 = g4.d.b(eD3oPN, 12.0f, -65536, "手续费 " + h.G(dVar.fee) + str2);
        linearLayout3.addView(textViewB3, new LinearLayout.LayoutParams(h.r(120.0f), -2));
        linearLayout3.addView(textViewB4, new LinearLayout.LayoutParams(h.r(130.0f), -2));
        LinearLayout linearLayout4 = new LinearLayout(eD3oPN);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        linearLayout.addView(linearLayout4, new LinearLayout.LayoutParams(-1, h.r(30.0f)));
        linearLayout4.addView(g4.d.b(eD3oPN, 10.0f, Color.parseColor("#666666"), "申请: " + h.v(dVar.created_at)), new LinearLayout.LayoutParams(h.r(120.0f), -2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h.r(130.0f), -2);
        long j6 = dVar.updated_at;
        if (j6 <= 0 || dVar.status != 1) {
            if (j6 > 0 && dVar.status != 0) {
                context = getContext();
                color = Color.parseColor("#666666");
                sb2 = new StringBuilder();
                str3 = "失败：";
            }
            TextView textViewC = g4.d.c(eD3oPN, 14, -1, dVar.status == 0 ? dVar.Status() : "取消", 17);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(h.r(70.0f), h.r(40.0f));
            layoutParams2.rightMargin = h.r(6.0f);
            addView(textViewC, layoutParams2);
            i6 = dVar.status;
            if (i6 != 0) {
                textViewC.setBackground(h.d(h.b(Color.parseColor("#333333"), 5.0f), h.b(Color.parseColor("#aaaaaa"), 5.0f)));
                textViewC.setTextColor(-65536);
                textViewC.setOnClickListener(new C0149a());
            } else if (i6 != 1) {
                textViewC.setTextColor(-1);
                textViewC.setBackground(h.b(Color.parseColor("#666666"), 5.0f));
            } else {
                textViewC.setBackground(h.d(h.b(Color.parseColor("#333333"), 5.0f), h.b(-1, 5.0f)));
                textViewC.setTextColor(-65536);
            }
            setOnClickListener(new b());
        }
        context = getContext();
        color = Color.parseColor("#666666");
        sb2 = new StringBuilder();
        str3 = "成交：";
        sb2.append(str3);
        sb2.append(h.v(dVar.updated_at));
        linearLayout4.addView(g4.d.b(context, 10.0f, color, sb2.toString()), layoutParams);
        TextView textViewC2 = g4.d.c(eD3oPN, 14, -1, dVar.status == 0 ? dVar.Status() : "取消", 17);
        LinearLayout.LayoutParams layoutParams22 = new LinearLayout.LayoutParams(h.r(70.0f), h.r(40.0f));
        layoutParams22.rightMargin = h.r(6.0f);
        addView(textViewC2, layoutParams22);
        i6 = dVar.status;
        if (i6 != 0) {
        }
        setOnClickListener(new b());
    }

    void a() {
        if ((System.currentTimeMillis() / 1000) - (this.f9194b.cancel_at + ((long) h.o())) <= 0) {
            this.f9195c.D("取消会影响诚信值，多次取消可能导致取消数字货币权限", new String[]{"暂不取消", "取消提取"}, new c(), true);
            return;
        }
        d dVar = this.f9194b;
        long j6 = ((dVar.cancel_at - dVar.created_at) + 59) / 60;
        this.f9195c.z("创建订单超过" + j6 + "分钟后不能取消");
    }
}
