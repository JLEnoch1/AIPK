package defpackage;

import freemarker.core.Environment;
import freemarker.template.Template;
import java.rmi.RemoteException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class r90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final r90 f25841a = a();

    private static class b extends r90 {
        private b() {
        }

        @Override // defpackage.r90
        void c(Template template) {
        }

        @Override // defpackage.r90
        boolean e(Environment environment, String str, int i) {
            throw new UnsupportedOperationException();
        }
    }

    private static r90 a() {
        return rd3.c("freemarker.debug.password", null) == null ? new b() : new d93();
    }

    public static void b(Template template) {
        f25841a.c(template);
    }

    public static boolean d(Environment environment, String str, int i) throws RemoteException {
        return f25841a.e(environment, str, i);
    }

    abstract void c(Template template);

    abstract boolean e(Environment environment, String str, int i) throws RemoteException;
}
