package com.secret.prettyhezi.controls;

import android.graphics.Color;
import android.net.Uri;
import android.os.AsyncTask;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Yclh4J3zF;
import java.io.FileOutputStream;
import okhttp3.CacheControl;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

/* JADX INFO: loaded from: classes.dex */
public class g extends w {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static OkHttpClient f8447j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f8448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    c f8449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f8450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f8451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    View f8452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    TextView f8453g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    long f8454h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    LinearLayout.LayoutParams f8455i;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g gVar = g.this;
            long j6 = gVar.f8450d;
            if (j6 > 0) {
                gVar.f8455i.width = (int) ((gVar.f8454h * gVar.f8451e) / j6);
                gVar.f8452f.requestLayout();
                g.this.f8453g.setText(String.format("%.2fM/%.2fM", Float.valueOf((r0.f8451e / 1024.0f) / 1024.0f), Float.valueOf((g.this.f8450d / 1024.0f) / 1024.0f)));
            }
            g gVar2 = g.this;
            long j7 = gVar2.f8451e;
            if (j7 < gVar2.f8450d || j7 == 0) {
                gVar2.c();
            }
        }
    }

    private class b extends AsyncTask {

        class a implements e {
            a() {
            }

            @Override // com.secret.prettyhezi.controls.g.e
            public void a(String str, long j6, long j7, boolean z5) {
                g gVar = g.this;
                gVar.f8450d = j7;
                gVar.f8451e = j6;
            }
        }

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String doInBackground(String... strArr) {
            return b(strArr[0]);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x008d, code lost:
        
            r7.close();
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        String b(String str) {
            Response responseExecute;
            int i6 = 0;
            while (true) {
                try {
                    responseExecute = g.b().newBuilder().addInterceptor(g.this.new d(new a())).build().newCall(new Request.Builder().url(Uri.encode(str, "@#&=*+-_.,:!?()/~'%")).cacheControl(CacheControl.FORCE_NETWORK).get().build()).execute();
                    int iCode = responseExecute.code();
                    if (iCode == 200) {
                        FileOutputStream fileOutputStream = new FileOutputStream(g.this.f8448b);
                        fileOutputStream.write(responseExecute.body().bytes());
                        fileOutputStream.close();
                        responseExecute.close();
                        return g.this.f8448b;
                    }
                    if (iCode / 100 != 3 || i6 >= 3) {
                        break;
                    }
                    i6++;
                    String strHeader = responseExecute.header("Location", HttpUrl.FRAGMENT_ENCODE_SET);
                    if (strHeader == null || strHeader.isEmpty()) {
                        break;
                    }
                    responseExecute.close();
                    str = strHeader;
                } catch (Exception unused) {
                }
            }
            responseExecute.close();
            return null;
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(String str) {
            if (str == null || str.length() <= 0) {
                g.this.f8449c.a();
                return;
            }
            g gVar = g.this;
            gVar.f8451e = gVar.f8450d;
            gVar.f8449c.b();
        }

        /* synthetic */ b(g gVar, a aVar) {
            this();
        }
    }

    public interface c {
        void a();

        void b();
    }

    public class d implements Interceptor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f8459a;

        public d(e eVar) {
            this.f8459a = eVar;
        }

        @Override // okhttp3.Interceptor
        public Response intercept(Interceptor.Chain chain) {
            Response responseProceed = chain.proceed(chain.request());
            return responseProceed.newBuilder().body(g.this.new f(chain.request().url().url().toString(), responseProceed.body(), this.f8459a)).build();
        }
    }

    public interface e {
        void a(String str, long j6, long j7, boolean z5);
    }

    public class f extends ResponseBody {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ResponseBody f8461a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e f8462b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private BufferedSource f8463c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f8464d;

        class a extends ForwardingSource {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            long f8466a;

            a(Source source) {
                super(source);
                this.f8466a = 0L;
            }

            @Override // okio.ForwardingSource, okio.Source
            public long read(Buffer buffer, long j6) {
                long j7 = super.read(buffer, j6);
                this.f8466a += j7 != -1 ? j7 : 0L;
                f.this.f8462b.a(f.this.f8464d, this.f8466a, f.this.f8461a.contentLength(), j7 == -1);
                return j7;
            }
        }

        f(String str, ResponseBody responseBody, e eVar) {
            this.f8461a = responseBody;
            this.f8462b = eVar;
            this.f8464d = str;
        }

        private Source d(Source source) {
            return new a(source);
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            return this.f8461a.contentLength();
        }

        @Override // okhttp3.ResponseBody
        public MediaType contentType() {
            return this.f8461a.contentType();
        }

        @Override // okhttp3.ResponseBody
        public BufferedSource source() {
            if (this.f8463c == null) {
                this.f8463c = Okio.buffer(d(this.f8461a.source()));
            }
            return this.f8463c;
        }
    }

    public g(Yclh4J3zF yclh4J3zF, String str, String str2, c cVar) {
        super(yclh4J3zF);
        this.f8450d = 0L;
        this.f8451e = 0L;
        setOrientation(1);
        setGravity(1);
        this.f8448b = str2;
        this.f8449c = cVar;
        new b(this, null).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, str);
        setBackgroundColor(-1);
        View viewB = g4.d.b(yclh4J3zF, 16.0f, -16777216, yclh4J3zF.t0(R.string.Downloading));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = g4.h.r(23.0f);
        layoutParams.bottomMargin = g4.h.r(0.0f);
        addView(viewB, layoutParams);
        TextView textViewC = g4.d.c(yclh4J3zF, 14, Color.parseColor("#333333"), HttpUrl.FRAGMENT_ENCODE_SET, 17);
        this.f8453g = textViewC;
        addView(textViewC, new LinearLayout.LayoutParams(-1, g4.h.r(40.0f)));
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        linearLayout.setBackground(Yclh4J3zF.g0(Color.parseColor("#cccccc"), 5.0f));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, g4.h.r(10.0f));
        layoutParams2.topMargin = g4.h.r(10.0f);
        layoutParams2.bottomMargin = g4.h.r(35.0f);
        int iR = g4.h.r(20.0f);
        layoutParams2.rightMargin = iR;
        layoutParams2.leftMargin = iR;
        addView(linearLayout, layoutParams2);
        this.f8454h = yclh4J3zF.o().x - g4.h.r(80.0f);
        View view = new View(yclh4J3zF);
        this.f8452f = view;
        view.setBackground(Yclh4J3zF.g0(Color.parseColor("#10caa5"), 5.0f));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, g4.h.r(10.0f));
        this.f8455i = layoutParams3;
        linearLayout.addView(this.f8452f, layoutParams3);
        c();
    }

    public static OkHttpClient b() {
        if (f8447j == null) {
            f8447j = com.secret.prettyhezi.j.l(2000, 3000, true);
        }
        return f8447j;
    }

    public void c() {
        postDelayed(new a(), 50L);
    }
}
