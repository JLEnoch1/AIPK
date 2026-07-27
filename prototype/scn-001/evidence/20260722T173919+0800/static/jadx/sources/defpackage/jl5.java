package defpackage;

import android.content.Context;
import com.ss.android.socialbase.downloader.downloader.cw;
import com.ss.android.socialbase.downloader.notification.j;
import com.ss.android.socialbase.downloader.r.up;

/* JADX INFO: loaded from: classes5.dex */
public class jl5 extends up {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f23112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f23113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f23114c;
    private String d;
    private String e;
    private String f;
    private j g;

    public jl5(Context context, int i, String str, String str2, String str3, String str4) {
        if (context != null) {
            this.f23112a = context.getApplicationContext();
        } else {
            this.f23112a = cw.nd();
        }
        this.f23113b = i;
        this.f23114c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
    }

    @Override // com.ss.android.socialbase.downloader.r.up, com.ss.android.socialbase.downloader.r.cw, com.ss.android.socialbase.downloader.r.a
    public void cw(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (cwVar == null || cwVar.qe()) {
            return;
        }
        super.cw(cwVar);
    }

    @Override // com.ss.android.socialbase.downloader.r.up
    public j j() {
        Context context;
        j jVar = this.g;
        return (jVar != null || (context = this.f23112a) == null) ? jVar : new ja5(context, this.f23113b, this.f23114c, this.d, this.e, this.f);
    }

    @Override // com.ss.android.socialbase.downloader.r.up, com.ss.android.socialbase.downloader.r.cw, com.ss.android.socialbase.downloader.r.a
    public void r(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (cwVar == null || cwVar.qe()) {
            return;
        }
        super.r(cwVar);
    }

    @Override // com.ss.android.socialbase.downloader.r.up, com.ss.android.socialbase.downloader.r.cw, com.ss.android.socialbase.downloader.r.a
    public void up(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (cwVar == null || this.f23112a == null) {
            return;
        }
        if (cwVar.oy() && (!cwVar.qe() || !cwVar.px())) {
            super.up(cwVar);
        }
        if (cwVar.px()) {
            vk5.a(cwVar);
        }
    }

    @Override // com.ss.android.socialbase.downloader.r.up, com.ss.android.socialbase.downloader.r.cw, com.ss.android.socialbase.downloader.r.a
    public void xt(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (cwVar == null || cwVar.qe()) {
            return;
        }
        super.xt(cwVar);
    }

    @Override // com.ss.android.socialbase.downloader.r.up, com.ss.android.socialbase.downloader.r.cw, com.ss.android.socialbase.downloader.r.a
    public void j(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (cwVar == null || cwVar.qe()) {
            return;
        }
        super.j(cwVar);
    }

    @Override // com.ss.android.socialbase.downloader.r.up, com.ss.android.socialbase.downloader.r.cw, com.ss.android.socialbase.downloader.r.a
    public void j(com.ss.android.socialbase.downloader.ae.cw cwVar, com.ss.android.socialbase.downloader.up.j jVar) {
        if (cwVar == null || this.f23112a == null || !cwVar.oy() || cwVar.qe()) {
            return;
        }
        super.j(cwVar, jVar);
    }

    public jl5(j jVar) {
        this.f23112a = cw.nd();
        this.g = jVar;
    }
}
