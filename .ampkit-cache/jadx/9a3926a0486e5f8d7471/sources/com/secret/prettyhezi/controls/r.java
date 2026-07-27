package com.secret.prettyhezi.controls;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.LinearLayout;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.h;
import com.secret.prettyhezi.t;
import java.io.Serializable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class r extends LinearLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Executor f8563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Executor f8564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f8565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f8566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f8567i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static long[] f8568j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f8569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    h f8570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    h.b f8571d;

    class a implements RejectedExecutionHandler {
        a() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            Executors.newSingleThreadExecutor().execute(runnable);
        }
    }

    class b implements RejectedExecutionHandler {
        b() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            Executors.newSingleThreadExecutor().execute(runnable);
        }
    }

    class c extends h {
        c(String str) {
            super(str);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            if (r.this.f8569b == null || isCancelled()) {
                return;
            }
            r.this.d(bitmap);
        }
    }

    class d extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f8573d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f8574e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f8575f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f8576g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f8577h;

        d(int i6, int i7, long j6, String str, String str2) {
            this.f8573d = i6;
            this.f8574e = i7;
            this.f8575f = j6;
            this.f8576g = str;
            this.f8577h = str2;
        }

        @Override // g4.e
        protected void a(View view) {
            r.e(this.f8573d, this.f8574e, this.f8575f, this.f8576g, this.f8577h);
        }
    }

    class e extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f8579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f8580c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Yclh4J3zF yclh4J3zF, int i6, String str) {
            super(yclh4J3zF);
            this.f8579b = i6;
            this.f8580c = str;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            Yclh4J3zF yclh4J3zFJ;
            String str2;
            com.secret.prettyhezi.Server.y yVar = (com.secret.prettyhezi.Server.y) com.secret.prettyhezi.f.d(str, com.secret.prettyhezi.Server.y.class);
            if (yVar.code != 200) {
                f(yVar.err);
                return;
            }
            if (yVar.data) {
                MainApplication.f6868r.h(this.f8579b, this.f8580c);
                yclh4J3zFJ = g4.h.j();
                str2 = "提交成功，已重新选择网络，请试试板块内其他内容";
            } else {
                yclh4J3zFJ = g4.h.j();
                str2 = "提交成功";
            }
            yclh4J3zFJ.A(str2);
        }
    }

    static class f implements Serializable {
        public int code;
        public long id;
        public String ns;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f8581t;
        public String url;

        public f(int i6, int i7, long j6, String str, String str2) {
            this.code = i6;
            this.f8581t = i7;
            this.id = j6;
            this.ns = str2;
            this.url = str;
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f8565g = iAvailableProcessors;
        int iMax = Math.max(2, Math.min(iAvailableProcessors - 1, 4));
        f8566h = iMax;
        int i6 = (iAvailableProcessors * 2) + 1;
        f8567i = i6;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iMax, i6 + 2, 30L, timeUnit, new LinkedBlockingQueue(256));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f8563e = threadPoolExecutor;
        threadPoolExecutor.setRejectedExecutionHandler(new a());
        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(iMax, i6 + 2, 30L, timeUnit, new LinkedBlockingQueue(256));
        threadPoolExecutor2.allowCoreThreadTimeOut(true);
        f8564f = threadPoolExecutor2;
        threadPoolExecutor2.setRejectedExecutionHandler(new b());
        f8568j = null;
        f8568j = new long[21];
    }

    public r(Context context, String str) {
        super(context);
        this.f8570c = null;
        this.f8571d = null;
        setOrientation(1);
        setGravity(17);
        if (str == null || str.length() <= 0) {
            return;
        }
        b(str);
    }

    public static boolean c(String str) {
        if ((System.currentTimeMillis() - f8568j[MainApplication.f6868r.o(MainApplication.q(str))]) / 1000 >= 3600) {
            return true;
        }
        g4.h.j().q("一小时内只能提交一次");
        return false;
    }

    public static void e(int i6, int i7, long j6, String str, String str2) {
        Yclh4J3zF yclh4J3zFJ = g4.h.j();
        if (c(str)) {
            String strQ = MainApplication.q(str);
            int iO = MainApplication.f6868r.o(strQ);
            f8568j[iO] = System.currentTimeMillis();
            if (!yclh4J3zFJ.M0()) {
                yclh4J3zFJ.J0();
            }
            com.secret.prettyhezi.j.r(com.secret.prettyhezi.Server.v.f7323a + "user/feedback/json", new f(i6, i7, j6, str, str2), true, new e(yclh4J3zFJ, iO, strQ));
        }
    }

    public void a(h.b bVar) {
        this.f8571d = bVar;
    }

    public void b(String str) {
        String str2 = this.f8569b;
        if (str == str2) {
            return;
        }
        if (str == null || str2 == null || !str.equals(str2)) {
            removeAllViews();
            h hVar = this.f8570c;
            if (hVar != null) {
                hVar.cancel(false);
                this.f8570c = null;
            }
            this.f8569b = str;
            if (str == null || str.length() <= 0) {
                setBackground(null);
                return;
            }
            String strD = h.f8468e.d(str);
            c cVar = new c(strD);
            this.f8570c = cVar;
            cVar.a(this.f8571d);
            this.f8570c.executeOnExecutor(strD == null ? f8563e : f8564f, str);
        }
    }

    protected void d(Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        String str = this.f8569b;
        if (str == null || str.length() <= 0) {
            bitmap.recycle();
        } else {
            setBackground(new BitmapDrawable(bitmap));
        }
    }

    public void f(int i6, int i7, long j6, String str, String str2) {
        int i8;
        removeAllViews();
        int height = getHeight() - g4.h.r(96.0f);
        if (height <= g4.h.r(50.0f)) {
            if (height < 0) {
                i8 = 0;
            }
            View viewC = g4.d.c(getContext(), 12, -65536, "提交反馈", 17);
            viewC.setBackground(g4.h.d(g4.h.b(-16777216, 5.0f), g4.h.b(Color.parseColor("#333333"), 5.0f)));
            viewC.setOnClickListener(new d(i6, i7, j6, str, str2));
            addView(viewC, new LinearLayout.LayoutParams(g4.h.r(80.0f), g4.h.r(40.0f)));
            View viewC2 = g4.d.c(getContext(), 12, -65536, "图片加载失败:" + i6, 17);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = i8;
            addView(viewC2, layoutParams);
        }
        height = g4.h.r(50.0f);
        i8 = height;
        View viewC3 = g4.d.c(getContext(), 12, -65536, "提交反馈", 17);
        viewC3.setBackground(g4.h.d(g4.h.b(-16777216, 5.0f), g4.h.b(Color.parseColor("#333333"), 5.0f)));
        viewC3.setOnClickListener(new d(i6, i7, j6, str, str2));
        addView(viewC3, new LinearLayout.LayoutParams(g4.h.r(80.0f), g4.h.r(40.0f)));
        View viewC22 = g4.d.c(getContext(), 12, -65536, "图片加载失败:" + i6, 17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = i8;
        addView(viewC22, layoutParams2);
    }
}
