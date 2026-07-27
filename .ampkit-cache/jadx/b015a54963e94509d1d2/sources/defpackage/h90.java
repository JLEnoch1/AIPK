package defpackage;

import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class h90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CoroutineContext f21776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g50 f21777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f21778c;
    private final List<StackTraceElement> d;
    private final String e;
    private final Thread f;
    private final g50 g;
    private final List<StackTraceElement> h;

    public h90(DebugCoroutineInfoImpl debugCoroutineInfoImpl, CoroutineContext coroutineContext) {
        this.f21776a = coroutineContext;
        debugCoroutineInfoImpl.c();
        this.f21777b = null;
        this.f21778c = debugCoroutineInfoImpl.f23542a;
        this.d = debugCoroutineInfoImpl.d();
        this.e = debugCoroutineInfoImpl.f();
        this.f = debugCoroutineInfoImpl.d;
        this.g = debugCoroutineInfoImpl.e();
        this.h = debugCoroutineInfoImpl.g();
    }

    public final CoroutineContext getContext() {
        return this.f21776a;
    }
}
