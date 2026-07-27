package defpackage;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
public interface a50 extends CoroutineContext.a {
    public static final a c0 = a.f1173a;

    public static final class a implements CoroutineContext.b<a50> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f1173a = new a();

        private a() {
        }
    }

    void handleException(CoroutineContext coroutineContext, Throwable th);
}
