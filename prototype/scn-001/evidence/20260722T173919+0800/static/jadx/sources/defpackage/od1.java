package defpackage;

import io.sentry.hints.EventDropReason;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class od1 {

    @FunctionalInterface
    public interface a<T> {
        void accept(T t);
    }

    @FunctionalInterface
    public interface b {
        void a(Object obj, Class<?> cls);
    }

    @FunctionalInterface
    public interface c<T> {
        void accept(T t);
    }

    public static jd1 e(Object obj) {
        jd1 jd1Var = new jd1();
        t(jd1Var, obj);
        return jd1Var;
    }

    public static EventDropReason f(jd1 jd1Var) {
        return (EventDropReason) jd1Var.d("sentry:eventDropReason", EventDropReason.class);
    }

    public static Object g(jd1 jd1Var) {
        return jd1Var.c("sentry:typeCheckHint");
    }

    public static boolean h(jd1 jd1Var, Class<?> cls) {
        return cls.isInstance(g(jd1Var));
    }

    public static boolean i(jd1 jd1Var) {
        return Boolean.TRUE.equals(jd1Var.d("sentry:isFromHybridSdk", Boolean.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j(Object obj) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(Object obj, Class cls) {
    }

    public static <T> void n(jd1 jd1Var, Class<T> cls, final c<Object> cVar) {
        p(jd1Var, cls, new a() { // from class: ld1
            @Override // od1.a
            public final void accept(Object obj) {
                od1.j(obj);
            }
        }, new b() { // from class: md1
            @Override // od1.b
            public final void a(Object obj, Class cls2) {
                cVar.accept(obj);
            }
        });
    }

    public static <T> void o(jd1 jd1Var, Class<T> cls, a<T> aVar) {
        p(jd1Var, cls, aVar, new b() { // from class: kd1
            @Override // od1.b
            public final void a(Object obj, Class cls2) {
                od1.l(obj, cls2);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void p(jd1 jd1Var, Class<T> cls, a<T> aVar, b bVar) {
        Object objG = g(jd1Var);
        if (!h(jd1Var, cls) || objG == null) {
            bVar.a(objG, cls);
        } else {
            aVar.accept(objG);
        }
    }

    public static <T> void q(jd1 jd1Var, Class<T> cls, final mf1 mf1Var, a<T> aVar) {
        p(jd1Var, cls, aVar, new b() { // from class: nd1
            @Override // od1.b
            public final void a(Object obj, Class cls2) {
                pz1.a(cls2, obj, mf1Var);
            }
        });
    }

    public static void r(jd1 jd1Var, EventDropReason eventDropReason) {
        jd1Var.k("sentry:eventDropReason", eventDropReason);
    }

    public static void s(jd1 jd1Var, String str) {
        if (str.startsWith("sentry.javascript") || str.startsWith("sentry.dart") || str.startsWith("sentry.dotnet")) {
            jd1Var.k("sentry:isFromHybridSdk", Boolean.TRUE);
        }
    }

    public static void t(jd1 jd1Var, Object obj) {
        jd1Var.k("sentry:typeCheckHint", obj);
    }

    public static boolean u(jd1 jd1Var) {
        return !(h(jd1Var, js.class) || h(jd1Var, rj.class)) || h(jd1Var, oe.class);
    }
}
