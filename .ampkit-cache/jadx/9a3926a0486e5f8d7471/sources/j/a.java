package j;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class a extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile a f11341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Executor f11342d = new ExecutorC0179a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Executor f11343e = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f11344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f11345b;

    /* JADX INFO: renamed from: j.a$a, reason: collision with other inner class name */
    static class ExecutorC0179a implements Executor {
        ExecutorC0179a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a.d().c(runnable);
        }
    }

    static class b implements Executor {
        b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a.d().a(runnable);
        }
    }

    private a() {
        j.b bVar = new j.b();
        this.f11345b = bVar;
        this.f11344a = bVar;
    }

    public static a d() {
        if (f11341c != null) {
            return f11341c;
        }
        synchronized (a.class) {
            if (f11341c == null) {
                f11341c = new a();
            }
        }
        return f11341c;
    }

    @Override // j.c
    public void a(Runnable runnable) {
        this.f11344a.a(runnable);
    }

    @Override // j.c
    public boolean b() {
        return this.f11344a.b();
    }

    @Override // j.c
    public void c(Runnable runnable) {
        this.f11344a.c(runnable);
    }
}
