package r2;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: r2.a$a, reason: collision with other inner class name */
    public static class C0209a extends IOException {
        public C0209a(String str) {
            super(str);
        }

        public C0209a(String str, Throwable th) {
            super(str, th);
        }

        public C0209a(Throwable th) {
            super(th);
        }
    }

    public interface b {
        void a(a aVar, j jVar);

        void b(a aVar, j jVar);

        void e(a aVar, j jVar, j jVar2);
    }

    File a(String str, long j6, long j7);

    void b(File file, long j6);

    void c(j jVar);

    n d(String str);

    j e(String str, long j6, long j7);

    void f(j jVar);

    void g(String str, o oVar);

    j h(String str, long j6, long j7);
}
