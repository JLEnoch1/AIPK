package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class vw3 {

    public static final class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c31<k34> f27241a;

        a(c31<k34> c31Var) {
            this.f27241a = c31Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.f27241a.invoke();
        }
    }

    public static final Thread a(boolean z, boolean z2, ClassLoader classLoader, String str, int i, c31<k34> c31Var) {
        pn1.f(c31Var, "block");
        a aVar = new a(c31Var);
        if (z2) {
            aVar.setDaemon(true);
        }
        if (i > 0) {
            aVar.setPriority(i);
        }
        if (str != null) {
            aVar.setName(str);
        }
        if (classLoader != null) {
            aVar.setContextClassLoader(classLoader);
        }
        if (z) {
            aVar.start();
        }
        return aVar;
    }
}
