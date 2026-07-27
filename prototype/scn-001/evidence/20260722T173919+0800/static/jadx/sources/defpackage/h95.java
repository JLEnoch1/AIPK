package defpackage;

import androidx.annotation.NonNull;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import com.ss.android.socialbase.downloader.ae.cw;

/* JADX INFO: loaded from: classes5.dex */
public class h95 implements df5 {

    class a implements s95 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ee5 f21784a;

        a(ee5 ee5Var) {
            this.f21784a = ee5Var;
        }

        @Override // defpackage.s95
        public void j() {
            this.f21784a.j();
        }
    }

    class b implements s95 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ cw f21786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s95 f21787b;

        b(cw cwVar, s95 s95Var) {
            this.f21786a = cwVar;
            this.f21787b = s95Var;
        }

        @Override // defpackage.s95
        public void j() {
            h95.this.d(this.f21786a, this.f21787b);
        }
    }

    class c implements s95 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s95 f21789a;

        c(s95 s95Var) {
            this.f21789a = s95Var;
        }

        @Override // defpackage.s95
        public void j() {
            this.f21789a.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(cw cwVar, @NonNull s95 s95Var) {
        ml5 ml5VarG = lc5.e().g(cwVar);
        boolean zF = ic5.f(ml5VarG);
        boolean zM = ic5.m(ml5VarG);
        if (zF && zM) {
            vy4.a(ml5VarG, new c(s95Var));
        } else {
            s95Var.j();
        }
    }

    @Override // defpackage.df5
    public void a(cw cwVar, ee5 ee5Var) {
        b(cwVar, new a(ee5Var));
    }

    public void b(cw cwVar, @NonNull s95 s95Var) {
        ml5 ml5VarG = lc5.e().g(cwVar);
        if (ml5VarG == null || !u65.a(ml5VarG)) {
            d(cwVar, s95Var);
        } else {
            TTDelegateActivity.j(ml5VarG, new b(cwVar, s95Var));
        }
    }
}
