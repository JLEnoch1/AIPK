package com.secret.prettyhezi.Upload;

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
import com.secret.prettyhezi.VOGkBN;
import com.secret.prettyhezi.View.w;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.h;

/* JADX INFO: loaded from: classes.dex */
public class Ze2FK extends Yclh4J3zF {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    String[] f7556q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    String f7558s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private w0.c f7559t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    RelativeLayout f7560u;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    long f7557r = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    w0.g f7561v = new b();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    androidx.viewpager.widget.a f7562w = new c();

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            Ze2FK.this.T0();
        }
    }

    class b implements w0.g {
        b() {
        }

        @Override // w0.g
        public void a(ImageView imageView, float f6, float f7) {
            Ze2FK.this.finish();
        }
    }

    class c extends androidx.viewpager.widget.a {
        c() {
        }

        @Override // androidx.viewpager.widget.a
        public void a(ViewGroup viewGroup, int i6, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // androidx.viewpager.widget.a
        public int d() {
            return Ze2FK.this.f7556q.length;
        }

        @Override // androidx.viewpager.widget.a
        public Object g(ViewGroup viewGroup, int i6) {
            Ze2FK ze2FK = Ze2FK.this;
            d dVar = ze2FK.new d(ze2FK, i6);
            viewGroup.addView(dVar, new ViewGroup.LayoutParams(-1, -1));
            return dVar;
        }

        @Override // androidx.viewpager.widget.a
        public boolean h(View view, Object obj) {
            return view == obj;
        }
    }

    class d extends RelativeLayout {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        View f7566b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        b f7567c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Bitmap f7568d;

        class a extends g4.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Ze2FK f7570d;

            a(Ze2FK ze2FK) {
                this.f7570d = ze2FK;
            }

            @Override // g4.e
            public void a(View view) {
                Ze2FK.this.finish();
            }
        }

        class b extends com.secret.prettyhezi.controls.s {

            class a implements h.b {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ d f7573a;

                a(d dVar) {
                    this.f7573a = dVar;
                }

                @Override // com.secret.prettyhezi.controls.h.b
                public void a(int i6, String str, String str2, String str3) {
                    Ze2FK ze2FK = Ze2FK.this;
                    d.this.addView(new w(ze2FK, i6, 5, ze2FK.f7557r, str2, str3), 0, new RelativeLayout.LayoutParams(-1, -1));
                }
            }

            b(Context context, String str) {
                super(context, null);
                d(new a(d.this));
                e(str);
                setOnPhotoTapListener(Ze2FK.this.f7561v);
            }

            @Override // com.secret.prettyhezi.controls.s
            protected void f(Bitmap bitmap) {
                d.this.f7566b.clearAnimation();
                d dVar = d.this;
                dVar.removeView(dVar.f7566b);
                if (bitmap != null) {
                    d.this.f7568d = bitmap;
                    setImageBitmap(bitmap);
                    d.this.addView(this, 0, new RelativeLayout.LayoutParams(-1, -1));
                }
            }
        }

        d(Yclh4J3zF yclh4J3zF, int i6) {
            super(yclh4J3zF);
            setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            TextView textViewB = g4.d.b(yclh4J3zF, 12.0f, -1, String.format("%d/%d", Integer.valueOf(i6 + 1), Integer.valueOf(Ze2FK.this.f7556q.length)));
            textViewB.setGravity(17);
            textViewB.setPadding(g4.h.r(6.5f), 0, g4.h.r(6.5f), 0);
            textViewB.setBackground(Yclh4J3zF.h0(0, 12.5f, Color.parseColor("#4cffffff"), 1.0f));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, g4.h.r(25.0f));
            layoutParams.rightMargin = g4.h.r(10.0f);
            layoutParams.bottomMargin = g4.h.r(18.0f);
            layoutParams.addRule(11, 1);
            layoutParams.addRule(12, 1);
            addView(textViewB, layoutParams);
            this.f7566b = Ze2FK.this.f0();
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(Yclh4J3zF.j0(34.0f), Yclh4J3zF.j0(34.0f));
            layoutParams2.addRule(13, 1);
            addView(this.f7566b, layoutParams2);
            this.f7567c = new b(yclh4J3zF, Ze2FK.this.f7556q[i6]);
            setOnClickListener(new a(Ze2FK.this));
        }
    }

    public static void S0(Context context, long j6, String[] strArr, String str) {
        Intent intent = new Intent();
        intent.setClass(context, Ze2FK.class);
        Bundle bundle = new Bundle();
        if (strArr != null) {
            bundle.putStringArray("photos", strArr);
        }
        bundle.putLong("id", j6);
        if (str != null) {
            bundle.putString("hint", str);
        }
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    void T0() {
        int size = Yclh4J3zF.f8217n.size();
        if (size > 2) {
            int i6 = size - 2;
            if (Yclh4J3zF.f8217n.get(i6) instanceof VOGkBN) {
                finish();
                ((VOGkBN) Yclh4J3zF.f8217n.get(i6)).k1();
            }
        }
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        z0();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f7556q = extras.getStringArray("photos");
            this.f7557r = extras.getLong("id");
            this.f7558s = extras.getString("hint");
        }
        RelativeLayout relativeLayoutF0 = F0();
        this.f7560u = relativeLayoutF0;
        relativeLayoutF0.setBackgroundColor(-16777216);
        G0(Color.parseColor("#202020"));
        w0.c cVar = new w0.c(this);
        this.f7559t = cVar;
        cVar.setBackgroundColor(-16777216);
        this.f7560u.addView(this.f7559t, new RelativeLayout.LayoutParams(-1, -1));
        this.f7559t.setAdapter(this.f7562w);
        this.f7559t.setCurrentItem(0);
        this.f7559t.setOffscreenPageLimit(2);
        TextView textViewB = g4.d.b(this, 14.0f, -1, this.f7558s);
        textViewB.setPadding(g4.h.r(5.0f), 0, g4.h.r(5.0f), 0);
        textViewB.setGravity(17);
        textViewB.setBackground(g4.h.d(g4.h.b(-65536, 4.0f), g4.h.b(Color.parseColor("#aa0000"), 4.0f)));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, g4.h.r(36.0f));
        layoutParams.bottomMargin = g4.h.r(15.0f);
        layoutParams.addRule(14, -1);
        layoutParams.addRule(12, -1);
        textViewB.setOnClickListener(new a());
        this.f7560u.addView(textViewB, layoutParams);
    }
}
