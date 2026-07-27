package io.sentry.android.replay;

import android.annotation.SuppressLint;
import android.util.Log;
import android.view.View;
import defpackage.c31;
import defpackage.e31;
import defpackage.pn1;
import defpackage.ut1;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.b;

/* JADX INFO: loaded from: classes5.dex */
public final class WindowManagerSpy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WindowManagerSpy f22549a = new WindowManagerSpy();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ut1 f22550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ut1 f22551c;
    private static final ut1 d;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        f22550b = b.b(lazyThreadSafetyMode, new c31<Class<?>>() { // from class: io.sentry.android.replay.WindowManagerSpy$windowManagerClass$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final Class<?> invoke() {
                try {
                    return Class.forName("android.view.WindowManagerGlobal");
                } catch (Throwable th) {
                    Log.w("WindowManagerSpy", th);
                    return null;
                }
            }
        });
        f22551c = b.b(lazyThreadSafetyMode, new c31<Object>() { // from class: io.sentry.android.replay.WindowManagerSpy$windowManagerInstance$2
            @Override // defpackage.c31
            public final Object invoke() {
                Method method;
                Class clsC = WindowManagerSpy.f22549a.c();
                if (clsC == null || (method = clsC.getMethod("getInstance", new Class[0])) == null) {
                    return null;
                }
                return method.invoke(null, new Object[0]);
            }
        });
        d = b.b(lazyThreadSafetyMode, new c31<Field>() { // from class: io.sentry.android.replay.WindowManagerSpy$mViewsField$2
            @Override // defpackage.c31
            public final Field invoke() throws NoSuchFieldException {
                Class clsC = WindowManagerSpy.f22549a.c();
                if (clsC == null) {
                    return null;
                }
                Field declaredField = clsC.getDeclaredField("mViews");
                declaredField.setAccessible(true);
                return declaredField;
            }
        });
    }

    private WindowManagerSpy() {
    }

    private final Field b() {
        return (Field) d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Class<?> c() {
        return (Class) f22550b.getValue();
    }

    private final Object d() {
        return f22551c.getValue();
    }

    @SuppressLint({"PrivateApi", "ObsoleteSdkInt", "DiscouragedPrivateApi"})
    public final void e(e31<? super ArrayList<View>, ? extends ArrayList<View>> e31Var) {
        Field fieldB;
        pn1.f(e31Var, "swap");
        try {
            Object objD = d();
            if (objD == null || (fieldB = f22549a.b()) == null) {
                return;
            }
            Object obj = fieldB.get(objD);
            pn1.d(obj, "null cannot be cast to non-null type java.util.ArrayList<android.view.View>{ kotlin.collections.TypeAliasesKt.ArrayList<android.view.View> }");
            fieldB.set(objD, e31Var.invoke((ArrayList) obj));
        } catch (Throwable th) {
            Log.w("WindowManagerSpy", th);
        }
    }
}
