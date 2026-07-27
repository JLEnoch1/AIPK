package com.beizi.ad.internal.splash;

import android.content.Context;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.net.http.SslError;
import android.os.CountDownTimer;
import android.text.Html;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.beizi.ad.internal.activity.DownloadAppInfoActivity;
import com.beizi.ad.internal.e;
import com.beizi.ad.internal.f.c;
import com.beizi.ad.internal.h.i;
import com.beizi.ad.internal.h.j;
import com.beizi.ad.internal.h.u;
import com.beizi.ad.internal.h.x;
import com.beizi.ad.internal.k;
import com.beizi.ad.lance.a.q;
import com.beizi.ad.model.f;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.beizi.ad.internal.f.a implements com.beizi.ad.internal.a {
    private boolean A;
    private boolean B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.beizi.ad.internal.f.c f6736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewGroup f6737b;
    private View d;
    private com.beizi.ad.a e;
    private C0137a f;
    private e g;
    private String h;
    private String i;
    private boolean j;
    private boolean k;
    private boolean l;
    private CountDownTimer m;
    private int n;
    private String o;
    private f.EnumC0151f p;
    private int q;
    private int r;
    private WebView s;
    private boolean t;
    private String u;
    private k v;
    private CountDownTimer w;
    private int x;
    private com.beizi.ad.internal.a.b y;
    private boolean z;

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l() {
        com.beizi.ad.internal.f.c cVarA;
        if (this.x <= 0 || this.z) {
            return false;
        }
        com.beizi.ad.internal.a.b bVarB = com.beizi.ad.internal.a.a.a().b(a());
        this.y = bVarB;
        if (bVarB == null || (cVarA = com.beizi.ad.internal.a.a.a().a(this.y, this.v)) == null) {
            return false;
        }
        if (this.z) {
            com.beizi.ad.internal.a.a.a().a(this.y, 1, this.x);
            return false;
        }
        a(false, null, cVarA);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        CountDownTimer countDownTimer = this.w;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.w = null;
        }
    }

    @Override // com.beizi.ad.internal.a
    public k getMediaType() {
        return this.g.i();
    }

    @Override // com.beizi.ad.internal.a
    public boolean isReadyToStart() {
        return this.e != null && this.g.j();
    }

    private void e() {
        try {
            f.EnumC0151f enumC0151f = this.p;
            if (enumC0151f == f.EnumC0151f.RENDER_PIC) {
                if (TextUtils.isEmpty(this.o)) {
                    a(3);
                    return;
                } else if (this.o.startsWith("http")) {
                    f();
                    return;
                } else {
                    a(7);
                    return;
                }
            }
            if (enumC0151f != f.EnumC0151f.RENDER_H5) {
                a(3);
            } else {
                if (TextUtils.isEmpty(this.o)) {
                    a(3);
                    return;
                }
                if (this.o.startsWith("http")) {
                    this.o = "<!DOCTYPE html>\n<html lang=\"en\">\n<head>\n  <meta charset=\"UTF-8\">\n  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n  <title>Document</title>\n  <style>\n    html, body { width: 100%; height: 100%; margin: 0; padding: 0 }\n    .material-wrap { overflow: hidden; position: relative; height: 100%; background-repeat: no-repeat; background-position: center center; background-size: cover }\n    .filter-shadow { content: \"\"; position: absolute; z-index: 2; top: -3%; left: -3%; right: -3%; bottom: -3%; background: inherit; filter: blur(10px) }\n    .material-wrap .black-shadow { position: absolute; z-index: 3; top: 0; left: 0; right: 0; bottom: 0; background: rgba(0, 0, 0, .05) }\n    .material-wrap .material { position: absolute; z-index: 3; top: 0; left: 0; width: 100%; height: 100%; background-repeat: no-repeat; background-position: center center; background-size: contain }\n  </style>\n</head>\n<body>\n  <div class=\"material-wrap\" style=\"background-image: url('__IMAGE_SRC_PATH__')\">\n    <div class=\"filter-shadow\"></div>\n    <div class=\"black-shadow\"></div>\n    <div class=\"material\" style=\"background-image: url('__IMAGE_SRC_PATH__')\"></div>\n  </div>\n</body>\n</html>\n".replaceAll("__IMAGE_SRC_PATH__", this.o);
                }
                g();
            }
        } catch (Exception e) {
            e.printStackTrace();
            a(3);
        }
    }

    private void f() {
        i.a((Context) null).a(this.o, new i.a() { // from class: com.beizi.ad.internal.splash.a.1
            @Override // com.beizi.ad.internal.h.i.a
            public void a(Bitmap bitmap) {
                try {
                    if (a.this.f6737b == null) {
                        a.this.a(10);
                        return;
                    }
                    if (bitmap == null) {
                        a.this.a(8);
                        return;
                    }
                    Log.e("BeiZisAd", "renderImageView onBitmapLoaded");
                    Context context = a.this.f6737b.getContext();
                    float width = (float) ((((double) bitmap.getWidth()) * 1.0d) / ((double) bitmap.getHeight()));
                    int i = a.this.q;
                    int i2 = a.this.r > 0 ? a.this.r : (int) (i / width);
                    ImageView imageView = new ImageView(context);
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = i;
                        layoutParams.height = i2;
                        imageView.setLayoutParams(layoutParams);
                    }
                    imageView.setBackground(new BitmapDrawable(j.a(context, bitmap, 20.0f)));
                    imageView.setImageBitmap(bitmap);
                    a.this.f6737b.addView(imageView, new FrameLayout.LayoutParams(i, i2));
                    a.this.i();
                    a.this.j();
                    a.this.h();
                    a.this.k();
                } catch (Exception e) {
                    e.printStackTrace();
                    a.this.a(8);
                }
            }

            @Override // com.beizi.ad.internal.h.i.a
            public void a() {
                a.this.a(8);
            }
        });
    }

    private void g() {
        ViewGroup viewGroup = this.f6737b;
        if (viewGroup == null) {
            a(10);
            return;
        }
        WebView webView = new WebView(viewGroup.getContext());
        this.s = webView;
        x.a(webView);
        this.s.setWebViewClient(new WebViewClient() { // from class: com.beizi.ad.internal.splash.a.2
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str) {
                super.onPageFinished(webView2, str);
                try {
                    if (a.this.f6737b == null) {
                        a.this.a(10);
                        return;
                    }
                    if (a.this.s == null) {
                        a.this.a(9);
                        return;
                    }
                    a.this.f6737b.addView(a.this.s);
                    a.this.i();
                    a.this.j();
                    a.this.h();
                    a.this.k();
                } catch (Exception e) {
                    e.printStackTrace();
                    a.this.a(2);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView2, webResourceRequest, webResourceError);
                a.this.a(2);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView webView2, SslErrorHandler sslErrorHandler, SslError sslError) {
                super.onReceivedSslError(webView2, sslErrorHandler, sslError);
                a.this.a(2);
            }
        });
        this.s.loadDataWithBaseURL(null, this.o, "text/html", "UTF-8", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        View view = this.d;
        if (view == null) {
            return;
        }
        view.setVisibility(0);
        this.d.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.ad.internal.splash.a.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                a.this.c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        View viewB;
        FrameLayout frameLayoutA;
        try {
            ViewGroup viewGroup = this.f6737b;
            if (viewGroup != null && (viewGroup instanceof FrameLayout)) {
                Context context = viewGroup.getContext();
                LinearLayout linearLayout = new LinearLayout(this.f6737b.getContext());
                linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
                c.a aVarA = this.f6736a.A();
                if (!TextUtils.isEmpty(aVarA.a()) && (frameLayoutA = u.a(new MutableContextWrapper(context), aVarA)) != null) {
                    linearLayout.addView(frameLayoutA, new FrameLayout.LayoutParams(-2, -2, 17));
                    frameLayoutA.setVisibility(0);
                    frameLayoutA.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.ad.internal.splash.a.4
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                        }
                    });
                }
                c.a aVarZ = this.f6736a.z();
                if (!TextUtils.isEmpty(aVarZ.a()) && (viewB = u.b(new MutableContextWrapper(this.f6737b.getContext()), aVarZ)) != null) {
                    linearLayout.addView(viewB, new FrameLayout.LayoutParams(-2, -2, 17));
                    viewB.setVisibility(0);
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewB.getLayoutParams();
                    layoutParams.setMargins(5, 0, 0, 0);
                    layoutParams.gravity = 17;
                    viewB.setLayoutParams(layoutParams);
                }
                ((FrameLayout) this.f6737b).addView(linearLayout, new FrameLayout.LayoutParams(-2, -2, 85));
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
                int iA = u.a(context, 12.0f);
                layoutParams2.setMargins(0, 0, iA, iA);
                linearLayout.setLayoutParams(layoutParams2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        try {
            com.beizi.ad.internal.f.c cVar = this.f6736a;
            if (cVar != null && this.f6737b != null) {
                int I = cVar.I();
                if (I == 2 || I == 5) {
                    final String strB = this.f6736a.B();
                    String strD = this.f6736a.D();
                    String strC = this.f6736a.C();
                    String strF = this.f6736a.F();
                    final String strE = !TextUtils.isEmpty(strF) ? strF : this.f6736a.E();
                    final String strG = this.f6736a.G();
                    final String strH = this.f6736a.H();
                    final Context context = this.f6737b.getContext();
                    TextView textView = new TextView(context);
                    textView.setText(Html.fromHtml("应用名称：" + strB + " | 开发者：" + strD + " | 应用版本：" + strC + " | <u>权限详情</u> | <u>隐私协议</u> | <u>功能介绍</u>"));
                    textView.setTextSize(2, 6.0f);
                    textView.setTextColor(Color.parseColor("#999999"));
                    textView.setShadowLayer(1.0f, 1.0f, 1.0f, Color.parseColor("#333333"));
                    textView.setPadding(10, 10, 10, 10);
                    textView.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.ad.internal.splash.a.5
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            try {
                                Intent intent = new Intent(context, (Class<?>) DownloadAppInfoActivity.class);
                                intent.putExtra("title_content_key", strB);
                                intent.putExtra("privacy_content_key", strG);
                                intent.putExtra("permission_content_key", strE);
                                intent.putExtra("intro_content_key", strH);
                                intent.setFlags(268435456);
                                context.startActivity(intent);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    });
                    int iD = (q.d(context) * 2) / 3;
                    ViewGroup viewGroup = this.f6737b;
                    if (viewGroup instanceof FrameLayout) {
                        ((FrameLayout) viewGroup).addView(textView, new FrameLayout.LayoutParams(iD, -2, 83));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (this.t) {
            return;
        }
        this.l = true;
        if (this.e != null) {
            Log.e("BeiZisAd", "enter BeiZi ad load");
            this.e.a();
        }
    }

    public void b(String str) {
        this.i = str;
    }

    public void c() {
        try {
            com.beizi.ad.a aVar = this.e;
            if (aVar != null) {
                aVar.c();
            }
            CountDownTimer countDownTimer = this.m;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public com.beizi.ad.internal.c d() {
        return this.f;
    }

    e b() {
        return this.g;
    }

    public String a() {
        return this.g.c();
    }

    public void a(String str) {
        this.h = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        com.beizi.ad.a aVar = this.e;
        if (aVar == null || this.t || this.l) {
            return;
        }
        this.t = true;
        aVar.a(i);
    }

    private void c(com.beizi.ad.internal.f.c cVar) {
        this.n = cVar.s();
        this.o = cVar.S();
        this.p = cVar.T();
        a(cVar.e());
        b(cVar.f());
        a(cVar.P());
        e();
    }

    /* JADX INFO: renamed from: com.beizi.ad.internal.splash.a$a, reason: collision with other inner class name */
    private class C0137a implements com.beizi.ad.internal.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f6745a;

        @Override // com.beizi.ad.internal.c
        public void a() {
        }

        @Override // com.beizi.ad.internal.c
        public void a(long j) {
        }

        @Override // com.beizi.ad.internal.c
        public void a(com.beizi.ad.internal.f.b bVar) {
            try {
                this.f6745a.m();
                if (this.f6745a.A) {
                    this.f6745a.a(bVar.j(), bVar.k());
                } else if (bVar.j() != null) {
                    this.f6745a.a(true, bVar.k(), bVar.j());
                } else {
                    if (this.f6745a.l()) {
                        return;
                    }
                    a(0);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.beizi.ad.internal.c
        public void a(String str) {
        }

        @Override // com.beizi.ad.internal.c
        public void a(String str, int i) {
        }

        @Override // com.beizi.ad.internal.c
        public void a(String str, String str2) {
        }

        @Override // com.beizi.ad.internal.c
        public void b() {
        }

        @Override // com.beizi.ad.internal.c
        public void c() {
        }

        @Override // com.beizi.ad.internal.c
        public void d() {
        }

        @Override // com.beizi.ad.internal.c
        public void e() {
        }

        @Override // com.beizi.ad.internal.c
        public void f() {
        }

        @Override // com.beizi.ad.internal.c
        public void a(int i) {
            this.f6745a.k = false;
            if (this.f6745a.A) {
                return;
            }
            this.f6745a.m();
            if (this.f6745a.l()) {
                return;
            }
            this.f6745a.a(i);
        }
    }

    public void a(boolean z) {
        this.j = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(boolean z, String str, com.beizi.ad.internal.f.c cVar) {
        if (this.B) {
            if (z) {
                a(cVar, str);
            } else if (this.z) {
                com.beizi.ad.internal.a.a.a().a(this.y, 1, this.x);
            }
            return;
        }
        this.B = true;
        this.f6736a = cVar;
        if (z) {
            this.z = true;
        } else {
            this.A = true;
            this.g.a(this.y.d());
            this.f6736a.c(true);
        }
        c(cVar);
    }

    public void a(com.beizi.ad.internal.f.c cVar, String str) {
        if (cVar == null || !cVar.h() || TextUtils.isEmpty(str)) {
            return;
        }
        com.beizi.ad.internal.a.a.a().a(cVar, str, this.u, a(), this.v);
    }
}
