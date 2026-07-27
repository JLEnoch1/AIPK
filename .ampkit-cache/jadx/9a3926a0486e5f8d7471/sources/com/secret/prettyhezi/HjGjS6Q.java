package com.secret.prettyhezi;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.User.CfTs9fWO;
import com.secret.prettyhezi.Video.DDnZkFhT;
import com.secret.prettyhezi.controls.h;
import com.secret.prettyhezi.controls.z;

/* JADX INFO: loaded from: classes.dex */
public class HjGjS6Q extends QxCkV {
    static int D = 6;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f6753r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    String[] f6755t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    String f6757v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    String f6758w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private w0.c f6759x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    RelativeLayout f6760y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    long f6754s = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f6756u = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f6761z = 100;
    int A = 0;
    w0.g B = new d();
    androidx.viewpager.widget.a C = new e();

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            HjGjS6Q hjGjS6Q = HjGjS6Q.this;
            T8qahoxN.T0(hjGjS6Q, hjGjS6Q.f6754s, g.a(hjGjS6Q.f6753r));
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            int size = Yclh4J3zF.f8217n.size();
            if (size > 2) {
                int i6 = size - 2;
                if (Yclh4J3zF.f8217n.get(i6) instanceof JHRkvG) {
                    HjGjS6Q.this.finish();
                    ((JHRkvG) Yclh4J3zF.f8217n.get(i6)).k1();
                }
            }
        }
    }

    class c extends g4.e {
        c() {
        }

        @Override // g4.e
        public void a(View view) {
            HjGjS6Q hjGjS6Q = HjGjS6Q.this;
            DDnZkFhT.U0(hjGjS6Q, hjGjS6Q.f6757v, 0, 0L, 0L);
        }
    }

    class d implements w0.g {
        d() {
        }

        @Override // w0.g
        public void a(ImageView imageView, float f6, float f7) {
            HjGjS6Q.this.finish();
        }
    }

    class e extends androidx.viewpager.widget.a {
        e() {
        }

        @Override // androidx.viewpager.widget.a
        public void a(ViewGroup viewGroup, int i6, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // androidx.viewpager.widget.a
        public int d() {
            return HjGjS6Q.this.f6755t.length;
        }

        @Override // androidx.viewpager.widget.a
        public Object g(ViewGroup viewGroup, int i6) {
            if (HjGjS6Q.this.f6755t[i6] == null) {
                com.secret.AD.e eVar = new com.secret.AD.e(HjGjS6Q.this, HjGjS6Q.D);
                viewGroup.addView(eVar, new ViewGroup.LayoutParams(-1, -1));
                return eVar;
            }
            HjGjS6Q hjGjS6Q = HjGjS6Q.this;
            f fVar = hjGjS6Q.new f(hjGjS6Q, i6);
            viewGroup.addView(fVar, new ViewGroup.LayoutParams(-1, -1));
            return fVar;
        }

        @Override // androidx.viewpager.widget.a
        public boolean h(View view, Object obj) {
            return view == obj;
        }
    }

    class f extends RelativeLayout {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        View f6767b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c f6768c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Bitmap f6769d;

        class a extends g4.e {
            a() {
            }

            @Override // g4.e
            public void a(View view) {
                if (MainApplication.f6868r.r() == null) {
                    HjGjS6Q.this.N0(CfTs9fWO.class);
                } else {
                    f fVar = f.this;
                    HjGjS6Q.this.t(fVar.f6769d);
                }
            }
        }

        class b extends g4.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ HjGjS6Q f6772d;

            b(HjGjS6Q hjGjS6Q) {
                this.f6772d = hjGjS6Q;
            }

            @Override // g4.e
            public void a(View view) {
                HjGjS6Q.this.finish();
            }
        }

        class c extends com.secret.prettyhezi.controls.s {

            class a implements h.b {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ f f6775a;

                a(f fVar) {
                    this.f6775a = fVar;
                }

                @Override // com.secret.prettyhezi.controls.h.b
                public void a(int i6, String str, String str2, String str3) {
                    HjGjS6Q hjGjS6Q = HjGjS6Q.this;
                    f.this.addView(new com.secret.prettyhezi.View.w(hjGjS6Q, i6, hjGjS6Q.f6753r, hjGjS6Q.f6754s, str2, str3), 0, new RelativeLayout.LayoutParams(-1, -1));
                }
            }

            c(Context context, String str) {
                super(context, null);
                d(new a(f.this));
                e(str);
                setOnPhotoTapListener(HjGjS6Q.this.B);
            }

            @Override // com.secret.prettyhezi.controls.s
            protected void f(Bitmap bitmap) {
                f.this.f6767b.clearAnimation();
                f fVar = f.this;
                fVar.removeView(fVar.f6767b);
                if (bitmap != null) {
                    f.this.f6769d = bitmap;
                    setImageBitmap(bitmap);
                    f.this.addView(this, 0, new RelativeLayout.LayoutParams(-1, -1));
                    if (MainApplication.f6868r.a()) {
                        f.this.a();
                    }
                }
            }
        }

        f(Yclh4J3zF yclh4J3zF, int i6) {
            super(yclh4J3zF);
            setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(i6 > HjGjS6Q.this.f6761z ? i6 : i6 + 1);
            objArr[1] = Integer.valueOf(HjGjS6Q.this.f6755t.length - HjGjS6Q.this.A);
            TextView textViewB = g4.d.b(yclh4J3zF, 12.0f, -1, String.format("%d/%d", objArr));
            textViewB.setGravity(17);
            textViewB.setPadding(g4.h.r(6.5f), 0, g4.h.r(6.5f), 0);
            textViewB.setBackground(Yclh4J3zF.h0(0, 12.5f, Color.parseColor("#4cffffff"), 1.0f));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, g4.h.r(25.0f));
            layoutParams.rightMargin = g4.h.r(10.0f);
            layoutParams.bottomMargin = g4.h.r(18.0f);
            layoutParams.addRule(11, 1);
            layoutParams.addRule(12, 1);
            addView(textViewB, layoutParams);
            this.f6767b = HjGjS6Q.this.f0();
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(Yclh4J3zF.j0(34.0f), Yclh4J3zF.j0(34.0f));
            layoutParams2.addRule(13, 1);
            addView(this.f6767b, layoutParams2);
            this.f6768c = new c(yclh4J3zF, HjGjS6Q.this.f6755t[i6]);
            setOnClickListener(new b(HjGjS6Q.this));
        }

        void a() {
            View viewA = com.secret.prettyhezi.controls.u.a(new z(getContext(), R.drawable.ic_download), 48, 48);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(g4.h.r(56.0f), g4.h.r(48.0f));
            layoutParams.bottomMargin = g4.h.r(8.0f);
            layoutParams.addRule(12, -1);
            layoutParams.addRule(14, -1);
            addView(viewA, layoutParams);
            viewA.setBackground(g4.h.d(null, g4.h.b(Color.parseColor("#33333333"), 24.0f)));
            viewA.setOnClickListener(new a());
        }
    }

    public static void T0(Context context, int i6, long j6, String[] strArr, int i7, String str) {
        Intent intent = new Intent();
        intent.setClass(context, HjGjS6Q.class);
        Bundle bundle = new Bundle();
        bundle.putInt("type", i6);
        bundle.putLong("id", j6);
        bundle.putStringArray("photos", strArr);
        bundle.putInt("index", i7);
        if (str != null) {
            bundle.putString("unlock", str);
        }
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    public static void U0(Context context, String[] strArr, String str) {
        Intent intent = new Intent();
        intent.setClass(context, HjGjS6Q.class);
        Bundle bundle = new Bundle();
        bundle.putStringArray("photos", strArr);
        bundle.putString("video", str);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    void V0() {
        int i6;
        String[] strArr;
        String[] strArr2;
        if (com.secret.AD.c.b(D)) {
            String[] strArr3 = this.f6755t;
            int i7 = strArr3.length >= 6 ? 2 : 1;
            this.A = i7;
            String[] strArr4 = new String[strArr3.length + i7];
            if (i7 == 1) {
                int i8 = 0;
                while (true) {
                    strArr2 = this.f6755t;
                    if (i8 >= strArr2.length) {
                        break;
                    }
                    strArr4[i8] = strArr2[i8];
                    i8++;
                }
                strArr4[strArr2.length] = null;
            } else {
                this.f6761z = strArr3.length / 2;
                int i9 = 0;
                while (true) {
                    i6 = this.f6761z;
                    if (i9 >= i6) {
                        break;
                    }
                    strArr4[i9] = this.f6755t[i9];
                    i9++;
                }
                strArr4[i6] = null;
                while (true) {
                    strArr = this.f6755t;
                    if (i6 >= strArr.length) {
                        break;
                    }
                    int i10 = i6 + 1;
                    strArr4[i10] = strArr[i6];
                    i6 = i10;
                }
                strArr4[strArr.length + 1] = null;
            }
            this.f6755t = strArr4;
        }
        w0.c cVar = new w0.c(this);
        this.f6759x = cVar;
        cVar.setBackgroundColor(-16777216);
        this.f6760y.addView(this.f6759x, new RelativeLayout.LayoutParams(-1, -1));
        this.f6759x.setAdapter(this.C);
        this.f6759x.setCurrentItem(this.f6756u);
        this.f6759x.setOffscreenPageLimit(2);
        if (this.f6754s >= 0) {
            TextView textViewB = g4.d.b(this, 14.0f, -1, t0(R.string.collect));
            textViewB.setGravity(17);
            textViewB.setBackground(g4.h.d(g4.h.b(-65536, 4.0f), g4.h.b(Color.parseColor("#aa0000"), 4.0f)));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(g4.h.r(58.0f), g4.h.r(30.0f));
            layoutParams.bottomMargin = g4.h.r(15.0f);
            layoutParams.leftMargin = g4.h.r(6.0f);
            layoutParams.addRule(12, -1);
            textViewB.setOnClickListener(new a());
            this.f6760y.addView(textViewB, layoutParams);
            String str = this.f6758w;
            if (str != null) {
                TextView textViewC = g4.d.c(this, 14, -1, str, 17);
                textViewC.setPadding(g4.h.r(6.0f), 0, g4.h.r(6.0f), 0);
                textViewC.setBackground(g4.h.d(g4.h.b(-65536, 4.0f), g4.h.b(Color.parseColor("#aa0000"), 4.0f)));
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, g4.h.r(30.0f));
                layoutParams2.bottomMargin = g4.h.r(60.0f);
                layoutParams2.addRule(12, -1);
                layoutParams2.addRule(14, -1);
                textViewC.setOnClickListener(new b());
                this.f6760y.addView(textViewC, layoutParams2);
            }
        }
        if (this.f6757v != null) {
            TextView textViewB2 = g4.d.b(this, 14.0f, -1, "播放视频");
            textViewB2.setGravity(17);
            textViewB2.setBackground(g4.h.d(g4.h.b(-65536, 4.0f), g4.h.b(Color.parseColor("#aa0000"), 4.0f)));
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(g4.h.r(80.0f), g4.h.r(30.0f));
            layoutParams3.bottomMargin = g4.h.r(15.0f);
            layoutParams3.leftMargin = g4.h.r(6.0f);
            layoutParams3.addRule(12, -1);
            textViewB2.setOnClickListener(new c());
            this.f6760y.addView(textViewB2, layoutParams3);
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        z0();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f6753r = extras.getInt("type", -1);
            this.f6754s = extras.getLong("id", -1L);
            this.f6755t = extras.getStringArray("photos");
            this.f6756u = extras.getInt("index");
            this.f6758w = extras.getString("unlock");
            this.f6757v = extras.getString("video");
        }
        RelativeLayout relativeLayoutF0 = F0();
        this.f6760y = relativeLayoutF0;
        relativeLayoutF0.setBackgroundColor(-16777216);
        G0(Color.parseColor("#202020"));
        V0();
    }
}
