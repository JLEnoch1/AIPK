package defpackage;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public class pk5 {

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ml5 f25265a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ar4 f25266b;

        /* JADX INFO: renamed from: pk5$a$a, reason: collision with other inner class name */
        class C0715a implements oh5 {
            C0715a() {
            }

            @Override // defpackage.oh5
            public void j(boolean z) {
                a.this.f25266b.j(z);
            }
        }

        a(ml5 ml5Var, ar4 ar4Var) {
            this.f25265a = ml5Var;
            this.f25266b = ar4Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u65.a(this.f25265a)) {
                this.f25266b.j(false);
            } else if (ic5.f(this.f25265a)) {
                ic5.e(this.f25265a, new C0715a());
            } else {
                this.f25266b.j(false);
            }
        }
    }

    public void a(@NonNull ml5 ml5Var, @NonNull ar4 ar4Var, int i) {
        mc5.c().e(new a(ml5Var, ar4Var), i);
    }
}
