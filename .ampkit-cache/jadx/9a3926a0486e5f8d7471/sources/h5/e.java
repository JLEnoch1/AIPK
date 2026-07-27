package h5;

import a5.a;
import g5.a;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g5.a f10988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f10989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ExecutorService f10990c;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f10991a;

        a(Object obj) {
            this.f10991a = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                e eVar = e.this;
                eVar.i(this.f10991a, eVar.f10988a);
            } catch (a5.a unused) {
            } catch (Throwable th) {
                e.this.f10990c.shutdown();
                throw th;
            }
            e.this.f10990c.shutdown();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g5.a f10993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f10994b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ExecutorService f10995c;

        public b(ExecutorService executorService, boolean z5, g5.a aVar) {
            this.f10995c = executorService;
            this.f10994b = z5;
            this.f10993a = aVar;
        }
    }

    public e(b bVar) {
        this.f10988a = bVar.f10993a;
        this.f10989b = bVar.f10994b;
        this.f10990c = bVar.f10995c;
    }

    private void h() {
        this.f10988a.c();
        this.f10988a.j(a.b.BUSY);
        this.f10988a.g(g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(Object obj, g5.a aVar) throws a5.a {
        try {
            f(obj, aVar);
            aVar.a();
        } catch (a5.a e6) {
            aVar.b(e6);
            throw e6;
        } catch (Exception e7) {
            aVar.b(e7);
            throw new a5.a(e7);
        }
    }

    protected abstract long d(Object obj);

    public void e(Object obj) throws a5.a {
        if (this.f10989b && a.b.BUSY.equals(this.f10988a.d())) {
            throw new a5.a("invalid operation - Zip4j is in busy state");
        }
        h();
        if (!this.f10989b) {
            i(obj, this.f10988a);
            return;
        }
        this.f10988a.k(d(obj));
        this.f10990c.execute(new a(obj));
    }

    protected abstract void f(Object obj, g5.a aVar);

    protected abstract a.c g();

    protected void j() throws a5.a {
        if (this.f10988a.e()) {
            this.f10988a.i(a.EnumC0170a.CANCELLED);
            this.f10988a.j(a.b.READY);
            throw new a5.a("Task cancelled", a.EnumC0003a.TASK_CANCELLED_EXCEPTION);
        }
    }
}
