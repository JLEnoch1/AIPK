package defpackage;

import java.util.List;
import kotlin.KotlinNothingValueException;

/* JADX INFO: loaded from: classes5.dex */
public final class v02 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f26954a = true;

    private static final fb2 a(Throwable th, String str) throws Throwable {
        if (f26954a) {
            return new fb2(th, str);
        }
        if (th != null) {
            throw th;
        }
        d();
        throw new KotlinNothingValueException();
    }

    static /* synthetic */ fb2 b(Throwable th, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return a(th, str);
    }

    public static final boolean c(s02 s02Var) {
        return s02Var.J() instanceof fb2;
    }

    public static final Void d() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    public static final s02 e(t02 t02Var, List<? extends t02> list) {
        try {
            return t02Var.b(list);
        } catch (Throwable th) {
            return a(th, t02Var.a());
        }
    }
}
