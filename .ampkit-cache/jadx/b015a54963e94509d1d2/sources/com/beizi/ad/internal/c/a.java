package com.beizi.ad.internal.c;

import android.content.Context;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.util.Log;
import com.beizi.ad.internal.e;
import com.beizi.ad.internal.f.c;
import com.beizi.ad.internal.h.t;
import com.beizi.ad.internal.k;
import com.beizi.ad.lance.a.m;
import com.beizi.fusion.model.AdSpacesBean;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.beizi.ad.internal.f.a implements com.beizi.ad.internal.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f6443b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f6444a;
    private com.beizi.ad.a d;
    private C0127a e;
    private e f;
    private String g;
    private String h;
    private boolean i;
    private boolean j;
    private AdSpacesBean.BuyerBean k;
    private boolean l;
    private Context m;
    private String n;
    private k o;
    private CountDownTimer p;
    private int q;
    private com.beizi.ad.internal.a.b r;
    private boolean s;
    private boolean t;
    private boolean u;
    private boolean v;

    private void f() {
        String strL;
        boolean zN;
        String strM;
        try {
            c cVar = this.f6444a;
            if (cVar != null) {
                zN = cVar.N();
                strL = this.f6444a.L();
                strM = this.f6444a.M();
            } else {
                strL = null;
                zN = false;
                strM = null;
            }
            if (zN) {
                if (!TextUtils.isEmpty(strM)) {
                    t.a().a(this.m, strM, new t.a() { // from class: com.beizi.ad.internal.c.a.1
                        @Override // com.beizi.ad.internal.h.t.a
                        public void a(String str) {
                            m.a("BeiZisAd", "onVideoLoaded: 加载成功");
                            if (a.this.d != null) {
                                a.this.l = true;
                                Log.e("BeiZisAd", "enter BeiZi ad load");
                                a.this.d.a();
                            }
                        }

                        @Override // com.beizi.ad.internal.h.t.a
                        public void a() {
                            if (a.this.d != null) {
                                a.this.d.a(6);
                            }
                        }
                    });
                    return;
                }
                com.beizi.ad.a aVar = this.d;
                if (aVar != null) {
                    aVar.a(3);
                    return;
                }
                return;
            }
            if (TextUtils.isEmpty(strL)) {
                com.beizi.ad.a aVar2 = this.d;
                if (aVar2 != null) {
                    aVar2.a(3);
                    return;
                }
                return;
            }
            if (this.d != null) {
                this.l = true;
                Log.e("BeiZisAd", "enter BeiZi ad load");
                this.d.a();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g() {
        c cVarA;
        if (this.q <= 0 || this.s) {
            return false;
        }
        com.beizi.ad.internal.a.b bVarB = com.beizi.ad.internal.a.a.a().b(b());
        this.r = bVarB;
        if (bVarB == null || (cVarA = com.beizi.ad.internal.a.a.a().a(this.r, this.o)) == null) {
            return false;
        }
        if (this.s) {
            com.beizi.ad.internal.a.a.a().a(this.r, 1, this.q);
            return false;
        }
        a(false, null, cVarA);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        CountDownTimer countDownTimer = this.p;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.p = null;
        }
    }

    @Override // com.beizi.ad.internal.a
    public k getMediaType() {
        return this.f.i();
    }

    @Override // com.beizi.ad.internal.a
    public boolean isReadyToStart() {
        return this.d != null && this.f.j();
    }

    public com.beizi.ad.internal.c d() {
        return this.e;
    }

    public boolean e() {
        return this.i;
    }

    public String b() {
        return this.f.c();
    }

    public e c() {
        return this.f;
    }

    private void c(c cVar) {
        a(cVar.e());
        b(cVar.f());
        a(cVar.P());
        f();
    }

    public AdSpacesBean.BuyerBean a() {
        return this.k;
    }

    public void b(String str) {
        this.h = str;
    }

    public void a(String str) {
        this.g = str;
    }

    public void a(boolean z) {
        this.i = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(boolean z, String str, c cVar) {
        if (this.v) {
            if (z) {
                a(cVar, str);
            } else if (this.s) {
                com.beizi.ad.internal.a.a.a().a(this.r, 1, this.q);
            }
            return;
        }
        this.v = true;
        this.f6444a = cVar;
        if (z) {
            m.c("BeiZisAd", "handleLocalCacheOrServerResponse use server:");
            this.s = true;
        } else {
            this.t = true;
            this.f.a(this.r.d());
            this.f6444a.c(true);
            m.c("BeiZisAd", "handleLocalCacheOrServerResponse use cache mRequestId:" + this.f.a());
        }
        c(cVar);
    }

    /* JADX INFO: renamed from: com.beizi.ad.internal.c.a$a, reason: collision with other inner class name */
    private class C0127a implements com.beizi.ad.internal.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f6446a;

        @Override // com.beizi.ad.internal.c
        public void a(long j) {
        }

        @Override // com.beizi.ad.internal.c
        public void a(com.beizi.ad.internal.f.b bVar) {
            try {
                this.f6446a.h();
                if (this.f6446a.t) {
                    this.f6446a.a(bVar.j(), bVar.k());
                } else if (bVar.j() != null) {
                    this.f6446a.a(true, bVar.k(), bVar.j());
                } else {
                    if (this.f6446a.g()) {
                        return;
                    }
                    a(0);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.beizi.ad.internal.c
        public void a(String str, int i) {
        }

        @Override // com.beizi.ad.internal.c
        public void a(String str, String str2) {
        }

        @Override // com.beizi.ad.internal.c
        public void b() {
            if (this.f6446a.d != null) {
                this.f6446a.d.c();
            }
        }

        @Override // com.beizi.ad.internal.c
        public void c() {
        }

        @Override // com.beizi.ad.internal.c
        public void d() {
            if (this.f6446a.d != null) {
                this.f6446a.d.e();
            }
        }

        @Override // com.beizi.ad.internal.c
        public void e() {
        }

        @Override // com.beizi.ad.internal.c
        public void f() {
        }

        @Override // com.beizi.ad.internal.c
        public void a() {
            if (this.f6446a.t) {
                this.f6446a.u = true;
                com.beizi.ad.internal.a.a.a().a(this.f6446a.r);
            }
            if (this.f6446a.d != null) {
                Log.e("BeiZisAd", "enter BeiZi ad show");
                this.f6446a.d.b();
            }
        }

        @Override // com.beizi.ad.internal.c
        public void a(int i) {
            this.f6446a.j = false;
            if (this.f6446a.t) {
                return;
            }
            this.f6446a.h();
            if (this.f6446a.g() || this.f6446a.d == null) {
                return;
            }
            this.f6446a.d.a(i);
        }

        @Override // com.beizi.ad.internal.c
        public void a(String str) {
            if (this.f6446a.d != null) {
                this.f6446a.d.a(str);
            }
        }
    }

    public void a(c cVar, String str) {
        if (cVar == null || !cVar.h() || TextUtils.isEmpty(str)) {
            return;
        }
        com.beizi.ad.internal.a.a.a().a(cVar, str, this.n, b(), this.o);
    }
}
