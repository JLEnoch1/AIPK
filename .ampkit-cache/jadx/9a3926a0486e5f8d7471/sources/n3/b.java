package n3;

import com.google.gson.internal.e;
import java.lang.reflect.AccessibleObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f12464a;

    static {
        f12464a = e.c() < 9 ? new a() : new c();
    }

    public static b a() {
        return f12464a;
    }

    public abstract void b(AccessibleObject accessibleObject);
}
