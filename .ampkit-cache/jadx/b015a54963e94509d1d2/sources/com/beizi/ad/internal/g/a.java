package com.beizi.ad.internal.g;

import android.content.Context;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.util.Log;
import com.beizi.ad.internal.e;
import com.beizi.ad.internal.f.c;
import com.beizi.ad.internal.h.t;
import com.beizi.ad.internal.k;
import com.beizi.ad.j;
import com.beizi.ad.lance.a.m;
import com.beizi.fusion.model.AdSpacesBean;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.beizi.ad.internal.f.a implements com.beizi.ad.internal.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f6563b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f6564a;
    private j d;
    private C0133a e;
    private e f;
    private String g;
    private String h;
    private boolean i;
    private boolean j;
    private AdSpacesBean.BuyerBean k;
    private boolean l;
    private boolean m;
    private String n;
    private Context o;
    private String p;
    private k q;
    private CountDownTimer r;
    private int s;
    private com.beizi.ad.internal.a.b t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;

    private void i() {
        String strL;
        boolean zN;
        String strM;
        try {
            c cVar = this.f6564a;
            if (cVar != null) {
                zN = cVar.N();
                strL = this.f6564a.L();
                strM = this.f6564a.M();
            } else {
                strL = null;
                zN = false;
                strM = null;
            }
            if (zN) {
                if (TextUtils.isEmpty(strM)) {
                    j jVar = this.d;
                    if (jVar != null) {
                        jVar.a(3);
                        return;
                    }
                    return;
                }
                if (this.d != null) {
                    Log.e("BeiZisAd", "enter BeiZi ad load");
                    this.l = true;
                    this.d.a();
                }
                t.a().a(this.o, strM, new t.a() { // from class: com.beizi.ad.internal.g.a.1
                    @Override // com.beizi.ad.internal.h.t.a
                    public void a() {
                    }

                    @Override // com.beizi.ad.internal.h.t.a
                    public void a(String str) {
                        m.a("BeiZisAd", "onVideoLoaded: 加载成功");
                        a.this.n = str;
                        if (a.this.d != null) {
                            a.this.m = true;
                            a.this.d.b();
                        }
                    }
                });
                return;
            }
            if (TextUtils.isEmpty(strL)) {
                j jVar2 = this.d;
                if (jVar2 != null) {
                    jVar2.a(3);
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
    public boolean j() {
        c cVarA;
        if (this.s <= 0 || this.u) {
            return false;
        }
        com.beizi.ad.internal.a.b bVarB = com.beizi.ad.internal.a.a.a().b(c());
        this.t = bVarB;
        if (bVarB == null || (cVarA = com.beizi.ad.internal.a.a.a().a(this.t, this.q)) == null) {
            return false;
        }
        if (this.u) {
            com.beizi.ad.internal.a.a.a().a(this.t, 1, this.s);
            return false;
        }
        a(false, null, cVarA);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        CountDownTimer countDownTimer = this.r;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.r = null;
        }
    }

    public String f() {
        return this.n;
    }

    public com.beizi.ad.internal.c g() {
        return this.e;
    }

    @Override // com.beizi.ad.internal.a
    public k getMediaType() {
        return this.f.i();
    }

    public boolean h() {
        return this.i;
    }

    @Override // com.beizi.ad.internal.a
    public boolean isReadyToStart() {
        return this.d != null && this.f.j();
    }

    public e d() {
        return this.f;
    }

    public boolean e() {
        return this.m;
    }

    public void b() {
        f6563b = null;
    }

    public String c() {
        return this.f.c();
    }

    private void c(c cVar) {
        if (cVar == null) {
            j jVar = this.d;
            if (jVar != null) {
                jVar.a(3);
                return;
            }
            return;
        }
        a(cVar.e());
        b(cVar.f());
        a(cVar.P());
        i();
    }

    public void b(String str) {
        this.h = str;
    }

    public AdSpacesBean.BuyerBean a() {
        return this.k;
    }

    public void a(String str) {
        this.g = str;
    }

    public void a(boolean z) {
        this.i = z;
    }

    /* JADX INFO: renamed from: com.beizi.ad.internal.g.a$a, reason: collision with other inner class name */
    private class C0133a implements com.beizi.ad.internal.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f6566a;

        @Override // com.beizi.ad.internal.c
        public void a(long j) {
        }

        @Override // com.beizi.ad.internal.c
        public void a(com.beizi.ad.internal.f.b bVar) {
            try {
                this.f6566a.k();
                if (this.f6566a.v) {
                    this.f6566a.a(bVar.j(), bVar.k());
                } else if (bVar.j() != null) {
                    this.f6566a.a(true, bVar.k(), bVar.j());
                } else {
                    if (this.f6566a.j()) {
                        return;
                    }
                    a(0);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.beizi.ad.internal.c
        public void a(String str, String str2) {
        }

        @Override // com.beizi.ad.internal.c
        public void b() {
            if (this.f6566a.d != null) {
                this.f6566a.d.d();
            }
        }

        @Override // com.beizi.ad.internal.c
        public void c() {
        }

        @Override // com.beizi.ad.internal.c
        public void d() {
            if (this.f6566a.d != null) {
                this.f6566a.d.e();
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
            if (this.f6566a.v) {
                this.f6566a.w = true;
                com.beizi.ad.internal.a.a.a().a(this.f6566a.t);
            }
            if (this.f6566a.d != null) {
                Log.e("BeiZisAd", "enter BeiZi ad show");
                this.f6566a.d.c();
            }
        }

        @Override // com.beizi.ad.internal.c
        public void a(int i) {
            this.f6566a.j = false;
            if (this.f6566a.v) {
                return;
            }
            this.f6566a.k();
            if (this.f6566a.j() || this.f6566a.d == null) {
                return;
            }
            this.f6566a.d.a(i);
        }

        @Override // com.beizi.ad.internal.c
        public void a(String str, int i) {
            if (this.f6566a.d != null) {
                this.f6566a.d.a((Map<String, Object>) null);
            }
        }

        @Override // com.beizi.ad.internal.c
        public void a(String str) {
            if (this.f6566a.d != null) {
                this.f6566a.d.a(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(boolean z, String str, c cVar) {
        if (this.x) {
            if (z) {
                a(cVar, str);
            } else if (this.u) {
                com.beizi.ad.internal.a.a.a().a(this.t, 1, this.s);
            }
            return;
        }
        this.x = true;
        this.f6564a = cVar;
        if (z) {
            m.c("BeiZisAd", "handleLocalCacheOrServerResponse use server:");
            this.u = true;
        } else {
            this.v = true;
            this.f.a(this.t.d());
            this.f6564a.c(true);
            m.c("BeiZisAd", "handleLocalCacheOrServerResponse use cache mRequestId:" + this.f.a());
        }
        c(cVar);
    }

    public void a(c cVar, String str) {
        if (cVar == null || !cVar.h() || TextUtils.isEmpty(str)) {
            return;
        }
        com.beizi.ad.internal.a.a.a().a(cVar, str, this.p, c(), this.q);
    }
}
