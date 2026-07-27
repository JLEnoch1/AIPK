package com.secret.prettyhezi.share.digital2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.T02FXV;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.f0;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.share.digital2.ED3oPN;
import com.secret.prettyhezi.t;
import g4.h;

/* JADX INFO: loaded from: classes.dex */
public class RA6PB extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f9159r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    com.secret.prettyhezi.share.digital2.d f9160s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f9161t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    LinearLayout f9162u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    LinearLayout f9164w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    f0 f9165x;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    LinearLayout f9163v = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    long f9166y = 0;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            RA6PB.this.N0(P6r9K87EI.class);
        }
    }

    class b extends g4.e {

        class a extends Yclh4J3zF.s {

            /* JADX INFO: renamed from: com.secret.prettyhezi.share.digital2.RA6PB$b$a$a, reason: collision with other inner class name */
            class C0147a implements t.f {
                C0147a() {
                }

                @Override // com.secret.prettyhezi.t.f
                public void a(String str) {
                    RA6PB.this.finish();
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                j.o(v.f7323a + "shop/score/recharge/cancel?id=" + RA6PB.this.f9159r, true, new t.e(RA6PB.this, new C0147a()));
            }
        }

        b() {
        }

        @Override // g4.e
        public void a(View view) {
            if ((System.currentTimeMillis() / 1000) - (RA6PB.this.f9160s.created_at + ((long) h.o())) < 300) {
                RA6PB.this.z("创建订单5分钟后才能取消");
            } else {
                RA6PB.this.D("取消会影响诚信值，多次取消可能导致取消数字货币权限", new String[]{"暂不取消", "取消交易"}, new a(), true);
            }
        }
    }

    class c extends g4.e {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                RA6PB.this.f9166y = System.currentTimeMillis() / 1000;
                RA6PB.this.V0();
            }
        }

        c() {
        }

        @Override // g4.e
        protected void a(View view) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            RA6PB ra6pb = RA6PB.this;
            if (jCurrentTimeMillis - ra6pb.f9166y < 180) {
                ra6pb.E("3分钟内只能查询一次，请稍后再试", null, false);
            } else {
                ra6pb.C("已支付USDT到给定的地址？\n虚假操作会导致惩罚后果", new a(), false);
            }
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f9173a;

        d(TextView textView) {
            this.f9173a = textView;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (RA6PB.this.isDestroyed() || RA6PB.this.isFinishing()) {
                return;
            }
            RA6PB.this.AnimateZoomOut(this.f9173a);
        }
    }

    class e extends t.g {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                RA6PB.this.finish();
            }
        }

        e(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            ED3oPN.k kVar = (ED3oPN.k) com.secret.prettyhezi.f.d(str, ED3oPN.k.class);
            if (kVar.code != 200) {
                if (kVar.err.equals("TryLater")) {
                    kVar.err = "系统未查到到账信息，若已支付，请稍后点击已支付按钮查询";
                }
                f(kVar.err);
                return;
            }
            com.secret.prettyhezi.share.digital2.d dVar = kVar.data;
            if (dVar.status == 1) {
                RA6PB ra6pb = RA6PB.this;
                ra6pb.f9160s = dVar;
                ra6pb.W0();
                RA6PB.this.E("系统已收到币，交易完成，请查看积分变化", new a(), false);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            RA6PB ra6pb2 = RA6PB.this;
            if (jCurrentTimeMillis - ra6pb2.f9166y < 3 && ra6pb2.f9160s.status == kVar.data.status) {
                ra6pb2.E("系统暂未查询到支付信息，请稍后再试。", null, true);
            } else {
                ra6pb2.f9160s = kVar.data;
                ra6pb2.W0();
            }
        }
    }

    class f extends AsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f9177a;

        class a extends g4.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Bitmap f9179d;

            a(Bitmap bitmap) {
                this.f9179d = bitmap;
            }

            @Override // g4.e
            public void a(View view) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f9179d.getWidth(), (int) (((double) this.f9179d.getHeight()) * 1.25d), Bitmap.Config.ARGB_8888);
                Paint paint = new Paint();
                paint.setColor(Color.parseColor("#ff0000"));
                paint.setTextSize(this.f9179d.getWidth() / 13);
                paint.setAntiAlias(true);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.drawColor(-1);
                canvas.drawBitmap(this.f9179d, 0.0f, 0.0f, paint);
                canvas.drawText("USDT(泰达币)钱包地址", (int) (((double) this.f9179d.getWidth()) * 0.12d), (int) (((double) this.f9179d.getHeight()) * 1.1d), paint);
                RA6PB.this.k(bitmapCreateBitmap);
            }
        }

        class b extends g4.e {
            b() {
            }

            @Override // g4.e
            public void a(View view) {
                String strP = MainApplication.f6868r.p(17);
                T02FXV.T0(RA6PB.this, "支付帮助", strP + "coin/pay.html");
            }
        }

        public f(String str) {
            this.f9177a = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(Void... voidArr) {
            return com.secret.prettyhezi.share.a.b(this.f9177a);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            RA6PB.this.k0();
            RA6PB.this.f9163v.removeAllViews();
            View view = new View(RA6PB.this);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h.r(200.0f), h.r(200.0f));
            int iR = h.r(20.0f);
            layoutParams.bottomMargin = iR;
            layoutParams.topMargin = iR;
            RA6PB.this.f9163v.addView(view, 0, layoutParams);
            view.setBackground(new BitmapDrawable(bitmap));
            TextView textViewQ = com.secret.prettyhezi.ScoreExchange.e.q(RA6PB.this, "保存钱包图片到相册以便识别");
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(h.r(240.0f), h.r(42.0f));
            layoutParams2.bottomMargin = h.r(16.0f);
            RA6PB.this.f9163v.addView(textViewQ, layoutParams2);
            textViewQ.setOnClickListener(new a(bitmap));
            TextView textViewQ2 = com.secret.prettyhezi.ScoreExchange.e.q(RA6PB.this, "支付帮助");
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(h.r(240.0f), h.r(42.0f));
            layoutParams3.bottomMargin = h.r(16.0f);
            RA6PB.this.f9163v.addView(textViewQ2, layoutParams3);
            textViewQ2.setOnClickListener(new b());
            if (RA6PB.this.f9160s.status == 0) {
                String str = "请在下单后" + RA6PB.this.f9160s.TotalExpireMinutes() + "分钟内付款\n否则系统自动取消本次交易";
                RA6PB ra6pb = RA6PB.this;
                ra6pb.f9163v.addView(g4.d.c(ra6pb, 14, -65536, str, 17), new LinearLayout.LayoutParams(-1, -2));
            }
        }
    }

    void T0(String str, long j6, double d6) {
        TextView textViewB = g4.d.b(this, 12.0f, -16777216, str + h.v(j6));
        textViewB.setPadding(0, h.r(10.0f), 0, 0);
        this.f9162u.addView(textViewB, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout = new LinearLayout(this);
        this.f9162u.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(g4.d.b(this, 12.0f, -65536, "USDT价格:" + h.C(d6) + "人民币"), new LinearLayout.LayoutParams(h.r(130.0f), -2));
    }

    void U0() {
        if (this.f9164w != null) {
            f0 f0Var = this.f9165x;
            if (f0Var != null) {
                ViewGroup viewGroup = (ViewGroup) f0Var.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(this.f9165x);
                }
                this.f9165x = null;
            }
            this.f9161t.removeView(this.f9164w);
            this.f9164w = null;
        }
        if (this.f9160s.status == 0) {
            LinearLayout linearLayout = new LinearLayout(this);
            this.f9164w = linearLayout;
            linearLayout.setOrientation(0);
            this.f9164w.setGravity(17);
            this.f9164w.setBackgroundColor(Color.parseColor("#c0c0c0"));
            this.f9164w.addView(g4.d.b(this, 16.0f, -65536, "  请务必在 "), new LinearLayout.LayoutParams(-2, -2));
            this.f9161t.addView(this.f9164w, 1, new LinearLayout.LayoutParams(-1, -2));
            f0 f0Var2 = new f0(this, (int) ((this.f9160s.expired_at + ((long) h.o())) - (System.currentTimeMillis() / 1000)));
            this.f9165x = f0Var2;
            this.f9164w.addView(f0Var2, new LinearLayout.LayoutParams(h.r(60.0f), h.r(40.0f)));
            this.f9164w.addView(g4.d.b(this, 16.0f, -65536, " 内完成支付"), new LinearLayout.LayoutParams(-2, -2));
        }
    }

    void V0() {
        j.o(v.f7323a + "shop/score/recharge/result?id=" + this.f9159r, true, new e(this));
    }

    void W0() {
        this.f9162u.removeAllViews();
        U0();
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setGravity(16);
        this.f9162u.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewB = g4.d.b(this, 16.0f, -16777216, "预充值积分： " + h.C(this.f9160s.score0));
        textViewB.setPadding(0, h.r(6.0f), 0, h.r(2.0f));
        linearLayout2.addView(textViewB, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewB2 = g4.d.b(this, 16.0f, -65536, "约需USDT：" + h.H(this.f9160s.usdt0));
        textViewB2.setPadding(0, h.r(2.0f), 0, h.r(6.0f));
        linearLayout2.addView(textViewB2, new LinearLayout.LayoutParams(-1, -2));
        StringBuilder sb = new StringBuilder();
        sb.append("估算的币是根据下单时的币的价格计算：\n(");
        sb.append(h.C(this.f9160s.score0));
        sb.append("/100)/");
        sb.append(h.C(this.f9160s.cny0));
        sb.append("=");
        com.secret.prettyhezi.share.digital2.d dVar = this.f9160s;
        sb.append(h.C((dVar.score0 / 100.0d) / dVar.cny0));
        String string = sb.toString();
        com.secret.prettyhezi.controls.f fVar = new com.secret.prettyhezi.controls.f();
        fVar.a(string + "\n由于币的价格波动，", -7829368, 14.0f);
        fVar.a("收到币后系统会根据即时价格计算出积分", -65536, 14.0f);
        TextView textViewB3 = g4.d.b(this, 14.0f, -7829368, string);
        textViewB3.setText(fVar.f8442d);
        textViewB3.setPadding(0, 0, 0, h.r(10.0f));
        this.f9162u.addView(textViewB3, new LinearLayout.LayoutParams(-1, -2));
        if (this.f9160s.usdt1 > 0) {
            TextView textViewB4 = g4.d.b(this, 16.0f, -65536, "实付USDT：" + h.H(this.f9160s.usdt1));
            textViewB4.setPadding(0, h.r(2.0f), 0, h.r(2.0f));
            this.f9162u.addView(textViewB4, new LinearLayout.LayoutParams(-1, -2));
            TextView textViewB5 = g4.d.b(this, 16.0f, -16777216, "实购积分： " + h.C(this.f9160s.score1));
            textViewB5.setPadding(0, h.r(6.0f), 0, h.r(2.0f));
            this.f9162u.addView(textViewB5, new LinearLayout.LayoutParams(-1, -2));
            StringBuilder sb2 = new StringBuilder();
            sb2.append("实购积分是根据付款时的币的价格计算：\n");
            sb2.append(h.C(this.f9160s.cny1));
            sb2.append("x");
            sb2.append(h.H(this.f9160s.usdt1));
            sb2.append("x100=");
            sb2.append(h.C((r1.usdt1 * this.f9160s.cny1) / 10000.0d));
            TextView textViewB6 = g4.d.b(this, 14.0f, -7829368, sb2.toString());
            textViewB6.setPadding(0, 0, 0, h.r(10.0f));
            this.f9162u.addView(textViewB6, new LinearLayout.LayoutParams(-1, -2));
        }
        com.secret.prettyhezi.share.digital2.d dVar2 = this.f9160s;
        T0("下单时间:", dVar2.created_at, dVar2.cny0);
        com.secret.prettyhezi.share.digital2.d dVar3 = this.f9160s;
        if (dVar3.status == 1) {
            T0("成交时间:", dVar3.updated_at, dVar3.cny1);
        }
        com.secret.prettyhezi.share.digital2.d dVar4 = this.f9160s;
        if (dVar4.status == 0) {
            TextView textViewQ = com.secret.prettyhezi.ScoreExchange.e.q(this, "取消");
            textViewQ.setTextColor(-65536);
            linearLayout.addView(textViewQ, new LinearLayout.LayoutParams(h.r(80.0f), h.r(36.0f)));
            textViewQ.setOnClickListener(new b());
        } else {
            TextView textViewQ2 = com.secret.prettyhezi.ScoreExchange.e.q(this, dVar4.Status());
            textViewQ2.setTextColor(-1);
            textViewQ2.setBackground(h.b(Color.parseColor("#666666"), 5.0f));
            linearLayout.addView(textViewQ2, new LinearLayout.LayoutParams(h.r(80.0f), h.r(36.0f)));
        }
        int i6 = this.f9160s.status;
        if (i6 != 0) {
            if (i6 == 1) {
                new LinearLayout.LayoutParams(-1, -2).topMargin = h.r(20.0f);
                return;
            }
            return;
        }
        TextView textViewQ3 = com.secret.prettyhezi.ScoreExchange.e.q(this, "已支付");
        textViewQ3.setTextColor(-65536);
        textViewQ3.setOnClickListener(new c());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h.r(200.0f), h.r(40.0f));
        layoutParams.topMargin = h.r(12.0f);
        this.f9162u.addView(textViewQ3, layoutParams);
        TextView textViewB7 = g4.d.b(this, 16.0f, Color.parseColor("#333333"), "TRC20-USDT钱包地址：\n" + this.f9160s.to_addr);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = h.r(20.0f);
        layoutParams2.bottomMargin = h.r(10.0f);
        this.f9162u.addView(textViewB7, layoutParams2);
        TextView textViewC = g4.d.c(this, 14, -65536, "充值地址动态生成，请每次转币前核对地址", 17);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.bottomMargin = h.r(10.0f);
        this.f9162u.addView(textViewC, layoutParams3);
        AnimateZoomOut(textViewC);
        textViewC.postDelayed(new d(textViewC), 3000L);
        this.f9162u.addView(h("点击复制USDT钱包地址", this.f9160s.to_addr));
        LinearLayout linearLayout3 = new LinearLayout(this);
        this.f9163v = linearLayout3;
        linearLayout3.setOrientation(1);
        this.f9163v.setGravity(1);
        this.f9162u.addView(this.f9163v, new LinearLayout.LayoutParams(-1, -2));
        K0("正在加载钱包二维码");
        new f(this.f9160s.to_addr).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            long j6 = extras.getLong("id");
            this.f9159r = j6;
            this.f9160s = com.secret.prettyhezi.share.digital2.c.a(j6);
        }
        LinearLayout linearLayoutD0 = D0();
        this.f9161t = linearLayoutD0;
        O(linearLayoutD0, "充值详情", "充值说明", new a());
        LinearLayout linearLayoutE = e(this.f9161t);
        this.f9162u = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f9162u.setPadding(h.r(12.0f), h.r(10.0f), h.r(12.0f), h.r(20.0f));
        this.f9162u.setPadding(h.r(12.0f), h.r(12.0f), h.r(12.0f), h.r(20.0f));
        if (this.f9160s != null) {
            W0();
        }
    }
}
