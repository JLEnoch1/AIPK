package com.beizi.ad.internal.splash;

import android.os.CountDownTimer;
import android.text.TextUtils;
import android.util.Log;
import com.beizi.ad.internal.e;
import com.beizi.ad.internal.f.c;
import com.beizi.ad.internal.k;
import com.beizi.ad.m;

/* JADX INFO: loaded from: classes2.dex */
public class c extends com.beizi.ad.internal.f.a implements com.beizi.ad.internal.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.beizi.ad.internal.f.c f6749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private m f6750b;
    private a d;
    private e e;
    private String f;
    private String g;
    private boolean h;
    private boolean i;
    private String j;
    private k k;
    private CountDownTimer l;
    private int m;
    private com.beizi.ad.internal.a.b n;
    private boolean o;
    private boolean p;
    private boolean q;

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        CountDownTimer countDownTimer = this.l;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.l = null;
        }
    }

    @Override // com.beizi.ad.internal.a
    public k getMediaType() {
        return this.e.i();
    }

    @Override // com.beizi.ad.internal.a
    public boolean isReadyToStart() {
        return this.f6750b != null && this.e.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d() {
        com.beizi.ad.internal.f.c cVarA;
        if (this.m <= 0 || this.o) {
            return false;
        }
        com.beizi.ad.internal.a.b bVarB = com.beizi.ad.internal.a.a.a().b(a());
        this.n = bVarB;
        if (bVarB == null || (cVarA = com.beizi.ad.internal.a.a.a().a(this.n, this.k)) == null) {
            return false;
        }
        if (this.o) {
            com.beizi.ad.internal.a.a.a().a(this.n, 1, this.m);
            return false;
        }
        a(false, null, cVarA);
        return true;
    }

    public void b(String str) {
        this.g = str;
    }

    public com.beizi.ad.internal.c c() {
        return this.d;
    }

    private void c(com.beizi.ad.internal.f.c cVar) {
        a(cVar.e());
        b(cVar.f());
        a(cVar.P());
        SplashUnifiedAdResponse splashUnifiedAdResponse = new SplashUnifiedAdResponse();
        splashUnifiedAdResponse.setImageUrl(cVar.U());
        c.a aVarA = cVar.A();
        if (aVarA != null) {
            splashUnifiedAdResponse.setIconUrl(aVarA.a());
        }
        c.a aVarZ = cVar.z();
        if (aVarZ != null) {
            splashUnifiedAdResponse.setTextUrl(aVarZ.a());
        }
        splashUnifiedAdResponse.setPrice(cVar.e());
        if (cVar.P()) {
            splashUnifiedAdResponse.setElements("应用名称：" + cVar.B() + " | 开发者：" + cVar.D() + " | 应用版本：" + cVar.C() + " | 权限详情 | 隐私协议 | 功能介绍");
        }
        splashUnifiedAdResponse.setDownloadApp(cVar.P());
        if (this.f6750b != null) {
            Log.e("BeiZisAd", "enter BeiZi ad load");
            this.f6750b.a(splashUnifiedAdResponse);
        }
    }

    e b() {
        return this.e;
    }

    public String a() {
        return this.e.c();
    }

    public void a(String str) {
        this.f = str;
    }

    public void a(boolean z) {
        this.h = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(boolean z, String str, com.beizi.ad.internal.f.c cVar) {
        if (this.q) {
            if (z) {
                a(cVar, str);
            } else if (this.o) {
                com.beizi.ad.internal.a.a.a().a(this.n, 1, this.m);
            }
            return;
        }
        this.q = true;
        this.f6749a = cVar;
        if (z) {
            this.o = true;
        } else {
            this.p = true;
            this.e.a(this.n.d());
            this.f6749a.c(true);
        }
        c(cVar);
    }

    private class a implements com.beizi.ad.internal.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f6751a;

        @Override // com.beizi.ad.internal.c
        public void a() {
        }

        @Override // com.beizi.ad.internal.c
        public void a(long j) {
        }

        @Override // com.beizi.ad.internal.c
        public void a(com.beizi.ad.internal.f.b bVar) {
            try {
                this.f6751a.e();
                if (this.f6751a.p) {
                    this.f6751a.a(bVar.j(), bVar.k());
                } else if (bVar.j() != null) {
                    this.f6751a.a(true, bVar.k(), bVar.j());
                } else {
                    if (this.f6751a.d()) {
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
            this.f6751a.i = false;
            if (this.f6751a.p) {
                return;
            }
            this.f6751a.e();
            if (this.f6751a.d() || this.f6751a.f6750b == null) {
                return;
            }
            this.f6751a.f6750b.a(i);
        }
    }

    public void a(com.beizi.ad.internal.f.c cVar, String str) {
        if (cVar == null || !cVar.h() || TextUtils.isEmpty(str)) {
            return;
        }
        com.beizi.ad.internal.a.a.a().a(cVar, str, this.j, a(), this.k);
    }
}
