package kotlinx.coroutines;

import defpackage.a50;
import defpackage.b50;
import defpackage.k34;
import defpackage.p83;
import defpackage.qq0;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<a50> f23509a = SequencesKt___SequencesKt.x(SequencesKt__SequencesKt.c(ServiceLoader.load(a50.class, a50.class.getClassLoader()).iterator()));

    public static final void a(CoroutineContext coroutineContext, Throwable th) {
        Iterator<a50> it = f23509a.iterator();
        while (it.hasNext()) {
            try {
                it.next().handleException(coroutineContext, th);
            } catch (Throwable th2) {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, b50.b(th, th2));
            }
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        try {
            Result.a aVar = Result.Companion;
            qq0.a(th, new DiagnosticCoroutineContextException(coroutineContext));
            Result.m788constructorimpl(k34.f23233a);
        } catch (Throwable th3) {
            Result.a aVar2 = Result.Companion;
            Result.m788constructorimpl(p83.a(th3));
        }
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }
}
