package com.secret.prettyhezi.controls;

import android.graphics.Color;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewpager.widget.b;
import com.secret.prettyhezi.HjGjS6Q;
import com.secret.prettyhezi.JHRkvG;
import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
public class a extends RelativeLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Yclh4J3zF f8389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f8390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f8391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String[] f8392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f8393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    androidx.viewpager.widget.b f8394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    TextView f8395h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f8396i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f8397j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected boolean f8398k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    androidx.viewpager.widget.a f8399l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    View.OnClickListener f8400m;

    /* JADX INFO: renamed from: com.secret.prettyhezi.controls.a$a, reason: collision with other inner class name */
    class ViewOnTouchListenerC0128a implements View.OnTouchListener {
        ViewOnTouchListenerC0128a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            a.this.f8396i = false;
            return false;
        }
    }

    class b implements b.i {
        b() {
        }

        @Override // androidx.viewpager.widget.b.i
        public void a(int i6, float f6, int i7) {
            if (f6 <= a.this.getWidth() / 2 || f6 >= a.this.getWidth()) {
                return;
            }
            a.this.f8396i = false;
        }

        @Override // androidx.viewpager.widget.b.i
        public void b(int i6) {
            a.this.f8395h.setText((i6 + 1) + "/" + a.this.f8397j);
        }

        @Override // androidx.viewpager.widget.b.i
        public void c(int i6) {
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f8396i) {
                if (((Yclh4J3zF) aVar.getContext()) == g4.h.j()) {
                    int currentItem = a.this.f8394g.getCurrentItem() + 1;
                    if (currentItem == 1) {
                        a.this.f8394g.J(currentItem, true);
                        return;
                    }
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.f8398k) {
                    return;
                }
                aVar2.b();
            }
        }
    }

    class d extends androidx.viewpager.widget.a {

        /* JADX INFO: renamed from: com.secret.prettyhezi.controls.a$d$a, reason: collision with other inner class name */
        class C0129a extends g4.e {
            C0129a() {
            }

            @Override // g4.e
            protected void a(View view) {
                Yclh4J3zF yclh4J3zF = a.this.f8389b;
                if (yclh4J3zF instanceof JHRkvG) {
                    ((JHRkvG) yclh4J3zF).k1();
                }
            }
        }

        d() {
        }

        @Override // androidx.viewpager.widget.a
        public void a(ViewGroup viewGroup, int i6, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // androidx.viewpager.widget.a
        public int d() {
            return a.this.f8397j;
        }

        @Override // androidx.viewpager.widget.a
        public Object g(ViewGroup viewGroup, int i6) {
            p pVar;
            ViewGroup.LayoutParams layoutParams;
            int i7;
            int i8;
            int width = a.this.getWidth();
            int height = a.this.getHeight();
            if (width <= 0 && (layoutParams = a.this.getLayoutParams()) != null && (i7 = layoutParams.width) > 0 && (i8 = layoutParams.height) > 0) {
                height = i8;
                width = i7;
            }
            if (width <= 0) {
                width = -1;
            }
            if (height <= 0) {
                height = -1;
            }
            a aVar = a.this;
            if (i6 >= aVar.f8392e.length) {
                TextView textViewC = g4.d.c(aVar.f8389b, 20, -65536, aVar.f8393f, 17);
                textViewC.setBackground(g4.h.f(-16777216, -7829368));
                textViewC.setOnClickListener(new C0129a());
                viewGroup.addView(textViewC, new ViewGroup.LayoutParams(width, height));
                return textViewC;
            }
            if (width <= 0 || height <= 0) {
                a aVar2 = a.this;
                pVar = new p(aVar2.f8389b, aVar2.f8392e[i6]);
            } else {
                a aVar3 = a.this;
                pVar = new p(aVar3.f8389b, aVar3.f8392e[i6], width, height);
            }
            viewGroup.addView(pVar, new ViewGroup.LayoutParams(width, height));
            pVar.setTag(new Integer(i6));
            pVar.setOnClickListener(a.this.f8400m);
            return pVar;
        }

        @Override // androidx.viewpager.widget.a
        public boolean h(View view, Object obj) {
            return view == obj;
        }
    }

    class e extends g4.e {
        e() {
        }

        @Override // g4.e
        public void a(View view) {
            Integer num = (Integer) view.getTag();
            a aVar = a.this;
            HjGjS6Q.T0(aVar.f8389b, aVar.f8390c, aVar.f8391d, aVar.f8392e, num.intValue(), a.this.f8393f);
        }
    }

    public a(Yclh4J3zF yclh4J3zF, int i6, long j6, String[] strArr, String str) {
        super(yclh4J3zF);
        this.f8396i = true;
        this.f8398k = false;
        this.f8399l = new d();
        this.f8400m = new e();
        this.f8389b = yclh4J3zF;
        this.f8390c = i6;
        this.f8391d = j6;
        this.f8392e = strArr;
        this.f8393f = str;
        int length = strArr.length;
        this.f8397j = length;
        if (str != null) {
            this.f8397j = length + 1;
        }
        androidx.viewpager.widget.b bVar = new androidx.viewpager.widget.b(yclh4J3zF);
        this.f8394g = bVar;
        bVar.setOffscreenPageLimit(1);
        addView(this.f8394g, new RelativeLayout.LayoutParams(-1, -1));
        this.f8394g.setAdapter(this.f8399l);
        this.f8394g.setOnTouchListener(new ViewOnTouchListenerC0128a());
        this.f8394g.b(new b());
        b();
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setGravity(16);
        linearLayout.setPadding(g4.h.r(6.5f), 0, g4.h.r(6.5f), 0);
        TextView textViewB = g4.d.b(yclh4J3zF, 12.0f, -1, "1/" + strArr.length);
        this.f8395h = textViewB;
        linearLayout.addView(textViewB, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.setBackground(Yclh4J3zF.h0(Color.parseColor("#4c000000"), 12.5f, Color.parseColor("#4cffffff"), 0.5f));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, g4.h.r(25.0f));
        int iR = g4.h.r(10.0f);
        layoutParams.bottomMargin = iR;
        layoutParams.rightMargin = iR;
        layoutParams.addRule(11, -1);
        layoutParams.addRule(12, -1);
        addView(linearLayout, layoutParams);
    }

    public void a() {
        this.f8398k = true;
    }

    void b() {
        postDelayed(new c(), 4000L);
    }
}
