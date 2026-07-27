package io.sentry.android.replay;

import android.annotation.SuppressLint;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.Window;
import defpackage.c31;
import defpackage.pn1;
import defpackage.ut1;
import java.lang.reflect.Field;
import kotlin.LazyThreadSafetyMode;
import kotlin.b;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"PrivateApi"})
public final class WindowSpy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WindowSpy f22556a = new WindowSpy();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ut1 f22557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ut1 f22558c;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        f22557b = b.b(lazyThreadSafetyMode, new c31<Class<?>>() { // from class: io.sentry.android.replay.WindowSpy$decorViewClass$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final Class<?> invoke() {
                try {
                    return Class.forName("com.android.internal.policy.DecorView");
                } catch (Throwable th) {
                    Log.d("WindowSpy", "Unexpected exception loading DecorView on API " + Build.VERSION.SDK_INT, th);
                    return null;
                }
            }
        });
        f22558c = b.b(lazyThreadSafetyMode, new c31<Field>() { // from class: io.sentry.android.replay.WindowSpy$windowField$2
            @Override // defpackage.c31
            public final Field invoke() {
                Class clsB = WindowSpy.f22556a.b();
                if (clsB == null) {
                    return null;
                }
                try {
                    Field declaredField = clsB.getDeclaredField("mWindow");
                    declaredField.setAccessible(true);
                    return declaredField;
                } catch (NoSuchFieldException e) {
                    Log.d("WindowSpy", "Unexpected exception retrieving " + clsB + "#mWindow on API " + Build.VERSION.SDK_INT, e);
                    return null;
                }
            }
        });
    }

    private WindowSpy() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Class<?> b() {
        return (Class) f22557b.getValue();
    }

    private final Field c() {
        return (Field) f22558c.getValue();
    }

    public final Window d(View view) throws IllegalAccessException {
        Field fieldC;
        pn1.f(view, "maybeDecorView");
        Class<?> clsB = b();
        if (clsB == null || !clsB.isInstance(view) || (fieldC = f22556a.c()) == null) {
            return null;
        }
        Object obj = fieldC.get(view);
        pn1.d(obj, "null cannot be cast to non-null type android.view.Window");
        return (Window) obj;
    }
}
