package com.secret.prettyhezi.User;

import android.graphics.Color;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Server.w;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.share.HYAOV;
import com.secret.prettyhezi.t;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class NbNhY extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7752r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    RelativeLayout f7753s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    LinearLayout f7754t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    LinearLayout f7756v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    LinearLayout f7757w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    LinearLayout f7758x;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    TextView f7755u = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    com.secret.prettyhezi.User.a f7759y = null;

    class a extends t.g {
        a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            k kVar = (k) com.secret.prettyhezi.f.d(str, k.class);
            if (kVar.code == 200) {
                NbNhY.this.a1(kVar.data);
            } else {
                f(kVar.err);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NbNhY.this.f7756v.removeAllViews();
            NbNhY.this.f7756v.addView(g4.d.c(NbNhY.this, 16, -16777216, "当前无加速", 17), new LinearLayout.LayoutParams(-1, g4.h.r(48.0f)));
            if (MainApplication.f6868r.B()) {
                MainApplication.f6868r.J(false);
            }
        }
    }

    class c extends Yclh4J3zF.s {
        c() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            MainApplication.f6868r.J(false);
            NbNhY.this.f7755u.setText("停用加速");
            NbNhY.this.f7755u.setBackground(g4.h.d(g4.h.b(Color.parseColor("#666666"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        }
    }

    class d extends g4.e {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                MainApplication.f6868r.J(true);
                NbNhY.this.f7755u.setText("启用加速");
                NbNhY.this.I("在权限有效期内可以随时开启加速");
                NbNhY.this.f7755u.setBackground(g4.h.d(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
            }
        }

        d() {
        }

        @Override // g4.e
        public void a(View view) {
            if (!MainApplication.f6868r.B()) {
                NbNhY.this.C("很抱歉加速服务器未能起到应有的效果，但是停用加速服务器系统不退款也不延长此权限的有效期，确定要使用默认服务器播放吗？", new a(), true);
                return;
            }
            MainApplication.f6868r.J(false);
            NbNhY.this.I("加速已开启");
            NbNhY.this.f7755u.setText("停用加速");
            NbNhY.this.f7755u.setBackground(g4.h.d(g4.h.b(Color.parseColor("#666666"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
        }
    }

    class e extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f7765b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Yclh4J3zF yclh4J3zF, long j6) {
            super(yclh4J3zF);
            this.f7765b = j6;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            i iVar = (i) com.secret.prettyhezi.f.d(str, i.class);
            if (iVar.code != 200) {
                f(iVar.err);
                return;
            }
            MainApplication mainApplication = MainApplication.f6868r;
            mainApplication.f6885n = iVar.data;
            if (mainApplication.B()) {
                MainApplication.f6868r.J(false);
                TextView textView = NbNhY.this.f7755u;
                if (textView != null) {
                    textView.setBackground(g4.h.d(g4.h.b(Color.parseColor("#666666"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
                    NbNhY.this.f7755u.setText("停用加速");
                }
            }
            NbNhY.this.b1(iVar.data);
            MainApplication.f6868r.r().integral.all -= this.f7765b;
            MainApplication.f6868r.x();
            ZIgnJ.N.f8280r.j();
            ZIgnJ.N.f8280r.i();
        }
    }

    class f implements a.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.User.a f7767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j.e f7768b;

        f(com.secret.prettyhezi.User.a aVar, j.e eVar) {
            this.f7767a = aVar;
            this.f7768b = eVar;
        }

        @Override // com.secret.prettyhezi.Device.a.g
        public void a(String str) {
            NbNhY.this.J0();
            com.secret.prettyhezi.j.r(v.f7323a + "host/new/json", new v.g(this.f7767a.id), true, this.f7768b);
        }
    }

    class g extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f7770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.User.a f7771b;

        g(long j6, com.secret.prettyhezi.User.a aVar) {
            this.f7770a = j6;
            this.f7771b = aVar;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            long j6 = this.f7770a;
            if (j6 <= 0) {
                NbNhY.this.X0(this.f7771b, j6);
                return;
            }
            double d6 = MainApplication.f6868r.r().integral.all;
            long j7 = this.f7770a;
            double d7 = j7;
            NbNhY nbNhY = NbNhY.this;
            if (d6 < d7) {
                nbNhY.q("积分不够");
            } else {
                nbNhY.X0(this.f7771b, j7);
            }
        }
    }

    class h extends j.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f7773a;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ NbNhY f7774a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i f7775b;

            a(NbNhY nbNhY, i iVar) {
                this.f7774a = nbNhY;
                this.f7775b = iVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f7774a.b1(this.f7775b.data);
            }
        }

        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ HYAOV f7777a;

            b(HYAOV hyaov) {
                this.f7777a = hyaov;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f7777a.V0();
            }
        }

        class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ HYAOV f7779a;

            c(HYAOV hyaov) {
                this.f7779a = hyaov;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f7779a.V0();
            }
        }

        class d implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ NbNhY f7781a;

            d(NbNhY nbNhY) {
                this.f7781a = nbNhY;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f7781a.U0();
            }
        }

        h(Yclh4J3zF yclh4J3zF) {
            this.f7773a = yclh4J3zF;
        }

        @Override // com.secret.prettyhezi.j.e
        public void a(IOException iOException) {
        }

        @Override // com.secret.prettyhezi.j.e
        public void b(int i6) {
        }

        @Override // com.secret.prettyhezi.j.e
        public void c(String str) {
            i iVar = (i) com.secret.prettyhezi.f.d(str, i.class);
            if (iVar.code == 200) {
                MainApplication.f6868r.f6885n = iVar.data;
                Yclh4J3zF yclh4J3zF = this.f7773a;
                if (yclh4J3zF != null && !yclh4J3zF.isDestroyed() && !this.f7773a.isFinishing()) {
                    Yclh4J3zF yclh4J3zF2 = this.f7773a;
                    if (yclh4J3zF2 instanceof NbNhY) {
                        NbNhY nbNhY = (NbNhY) yclh4J3zF2;
                        nbNhY.runOnUiThread(new a(nbNhY, iVar));
                    } else if (yclh4J3zF2 instanceof HYAOV) {
                        HYAOV hyaov = (HYAOV) yclh4J3zF2;
                        hyaov.runOnUiThread(new b(hyaov));
                    }
                }
            } else {
                MainApplication.f6868r.f6885n = null;
                Yclh4J3zF yclh4J3zF3 = this.f7773a;
                if (yclh4J3zF3 != null && !yclh4J3zF3.isDestroyed() && !this.f7773a.isFinishing()) {
                    Yclh4J3zF yclh4J3zF4 = this.f7773a;
                    if (yclh4J3zF4 instanceof NbNhY) {
                        ((NbNhY) yclh4J3zF4).V0();
                    } else if (yclh4J3zF4 instanceof HYAOV) {
                        HYAOV hyaov2 = (HYAOV) yclh4J3zF4;
                        hyaov2.runOnUiThread(new c(hyaov2));
                    }
                }
            }
            Yclh4J3zF yclh4J3zF5 = this.f7773a;
            if (yclh4J3zF5 == null || yclh4J3zF5.isDestroyed() || this.f7773a.isFinishing()) {
                return;
            }
            Yclh4J3zF yclh4J3zF6 = this.f7773a;
            if (yclh4J3zF6 instanceof NbNhY) {
                NbNhY nbNhY2 = (NbNhY) yclh4J3zF6;
                nbNhY2.runOnUiThread(new d(nbNhY2));
            }
        }
    }

    class i extends w {
        public com.secret.prettyhezi.User.a data;

        i() {
        }
    }

    class j extends LinearLayout {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        com.secret.prettyhezi.User.a f7783b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f7784c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f7785d;

        class a extends g4.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ NbNhY f7787d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ com.secret.prettyhezi.User.a f7788e;

            a(NbNhY nbNhY, com.secret.prettyhezi.User.a aVar) {
                this.f7787d = nbNhY;
                this.f7788e = aVar;
            }

            @Override // g4.e
            public void a(View view) {
                NbNhY.this.Z0(this.f7788e);
            }
        }

        public j(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.User.a aVar) {
            super(yclh4J3zF);
            this.f7783b = aVar;
            setOrientation(0);
            setGravity(16);
            TextView textViewB = g4.d.b(yclh4J3zF, 16.0f, -16777216, aVar.name);
            textViewB.setPadding(g4.h.r(12.0f), 0, 0, 0);
            addView(textViewB, new LinearLayout.LayoutParams(0, -2, 1.0f));
            View viewB = g4.d.b(yclh4J3zF, 16.0f, -16777216, aVar.price + "积分/天");
            addView(viewB, new LinearLayout.LayoutParams(g4.h.r(100.0f), -2));
            TextView textViewB2 = g4.d.b(yclh4J3zF, 14.0f, -16777216, "延迟：检测中");
            this.f7784c = textViewB2;
            addView(textViewB2, new LinearLayout.LayoutParams(g4.h.r(120.0f), -2));
            NbNhY.this.new l(this, aVar).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            if (aVar.expired_at != 0) {
                viewB.setVisibility(8);
                TextView textViewB3 = g4.d.b(yclh4J3zF, 14.0f, -16777216, NbNhY.this.f7759y.GetExpire() + "到期");
                textViewB3.setPadding(0, 0, g4.h.r(12.0f), 0);
                addView(textViewB3, new LinearLayout.LayoutParams(-2, -2));
                return;
            }
            this.f7785d = g4.d.c(yclh4J3zF, 16, -1, NbNhY.this.f7759y == null ? "购买" : "切换", 17);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(60.0f), g4.h.r(38.0f));
            layoutParams.rightMargin = g4.h.r(12.0f);
            this.f7785d.setBackground(g4.h.e(g4.h.b(Color.parseColor("#333333"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
            addView(this.f7785d, layoutParams);
            this.f7785d.setOnClickListener(new a(NbNhY.this, aVar));
            if (NbNhY.this.f7759y != null) {
                a();
            }
        }

        public void a() {
            TextView textView;
            int i6;
            this.f7785d.setText("切换");
            com.secret.prettyhezi.User.a aVar = NbNhY.this.f7759y;
            long j6 = aVar.id;
            com.secret.prettyhezi.User.a aVar2 = this.f7783b;
            if (j6 == aVar2.id && aVar.url.equals(aVar2.url)) {
                textView = this.f7785d;
                i6 = 4;
            } else {
                textView = this.f7785d;
                i6 = 0;
            }
            textView.setVisibility(i6);
        }

        public void b() {
            String str;
            long j6 = this.f7783b.delay;
            TextView textView = this.f7784c;
            if (j6 < 0) {
                str = "延迟：不可用";
            } else {
                str = "延迟：" + this.f7783b.delay + "毫秒";
            }
            textView.setText(str);
        }
    }

    class k extends w {
        public com.secret.prettyhezi.User.a[] data;

        k() {
        }
    }

    private class l extends AsyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        com.secret.prettyhezi.User.a f7790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        j f7791b;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                l.this.f7791b.b();
            }
        }

        l(j jVar, com.secret.prettyhezi.User.a aVar) {
            this.f7791b = jVar;
            this.f7790a = aVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long doInBackground(Void... voidArr) {
            return Long.valueOf(NbNhY.this.W0(this.f7790a.url));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Long l6) {
            long jLongValue = l6.longValue();
            if (jLongValue > 400) {
                jLongValue = ((int) (Math.random() * 20.0d)) + 380;
            }
            this.f7790a.delay = jLongValue;
            this.f7791b.post(new a());
        }
    }

    public static void T0(Yclh4J3zF yclh4J3zF) {
        if (MainApplication.f6868r.k().sys.proxy) {
            com.secret.prettyhezi.j.o(v.f7323a + "host/show/json", true, new h(yclh4J3zF));
        }
    }

    void U0() {
        J0();
        com.secret.prettyhezi.j.o(v.f7323a + "host/json", true, new a(this));
    }

    void V0() {
        runOnUiThread(new b());
    }

    long W0(String str) {
        String str2 = str + "/echo.js";
        if (!str2.startsWith("http")) {
            str2 = "http://" + str2;
        }
        long jA = com.secret.prettyhezi.j.a(str2);
        Y0(str2 + " " + jA);
        return jA;
    }

    void X0(com.secret.prettyhezi.User.a aVar, long j6) {
        e eVar = new e(this, j6);
        if (this.f7759y == null) {
            com.secret.prettyhezi.Device.a.b(this, new f(aVar, eVar));
            return;
        }
        J0();
        com.secret.prettyhezi.j.o(v.f7323a + "host/update/json?id=" + aVar.id, true, eVar);
    }

    void Y0(String str) {
    }

    public void Z0(com.secret.prettyhezi.User.a aVar) {
        StringBuilder sb;
        String str;
        String string;
        long j6;
        com.secret.prettyhezi.User.a aVar2 = this.f7759y;
        if (aVar2 == null) {
            string = "你将花费" + aVar.price + "积分购买一天视频加速服务器使用权限";
            j6 = aVar.price;
        } else {
            long j7 = aVar.price;
            long j8 = aVar2.price;
            if (j7 > j8) {
                j6 = j7 - j8;
                string = "你将切换到新的加速服务器" + aVar.name + ", 并补交" + j6 + "积分";
            } else {
                if (j7 < j8) {
                    sb = new StringBuilder();
                    sb.append("你将切换到新的加速服务器");
                    sb.append(aVar.name);
                    str = ", 当前服务器差价不可退还";
                } else {
                    sb = new StringBuilder();
                    sb.append("你将切换到新的加速服务器");
                    str = aVar.name;
                }
                sb.append(str);
                string = sb.toString();
                j6 = 0;
            }
        }
        C(string, new g(j6, aVar), true);
    }

    void a1(com.secret.prettyhezi.User.a[] aVarArr) {
        this.f7757w.removeAllViews();
        for (int i6 = 0; i6 < aVarArr.length; i6++) {
            this.f7757w.addView(new j(this, aVarArr[i6]), new LinearLayout.LayoutParams(-1, g4.h.r(48.0f)));
            if (i6 < aVarArr.length - 1) {
                X(this.f7757w, Color.parseColor("#cccccc"), 0.5f, 12, 0, 12);
            }
        }
    }

    void b1(com.secret.prettyhezi.User.a aVar) {
        this.f7759y = aVar;
        this.f7756v.removeAllViews();
        this.f7756v.addView(new j(this, aVar), new LinearLayout.LayoutParams(-1, g4.h.r(52.0f)));
        int childCount = this.f7757w.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = this.f7757w.getChildAt(i6);
            if (childAt instanceof j) {
                ((j) childAt).a();
            }
        }
        if (this.f7755u == null) {
            this.f7754t.setGravity(1);
            boolean zB = MainApplication.f6868r.B();
            if (zB) {
                C("播放加速已暂停，立即开启？", new c(), true);
            }
            this.f7755u = g4.d.c(this, 16, -1, zB ? "启用加速" : "停用加速", 17);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(160.0f), g4.h.r(38.0f));
            layoutParams.topMargin = g4.h.r(20.0f);
            layoutParams.bottomMargin = g4.h.r(12.0f);
            this.f7755u.setBackground(g4.h.d(g4.h.b(Color.parseColor(zB ? "#333333" : "#666666"), 5.0f), g4.h.b(Color.parseColor("#aaaaaa"), 5.0f)));
            this.f7754t.addView(this.f7755u, layoutParams);
            this.f7755u.setOnClickListener(new d());
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7752r = linearLayoutD0;
        linearLayoutD0.setBackgroundColor(-1);
        this.f7753s = N(this.f7752r, "播放加速");
        LinearLayout linearLayoutE = e(this.f7752r);
        this.f7754t = linearLayoutE;
        linearLayoutE.setPadding(0, 0, 0, g4.h.r(40.0f));
        this.f7756v = U(this.f7754t, "当前加速");
        this.f7757w = U(this.f7754t, "可用节点");
        this.f7758x = U(this.f7754t, "说明");
        TextView textViewA = g4.d.a(this, 14.0f, -16777216);
        textViewA.setPadding(g4.h.r(12.0f), g4.h.r(12.0f), g4.h.r(12.0f), 0);
        textViewA.setText("服务器已经竭尽所能的优化了，如果还是有卡的现象，主要就是你所在网络运营商链接服务器线路的问题，推荐使用加速服务器，100积分/24小时，24小时内可以在所有服务器之间切换寻找最快的线路.");
        this.f7758x.addView(textViewA, new LinearLayout.LayoutParams(-1, -2));
        T0(this);
    }
}
