package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class ro2<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<T> f25966a;

    private ro2(Class<T> cls) {
        this.f25966a = cls;
    }

    public static <T> ro2<T> a(Class<T> cls) {
        return new ro2<>(cls);
    }

    public T b() throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        return this.f25966a.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
    }
}
