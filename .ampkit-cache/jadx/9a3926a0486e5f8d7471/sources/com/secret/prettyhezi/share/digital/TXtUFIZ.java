package com.secret.prettyhezi.share.digital;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Registration.k;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.T02FXV;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.share.digital.ChpV0sOD;
import com.secret.prettyhezi.t;
import g4.h;

/* JADX INFO: loaded from: classes.dex */
public class TXtUFIZ extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f9087r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    com.secret.prettyhezi.share.digital.d f9088s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f9089t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    LinearLayout f9090u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    LinearLayout f9091v = null;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            TXtUFIZ.this.N0(JDBFXN.class);
        }
    }

    class b extends g4.e {

        class a extends Yclh4J3zF.s {

            /* JADX INFO: renamed from: com.secret.prettyhezi.share.digital.TXtUFIZ$b$a$a, reason: collision with other inner class name */
            class C0142a implements t.f {
                C0142a() {
                }

                @Override // com.secret.prettyhezi.t.f
                public void a(String str) {
                    TXtUFIZ.this.finish();
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                j.r(v.f7323a + "tron/json", new f(TXtUFIZ.this.f9087r, "e"), true, new t.e(TXtUFIZ.this, new C0142a()));
            }
        }

        b() {
        }

        @Override // g4.e
        public void a(View view) {
            TXtUFIZ.this.D("取消会影响诚信值，多次取消可能导致取消数字货币权限", new String[]{"暂不取消", "取消交易"}, new a(), true);
        }
    }

    class c extends g4.e {

        class a extends Yclh4J3zF.s {

            /* JADX INFO: renamed from: com.secret.prettyhezi.share.digital.TXtUFIZ$c$a$a, reason: collision with other inner class name */
            class C0143a extends t.g {

                /* JADX INFO: renamed from: com.secret.prettyhezi.share.digital.TXtUFIZ$c$a$a$a, reason: collision with other inner class name */
                class C0144a extends Yclh4J3zF.s {
                    C0144a() {
                    }

                    @Override // com.secret.prettyhezi.Yclh4J3zF.s
                    public void b() {
                        TXtUFIZ.this.finish();
                    }
                }

                C0143a(Yclh4J3zF yclh4J3zF) {
                    super(yclh4J3zF);
                }

                @Override // com.secret.prettyhezi.t.g
                public void g(String str) {
                    ChpV0sOD.h hVar = (ChpV0sOD.h) com.secret.prettyhezi.f.d(str, ChpV0sOD.h.class);
                    if (hVar.code != 200) {
                        if (hVar.err.equals("TryLater")) {
                            hVar.err = "系统未查到到账信息，若已支付，请稍后点击已支付按钮查询";
                        }
                        f(hVar.err);
                        return;
                    }
                    com.secret.prettyhezi.share.digital.d dVar = hVar.data;
                    if (dVar.status != 1) {
                        TXtUFIZ tXtUFIZ = TXtUFIZ.this;
                        tXtUFIZ.f9088s = dVar;
                        tXtUFIZ.V0();
                    } else {
                        TXtUFIZ tXtUFIZ2 = TXtUFIZ.this;
                        tXtUFIZ2.f9088s = dVar;
                        tXtUFIZ2.V0();
                        TXtUFIZ.this.E("系统已收到币，交易完成，请查看积分变化", new C0144a(), false);
                    }
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                j.r(v.f7323a + "tron/json", new f(TXtUFIZ.this.f9087r, "f"), true, new C0143a(TXtUFIZ.this));
            }
        }

        c() {
        }

        @Override // g4.e
        protected void a(View view) {
            TXtUFIZ.this.C("已支付USDT到给定的地址？\n虚假操作会导致惩罚后果", new a(), false);
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f9100a;

        d(TextView textView) {
            this.f9100a = textView;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TXtUFIZ.this.isDestroyed() || TXtUFIZ.this.isFinishing()) {
                return;
            }
            TXtUFIZ.this.AnimateZoomOut(this.f9100a);
        }
    }

    class e extends t.g {
        e(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            ChpV0sOD.h hVar = (ChpV0sOD.h) com.secret.prettyhezi.f.d(str, ChpV0sOD.h.class);
            if (hVar.code != 200) {
                f(hVar.err);
                return;
            }
            TXtUFIZ tXtUFIZ = TXtUFIZ.this;
            tXtUFIZ.f9088s = hVar.data;
            tXtUFIZ.V0();
        }
    }

    static class f extends k {
        public long xb;

        public f(long j6, String str) {
            super(str);
            this.xb = j6;
        }
    }

    class g extends AsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f9103a;

        class a extends g4.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Bitmap f9105d;

            a(Bitmap bitmap) {
                this.f9105d = bitmap;
            }

            @Override // g4.e
            public void a(View view) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f9105d.getWidth(), (int) (((double) this.f9105d.getHeight()) * 1.25d), Bitmap.Config.ARGB_8888);
                Paint paint = new Paint();
                paint.setColor(Color.parseColor("#ff0000"));
                paint.setTextSize(this.f9105d.getWidth() / 13);
                paint.setAntiAlias(true);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.drawColor(-1);
                canvas.drawBitmap(this.f9105d, 0.0f, 0.0f, paint);
                canvas.drawText("USDT(泰达币)钱包地址", (int) (((double) this.f9105d.getWidth()) * 0.12d), (int) (((double) this.f9105d.getHeight()) * 1.1d), paint);
                TXtUFIZ.this.k(bitmapCreateBitmap);
            }
        }

        class b extends g4.e {
            b() {
            }

            @Override // g4.e
            public void a(View view) {
                String strP = MainApplication.f6868r.p(17);
                T02FXV.T0(TXtUFIZ.this, "支付帮助", strP + "coin/pay.html");
            }
        }

        public g(String str) {
            this.f9103a = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(Void... voidArr) {
            return com.secret.prettyhezi.share.a.b(this.f9103a);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            TXtUFIZ.this.k0();
            TXtUFIZ.this.f9091v.removeAllViews();
            View view = new View(TXtUFIZ.this);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h.r(200.0f), h.r(200.0f));
            int iR = h.r(20.0f);
            layoutParams.bottomMargin = iR;
            layoutParams.topMargin = iR;
            TXtUFIZ.this.f9091v.addView(view, 0, layoutParams);
            view.setBackground(new BitmapDrawable(bitmap));
            TextView textViewQ = com.secret.prettyhezi.ScoreExchange.e.q(TXtUFIZ.this, "保存钱包图片到相册以便识别");
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(h.r(240.0f), h.r(42.0f));
            layoutParams2.bottomMargin = h.r(16.0f);
            TXtUFIZ.this.f9091v.addView(textViewQ, layoutParams2);
            textViewQ.setOnClickListener(new a(bitmap));
            TextView textViewQ2 = com.secret.prettyhezi.ScoreExchange.e.q(TXtUFIZ.this, "支付帮助");
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(h.r(240.0f), h.r(42.0f));
            layoutParams3.bottomMargin = h.r(16.0f);
            TXtUFIZ.this.f9091v.addView(textViewQ2, layoutParams3);
            textViewQ2.setOnClickListener(new b());
            TXtUFIZ tXtUFIZ = TXtUFIZ.this;
            if (tXtUFIZ.f9088s.status == 0) {
                tXtUFIZ.f9091v.addView(g4.d.c(tXtUFIZ, 14, -65536, "请在下单后30分钟内付款\n否则系统自动取消本次交易", 17), new LinearLayout.LayoutParams(-1, -2));
            }
        }
    }

    void T0(String str, long j6, double d6) {
        TextView textViewB = g4.d.b(this, 12.0f, -16777216, str + h.v(j6));
        textViewB.setPadding(0, h.r(10.0f), 0, 0);
        this.f9090u.addView(textViewB, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout = new LinearLayout(this);
        this.f9090u.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(g4.d.b(this, 12.0f, -65536, "USDT价格:" + h.C(1.0d / d6) + "人民币"), new LinearLayout.LayoutParams(h.r(130.0f), -2));
    }

    void U0() {
        j.r(v.f7323a + "tron/json", new f(this.f9087r, "d"), true, new e(this));
    }

    void V0() {
        this.f9090u.removeAllViews();
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setGravity(16);
        this.f9090u.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewB = g4.d.b(this, 16.0f, -16777216, "可兑换积分： " + h.C(this.f9088s.score0));
        textViewB.setPadding(0, h.r(6.0f), 0, h.r(2.0f));
        linearLayout2.addView(textViewB, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewB2 = g4.d.b(this, 16.0f, -65536, "约需USDT：" + h.C(this.f9088s.amount0));
        textViewB2.setPadding(0, h.r(2.0f), 0, h.r(6.0f));
        linearLayout2.addView(textViewB2, new LinearLayout.LayoutParams(-1, -2));
        StringBuilder sb = new StringBuilder();
        sb.append("估算的币是根据下单时的币的价格计算：\n(");
        sb.append(h.C(this.f9088s.score0));
        sb.append("/100)/");
        sb.append(h.C(1.0d / this.f9088s.cny0));
        sb.append("=");
        com.secret.prettyhezi.share.digital.d dVar = this.f9088s;
        sb.append(h.C((dVar.score0 / 100.0d) * dVar.cny0));
        String string = sb.toString();
        com.secret.prettyhezi.controls.f fVar = new com.secret.prettyhezi.controls.f();
        fVar.a(string + "\n由于币的价格波动，", -7829368, 14.0f);
        fVar.a("收到币后系统会根据即时价格计算出积分", -65536, 14.0f);
        TextView textViewB3 = g4.d.b(this, 14.0f, -7829368, string);
        textViewB3.setText(fVar.f8442d);
        textViewB3.setPadding(0, 0, 0, h.r(10.0f));
        this.f9090u.addView(textViewB3, new LinearLayout.LayoutParams(-1, -2));
        if (this.f9088s.amount1 > 0.0d) {
            TextView textViewB4 = g4.d.b(this, 16.0f, -65536, "实付USDT：" + h.C(this.f9088s.amount1));
            textViewB4.setPadding(0, h.r(2.0f), 0, h.r(2.0f));
            this.f9090u.addView(textViewB4, new LinearLayout.LayoutParams(-1, -2));
            TextView textViewB5 = g4.d.b(this, 16.0f, -16777216, "实购积分： " + h.C(this.f9088s.score1));
            textViewB5.setPadding(0, h.r(6.0f), 0, h.r(2.0f));
            this.f9090u.addView(textViewB5, new LinearLayout.LayoutParams(-1, -2));
            StringBuilder sb2 = new StringBuilder();
            sb2.append("实购积分是根据付款时的币的价格计算：\n");
            sb2.append(h.C(1.0d / this.f9088s.cny1));
            sb2.append("x");
            sb2.append(h.C(this.f9088s.amount1));
            sb2.append("x100=");
            com.secret.prettyhezi.share.digital.d dVar2 = this.f9088s;
            sb2.append(h.C((dVar2.amount1 * 100.0d) / dVar2.cny1));
            TextView textViewB6 = g4.d.b(this, 14.0f, -7829368, sb2.toString());
            textViewB6.setPadding(0, 0, 0, h.r(10.0f));
            this.f9090u.addView(textViewB6, new LinearLayout.LayoutParams(-1, -2));
        }
        com.secret.prettyhezi.share.digital.d dVar3 = this.f9088s;
        T0("下单时间:", dVar3.created_at, dVar3.cny0);
        com.secret.prettyhezi.share.digital.d dVar4 = this.f9088s;
        if (dVar4.status == 1) {
            T0("成交时间:", dVar4.updated_at, dVar4.cny1);
        }
        com.secret.prettyhezi.share.digital.d dVar5 = this.f9088s;
        if (dVar5.status == 0) {
            TextView textViewQ = com.secret.prettyhezi.ScoreExchange.e.q(this, "取消");
            textViewQ.setTextColor(-65536);
            linearLayout.addView(textViewQ, new LinearLayout.LayoutParams(h.r(80.0f), h.r(36.0f)));
            textViewQ.setOnClickListener(new b());
        } else {
            TextView textViewQ2 = com.secret.prettyhezi.ScoreExchange.e.q(this, dVar5.StatusName());
            textViewQ2.setTextColor(-1);
            textViewQ2.setBackground(h.b(Color.parseColor("#666666"), 5.0f));
            linearLayout.addView(textViewQ2, new LinearLayout.LayoutParams(h.r(80.0f), h.r(36.0f)));
        }
        int i6 = this.f9088s.status;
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
        this.f9090u.addView(textViewQ3, layoutParams);
        TextView textViewB7 = g4.d.b(this, 16.0f, Color.parseColor("#333333"), "TRC20-USDT钱包地址：\n" + this.f9088s.address);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = h.r(20.0f);
        layoutParams2.bottomMargin = h.r(10.0f);
        this.f9090u.addView(textViewB7, layoutParams2);
        TextView textViewC = g4.d.c(this, 14, -65536, "充值地址动态生成，请每次转币前核对地址", 17);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.bottomMargin = h.r(10.0f);
        this.f9090u.addView(textViewC, layoutParams3);
        AnimateZoomOut(textViewC);
        textViewC.postDelayed(new d(textViewC), 3000L);
        this.f9090u.addView(h("点击复制USDT钱包地址", this.f9088s.address));
        LinearLayout linearLayout3 = new LinearLayout(this);
        this.f9091v = linearLayout3;
        linearLayout3.setOrientation(1);
        this.f9091v.setGravity(1);
        this.f9090u.addView(this.f9091v, new LinearLayout.LayoutParams(-1, -2));
        K0("正在加载钱包二维码");
        new g(this.f9088s.address).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f9087r = extras.getLong("id");
        }
        LinearLayout linearLayoutD0 = D0();
        this.f9089t = linearLayoutD0;
        O(linearLayoutD0, "兑换详情", "兑换说明", new a());
        LinearLayout linearLayoutE = e(this.f9089t);
        this.f9090u = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f9090u.setPadding(h.r(12.0f), h.r(10.0f), h.r(12.0f), h.r(20.0f));
        this.f9090u.setPadding(h.r(12.0f), h.r(12.0f), h.r(12.0f), h.r(20.0f));
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        J0();
        U0();
    }
}
