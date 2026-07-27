package q2;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;
import q2.e;

/* JADX INFO: loaded from: classes.dex */
public interface e {

    public interface a {

        /* JADX INFO: renamed from: q2.e$a$a, reason: collision with other inner class name */
        public static final class C0207a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CopyOnWriteArrayList f12974a = new CopyOnWriteArrayList();

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: q2.e$a$a$a, reason: collision with other inner class name */
            static final class C0208a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final Handler f12975a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final a f12976b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private boolean f12977c;

                public C0208a(Handler handler, a aVar) {
                    this.f12975a = handler;
                    this.f12976b = aVar;
                }

                public void d() {
                    this.f12977c = true;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void d(C0208a c0208a, int i6, long j6, long j7) {
                c0208a.f12976b.H(i6, j6, j7);
            }

            public void b(Handler handler, a aVar) {
                com.google.android.exoplayer2.util.a.e(handler);
                com.google.android.exoplayer2.util.a.e(aVar);
                e(aVar);
                this.f12974a.add(new C0208a(handler, aVar));
            }

            public void c(final int i6, final long j6, final long j7) {
                for (final C0208a c0208a : this.f12974a) {
                    if (!c0208a.f12977c) {
                        c0208a.f12975a.post(new Runnable() { // from class: q2.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                e.a.C0207a.d(c0208a, i6, j6, j7);
                            }
                        });
                    }
                }
            }

            public void e(a aVar) {
                for (C0208a c0208a : this.f12974a) {
                    if (c0208a.f12976b == aVar) {
                        c0208a.d();
                        this.f12974a.remove(c0208a);
                    }
                }
            }
        }

        void H(int i6, long j6, long j7);
    }

    void b(a aVar);

    i0 c();

    long e();

    void h(Handler handler, a aVar);
}
