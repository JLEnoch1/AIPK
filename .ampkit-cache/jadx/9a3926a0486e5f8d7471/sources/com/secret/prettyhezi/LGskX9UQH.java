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

/* JADX INFO: loaded from: classes.dex */
public class LGskX9UQH extends Yclh4J3zF {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    String[] f6846q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private w0.c f6848s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    RelativeLayout f6849t;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f6847r = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f6850u = 100;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f6851v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    w0.g f6852w = new a();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    androidx.viewpager.widget.a f6853x = new b();

    class a implements w0.g {
        a() {
        }

        @Override // w0.g
        public void a(ImageView imageView, float f6, float f7) {
            LGskX9UQH.this.finish();
        }
    }

    class b extends androidx.viewpager.widget.a {
        b() {
        }

        @Override // androidx.viewpager.widget.a
        public void a(ViewGroup viewGroup, int i6, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // androidx.viewpager.widget.a
        public int d() {
            return LGskX9UQH.this.f6846q.length;
        }

        @Override // androidx.viewpager.widget.a
        public Object g(ViewGroup viewGroup, int i6) {
            LGskX9UQH lGskX9UQH = LGskX9UQH.this;
            c cVar = lGskX9UQH.new c(lGskX9UQH, i6);
            viewGroup.addView(cVar, new ViewGroup.LayoutParams(-1, -1));
            return cVar;
        }

        @Override // androidx.viewpager.widget.a
        public boolean h(View view, Object obj) {
            return view == obj;
        }
    }

    class c extends RelativeLayout {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        View f6856b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        b f6857c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Bitmap f6858d;

        class a extends g4.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ LGskX9UQH f6860d;

            a(LGskX9UQH lGskX9UQH) {
                this.f6860d = lGskX9UQH;
            }

            @Override // g4.e
            public void a(View view) {
                LGskX9UQH.this.finish();
            }
        }

        class b extends com.secret.prettyhezi.controls.s {
            b(Context context, String str) {
                super(context, str);
                setOnPhotoTapListener(LGskX9UQH.this.f6852w);
            }

            @Override // com.secret.prettyhezi.controls.s
            protected void f(Bitmap bitmap) {
                c.this.f6856b.clearAnimation();
                c cVar = c.this;
                cVar.removeView(cVar.f6856b);
                if (bitmap != null) {
                    c.this.f6858d = bitmap;
                    setImageBitmap(bitmap);
                    c.this.addView(this, 0, new RelativeLayout.LayoutParams(-1, -1));
                } else {
                    com.secret.prettyhezi.controls.n nVar = new com.secret.prettyhezi.controls.n(getContext());
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams.addRule(13, 1);
                    c.this.addView(nVar, 0, layoutParams);
                }
            }
        }

        c(Yclh4J3zF yclh4J3zF, int i6) {
            super(yclh4J3zF);
            setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(i6 > LGskX9UQH.this.f6850u ? i6 : i6 + 1);
            objArr[1] = Integer.valueOf(LGskX9UQH.this.f6846q.length - LGskX9UQH.this.f6851v);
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
            this.f6856b = LGskX9UQH.this.f0();
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(Yclh4J3zF.j0(34.0f), Yclh4J3zF.j0(34.0f));
            layoutParams2.addRule(13, 1);
            addView(this.f6856b, layoutParams2);
            this.f6857c = new b(yclh4J3zF, LGskX9UQH.this.f6846q[i6]);
            setOnClickListener(new a(LGskX9UQH.this));
        }
    }

    public static void S0(Context context, String[] strArr, int i6) {
        Intent intent = new Intent();
        intent.setClass(context, LGskX9UQH.class);
        Bundle bundle = new Bundle();
        if (strArr != null) {
            bundle.putStringArray("photos", strArr);
            bundle.putInt("index", i6);
        }
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    void T0() {
        w0.c cVar = new w0.c(this);
        this.f6848s = cVar;
        cVar.setBackgroundColor(-16777216);
        this.f6849t.addView(this.f6848s, new RelativeLayout.LayoutParams(-1, -1));
        this.f6848s.setAdapter(this.f6853x);
        this.f6848s.setCurrentItem(this.f6847r);
        this.f6848s.setOffscreenPageLimit(2);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        z0();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f6846q = extras.getStringArray("photos");
            this.f6847r = extras.getInt("index");
        }
        RelativeLayout relativeLayoutF0 = F0();
        this.f6849t = relativeLayoutF0;
        relativeLayoutF0.setBackgroundColor(-16777216);
        G0(Color.parseColor("#202020"));
        if (this.f6846q != null) {
            T0();
        }
    }
}
