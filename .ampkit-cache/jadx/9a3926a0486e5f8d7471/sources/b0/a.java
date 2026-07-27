package b0;

import android.graphics.Typeface;
import android.os.Handler;
import b0.e;
import b0.f;

/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f.c f2971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f2972b;

    /* JADX INFO: renamed from: b0.a$a, reason: collision with other inner class name */
    class RunnableC0028a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f.c f2973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f2974b;

        RunnableC0028a(f.c cVar, Typeface typeface) {
            this.f2973a = cVar;
            this.f2974b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2973a.b(this.f2974b);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f.c f2976a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2977b;

        b(f.c cVar, int i6) {
            this.f2976a = cVar;
            this.f2977b = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2976a.a(this.f2977b);
        }
    }

    a(f.c cVar, Handler handler) {
        this.f2971a = cVar;
        this.f2972b = handler;
    }

    private void a(int i6) {
        this.f2972b.post(new b(this.f2971a, i6));
    }

    private void c(Typeface typeface) {
        this.f2972b.post(new RunnableC0028a(this.f2971a, typeface));
    }

    void b(e.C0029e c0029e) {
        if (c0029e.a()) {
            c(c0029e.f3000a);
        } else {
            a(c0029e.f3001b);
        }
    }
}
