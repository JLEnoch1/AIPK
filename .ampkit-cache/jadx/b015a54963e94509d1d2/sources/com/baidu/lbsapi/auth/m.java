package com.baidu.lbsapi.auth;

import java.util.Hashtable;

/* JADX INFO: loaded from: classes.dex */
class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f3839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f3840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f3841c;
    final /* synthetic */ String d;
    final /* synthetic */ Hashtable e;
    final /* synthetic */ LBSAuthManager f;

    m(LBSAuthManager lBSAuthManager, int i, boolean z, String str, String str2, Hashtable hashtable) {
        this.f = lBSAuthManager;
        this.f3839a = i;
        this.f3840b = z;
        this.f3841c = str;
        this.d = str2;
        this.e = hashtable;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.a("status = " + this.f3839a + "; forced = " + this.f3840b + "checkAK = " + this.f.b(this.f3841c));
        int i = this.f3839a;
        if (i != 601 && !this.f3840b && i != -1 && !this.f.b(this.f3841c)) {
            if (602 == this.f3839a) {
                b.a("authenticate wait ");
                if (LBSAuthManager.h != null) {
                    LBSAuthManager.h.b();
                }
            } else {
                b.a("authenticate else");
            }
            this.f.a((String) null, this.f3841c);
            return;
        }
        b.a("authenticate sendAuthRequest");
        String[] strArrB = d.b(LBSAuthManager.f3815a);
        if (strArrB == null || strArrB.length <= 1) {
            this.f.a(this.f3840b, this.d, this.e, this.f3841c, LBSAuthManager.f3816b, LBSAuthManager.f3817c, LBSAuthManager.d, LBSAuthManager.e);
            return;
        }
        b.a("authStrings.length:" + strArrB.length);
        b.a("more sha1 auth");
        this.f.a(this.f3840b, this.d, this.e, strArrB, this.f3841c, LBSAuthManager.f3816b, LBSAuthManager.f3817c, LBSAuthManager.d, LBSAuthManager.e);
    }
}
