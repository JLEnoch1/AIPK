package com.beizi.ad.internal.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.graphics.Color;
import android.graphics.Point;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Html;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.beizi.ad.AdActivity;
import com.beizi.ad.internal.activity.DownloadAppInfoActivity;
import com.beizi.ad.internal.f.a;
import com.beizi.ad.internal.f.c;
import com.beizi.ad.internal.h.o;
import com.beizi.ad.internal.h.t;
import com.beizi.ad.internal.h.u;
import com.beizi.ad.internal.h.x;
import com.beizi.ad.internal.i;
import com.beizi.ad.internal.k;
import com.beizi.ad.internal.n;
import com.beizi.ad.internal.video.AdVideoView;
import com.beizi.ad.internal.view.AdWebView;
import com.beizi.ad.internal.view.f;
import com.beizi.ad.l;
import com.beizi.ad.lance.a.j;
import com.beizi.ad.lance.a.m;
import com.beizi.ad.lance.a.q;
import com.beizi.ad.model.f;
import com.beizi.fusion.R;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AdViewImpl extends FrameLayout implements com.beizi.ad.internal.a {
    private static FrameLayout U;
    private static f V;
    private static AdWebView.b W;
    private AppCompatTextView A;
    private ImageView B;
    private CountDownTimer C;
    private AppCompatImageView D;
    private long E;
    private GestureDetector F;
    private float G;
    private float H;
    private float I;
    private float J;
    private FrameLayout K;
    private FrameLayout L;
    private String M;
    private String N;
    private String O;
    private String P;
    private String Q;
    private boolean R;
    private AdWebView S;
    private boolean T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ViewGroup f6777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected a f6778b;
    public int bottomPadding;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected com.beizi.ad.internal.view.c f6779c;
    public int clickCount;
    protected boolean d;
    protected boolean e;
    protected boolean f;
    protected boolean g;
    protected com.beizi.ad.internal.e h;
    protected a.C0131a i;
    protected boolean j;
    protected boolean k;
    int l;
    public int leftPadding;
    public int loadCount;
    private View m;
    public com.beizi.ad.internal.d mAdFetcher;
    private int n;
    private int o;
    private String p;
    private com.beizi.ad.a q;
    private l r;
    public int rightPadding;
    private com.beizi.ad.d s;
    public com.beizi.ad.internal.f.c serverResponse;
    private c t;
    public int topPadding;
    private final Handler u;
    private b v;
    private boolean w;
    private boolean x;
    private boolean y;
    private AppCompatTextView z;

    /* JADX INFO: renamed from: com.beizi.ad.internal.view.AdViewImpl$14, reason: invalid class name */
    static /* synthetic */ class AnonymousClass14 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6789a;

        static {
            int[] iArr = new int[f.a.values().length];
            f6789a = iArr;
            try {
                iArr[f.a.bottom_center.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6789a[f.a.bottom_left.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6789a[f.a.bottom_right.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6789a[f.a.center.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6789a[f.a.top_center.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6789a[f.a.top_left.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6789a[f.a.top_right.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public EnumC0139a f6820a = EnumC0139a.UNCHANGE;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f6821b = false;

        /* JADX INFO: renamed from: com.beizi.ad.internal.view.AdViewImpl$a$a, reason: collision with other inner class name */
        enum EnumC0139a {
            UNCHANGE,
            STATE_PREPARE_CHANGE,
            STATE_BACKGROUND,
            FINISHCLOSE
        }

        a() {
        }

        public boolean a() {
            return this.f6821b;
        }

        public void b() {
            this.f6820a = EnumC0139a.UNCHANGE;
        }

        public EnumC0139a c() {
            return this.f6820a;
        }

        public void a(boolean z) {
            this.f6821b = z;
        }

        public synchronized void a(EnumC0139a enumC0139a) {
            EnumC0139a enumC0139a2 = EnumC0139a.STATE_PREPARE_CHANGE;
            if (enumC0139a == enumC0139a2 && this.f6820a == EnumC0139a.UNCHANGE) {
                this.f6820a = enumC0139a2;
            }
            EnumC0139a enumC0139a3 = EnumC0139a.STATE_BACKGROUND;
            if (enumC0139a == enumC0139a3 && this.f6820a == enumC0139a2) {
                this.f6820a = enumC0139a3;
            }
            EnumC0139a enumC0139a4 = EnumC0139a.FINISHCLOSE;
            if (enumC0139a == enumC0139a4 && this.f6820a == enumC0139a3 && this.f6821b) {
                this.f6820a = enumC0139a4;
            }
        }
    }

    private class b implements com.beizi.ad.internal.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Handler f6826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.beizi.ad.internal.f.b f6827c;

        public b(Handler handler) {
            this.f6826b = handler;
        }

        @Override // com.beizi.ad.internal.c
        public void b() {
            this.f6826b.post(new Runnable() { // from class: com.beizi.ad.internal.view.AdViewImpl.b.9
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AdViewImpl adViewImpl = AdViewImpl.this;
                        if (adViewImpl.j) {
                            if (adViewImpl.r != null) {
                                AdViewImpl.this.r.a();
                            }
                        } else if (adViewImpl.q != null) {
                            AdViewImpl.this.q.c();
                            AdViewImpl.this.f6778b.b();
                            if (AdViewImpl.this.S != null) {
                                AdViewImpl.this.S.closeWebResourceRequestConnection();
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }

        @Override // com.beizi.ad.internal.c
        public void c() {
            this.f6826b.post(new Runnable() { // from class: com.beizi.ad.internal.view.AdViewImpl.b.8
                @Override // java.lang.Runnable
                public void run() {
                    AdViewImpl adViewImpl = AdViewImpl.this;
                    if (adViewImpl.j) {
                        if (adViewImpl.r != null) {
                            AdViewImpl.this.r.d();
                        }
                    } else if (adViewImpl.q != null) {
                        AdViewImpl.this.q.d();
                    }
                }
            });
        }

        @Override // com.beizi.ad.internal.c
        public void d() {
            this.f6826b.post(new Runnable() { // from class: com.beizi.ad.internal.view.AdViewImpl.b.10
                @Override // java.lang.Runnable
                public void run() {
                    AdViewImpl adViewImpl = AdViewImpl.this;
                    if (adViewImpl.j || adViewImpl.q == null) {
                        return;
                    }
                    AdViewImpl.this.f6778b.a(a.EnumC0139a.STATE_PREPARE_CHANGE);
                    Log.i("BeiZisAd", "enter BeiZi ad click");
                    AdViewImpl.this.q.e();
                }
            });
        }

        @Override // com.beizi.ad.internal.c
        public void e() {
            this.f6826b.post(new Runnable() { // from class: com.beizi.ad.internal.view.AdViewImpl.b.11
                @Override // java.lang.Runnable
                public void run() {
                    if (AdViewImpl.this.q != null) {
                        AdViewImpl.this.q.f();
                    }
                }
            });
        }

        @Override // com.beizi.ad.internal.c
        public void f() {
            this.f6826b.post(new Runnable() { // from class: com.beizi.ad.internal.view.AdViewImpl.b.2
                @Override // java.lang.Runnable
                public void run() {
                    AdViewImpl adViewImpl = AdViewImpl.this;
                    if (!adViewImpl.j || adViewImpl.r == null) {
                        return;
                    }
                    AdViewImpl.this.r.e();
                }
            });
        }

        @Override // com.beizi.ad.internal.c
        public void a(final com.beizi.ad.internal.f.b bVar) {
            this.f6827c = bVar;
            if (bVar.a().equals(k.BANNER) || bVar.a().equals(k.INTERSTITIAL) || bVar.a().equals(k.SPLASH)) {
                this.f6826b.post(new Runnable() { // from class: com.beizi.ad.internal.view.AdViewImpl.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AdViewImpl.this.setCreativeWidth(bVar.c().getCreativeWidth());
                        AdViewImpl.this.setCreativeHeight(bVar.c().getCreativeHeight());
                        AdViewImpl.this.setAdExtInfo(bVar.e());
                        AdViewImpl.this.setPrice(bVar.f());
                        AdViewImpl.this.setAdId(bVar.g());
                        AdViewImpl.this.setDownloadApp(bVar.i());
                        if (bVar.b()) {
                            try {
                                AdViewImpl.this.a((com.beizi.ad.internal.d.e) bVar.c());
                            } catch (ClassCastException unused) {
                            }
                        } else {
                            AdViewImpl.this.a(bVar.c());
                        }
                        AdViewImpl adViewImpl = AdViewImpl.this;
                        if (adViewImpl.j) {
                            if (adViewImpl.r != null) {
                                AdViewImpl.this.r.c();
                            }
                        } else {
                            if (adViewImpl.q == null || bVar.a().equals(k.SPLASH)) {
                                return;
                            }
                            Log.e("BeiZisAd", "enter BeiZi ad load");
                            if (bVar.a().equals(k.INTERSTITIAL)) {
                                AdViewImpl.this.h();
                            } else {
                                AdViewImpl.this.q.a();
                            }
                            if (bVar.d() != null) {
                                AdViewImpl.this.setLandingPageUrl(bVar.d().m());
                            }
                        }
                    }
                });
            } else {
                a(0);
            }
        }

        @Override // com.beizi.ad.internal.c
        public void a() {
            AdViewImpl.this.E = System.currentTimeMillis();
            this.f6826b.post(new Runnable() { // from class: com.beizi.ad.internal.view.AdViewImpl.b.6
                @Override // java.lang.Runnable
                public void run() {
                    AdViewImpl adViewImpl = AdViewImpl.this;
                    if (adViewImpl.j) {
                        if (adViewImpl.r != null) {
                            AdViewImpl.this.r.b();
                        }
                    } else if (adViewImpl.q != null) {
                        Log.e("BeiZisAd", "enter BeiZi ad show");
                        AdViewImpl.this.q.b();
                    }
                }
            });
        }

        @Override // com.beizi.ad.internal.c
        public void a(final int i) {
            this.f6826b.post(new Runnable() { // from class: com.beizi.ad.internal.view.AdViewImpl.b.7
                @Override // java.lang.Runnable
                public void run() {
                    AdViewImpl adViewImpl = AdViewImpl.this;
                    if (adViewImpl.j) {
                        if (adViewImpl.r != null) {
                            AdViewImpl.this.r.a(i);
                        }
                    } else if (adViewImpl.q != null) {
                        AdViewImpl.this.q.a(i);
                    }
                }
            });
        }

        @Override // com.beizi.ad.internal.c
        public void a(final String str, final String str2) {
            this.f6826b.post(new Runnable() { // from class: com.beizi.ad.internal.view.AdViewImpl.b.12
                @Override // java.lang.Runnable
                public void run() {
                    if (AdViewImpl.this.s != null) {
                        AdViewImpl.this.s.a(str, str2);
                    }
                }
            });
        }

        @Override // com.beizi.ad.internal.c
        public void a(final String str, final int i) {
            this.f6826b.post(new Runnable() { // from class: com.beizi.ad.internal.view.AdViewImpl.b.3
                @Override // java.lang.Runnable
                public void run() {
                    AdViewImpl adViewImpl = AdViewImpl.this;
                    if (!adViewImpl.j || adViewImpl.r == null) {
                        return;
                    }
                    AdViewImpl.this.r.a(new n(str, i));
                }
            });
        }

        @Override // com.beizi.ad.internal.c
        public void a(final long j) {
            this.f6826b.post(new Runnable() { // from class: com.beizi.ad.internal.view.AdViewImpl.b.4
                @Override // java.lang.Runnable
                public void run() {
                    if (AdViewImpl.this.q == null || b.this.f6827c == null || !b.this.f6827c.a().equals(k.SPLASH)) {
                        return;
                    }
                    AdViewImpl.this.q.a(j);
                }
            });
        }

        @Override // com.beizi.ad.internal.c
        public void a(final String str) {
            this.f6826b.post(new Runnable() { // from class: com.beizi.ad.internal.view.AdViewImpl.b.5
                @Override // java.lang.Runnable
                public void run() {
                    if (AdViewImpl.this.q == null || b.this.f6827c == null) {
                        return;
                    }
                    AdViewImpl.this.q.a(str);
                }
            });
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ArrayList<Pair<String, c>> f6848a = new ArrayList<>();
    }

    AdViewImpl(Context context) {
        this(context, (AttributeSet) null, 0);
    }

    public static FrameLayout getMRAIDFullscreenContainer() {
        return U;
    }

    public static f getMRAIDFullscreenImplementation() {
        return V;
    }

    public static AdWebView.b getMRAIDFullscreenListener() {
        return W;
    }

    public static void setMRAIDFullscreenContainer(FrameLayout frameLayout) {
        U = frameLayout;
    }

    public static void setMRAIDFullscreenImplementation(f fVar) {
        V = fVar;
    }

    public static void setMRAIDFullscreenListener(AdWebView.b bVar) {
        W = bVar;
    }

    protected abstract void a(com.beizi.ad.internal.d.e eVar);

    protected abstract void a(com.beizi.ad.internal.view.c cVar);

    public abstract void activityOnDestroy();

    public abstract void activityOnPause();

    public abstract void activityOnResume();

    public void addBannerCloseBtn() {
        u.a(this.B);
        ImageView imageViewA = u.a(getContext());
        this.B = imageViewA;
        imageViewA.setVisibility(0);
        this.B.setEnabled(true);
        this.B.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.ad.internal.view.AdViewImpl.21
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AdViewImpl.this.getAdDispatcher().b();
            }
        });
    }

    public void addCloseButton(int i, int i2, int i3, final View view, final boolean z) {
        final int i4;
        u.a(this.A);
        u.a(this.z);
        CountDownTimer countDownTimer = this.C;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.A = u.a(getContext(), this.leftPadding, this.topPadding, this.rightPadding, this.bottomPadding);
        int i5 = 0;
        if (i3 != -1) {
            this.z = u.a(getContext(), i3, this.leftPadding, this.topPadding, this.rightPadding, this.bottomPadding);
            if (i2 > 0) {
                this.A.setEnabled(false);
                i4 = i3 - i2;
            } else {
                if (i2 == -1) {
                    this.A.setVisibility(8);
                }
                i4 = 0;
            }
            CountDownTimer countDownTimer2 = new CountDownTimer(i3 * 1000, 50L) { // from class: com.beizi.ad.internal.view.AdViewImpl.4
                @Override // android.os.CountDownTimer
                public void onFinish() {
                    Activity activity;
                    AdViewImpl.this.z.setText("0");
                    if (!AdViewImpl.this.e()) {
                        AdViewImpl.this.f6778b.a(true);
                        if (AdViewImpl.this.f6778b.a() && (AdViewImpl.this.f6778b.c() == a.EnumC0139a.UNCHANGE || AdViewImpl.this.f6778b.c() == a.EnumC0139a.STATE_PREPARE_CHANGE)) {
                            AdViewImpl.this.getAdDispatcher().b();
                        }
                        ViewGroup viewGroup = AdViewImpl.this.f6777a;
                        return;
                    }
                    if (!z) {
                        AdViewImpl.this.getAdDispatcher().b();
                        if (!(AdViewImpl.this.a(view) instanceof Activity) || (activity = (Activity) AdViewImpl.this.a(view)) == null || activity.isFinishing()) {
                            return;
                        }
                        activity.finish();
                        return;
                    }
                    View view2 = view;
                    if (view2 instanceof AdWebView) {
                        if (((AdWebView) view2).loadAdBy(1)) {
                            ((com.beizi.ad.internal.activity.b) ((InterstitialAdViewImpl) AdViewImpl.this).getAdImplementation()).g();
                        }
                    } else if ((view2 instanceof AdVideoView) && ((AdVideoView) view2).getAdWebView().loadAdBy(1)) {
                        ((com.beizi.ad.internal.activity.b) ((InterstitialAdViewImpl) AdViewImpl.this).getAdImplementation()).g();
                    }
                }

                @Override // android.os.CountDownTimer
                public void onTick(long j) {
                    int i6 = (int) ((j / 1000) + 1);
                    int i7 = i4;
                    if (i7 > 0 && i6 <= i7) {
                        AdViewImpl.this.A.setEnabled(true);
                    }
                    AdViewImpl.this.z.setText(Integer.toString(i6));
                }
            };
            this.C = countDownTimer2;
            countDownTimer2.start();
        } else {
            if (i2 == -1 || i == -1) {
                if (i != -1) {
                    this.z = u.a(getContext(), i, this.leftPadding, this.topPadding, this.rightPadding, this.bottomPadding);
                    CountDownTimer countDownTimer3 = new CountDownTimer(i * 1000, 50L) { // from class: com.beizi.ad.internal.view.AdViewImpl.6
                        @Override // android.os.CountDownTimer
                        public void onFinish() {
                            AdViewImpl.this.z.setText("0");
                            AdViewImpl.this.z.setVisibility(8);
                        }

                        @Override // android.os.CountDownTimer
                        public void onTick(long j) {
                            AdViewImpl.this.z.setText(Integer.toString((int) ((j / 1000) + 1)));
                        }
                    };
                    this.C = countDownTimer3;
                    countDownTimer3.start();
                    ViewParent parent = e() ? view.getParent() : getParent();
                    if (parent instanceof FrameLayout) {
                        ((FrameLayout) parent).addView(this.z);
                        return;
                    }
                    return;
                }
                return;
            }
            this.z = u.a(getContext(), i, this.leftPadding, this.topPadding, this.rightPadding, this.bottomPadding);
            if (i2 > 0) {
                this.A.setEnabled(false);
                i5 = i - i2;
            }
            final int i6 = i5;
            CountDownTimer countDownTimer4 = new CountDownTimer(i * 1000, 50L) { // from class: com.beizi.ad.internal.view.AdViewImpl.5
                @Override // android.os.CountDownTimer
                public void onFinish() {
                    AdViewImpl.this.z.setText("0");
                    AdViewImpl.this.z.setVisibility(8);
                }

                @Override // android.os.CountDownTimer
                public void onTick(long j) {
                    int i7 = (int) ((j / 1000) + 1);
                    AdViewImpl.this.z.setText(Integer.toString(i7));
                    int i8 = i6;
                    if (i8 <= 0 || i7 > i8) {
                        return;
                    }
                    AdViewImpl.this.A.setEnabled(true);
                }
            };
            this.C = countDownTimer4;
            countDownTimer4.start();
        }
        this.A.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.ad.internal.view.AdViewImpl.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Activity activity;
                if (!AdViewImpl.this.e()) {
                    AdViewImpl.this.getAdDispatcher().b();
                    AdViewImpl.this.C.cancel();
                    ViewGroup viewGroup = AdViewImpl.this.f6777a;
                    return;
                }
                if (!z) {
                    AdViewImpl.this.getAdDispatcher().b();
                    if (!(AdViewImpl.this.a(view) instanceof Activity) || (activity = (Activity) AdViewImpl.this.a(view)) == null || activity.isFinishing()) {
                        return;
                    }
                    activity.onBackPressed();
                    activity.finish();
                    return;
                }
                View view3 = view;
                if (view3 instanceof AdWebView) {
                    if (((AdWebView) view3).loadAdBy(1)) {
                        ((com.beizi.ad.internal.activity.b) ((InterstitialAdViewImpl) AdViewImpl.this).getAdImplementation()).g();
                    }
                } else if ((view3 instanceof AdVideoView) && ((AdVideoView) view3).getAdWebView().loadAdBy(1)) {
                    ((com.beizi.ad.internal.activity.b) ((InterstitialAdViewImpl) AdViewImpl.this).getAdImplementation()).g();
                }
            }
        });
        ViewParent parent2 = e() ? view.getParent() : getParent();
        if (parent2 instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) parent2;
            frameLayout.addView(this.A);
            frameLayout.addView(this.z);
        }
    }

    public void addDownloadTextView(View view) {
        try {
            com.beizi.ad.internal.f.c cVar = this.serverResponse;
            if (cVar != null && view != null) {
                int I = cVar.I();
                if (I == 2 || I == 5) {
                    final String strB = this.serverResponse.B();
                    String strD = this.serverResponse.D();
                    String strC = this.serverResponse.C();
                    String strF = this.serverResponse.F();
                    final String strE = !TextUtils.isEmpty(strF) ? strF : this.serverResponse.E();
                    final String strG = this.serverResponse.G();
                    final String strH = this.serverResponse.H();
                    ViewParent parent = view.getParent();
                    TextView textView = new TextView(getContext());
                    textView.setText(Html.fromHtml("应用名称：" + strB + " | 开发者：" + strD + " | 应用版本：" + strC + " | <u>权限详情</u> | <u>隐私协议</u> | <u>功能介绍</u>"));
                    textView.setTextSize(2, 6.0f);
                    textView.setTextColor(Color.parseColor("#999999"));
                    textView.setShadowLayer(1.0f, 1.0f, 1.0f, Color.parseColor("#333333"));
                    textView.setPadding(10, 10, 10, 10);
                    textView.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.ad.internal.view.AdViewImpl.17
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            try {
                                Intent intent = new Intent(AdViewImpl.this.getContext(), (Class<?>) DownloadAppInfoActivity.class);
                                intent.putExtra("title_content_key", strB);
                                intent.putExtra("privacy_content_key", strG);
                                intent.putExtra("permission_content_key", strE);
                                intent.putExtra("intro_content_key", strH);
                                intent.setFlags(268435456);
                                AdViewImpl.this.getContext().startActivity(intent);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    });
                    int iD = (q.d(getContext()) * 2) / 3;
                    if (parent instanceof FrameLayout) {
                        ((FrameLayout) parent).addView(textView, new FrameLayout.LayoutParams(iD, -2, 83));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addInterstitialCloseButton(int i, int i2, final View view, final boolean z) {
        u.a(this.z);
        if (i2 != -1) {
            this.z = u.a(getContext(), i2);
            final int i3 = i > 0 ? i2 - i : 0;
            CountDownTimer countDownTimer = new CountDownTimer(i2 * 1000, 50L) { // from class: com.beizi.ad.internal.view.AdViewImpl.19
                @Override // android.os.CountDownTimer
                public void onFinish() {
                    Activity activity;
                    AdViewImpl.this.z.setText("0");
                    if (!AdViewImpl.this.e()) {
                        AdViewImpl.this.getAdDispatcher().b();
                        ViewGroup viewGroup = AdViewImpl.this.f6777a;
                        return;
                    }
                    if (!z) {
                        AdViewImpl.this.getAdDispatcher().b();
                        if (!(AdViewImpl.this.a(view) instanceof Activity) || (activity = (Activity) AdViewImpl.this.a(view)) == null || activity.isFinishing()) {
                            return;
                        }
                        activity.finish();
                        return;
                    }
                    View view2 = view;
                    if (view2 instanceof AdWebView) {
                        if (((AdWebView) view2).loadAdBy(1)) {
                            ((com.beizi.ad.internal.activity.b) ((InterstitialAdViewImpl) AdViewImpl.this).getAdImplementation()).g();
                        }
                    } else if ((view2 instanceof AdVideoView) && ((AdVideoView) view2).getAdWebView().loadAdBy(1)) {
                        ((com.beizi.ad.internal.activity.b) ((InterstitialAdViewImpl) AdViewImpl.this).getAdImplementation()).g();
                    }
                }

                @Override // android.os.CountDownTimer
                public void onTick(long j) {
                    AdViewImpl.this.z.setText(Integer.toString((int) ((j / 1000) + 1)));
                }
            };
            this.C = countDownTimer;
            countDownTimer.start();
        } else {
            if (i == -1) {
                return;
            }
            this.z = u.a(getContext(), i);
            CountDownTimer countDownTimer2 = new CountDownTimer(i * 1000, 50L) { // from class: com.beizi.ad.internal.view.AdViewImpl.20
                @Override // android.os.CountDownTimer
                public void onFinish() {
                    AdViewImpl.this.z.setText("");
                    AdViewImpl.this.z.setBackgroundResource(R.mipmap.ad_close);
                    AdViewImpl.this.z.setVisibility(0);
                    AdViewImpl.this.z.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.ad.internal.view.AdViewImpl.20.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            if (AdViewImpl.this.e()) {
                                AnonymousClass20 anonymousClass20 = AnonymousClass20.this;
                                if (z) {
                                    View view3 = view;
                                    if (view3 instanceof AdWebView) {
                                        if (((AdWebView) view3).loadAdBy(1)) {
                                            ((com.beizi.ad.internal.activity.b) ((InterstitialAdViewImpl) AdViewImpl.this).getAdImplementation()).g();
                                            return;
                                        }
                                        return;
                                    } else {
                                        if ((view3 instanceof AdVideoView) && ((AdVideoView) view3).getAdWebView().loadAdBy(1)) {
                                            ((com.beizi.ad.internal.activity.b) ((InterstitialAdViewImpl) AdViewImpl.this).getAdImplementation()).g();
                                            return;
                                        }
                                        return;
                                    }
                                }
                                AdViewImpl.this.getAdDispatcher().b();
                                AnonymousClass20 anonymousClass202 = AnonymousClass20.this;
                                if (AdViewImpl.this.a(view) instanceof Activity) {
                                    AnonymousClass20 anonymousClass203 = AnonymousClass20.this;
                                    Activity activity = (Activity) AdViewImpl.this.a(view);
                                    if (activity == null || activity.isFinishing()) {
                                        return;
                                    }
                                    activity.finish();
                                }
                            }
                        }
                    });
                }

                @Override // android.os.CountDownTimer
                public void onTick(long j) {
                    AdViewImpl.this.z.setText(Integer.toString((int) ((j / 1000) + 1)));
                }
            };
            this.C = countDownTimer2;
            countDownTimer2.start();
        }
        ViewParent parent = e() ? view.getParent() : getParent();
        if (parent instanceof FrameLayout) {
            ((FrameLayout) parent).addView(this.z);
        }
    }

    public void addMuteButton(final AdVideoView adVideoView, boolean z) {
        u.a(this.D);
        AppCompatImageView appCompatImageViewA = u.a(getContext(), z);
        this.D = appCompatImageViewA;
        appCompatImageViewA.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.ad.internal.view.AdViewImpl.18
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AdViewImpl.this.D.setImageResource(adVideoView.toggleMute() ? R.drawable.voice_off : R.drawable.voice_on);
            }
        });
        ViewParent parent = e() ? adVideoView.getParent() : getParent();
        if (parent instanceof FrameLayout) {
            ((FrameLayout) parent).addView(this.D);
        }
    }

    public void addSkipView(int i, View view) {
        u.a(this.A);
        u.a(this.z);
        CountDownTimer countDownTimer = this.C;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        if (i <= 0) {
            i = 5;
        }
        CountDownTimer countDownTimer2 = new CountDownTimer(i * 1000, 50L) { // from class: com.beizi.ad.internal.view.AdViewImpl.2
            @Override // android.os.CountDownTimer
            public void onFinish() {
                AdViewImpl.this.f6778b.a(true);
                if (AdViewImpl.this.f6778b.a() && (AdViewImpl.this.f6778b.c() == a.EnumC0139a.UNCHANGE || AdViewImpl.this.f6778b.c() == a.EnumC0139a.STATE_PREPARE_CHANGE)) {
                    AdViewImpl.this.getAdDispatcher().b();
                }
                ViewGroup viewGroup = AdViewImpl.this.f6777a;
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                AdViewImpl.this.getAdDispatcher().a(j);
            }
        };
        this.C = countDownTimer2;
        countDownTimer2.start();
        view.setVisibility(0);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.ad.internal.view.AdViewImpl.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                AdViewImpl.this.getAdDispatcher().b();
                AdViewImpl.this.C.cancel();
                ViewGroup viewGroup = AdViewImpl.this.f6777a;
            }
        });
    }

    protected abstract void b(Context context, AttributeSet attributeSet);

    public void clearAdRequest() {
        this.i = null;
    }

    public void closeAd() {
        try {
            getAdDispatcher().b();
            this.C.cancel();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void createAdLogo(c.a aVar, c.a aVar2) {
        u.a(this.K);
        u.a(this.L);
        if (!TextUtils.isEmpty(aVar.a())) {
            this.K = u.b(new MutableContextWrapper(getContext()), aVar);
        }
        if (TextUtils.isEmpty(aVar2.a())) {
            return;
        }
        this.L = u.a(new MutableContextWrapper(getContext()), aVar2);
    }

    abstract boolean d();

    public void destroy() {
        com.beizi.ad.internal.view.c cVar = this.f6779c;
        if (cVar != null) {
            cVar.destroy();
            this.f6779c = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.F.onTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    abstract boolean e();

    abstract void f();

    protected void finalize() {
        try {
            super.finalize();
        } catch (Throwable unused) {
        }
        com.beizi.ad.internal.d dVar = this.mAdFetcher;
        if (dVar != null) {
            dVar.a();
        }
    }

    public com.beizi.ad.internal.c getAdDispatcher() {
        return this.v;
    }

    public String getAdId() {
        return this.O;
    }

    public com.beizi.ad.a getAdListener() {
        return this.q;
    }

    public com.beizi.ad.internal.e getAdParameters() {
        return this.h;
    }

    public a.C0131a getAdRequest() {
        return this.i;
    }

    public com.beizi.ad.c getAdSize() {
        return new com.beizi.ad.c(this.n, this.o);
    }

    public String getAdUnitId() {
        return this.h.c();
    }

    public com.beizi.ad.d getAppEventListener() {
        return this.s;
    }

    public String getAuctionStrategyData() {
        com.beizi.ad.internal.f.c cVar = this.serverResponse;
        if (cVar == null) {
            return null;
        }
        return cVar.R();
    }

    c getBrowserStyle() {
        return this.t;
    }

    int getContainerHeight() {
        return this.h.g();
    }

    int getContainerWidth() {
        return this.h.f();
    }

    public int getCreativeHeight() {
        return this.o;
    }

    public int getCreativeWidth() {
        return this.n;
    }

    public String getLandingPageUrl() {
        return this.N;
    }

    public boolean getLoadsInBackground() {
        return this.g;
    }

    public String getMediationAdapterClassName() {
        return null;
    }

    public Handler getMyHandler() {
        return this.u;
    }

    public boolean getOpensNativeBrowser() {
        return this.h.h();
    }

    public String getPrice() {
        return this.M;
    }

    public l getRewaredVideoAdListener() {
        return this.r;
    }

    public Map getSensorData() {
        com.beizi.ad.internal.f.c cVar = this.serverResponse;
        if (cVar == null) {
            return null;
        }
        return cVar.Q();
    }

    public boolean getShowLoadingIndicator() {
        return this.x;
    }

    public ViewGroup getSplashParent() {
        return this.f6777a;
    }

    public boolean isCloseMarketDialog() {
        com.beizi.ad.internal.e eVar = this.h;
        if (eVar != null) {
            return eVar.l();
        }
        return true;
    }

    public boolean isDownloadApp() {
        return this.R;
    }

    public void isLoadToShow(AdWebView adWebView) {
        this.S = adWebView;
        this.T = true;
        if (this.q != null) {
            Log.e("BeiZisAd", "enter BeiZi ad load");
            this.q.a();
        }
    }

    public boolean isLoaded() {
        return this.T;
    }

    public boolean isLoading() {
        return this.y;
    }

    @Override // com.beizi.ad.internal.a
    public boolean isReadyToStart() {
        com.beizi.ad.internal.e eVar;
        return (a() || (eVar = this.h) == null || !eVar.j() || this.i == null) ? false : true;
    }

    public boolean isRewardedVideo() {
        return this.j;
    }

    public boolean loadAd(a.C0131a c0131a) {
        com.beizi.ad.internal.d dVar;
        com.beizi.ad.internal.d dVar2;
        this.i = c0131a;
        if (!isReadyToStart()) {
            com.beizi.ad.a aVar = this.q;
            if (aVar != null) {
                aVar.a(4);
            }
            return false;
        }
        if (getWindowVisibility() == 0 && (dVar2 = this.mAdFetcher) != null) {
            dVar2.a();
            this.mAdFetcher.c();
            this.mAdFetcher.b();
            this.y = true;
            this.loadCount = 1;
            this.clickCount = 0;
            return true;
        }
        if (this.f6777a != null && (dVar = this.mAdFetcher) != null) {
            dVar.a();
            this.mAdFetcher.c();
            this.mAdFetcher.b();
            this.y = true;
            this.loadCount = 1;
            this.clickCount = 0;
        }
        return false;
    }

    public void onCreateLifeCycle() {
    }

    public void onDestoryLifeCycle() {
        com.beizi.ad.internal.d dVar = this.mAdFetcher;
        if (dVar != null) {
            dVar.a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    public void onPauseLifeCycle() {
    }

    public void onRestartLifeCycle() {
    }

    public void onResumeLifeCycle() {
        a aVar = this.f6778b;
        a.EnumC0139a enumC0139a = a.EnumC0139a.FINISHCLOSE;
        aVar.a(enumC0139a);
        if (this.f6778b.c() == enumC0139a) {
            getAdDispatcher().b();
        }
    }

    public void onStartLifeCycle() {
    }

    public void onStopLifeCycle() {
        this.f6778b.a(a.EnumC0139a.STATE_BACKGROUND);
    }

    public void openAdInNativeBrowser(boolean z) {
        setOpensNativeBrowser(z);
    }

    public void pingClick(String str) {
        if (o.a(str)) {
            return;
        }
        new i(str).execute(new Void[0]);
    }

    public void pingConvert(String str) {
        if (o.a(str)) {
            return;
        }
        new i(str).execute(new Void[0]);
    }

    public void sendLossNotificationWithInfo(Map map) {
        com.beizi.ad.internal.f.c cVar = this.serverResponse;
        if (cVar == null || map == null) {
            return;
        }
        cVar.b(map);
    }

    public void sendWinNotificationWithInfo(Map map) {
        com.beizi.ad.internal.f.c cVar = this.serverResponse;
        if (cVar == null || map == null) {
            return;
        }
        cVar.a(map);
    }

    void setAdExtInfo(String str) {
        this.p = str;
    }

    public void setAdId(String str) {
        this.O = str;
    }

    public void setAdListener(com.beizi.ad.a aVar) {
        if (this.j) {
            return;
        }
        this.q = aVar;
    }

    public void setAdUnitId(String str) {
        this.h.b(str);
    }

    public void setAppEventListener(com.beizi.ad.d dVar) {
        this.s = dVar;
    }

    protected void setBrowserStyle(c cVar) {
        this.t = cVar;
    }

    public void setCloseButtonPadding(int i, int i2, int i3, int i4) {
        this.leftPadding = i;
        this.topPadding = i2;
        this.rightPadding = i3;
        this.bottomPadding = i4;
    }

    public void setCloseMarketDialog(boolean z) {
        com.beizi.ad.internal.e eVar = this.h;
        if (eVar != null) {
            eVar.c(z);
        }
    }

    void setCreativeHeight(int i) {
        this.o = i;
    }

    void setCreativeWidth(int i) {
        this.n = i;
    }

    public void setDownloadApp(boolean z) {
        this.R = z;
    }

    public void setLandingPageUrl(String str) {
        this.N = str;
    }

    public void setLoadsInBackground(boolean z) {
        this.g = z;
    }

    public void setOpensNativeBrowser(boolean z) {
        this.h.b(z);
    }

    public void setPrice(String str) {
        this.M = str;
    }

    public void setRewardedVideoAdListener(l lVar) {
        if (this.j) {
            this.r = lVar;
        }
    }

    protected void setShouldResizeParent(boolean z) {
        this.w = z;
    }

    public void setShowLoadingIndicator(boolean z) {
        this.x = z;
    }

    public void showAd() {
        try {
            ViewGroup viewGroup = this.f6777a;
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                this.f6777a.addView(this);
            }
            AdWebView adWebView = this.S;
            com.beizi.ad.internal.f.c cVar = adWebView.ad;
            if (cVar == null || cVar.f6534a != k.SPLASH || this.m == null) {
                int showCloseBtnTime = adWebView.getShowCloseBtnTime();
                int autoCloseTime = this.S.getAutoCloseTime();
                AdWebView adWebView2 = this.S;
                addCloseButton(-1, showCloseBtnTime, autoCloseTime, adWebView2, adWebView2.ad.x() == f.a.ADP_IVIDEO);
            } else {
                addSkipView(adWebView.getAutoCloseTime(), this.m);
            }
            Log.e("BeiZisAd", "enter BeiZi ad show");
            this.S.post(new Runnable() { // from class: com.beizi.ad.internal.view.AdViewImpl.15
                @Override // java.lang.Runnable
                public void run() {
                    AdViewImpl.this.S.ad.a(AdViewImpl.this.S, AdViewImpl.this.h.a());
                    if (AdViewImpl.this.q != null) {
                        AdViewImpl.this.q.b();
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showAdLogo(View view) {
        try {
            u.a(this.K);
            u.a(this.L);
            ViewParent parent = e() ? view.getParent() : this;
            if (parent instanceof FrameLayout) {
                LinearLayout linearLayout = new LinearLayout(getContext());
                linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
                FrameLayout frameLayout = this.L;
                if (frameLayout != null) {
                    linearLayout.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2, 17));
                    this.L.setVisibility(0);
                    this.L.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.ad.internal.view.AdViewImpl.16
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            AdViewImpl.this.g();
                        }
                    });
                }
                FrameLayout frameLayout2 = this.K;
                if (frameLayout2 != null) {
                    linearLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-2, -2, 17));
                    this.K.setVisibility(0);
                }
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.K.getLayoutParams();
                layoutParams.setMargins(5, 0, 0, 0);
                layoutParams.gravity = 17;
                this.K.setLayoutParams(layoutParams);
                ((FrameLayout) parent).addView(linearLayout, new FrameLayout.LayoutParams(-2, -2, 85));
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
                int iA = u.a(getContext(), 12.0f);
                layoutParams2.setMargins(0, 0, iA, iA);
                linearLayout.setLayoutParams(layoutParams2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showBannerCloseBtn(View view) {
        ImageView imageView;
        if (!(view instanceof FrameLayout) || (imageView = this.B) == null) {
            return;
        }
        ((FrameLayout) view).addView(imageView);
    }

    AdViewImpl(Context context, ViewGroup viewGroup, View view) {
        super(context, null, 0);
        this.f6777a = null;
        this.m = null;
        this.p = "";
        this.f6778b = new a();
        this.u = new Handler(Looper.getMainLooper()) { // from class: com.beizi.ad.internal.view.AdViewImpl.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
            }
        };
        this.d = false;
        this.e = false;
        this.f = false;
        this.g = true;
        this.w = false;
        this.x = true;
        this.h = null;
        this.i = null;
        this.y = false;
        this.j = false;
        this.k = false;
        this.T = false;
        this.l = 0;
        this.f6777a = viewGroup;
        this.m = view;
        a(context, (AttributeSet) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        WebView webView = new WebView(new MutableContextWrapper(getContext()));
        x.a(webView);
        String strB = com.beizi.ad.lance.a.b.b("aHR0cDovL3Nka2RvYy5iZWl6aS5iaXovIy96aC1jbi9ndWlkZS9Vc2VQcml2YWN5");
        if (!TextUtils.isEmpty(strB)) {
            webView.loadUrl(strB, j.a());
        }
        a(webView, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        String strL;
        boolean zN;
        String strM;
        try {
            com.beizi.ad.internal.f.c cVar = this.serverResponse;
            if (cVar != null) {
                zN = cVar.N();
                strL = this.serverResponse.L();
                strM = this.serverResponse.M();
            } else {
                strL = null;
                zN = false;
                strM = null;
            }
            if (zN) {
                if (!TextUtils.isEmpty(strM)) {
                    t.a().a(getContext(), strM, new t.a() { // from class: com.beizi.ad.internal.view.AdViewImpl.13
                        @Override // com.beizi.ad.internal.h.t.a
                        public void a(String str) {
                            m.a("BeiZisAd", "onVideoLoaded: 加载成功");
                            if (AdViewImpl.this.q != null) {
                                AdViewImpl.this.T = true;
                                AdViewImpl.this.q.a();
                            }
                        }

                        @Override // com.beizi.ad.internal.h.t.a
                        public void a() {
                            if (AdViewImpl.this.q != null) {
                                AdViewImpl.this.q.a(6);
                            }
                        }
                    });
                    return;
                }
                com.beizi.ad.a aVar = this.q;
                if (aVar != null) {
                    aVar.a(3);
                    return;
                }
                return;
            }
            if (TextUtils.isEmpty(strL)) {
                com.beizi.ad.a aVar2 = this.q;
                if (aVar2 != null) {
                    aVar2.a(3);
                    return;
                }
                return;
            }
            com.beizi.ad.a aVar3 = this.q;
            if (aVar3 != null) {
                this.T = true;
                aVar3.a();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void b() {
        getVisibility();
    }

    void c() {
        getVisibility();
    }

    void a(Context context, AttributeSet attributeSet) {
        setBackgroundColor(0);
        this.v = new b(this.u);
        this.h = new com.beizi.ad.internal.e(context, o.a());
        this.F = new GestureDetector(new GestureDetector.OnGestureListener() { // from class: com.beizi.ad.internal.view.AdViewImpl.12
            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public void onShowPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                AdViewImpl.this.G = motionEvent.getX();
                AdViewImpl.this.H = motionEvent.getY();
                AdViewImpl.this.I = motionEvent.getRawX();
                AdViewImpl.this.J = motionEvent.getRawY();
                AdViewImpl adViewImpl = AdViewImpl.this;
                int i = adViewImpl.clickCount;
                int i2 = adViewImpl.loadCount;
                return true;
            }
        });
        setPadding(0, 0, 0, 0);
        this.mAdFetcher = new com.beizi.ad.internal.d(this);
        if (attributeSet != null) {
            b(context, attributeSet);
        }
        try {
            this.P = (String) com.beizi.ad.internal.h.m.b(this.h.b(), "urlTemplate", com.beizi.ad.lance.a.b.b("aHR0cHM6Ly9hcGkuaHRwLmFkLXNjb3BlLmNvbS5jbi9tYi9zZGsvZXZlbnQvdjE/ZXh0SW5mbz13QkxRZVA4Ym1xNkF1SjVEYVp5YzV4UVFVXzkyT1drU1VkeV82VjRuMlJBM01iZ2VodzZKNjdaZndjRFFDbWozdVR5aENrclQ4bk1Bc1EmcmVxdWVzdFV1aWQ9X19SRVFVRVNUVVVJRF9fJmV2ZW50VHlwZT1fX0VWRU5UVFlQRV9fJmFwcElEPV9fQVBQSURfXyZzcGFjZUlEPV9fU1BBQ0VJRF9fJmNoYW5uZWxJRD1fX0NIQU5ORUxJRF9fJmNoYW5uZWxBcHBJRD1fX0NIQU5ORUxBUFBJRF9fJmNoYW5uZWxTcGFjZUlEPV9fQ0hBTk5FTFNQQUNFSURfXyZ0cz1fX1RTX18maXA9X19JUF9fJm5ldFR5cGU9X19ORVRUWVBFX18mY2Fycmllcj1fX0NBUlJJRVJfXyZlcnJJbmZvPV9fRVJSSU5GT19fJnNka0V4dEluZm89X19TREtFWFRJTkZPX18maW1laT1fX0lNRUlfXyZhbmRyb2lkSUQ9X19BTkRST0lESURfXyZpZGZhPV9fSURGQV9fJmlkZnY9X19JREZWX18mbWFjPV9fTUFDX18mdWlkPV9fVUlEX18mc2RrVmVyc2lvbj1fX1NES1ZFUlNJT05fXyZhcHBWZXJpc29uPV9fQVBQVkVSU0lPTl9f"));
            this.Q = (String) com.beizi.ad.internal.h.m.b(this.h.b(), "eventsList", "[1, 2, 3, 4, 5, 6]");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    boolean a() {
        return this.e;
    }

    protected Context a(View view) {
        if (view.getContext() instanceof MutableContextWrapper) {
            return ((MutableContextWrapper) view.getContext()).getBaseContext();
        }
        return getContext();
    }

    private void a(WebView webView, Context context) {
        Intent intent = new Intent(context, (Class<?>) AdActivity.a());
        intent.setFlags(268435456);
        intent.putExtra("ACTIVITY_TYPE", "BROWSER");
        com.beizi.ad.internal.activity.a.f6404a.add(webView);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            com.beizi.ad.internal.activity.a.f6404a.remove();
        }
    }

    AdViewImpl(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    AdViewImpl(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f6777a = null;
        this.m = null;
        this.p = "";
        this.f6778b = new a();
        this.u = new Handler(Looper.getMainLooper()) { // from class: com.beizi.ad.internal.view.AdViewImpl.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
            }
        };
        this.d = false;
        this.e = false;
        this.f = false;
        this.g = true;
        this.w = false;
        this.x = true;
        this.h = null;
        this.i = null;
        this.y = false;
        this.j = false;
        this.k = false;
        this.T = false;
        this.l = 0;
        a(context, attributeSet);
    }

    protected void a(int i, int i2, f fVar) {
        u.a(this.A);
        this.A = null;
        AdWebView adWebView = fVar.f6917b;
        if (adWebView.f6849a) {
            u.a(adWebView);
            if (fVar.d() != null) {
                fVar.d().addView(fVar.f6917b, 0);
            }
            if (fVar.c() != null) {
                fVar.c().finish();
            }
            if (getMediaType().equals(k.BANNER) && (fVar.f6917b.getContext() instanceof MutableContextWrapper)) {
                ((MutableContextWrapper) fVar.f6917b.getContext()).setBaseContext(getContext());
            }
        }
        U = null;
        V = null;
        W = null;
        a(i, i2);
        this.f = true;
        this.e = false;
    }

    private void a(int i, int i2) {
        this.d = true;
        if (getLayoutParams() != null) {
            if (getLayoutParams().width > 0) {
                getLayoutParams().width = i;
            }
            if (getLayoutParams().height > 0) {
                getLayoutParams().height = i2;
            }
        }
        if (this.w && (getParent() instanceof View)) {
            View view = (View) getParent();
            if (view.getLayoutParams() != null) {
                if (view.getLayoutParams().width > 0) {
                    view.getLayoutParams().width = i;
                }
                if (view.getLayoutParams().height > 0) {
                    view.getLayoutParams().height = i2;
                }
            }
        }
    }

    protected void a(final f fVar, boolean z, AdWebView.b bVar) {
        fVar.a((ViewGroup) fVar.f6917b.getParent());
        FrameLayout frameLayout = new FrameLayout(getContext());
        u.a(fVar.f6917b);
        frameLayout.addView(fVar.f6917b);
        if (this.A == null) {
            AppCompatTextView appCompatTextViewB = u.b(getContext());
            this.A = appCompatTextViewB;
            appCompatTextViewB.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.ad.internal.view.AdViewImpl.8
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    fVar.a();
                }
            });
        }
        frameLayout.addView(this.A);
        U = frameLayout;
        V = fVar;
        W = bVar;
        try {
            Intent intent = new Intent(getContext(), (Class<?>) AdActivity.a());
            intent.putExtra("ACTIVITY_TYPE", "MRAID");
            intent.setFlags(268435456);
            getContext().startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            U = null;
            V = null;
            W = null;
        }
    }

    void a(int i, int i2, boolean z, final f fVar, AdWebView.b bVar) {
        a(i, i2);
        AppCompatTextView appCompatTextViewB = u.b(getContext());
        this.A = appCompatTextViewB;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) appCompatTextViewB.getLayoutParams();
        if (!fVar.f6917b.f6849a && getChildAt(0) != null) {
            layoutParams.rightMargin = (getMeasuredWidth() - getChildAt(0).getMeasuredWidth()) / 2;
        }
        this.A.setLayoutParams(layoutParams);
        this.A.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.ad.internal.view.AdViewImpl.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                fVar.a();
            }
        });
        if (fVar.f6917b.f6849a) {
            a(fVar, z, bVar);
        } else {
            addView(this.A);
        }
        this.e = true;
    }

    void a(int i, int i2, int i3, int i4, f.a aVar, boolean z, final f fVar) {
        a(i, i2);
        u.a(this.A);
        if (this.l <= 0) {
            this.l = (int) (fVar.f6917b.getContext().getResources().getDisplayMetrics().density * 50.0f);
        }
        this.A = new AppCompatTextView(getContext()) { // from class: com.beizi.ad.internal.view.AdViewImpl.10
            @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
            @SuppressLint({"NewApi", "DrawAllocation"})
            public void onLayout(boolean z2, int i5, int i6, int i7, int i8) {
                boolean z3;
                Point point;
                int i9;
                int i10;
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                Point point2 = new Point(0, 0);
                try {
                    activity = fVar.f6917b.getContext() instanceof Activity ? (Activity) fVar.f6917b.getContext() : null;
                    z3 = true;
                } catch (Throwable unused) {
                    z3 = false;
                }
                if (activity != null && z3) {
                    activity.getWindowManager().getDefaultDisplay().getSize(point2);
                }
                int[] iArr2 = new int[2];
                if (AdViewImpl.this.getMediaType().equals(k.INTERSTITIAL)) {
                    InterstitialAdViewImpl.INTERSTITIALADVIEW_TO_USE.measure(0, 0);
                    InterstitialAdViewImpl.INTERSTITIALADVIEW_TO_USE.getLocationOnScreen(iArr2);
                    point = new Point(InterstitialAdViewImpl.INTERSTITIALADVIEW_TO_USE.getMeasuredWidth(), InterstitialAdViewImpl.INTERSTITIALADVIEW_TO_USE.getMeasuredHeight());
                } else {
                    AdViewImpl.this.measure(0, 0);
                    AdViewImpl.this.getLocationOnScreen(iArr2);
                    point = new Point(AdViewImpl.this.getMeasuredWidth(), AdViewImpl.this.getMeasuredHeight());
                }
                int i11 = point.x;
                int i12 = AdViewImpl.this.l;
                int iMin = i11 - i12;
                int iMin2 = point.y - i12;
                if (z3) {
                    iMin = (iArr2[0] + Math.min(point2.x, i11)) - AdViewImpl.this.l;
                    iMin2 = (iArr2[1] + Math.min(point2.y, point.y)) - AdViewImpl.this.l;
                    i9 = iArr2[0];
                    i10 = iArr2[1];
                } else {
                    i9 = 0;
                    i10 = 0;
                }
                int i13 = iArr[0];
                if (i13 + 1 >= i9 && i13 - 1 <= iMin) {
                    int i14 = iArr[1];
                    if (i14 + 1 >= i10 && i14 - 1 <= iMin2) {
                        return;
                    }
                }
                final FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 53);
                layoutParams.setMargins(40, 40, 40, 40);
                post(new Runnable() { // from class: com.beizi.ad.internal.view.AdViewImpl.10.1
                    @Override // java.lang.Runnable
                    public void run() {
                        setLayoutParams(layoutParams);
                    }
                });
                AdViewImpl.this.A.setBackgroundDrawable(getResources().getDrawable(R.drawable.button_close_background));
                AdViewImpl.this.A.setTextColor(ContextCompat.getColorStateList(getContext(), R.color.button_text_selector));
                AdViewImpl.this.A.setTextSize(2, 16.0f);
                AdViewImpl.this.A.setText(R.string.beizi_skip_ad);
            }
        };
        int i5 = this.l;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i5, i5, 17);
        int i6 = this.l;
        int i7 = (i2 / 2) - (i6 / 2);
        int i8 = (i / 2) - (i6 / 2);
        int i9 = AnonymousClass14.f6789a[aVar.ordinal()];
        if (i9 == 1) {
            layoutParams.topMargin = i7;
        } else if (i9 == 2) {
            layoutParams.rightMargin = i8;
            layoutParams.topMargin = i7;
        } else if (i9 == 3) {
            layoutParams.leftMargin = i8;
            layoutParams.topMargin = i7;
        } else if (i9 == 5) {
            layoutParams.bottomMargin = i7;
        } else if (i9 == 6) {
            layoutParams.rightMargin = i8;
            layoutParams.bottomMargin = i7;
        } else if (i9 == 7) {
            layoutParams.leftMargin = i8;
            layoutParams.bottomMargin = i7;
        }
        this.A.setLayoutParams(layoutParams);
        this.A.setBackgroundColor(0);
        this.A.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.ad.internal.view.AdViewImpl.11
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                fVar.a();
            }
        });
        if (fVar.f6917b.getParent() != null) {
            ((ViewGroup) fVar.f6917b.getParent()).addView(this.A);
        }
    }
}
