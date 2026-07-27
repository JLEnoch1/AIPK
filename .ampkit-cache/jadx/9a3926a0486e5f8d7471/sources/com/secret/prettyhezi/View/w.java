package com.secret.prettyhezi.View;

import android.graphics.Color;
import android.os.AsyncTask;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
public class w extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f8180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f8181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f8182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f8183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f8184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    TextView f8185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f8186h;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        protected void a(View view) {
            w.this.d();
        }
    }

    static class b extends AsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        w f8188a;

        b(w wVar) {
            this.f8188a = wVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer doInBackground(String... strArr) {
            return Integer.valueOf(com.secret.prettyhezi.j.h(strArr[0]));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Integer num) {
            super.onPostExecute(num);
            this.f8188a.f8180b = num.intValue();
            this.f8188a.f8185g.setText("加载失败：" + num);
            this.f8188a.c();
        }
    }

    static class c extends AsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        w f8189a;

        c(w wVar) {
            this.f8189a = wVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String doInBackground(String... strArr) {
            return g4.h.L(strArr[0]);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(String str) {
            super.onPostExecute(str);
            w wVar = this.f8189a;
            wVar.f8184f = str;
            wVar.c();
        }
    }

    public w(Yclh4J3zF yclh4J3zF, int i6, int i7, long j6, String str, String str2) {
        this(yclh4J3zF, i7, j6, str);
        this.f8180b = i6;
        this.f8184f = str2;
        this.f8185g.setText("加载失败：" + i6);
    }

    public void a() {
        new b(this).execute(this.f8183e);
    }

    public void b() {
        new c(this).execute(this.f8183e);
    }

    public void c() {
        if (!this.f8186h || this.f8180b == -1 || this.f8184f == null) {
            return;
        }
        g4.h.j().k0();
        this.f8186h = false;
        com.secret.prettyhezi.controls.r.e(this.f8180b, this.f8181c, this.f8182d, this.f8183e, this.f8184f);
    }

    void d() {
        String str;
        if (com.secret.prettyhezi.controls.r.c(this.f8183e)) {
            int i6 = this.f8180b;
            if (i6 >= 0 && (str = this.f8184f) != null) {
                com.secret.prettyhezi.controls.r.e(i6, this.f8181c, this.f8182d, this.f8183e, str);
                return;
            }
            this.f8186h = true;
            g4.h.j().J0();
            if (this.f8184f == null) {
                b();
            }
        }
    }

    public w(Yclh4J3zF yclh4J3zF, int i6, long j6, String str) {
        super(yclh4J3zF);
        this.f8186h = false;
        this.f8181c = i6;
        this.f8182d = j6;
        this.f8183e = str;
        this.f8180b = -1;
        setOrientation(1);
        setGravity(17);
        setBackgroundColor(Color.parseColor("#cccccc"));
        addView(new View(getContext()), new LinearLayout.LayoutParams(-1, 0, 3.0f));
        this.f8185g = g4.d.c(getContext(), 14, -65536, "加载失败", 17);
        addView(this.f8185g, new LinearLayout.LayoutParams(-1, -2));
        View viewC = g4.d.c(getContext(), 16, -65536, "提交反馈", 17);
        viewC.setBackground(g4.h.d(g4.h.b(-16777216, 5.0f), g4.h.b(Color.parseColor("#333333"), 5.0f)));
        viewC.setOnClickListener(new a());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(120.0f), g4.h.r(50.0f));
        layoutParams.topMargin = g4.h.r(30.0f);
        addView(viewC, layoutParams);
        addView(new View(getContext()), new LinearLayout.LayoutParams(-1, 0, 7.0f));
    }
}
