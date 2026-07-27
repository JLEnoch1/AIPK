package kotlinx.coroutines.flow;

import defpackage.e31;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class FlowKt__MigrationKt$onErrorReturn$1 extends Lambda implements e31<Throwable, Boolean> {
    public static final FlowKt__MigrationKt$onErrorReturn$1 INSTANCE = new FlowKt__MigrationKt$onErrorReturn$1();

    FlowKt__MigrationKt$onErrorReturn$1() {
        super(1);
    }

    @Override // defpackage.e31
    public final Boolean invoke(Throwable th) {
        return Boolean.TRUE;
    }
}
