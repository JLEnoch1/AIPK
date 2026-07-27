package com.secret.prettyhezi.ScoreExchange;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.os.AsyncTask;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.message.LN8s2nY;
import g4.h;

/* JADX INFO: loaded from: classes.dex */
public class d extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f7257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    com.secret.prettyhezi.ScoreExchange.b f7258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    LN8s2nY f7259d;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        protected void a(View view) {
            d.this.setVisibility(8);
        }
    }

    class b extends LinearLayout {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        View f7261b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Bitmap f7262c;

        class a extends g4.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ d f7264d;

            a(d dVar) {
                this.f7264d = dVar;
            }

            @Override // g4.e
            protected void a(View view) {
                b bVar = b.this;
                if (bVar.f7262c == null) {
                    d.this.f7259d.I("请等待收款码加载完成");
                } else {
                    bVar.a();
                }
            }
        }

        public b(String str, int i6) {
            super(d.this.f7259d);
            this.f7262c = null;
            setOrientation(1);
            setGravity(1);
            this.f7261b = new View(d.this.f7259d);
            addView(this.f7261b, new LinearLayout.LayoutParams(i6, i6));
            d.this.new c(str, this).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            addView(g4.d.c(d.this.f7259d, 10, -65536, "金额：" + h.B(d.this.f7258c.price) + "元", 17), new LinearLayout.LayoutParams(-1, -2));
            View viewC = g4.d.c(d.this.f7259d, 12, -1, "保存收款码到相册", 17);
            viewC.setBackground(h.e(h.b(Color.parseColor("#333333"), 5.0f), h.b(Color.parseColor("#aaaaaa"), 5.0f), h.b(Color.parseColor("#aaaaaa"), 5.0f)));
            viewC.setOnClickListener(new a(d.this));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h.r(120.0f), h.r(36.0f));
            layoutParams.topMargin = h.r(6.0f);
            layoutParams.bottomMargin = h.r(8.0f);
            addView(viewC, layoutParams);
        }

        void a() {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f7262c.getWidth(), (int) (((double) this.f7262c.getHeight()) * 1.2d), Bitmap.Config.ARGB_8888);
            Paint paint = new Paint();
            paint.setColor(Color.parseColor("#ff0000"));
            paint.setTextSize(this.f7262c.getWidth() / 12);
            paint.setAntiAlias(true);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.drawColor(-1);
            canvas.drawBitmap(this.f7262c, 0.0f, 0.0f, paint);
            canvas.drawText(h.v(d.this.f7258c.create_time) + "      " + (d.this.f7258c.price + "元"), (int) (((double) this.f7262c.getWidth()) * 0.06d), (int) (((double) this.f7262c.getHeight()) * 1.08d), paint);
            d.this.f7259d.l(bitmapCreateBitmap, "收款码已保存到相册");
        }
    }

    class c extends AsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f7266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        b f7267b;

        public c(String str, b bVar) {
            this.f7266a = str;
            this.f7267b = bVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(Void... voidArr) {
            return com.secret.prettyhezi.share.a.a(this.f7266a, BitmapFactory.decodeResource(d.this.getResources(), com.secret.prettyhezi.Payment.a.b(this.f7266a) ? R.drawable.wx : R.drawable.ali));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            b bVar = this.f7267b;
            bVar.f7262c = bitmap;
            bVar.f7261b.setBackground(new BitmapDrawable(bitmap));
        }
    }

    public d(LN8s2nY lN8s2nY, com.secret.prettyhezi.ScoreExchange.b bVar, boolean z5) {
        StringBuilder sb;
        String str;
        super(lN8s2nY);
        this.f7259d = lN8s2nY;
        this.f7257b = z5;
        this.f7258c = bVar;
        setGravity(1);
        setOrientation(1);
        RelativeLayout relativeLayout = new RelativeLayout(lN8s2nY);
        relativeLayout.setBackgroundColor(Color.parseColor("#333333"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, h.r(36.0f));
        layoutParams.bottomMargin = h.r(4.0f);
        addView(relativeLayout, layoutParams);
        String str2 = "请扫码支付" + h.B(bVar.price) + "元";
        if (z5) {
            sb = new StringBuilder();
            sb.append(str2);
            sb.append("购买");
            sb.append(bVar.amount);
            str = "积分";
        } else {
            sb = new StringBuilder();
            sb.append(str2);
            str = "购买注册码";
        }
        sb.append(str);
        TextView textViewB = g4.d.b(lN8s2nY, 14.0f, -65536, sb.toString());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13, -1);
        relativeLayout.addView(textViewB, layoutParams2);
        TextView textViewC = g4.d.c(lN8s2nY, 14, -65536, "X", 17);
        textViewC.setBackground(h.c(-1, 14.0f, -65536, 1.0f));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(h.r(28.0f), h.r(28.0f));
        layoutParams3.addRule(15, -1);
        layoutParams3.rightMargin = h.r(6.0f);
        layoutParams3.addRule(11, -1);
        relativeLayout.addView(textViewC, layoutParams3);
        relativeLayout.setOnClickListener(new a());
        LinearLayout linearLayout = new LinearLayout(lN8s2nY);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        String[] strArr = bVar.paycode;
        if (strArr != null && strArr.length > 0) {
            int i6 = 0;
            for (String str3 : strArr) {
                if (com.secret.prettyhezi.Payment.a.b(str3) || com.secret.prettyhezi.Payment.a.a(str3)) {
                    i6++;
                }
            }
            if (i6 > 0) {
                int iR = h.r(10.0f);
                int i7 = lN8s2nY.o().x;
                int i8 = i6 + 1;
                int i9 = (i7 - (iR * i8)) / i6;
                int iR2 = h.r(120.0f);
                if (i9 > iR2) {
                    iR = (i7 - (iR2 * i6)) / i8;
                    i9 = iR2;
                }
                for (String str4 : bVar.paycode) {
                    if (com.secret.prettyhezi.Payment.a.b(str4) || com.secret.prettyhezi.Payment.a.a(str4)) {
                        b bVar2 = new b(str4, i9);
                        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(i9, -2);
                        layoutParams4.leftMargin = iR;
                        if (i6 == 1 || linearLayout.getChildCount() == 1) {
                            layoutParams4.rightMargin = iR;
                        }
                        linearLayout.addView(bVar2, layoutParams4);
                    }
                }
            } else {
                linearLayout.addView(g4.d.c(lN8s2nY, 14, -65536, "无支付信息，请联系卖家用其他方式支付", 17), new LinearLayout.LayoutParams(-1, h.r(40.0f)));
            }
        }
        if (bVar.status != 1) {
            setVisibility(8);
        }
    }
}
