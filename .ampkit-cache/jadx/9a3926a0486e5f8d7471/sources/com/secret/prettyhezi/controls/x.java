package com.secret.prettyhezi.controls;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
public class x extends w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinearLayout f8600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayout f8601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f8602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f8603e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f8604f;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f8605d;

        a(int i6) {
            this.f8605d = i6;
        }

        @Override // g4.e
        public void a(View view) {
            c cVar = x.this.f8602d;
            if (cVar != null) {
                cVar.a(this.f8605d);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f8607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f8608b;

        b(int i6, int i7) {
            this.f8607a = i6;
            this.f8608b = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.this.c(this.f8607a, this.f8608b - 1);
        }
    }

    public interface c {
        void a(int i6);
    }

    public x(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF);
        this.f8603e = null;
        this.f8604f = null;
        setBackground(Yclh4J3zF.g0(-1, 12.5f));
        setGravity(1);
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        this.f8600b = linearLayout;
        linearLayout.setPadding(g4.h.r(6.0f), 0, g4.h.r(6.0f), 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = g4.h.r(25.0f);
        layoutParams.bottomMargin = g4.h.r(25.0f);
        this.f8600b.setGravity(1);
        this.f8600b.setOrientation(1);
        addView(this.f8600b, layoutParams);
        yclh4J3zF.W(this, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        this.f8601c = new LinearLayout(yclh4J3zF);
        addView(this.f8601c, new LinearLayout.LayoutParams(-1, g4.h.r(46.0f)));
    }

    public void b() {
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setVerticalScrollBarEnabled(false);
        removeView(this.f8600b);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, ((Yclh4J3zF) getContext()).o().y / 2);
        layoutParams.topMargin = g4.h.r(25.0f);
        layoutParams.bottomMargin = g4.h.r(25.0f);
        addView(scrollView, 0, layoutParams);
        scrollView.addView(this.f8600b, new ViewGroup.LayoutParams(-1, -2));
    }

    public void c(int i6, int i7) {
        TextView textView = (TextView) this.f8601c.getChildAt(i6 * 2);
        String string = textView.getText().toString();
        if (string.contains("(")) {
            string = string.substring(0, string.lastIndexOf("("));
        }
        if (i7 <= 0) {
            textView.setText(string);
            textView.setEnabled(true);
            textView.setTextColor(-16777216);
            return;
        }
        textView.setText(string + "(" + i7 + ")");
        textView.setEnabled(false);
        textView.setTextColor(-7829368);
        textView.postDelayed(new b(i6, i7), 1000L);
    }

    public void d(String[] strArr, c cVar) {
        this.f8602d = cVar;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        for (int i6 = 0; i6 < strArr.length; i6++) {
            if (i6 > 0) {
                View view = new View(getContext());
                view.setBackgroundColor(Color.parseColor("#cccccc"));
                this.f8601c.addView(view, new LinearLayout.LayoutParams(g4.h.r(0.5f), -1));
            }
            TextView textViewC = g4.d.c(getContext(), 16, -16777216, strArr[i6], 17);
            if (strArr[i6].equals(g4.h.j().t0(R.string.cancel))) {
                g4.d.d(textViewC, 16.0f, Color.parseColor("#666666"));
            }
            textViewC.setBackground(g4.h.f(0, Color.parseColor("#3f000000")));
            this.f8601c.addView(textViewC, layoutParams);
            textViewC.setOnClickListener(new a(i6));
        }
    }

    public x e(View view) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int iR = g4.h.r(20.0f);
        layoutParams.rightMargin = iR;
        layoutParams.leftMargin = iR;
        this.f8600b.addView(view, layoutParams);
        return this;
    }

    public x f(String str) {
        return g(str, 16, -16777216);
    }

    public x g(String str, int i6, int i7) {
        TextView textViewB = g4.d.b(getContext(), i6, i7, str);
        this.f8603e = textViewB;
        textViewB.setGravity(17);
        if (str.length() > 20) {
            this.f8603e.setPadding(g4.h.r(12.0f), 0, g4.h.r(12.0f), 0);
        }
        this.f8600b.addView(this.f8603e, new LinearLayout.LayoutParams(-2, -2));
        return this;
    }

    public x h(String str, View view, int i6) {
        f(str);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = g4.h.r(i6);
        this.f8600b.addView(view, layoutParams);
        return this;
    }

    public x i(String str, String str2) {
        TextView textViewC = g4.d.c(getContext(), 14, -16777216, str2, 17);
        this.f8604f = textViewC;
        return h(str, textViewC, 6);
    }
}
