package kotlinx.coroutines.sync;

import defpackage.e31;
import defpackage.k34;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class SemaphoreImpl$onCancellationRelease$1 extends Lambda implements e31<Throwable, k34> {
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SemaphoreImpl$onCancellationRelease$1(c cVar) {
        super(1);
        this.this$0 = cVar;
    }

    @Override // defpackage.e31
    public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
        invoke2(th);
        return k34.f23233a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable th) {
        this.this$0.release();
    }
}
