package defpackage;

import android.os.Handler;
import androidx.annotation.Nullable;
import defpackage.xj;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public interface xj {

    public interface a {

        /* JADX INFO: renamed from: xj$a$a, reason: collision with other inner class name */
        public static final class C0726a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CopyOnWriteArrayList<C0727a> f27774a = new CopyOnWriteArrayList<>();

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: xj$a$a$a, reason: collision with other inner class name */
            static final class C0727a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final Handler f27775a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final a f27776b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private boolean f27777c;

                public C0727a(Handler handler, a aVar) {
                    this.f27775a = handler;
                    this.f27776b = aVar;
                }

                public void d() {
                    this.f27777c = true;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void d(C0727a c0727a, int i, long j, long j2) {
                c0727a.f27776b.t(i, j, j2);
            }

            public void b(Handler handler, a aVar) {
                mf.e(handler);
                mf.e(aVar);
                e(aVar);
                this.f27774a.add(new C0727a(handler, aVar));
            }

            public void c(final int i, final long j, final long j2) {
                for (final C0727a c0727a : this.f27774a) {
                    if (!c0727a.f27777c) {
                        c0727a.f27775a.post(new Runnable() { // from class: wj
                            @Override // java.lang.Runnable
                            public final void run() {
                                xj.a.C0726a.d(c0727a, i, j, j2);
                            }
                        });
                    }
                }
            }

            public void e(a aVar) {
                for (C0727a c0727a : this.f27774a) {
                    if (c0727a.f27776b == aVar) {
                        c0727a.d();
                        this.f27774a.remove(c0727a);
                    }
                }
            }
        }

        void t(int i, long j, long j2);
    }

    long b();

    @Nullable
    xz3 c();

    long d();

    void h(Handler handler, a aVar);

    void i(a aVar);
}
