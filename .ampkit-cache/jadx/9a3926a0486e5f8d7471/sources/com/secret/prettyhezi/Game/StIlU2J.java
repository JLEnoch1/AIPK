package com.secret.prettyhezi.Game;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;
import java.io.Serializable;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class StIlU2J extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f6560r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    LinearLayout f6561s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    long f6562t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    String f6563u = HttpUrl.FRAGMENT_ENCODE_SET;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f6564v = 86;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c.a f6565d;

        a(c.a aVar) {
            this.f6565d = aVar;
        }

        @Override // g4.e
        protected void a(View view) {
            Intent intent = new Intent(StIlU2J.this, (Class<?>) DHfemlxB.class);
            Bundle bundle = new Bundle();
            bundle.putLong("id", StIlU2J.this.f6562t);
            intent.putExtras(bundle);
            intent.putExtra("extra", this.f6565d.order_alltime);
            StIlU2J.this.startActivity(intent);
        }
    }

    class b extends t.g {
        b(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            c cVar = (c) com.secret.prettyhezi.f.d(str, c.class);
            if (cVar.code == 200) {
                StIlU2J.this.X0(cVar.data);
            } else {
                StIlU2J.this.x0(cVar);
            }
        }
    }

    static class c extends com.secret.prettyhezi.Server.w {
        a data;

        public static class a implements Serializable {
            public int add_num;
            public long award_at;
            public long id;
            public int is_new;
            public String number_no;
            public long order_alltime;
            public int order_integral;
            public long order_lasttime;
            public int order_total;
            public String sha256_str;
        }

        c() {
        }
    }

    public static LinearLayout T0(Yclh4J3zF yclh4J3zF, LinearLayout linearLayout, String str, int i6) {
        LinearLayout linearLayout2 = new LinearLayout(yclh4J3zF);
        linearLayout2.setOrientation(0);
        linearLayout2.setPadding(0, g4.h.r(6.0f), g4.h.r(12.0f), g4.h.r(6.0f));
        TextView textViewC = g4.d.c(yclh4J3zF, 12, Color.parseColor("#333333"), str, 5);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(i6), -2);
        layoutParams.rightMargin = g4.h.r(12.0f);
        linearLayout2.addView(textViewC, layoutParams);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        Yclh4J3zF.S(yclh4J3zF, linearLayout, Color.parseColor("#cccccc"), 1.0f, 12, 0, 12);
        return linearLayout2;
    }

    public static LinearLayout V0(Yclh4J3zF yclh4J3zF, LinearLayout linearLayout, String str, String str2, int i6) {
        LinearLayout linearLayoutT0 = T0(yclh4J3zF, linearLayout, str, i6);
        linearLayoutT0.addView(g4.d.b(yclh4J3zF, 12.0f, Color.parseColor("#333333"), str2), new LinearLayout.LayoutParams(0, -2, 1.0f));
        return linearLayoutT0;
    }

    LinearLayout U0(String str) {
        return T0(this, this.f6561s, str, this.f6564v);
    }

    LinearLayout W0(String str, String str2) {
        return V0(this, this.f6561s, str, str2, this.f6564v);
    }

    void X0(c.a aVar) {
        String strSubstring;
        String strSubstring2;
        this.f6561s.removeAllViews();
        this.f6564v = aVar.is_new == 1 ? 96 : 86;
        W0("订单数", aVar.order_total + HttpUrl.FRAGMENT_ENCODE_SET);
        W0("总金币", aVar.order_integral + HttpUrl.FRAGMENT_ENCODE_SET);
        if (aVar.is_new == 2) {
            LinearLayout linearLayoutW0 = W0("下单时间相关数", aVar.order_alltime + " - ");
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayoutW0.getChildAt(1).getLayoutParams();
            layoutParams.weight = 0.0f;
            layoutParams.width = -2;
            linearLayoutW0.getChildAt(1).setLayoutParams(layoutParams);
            TextView textViewB = g4.d.b(this, 12.0f, Color.parseColor("#0000ff"), "任选50条订单详情");
            linearLayoutW0.addView(textViewB, new LinearLayout.LayoutParams(-2, -2));
            textViewB.setOnClickListener(new a(aVar));
        } else {
            long j6 = aVar.order_lasttime;
            long j7 = j6 / 1000;
            long j8 = j6 % 1000;
            W0("最后一单时间", g4.h.w(j7) + String.format(".%03d", Long.valueOf(j8)) + "(" + aVar.order_lasttime + ")");
            if (aVar.is_new == 1) {
                W0("最后一单毫秒数", String.format("%03d", Long.valueOf(j8)));
            }
        }
        int i6 = aVar.is_new;
        W0("加密方式", i6 != 1 ? i6 != 2 ? "SHA256(订单数+总金币+最后一单时间)" : "SHA256(订单数+总金币+下单时间相关数)" : "SHA256(订单数+总金币+最后一单时间的毫秒数)");
        W0("加密后哈希", aVar.sha256_str);
        W0("五段数字来源", "将64位哈希取中间60位,分成5段");
        int i7 = 5;
        String[] strArr = new String[5];
        int i8 = 0;
        while (i8 < 5) {
            int i9 = i8 + 1;
            strArr[i8] = aVar.sha256_str.substring((i8 * 12) + 2, (i9 * 12) + 2);
            i8 = i9;
        }
        String[] strArr2 = {"一", "二", "三", "四", "五"};
        String str = " 转十进制:";
        String str2 = "段字符";
        int i10 = 16;
        if (aVar.add_num > 0) {
            String[] strArr3 = new String[5];
            strSubstring2 = HttpUrl.FRAGMENT_ENCODE_SET;
            int i11 = 0;
            while (i11 < i7) {
                int i12 = i11;
                long j9 = Long.parseLong(strArr[i11], i10);
                W0("第" + strArr2[i12] + str2, strArr[i12] + str + j9);
                String str3 = str;
                long j10 = j9 % 10;
                int i13 = ((int) j10) + aVar.add_num;
                String strSubstring3 = (j9 + HttpUrl.FRAGMENT_ENCODE_SET).substring(i13 - 1, i13);
                strSubstring2 = strSubstring2 + strSubstring3;
                strArr3[i12] = "第" + strArr2[i12] + "段字符十进制第" + i13 + "(尾数" + j10 + "+2)位:" + strSubstring3;
                i11 = i12 + 1;
                str = str3;
                str2 = str2;
                strArr = strArr;
                i7 = 5;
                i10 = 16;
            }
            W0("开奖计算过程", HttpUrl.FRAGMENT_ENCODE_SET);
            for (int i14 = 0; i14 < 5; i14++) {
                W0("第" + strArr2[i14] + "位", strArr3[i14]);
            }
            strSubstring = strSubstring2.substring(0, 3);
        } else {
            long j11 = 0;
            int i15 = 0;
            while (i15 < 5) {
                int i16 = i15 + 1;
                String strSubstring4 = aVar.sha256_str.substring((i15 * 12) + 2, (i16 * 12) + 2);
                long j12 = Long.parseLong(strSubstring4, 16);
                j11 += j12;
                W0("第" + strArr2[i15] + "段字符", strSubstring4 + " 转十进制:" + j12);
                i15 = i16;
            }
            String str4 = j11 + HttpUrl.FRAGMENT_ENCODE_SET;
            W0("五段数字之和", j11 + HttpUrl.FRAGMENT_ENCODE_SET);
            String strSubstring5 = str4.substring(0, 1);
            W0("开奖计算过程", str4 + "第一位数字是" + strSubstring5 + "\n从第" + strSubstring5 + "位开始 截取 3/5 个数字");
            int i17 = Integer.parseInt(strSubstring5) - 1;
            strSubstring = str4.substring(i17, i17 + 3);
            strSubstring2 = str4.substring(i17, i17 + 5);
        }
        LinearLayout linearLayoutU0 = U0("开奖数字");
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayoutU0.addView(linearLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewB2 = g4.d.b(this, 12.0f, -65536, strSubstring);
        TextView textViewB3 = g4.d.b(this, 12.0f, Color.parseColor("#666666"), " (三位数字用于数字游戏开奖)");
        linearLayout2.addView(textViewB2, new LinearLayout.LayoutParams(-2, -2));
        linearLayout2.addView(textViewB3, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout.addView(linearLayout3, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewB4 = g4.d.b(this, 12.0f, -65536, strSubstring2);
        TextView textViewB5 = g4.d.b(this, 12.0f, Color.parseColor("#666666"), "(五位数字用于同期夺宝开奖)");
        linearLayout3.addView(textViewB4, new LinearLayout.LayoutParams(-2, -2));
        linearLayout3.addView(textViewB5, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayoutU02 = U0("三位数字之和");
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setOrientation(1);
        linearLayoutU02.addView(linearLayout4, new LinearLayout.LayoutParams(0, -2, 1.0f));
        int i18 = Integer.parseInt(strSubstring);
        int i19 = i18 / 100;
        int i20 = (i18 % 100) / 10;
        int i21 = i18 % 10;
        int i22 = i19 + i20 + i21;
        linearLayout4.addView(g4.d.b(this, 12.0f, -65536, String.format("(%d+%d+%d=%d)", Integer.valueOf(i19), Integer.valueOf(i20), Integer.valueOf(i21), Integer.valueOf(i22))), new LinearLayout.LayoutParams(-2, -2));
        linearLayout4.addView(g4.d.b(this, 12.0f, Color.parseColor("#666666"), "(0到13为小 14到27为大)"), new LinearLayout.LayoutParams(-2, -2));
        String str5 = (i22 < 14 ? "小" : "大") + " ";
        StringBuilder sb = new StringBuilder();
        sb.append(str5);
        sb.append(i22 % 2 == 0 ? "双" : "单");
        ((TextView) W0("开奖结果", sb.toString()).getChildAt(1)).setTextColor(-65536);
        W0("开奖时间", g4.h.w(aVar.award_at));
    }

    void Y0() {
        J0();
        com.secret.prettyhezi.j.q(j.a() + "number/awards/view/json?id=" + this.f6562t, j.f6687a.token.token, 3, new b(this));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f6562t = extras.getLong("id");
            this.f6563u = extras.getString("extra");
        }
        LinearLayout linearLayoutD0 = D0();
        this.f6560r = linearLayoutD0;
        N(linearLayoutD0, this.f6563u + "期-开奖详情");
        X(this.f6560r, Color.parseColor("#cccccc"), 0.5f, 0, 0, 0);
        LinearLayout linearLayoutE = e(this.f6560r);
        this.f6561s = linearLayoutE;
        linearLayoutE.setBackgroundColor(Color.parseColor("#f0f0f0"));
        this.f6561s.setPadding(0, g4.h.r(10.0f), 0, g4.h.r(20.0f));
        Y0();
    }
}
