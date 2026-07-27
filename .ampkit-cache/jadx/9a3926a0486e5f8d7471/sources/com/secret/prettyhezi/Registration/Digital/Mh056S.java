package com.secret.prettyhezi.Registration.Digital;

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
import com.secret.prettyhezi.Registration.LbOH8SUL;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.T02FXV;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.f0;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.t;
import g4.h;

/* JADX INFO: loaded from: classes.dex */
public class Mh056S extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f7089r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    com.secret.prettyhezi.Registration.Digital.c f7090s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f7091t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    LinearLayout f7092u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    LinearLayout f7094w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    f0 f7095x;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    LinearLayout f7093v = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    long f7096y = 0;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            Mh056S.this.N0(Yx66Z.class);
        }
    }

    class b extends g4.e {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                Mh056S.this.f7096y = System.currentTimeMillis() / 1000;
                Mh056S.this.X0();
            }
        }

        b() {
        }

        @Override // g4.e
        protected void a(View view) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Mh056S mh056S = Mh056S.this;
            if (jCurrentTimeMillis - mh056S.f7096y < 180) {
                mh056S.E("3分钟内只能查询一次，请稍后再试", null, false);
            } else {
                mh056S.C("已支付USDT到给定的地址？\n虚假操作会导致惩罚后果", new a(), false);
            }
        }
    }

    class c extends g4.e {

        class a extends Yclh4J3zF.s {

            /* JADX INFO: renamed from: com.secret.prettyhezi.Registration.Digital.Mh056S$c$a$a, reason: collision with other inner class name */
            class C0092a implements t.f {
                C0092a() {
                }

                @Override // com.secret.prettyhezi.t.f
                public void a(String str) {
                    Mh056S.this.finish();
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                j.o(v.f7323a + "shop/reg/cancel?id=" + Mh056S.this.f7089r, true, new t.e(Mh056S.this, new C0092a()));
            }
        }

        c() {
        }

        @Override // g4.e
        public void a(View view) {
            if ((System.currentTimeMillis() / 1000) - (Mh056S.this.f7090s.created_at + ((long) h.o())) < 300) {
                Mh056S.this.z("创建订单5分钟后才能取消");
            } else {
                Mh056S.this.D("取消会影响诚信值，多次取消可能导致取消购买权限", new String[]{"暂不取消", "取消交易"}, new a(), true);
            }
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f7103a;

        d(TextView textView) {
            this.f7103a = textView;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Mh056S.this.isDestroyed() || Mh056S.this.isFinishing()) {
                return;
            }
            Mh056S.this.AnimateZoomOut(this.f7103a);
        }
    }

    class e extends t.g {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                Mh056S.this.finish();
                com.secret.prettyhezi.Registration.f.a();
            }
        }

        e(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            LbOH8SUL.f fVar = (LbOH8SUL.f) com.secret.prettyhezi.f.d(str, LbOH8SUL.f.class);
            if (fVar.code != 200) {
                if (fVar.err.equals("TryLater")) {
                    fVar.err = "系统未查到到账信息，若已支付，请稍后点击已支付按钮查询";
                }
                f(fVar.err);
                Mh056S.this.f7096y = 0L;
                return;
            }
            com.secret.prettyhezi.Registration.Digital.c cVar = fVar.data;
            if (cVar.status == 1) {
                Mh056S mh056S = Mh056S.this;
                mh056S.f7090s = cVar;
                mh056S.Y0();
                Mh056S.this.E("系统已收到币，交易完成，请重新登陆", new a(), false);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Mh056S mh056S2 = Mh056S.this;
            if (jCurrentTimeMillis - mh056S2.f7096y < 3 && mh056S2.f7090s.status == fVar.data.status) {
                mh056S2.E("系统暂未查询到支付信息，请稍后再试。", null, true);
            } else {
                mh056S2.f7090s = fVar.data;
                mh056S2.Y0();
            }
        }
    }

    class f extends AsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f7107a;

        class a extends g4.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Bitmap f7109d;

            a(Bitmap bitmap) {
                this.f7109d = bitmap;
            }

            @Override // g4.e
            public void a(View view) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f7109d.getWidth(), (int) (((double) this.f7109d.getHeight()) * 1.25d), Bitmap.Config.ARGB_8888);
                Paint paint = new Paint();
                paint.setColor(Color.parseColor("#ff0000"));
                paint.setTextSize(this.f7109d.getWidth() / 13);
                paint.setAntiAlias(true);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.drawColor(-1);
                canvas.drawBitmap(this.f7109d, 0.0f, 0.0f, paint);
                canvas.drawText("USDT(泰达币)钱包地址", (int) (((double) this.f7109d.getWidth()) * 0.12d), (int) (((double) this.f7109d.getHeight()) * 1.1d), paint);
                Mh056S.this.k(bitmapCreateBitmap);
            }
        }

        class b extends g4.e {
            b() {
            }

            @Override // g4.e
            public void a(View view) {
                String strP = MainApplication.f6868r.p(17);
                T02FXV.T0(Mh056S.this, "支付帮助", strP + "coin/pay.html");
            }
        }

        public f(String str) {
            this.f7107a = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(Void... voidArr) {
            return com.secret.prettyhezi.share.a.b(this.f7107a);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            Mh056S.this.k0();
            Mh056S.this.f7093v.removeAllViews();
            View view = new View(Mh056S.this);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h.r(200.0f), h.r(200.0f));
            int iR = h.r(20.0f);
            layoutParams.bottomMargin = iR;
            layoutParams.topMargin = iR;
            Mh056S.this.f7093v.addView(view, 0, layoutParams);
            view.setBackground(new BitmapDrawable(bitmap));
            TextView textViewQ = com.secret.prettyhezi.ScoreExchange.e.q(Mh056S.this, "保存钱包图片到相册以便识别");
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(h.r(240.0f), h.r(42.0f));
            layoutParams2.bottomMargin = h.r(16.0f);
            Mh056S.this.f7093v.addView(textViewQ, layoutParams2);
            textViewQ.setOnClickListener(new a(bitmap));
            TextView textViewQ2 = com.secret.prettyhezi.ScoreExchange.e.q(Mh056S.this, "支付帮助");
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(h.r(240.0f), h.r(42.0f));
            layoutParams3.bottomMargin = h.r(16.0f);
            Mh056S.this.f7093v.addView(textViewQ2, layoutParams3);
            textViewQ2.setOnClickListener(new b());
            if (Mh056S.this.f7090s.status == 0) {
                String str = "请在下单后" + Mh056S.this.f7090s.TotalExpireMinutes() + "分钟内付款\n否则系统自动取消本次交易";
                Mh056S mh056S = Mh056S.this;
                mh056S.f7093v.addView(g4.d.c(mh056S, 14, -65536, str, 17), new LinearLayout.LayoutParams(-1, -2));
            }
        }
    }

    void T0() {
        LinearLayout linearLayout = new LinearLayout(this);
        this.f7092u.addView(linearLayout, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(g4.d.b(this, 16.0f, -16777216, "注册码价格："), new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(g4.d.b(this, 18.0f, -65536, h.H(this.f7090s.usdt) + "USDT"), new LinearLayout.LayoutParams(-2, -2));
        com.secret.prettyhezi.controls.f fVar = new com.secret.prettyhezi.controls.f(this);
        fVar.a("请在", -16777216, 12.0f);
        fVar.a("规定时间内", -65536, 14.0f);
        fVar.a("向下方USDT钱包地址", -16777216, 12.0f);
        fVar.a("足额支付", -65536, 14.0f);
        fVar.a("购买\n", -16777216, 12.0f);
        fVar.a("支付2分钟后", -65536, 14.0f);
        fVar.a("点击已支付按钮查询结果", -16777216, 12.0f);
        fVar.b();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = h.r(4.0f);
        layoutParams.bottomMargin = h.r(10.0f);
        fVar.f8440b.setGravity(1);
        this.f7092u.addView(fVar.f8440b, layoutParams);
    }

    void U0(String str, long j6) {
        TextView textViewC = g4.d.c(this, 12, -16777216, str + h.v(j6), 1);
        textViewC.setPadding(0, h.r(10.0f), 0, 0);
        this.f7092u.addView(textViewC, new LinearLayout.LayoutParams(-1, -2));
    }

    void V0() {
        if (this.f7094w != null) {
            f0 f0Var = this.f7095x;
            if (f0Var != null) {
                ViewGroup viewGroup = (ViewGroup) f0Var.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(this.f7095x);
                }
                this.f7095x = null;
            }
            this.f7091t.removeView(this.f7094w);
            this.f7094w = null;
        }
        if (this.f7090s.status == 0) {
            int iO = (int) ((this.f7090s.expired_at + ((long) h.o())) - (System.currentTimeMillis() / 1000));
            LinearLayout linearLayout = new LinearLayout(this);
            this.f7094w = linearLayout;
            linearLayout.setOrientation(0);
            this.f7094w.setGravity(17);
            this.f7094w.setBackgroundColor(Color.parseColor("#c0c0c0"));
            this.f7094w.addView(g4.d.b(this, 16.0f, -65536, "  请务必在 "), new LinearLayout.LayoutParams(-2, -2));
            this.f7091t.addView(this.f7094w, 1, new LinearLayout.LayoutParams(-1, -2));
            f0 f0Var2 = new f0(this, iO);
            this.f7095x = f0Var2;
            this.f7094w.addView(f0Var2, new LinearLayout.LayoutParams(h.r(60.0f), h.r(40.0f)));
            this.f7094w.addView(g4.d.b(this, 16.0f, -65536, " 内完成支付"), new LinearLayout.LayoutParams(-2, -2));
        }
    }

    void W0() {
        U0("下单时间:", this.f7090s.created_at);
        com.secret.prettyhezi.Registration.Digital.c cVar = this.f7090s;
        long j6 = cVar.updated_at;
        if (j6 > cVar.created_at) {
            U0(cVar.status == 1 ? "成交时间:" : "更新时间:", j6);
        }
    }

    void X0() {
        j.o(v.f7323a + "shop/reg/result?id=" + this.f7089r, true, new e(this));
    }

    void Y0() {
        this.f7092u.removeAllViews();
        V0();
        T0();
        com.secret.prettyhezi.Registration.Digital.c cVar = this.f7090s;
        if (cVar.status != 0) {
            TextView textViewQ = com.secret.prettyhezi.ScoreExchange.e.q(this, cVar.Status());
            textViewQ.setTextColor(-1);
            textViewQ.setBackground(h.b(Color.parseColor("#666666"), 5.0f));
            this.f7092u.addView(textViewQ, new LinearLayout.LayoutParams(h.r(80.0f), h.r(36.0f)));
            W0();
            return;
        }
        TextView textViewQ2 = com.secret.prettyhezi.ScoreExchange.e.q(this, "已支付");
        textViewQ2.setTextColor(-65536);
        textViewQ2.setOnClickListener(new b());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h.r(200.0f), h.r(40.0f));
        layoutParams.topMargin = h.r(12.0f);
        this.f7092u.addView(textViewQ2, layoutParams);
        TextView textViewQ3 = com.secret.prettyhezi.ScoreExchange.e.q(this, "取消");
        textViewQ3.setTextColor(-65536);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(h.r(200.0f), h.r(40.0f));
        layoutParams2.topMargin = h.r(20.0f);
        this.f7092u.addView(textViewQ3, layoutParams2);
        textViewQ3.setOnClickListener(new c());
        W0();
        TextView textViewB = g4.d.b(this, 16.0f, Color.parseColor("#333333"), "TRC20-USDT钱包地址：\n" + this.f7090s.to_addr);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = h.r(20.0f);
        layoutParams3.bottomMargin = h.r(10.0f);
        this.f7092u.addView(textViewB, layoutParams3);
        TextView textViewC = g4.d.c(this, 14, -65536, "支付地址动态生成，请每次转币前核对地址", 17);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.bottomMargin = h.r(10.0f);
        this.f7092u.addView(textViewC, layoutParams4);
        AnimateZoomOut(textViewC);
        textViewC.postDelayed(new d(textViewC), 3000L);
        this.f7092u.addView(h("点击复制USDT钱包地址", this.f7090s.to_addr));
        LinearLayout linearLayout = new LinearLayout(this);
        this.f7093v = linearLayout;
        linearLayout.setOrientation(1);
        this.f7093v.setGravity(1);
        this.f7092u.addView(this.f7093v, new LinearLayout.LayoutParams(-1, -2));
        K0("正在加载钱包二维码");
        new f(this.f7090s.to_addr).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            long j6 = extras.getLong("id");
            this.f7089r = j6;
            this.f7090s = com.secret.prettyhezi.Registration.Digital.b.a(j6);
        }
        LinearLayout linearLayoutD0 = D0();
        this.f7091t = linearLayoutD0;
        O(linearLayoutD0, "购买注册码", "说明", new a());
        LinearLayout linearLayoutE = e(this.f7091t);
        this.f7092u = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f7092u.setPadding(h.r(12.0f), h.r(10.0f), h.r(12.0f), h.r(20.0f));
        this.f7092u.setPadding(h.r(12.0f), h.r(12.0f), h.r(12.0f), h.r(20.0f));
        if (this.f7090s != null) {
            Y0();
        }
    }
}
