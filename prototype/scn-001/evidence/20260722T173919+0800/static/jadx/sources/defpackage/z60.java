package defpackage;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import defpackage.s04;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
final class z60 extends s04 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Provider<Executor> f28628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Provider<Context> f28629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Provider f28630c;
    private Provider d;
    private Provider e;
    private Provider<db3> f;
    private Provider<SchedulerConfig> g;
    private Provider<qg4> h;
    private Provider<jg0> i;
    private Provider<i44> j;
    private Provider<ng4> k;
    private Provider<r04> l;

    private static final class b implements s04.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f28631a;

        private b() {
        }

        @Override // s04.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(Context context) {
            this.f28631a = (Context) lz2.b(context);
            return this;
        }

        @Override // s04.a
        public s04 build() {
            lz2.a(this.f28631a, Context.class);
            return new z60(this.f28631a);
        }
    }

    private void A(Context context) {
        this.f28628a = nk0.a(wq0.a());
        uu0 uu0VarA = ul1.a(context);
        this.f28629b = uu0VarA;
        r50 r50VarA = r50.a(uu0VarA, ox3.a(), px3.a());
        this.f28630c = r50VarA;
        this.d = nk0.a(ca2.a(this.f28629b, r50VarA));
        this.e = wc3.a(this.f28629b, cq0.a(), dq0.a());
        this.f = nk0.a(eb3.a(ox3.a(), px3.a(), eq0.a(), this.e));
        oc3 oc3VarB = oc3.b(ox3.a());
        this.g = oc3VarB;
        qc3 qc3VarA = qc3.a(this.f28629b, this.f, oc3VarB, px3.a());
        this.h = qc3VarA;
        Provider<Executor> provider = this.f28628a;
        Provider provider2 = this.d;
        Provider<db3> provider3 = this.f;
        this.i = kg0.a(provider, provider2, qc3VarA, provider3, provider3);
        Provider<Context> provider4 = this.f28629b;
        Provider provider5 = this.d;
        Provider<db3> provider6 = this.f;
        this.j = j44.a(provider4, provider5, provider6, this.h, this.f28628a, provider6, ox3.a());
        Provider<Executor> provider7 = this.f28628a;
        Provider<db3> provider8 = this.f;
        this.k = og4.a(provider7, provider8, this.h, provider8);
        this.l = nk0.a(t04.a(ox3.a(), px3.a(), this.i, this.j, this.k));
    }

    public static s04.a w() {
        return new b();
    }

    @Override // defpackage.s04
    zp0 h() {
        return this.f.get();
    }

    @Override // defpackage.s04
    r04 q() {
        return this.l.get();
    }

    private z60(Context context) {
        A(context);
    }
}
