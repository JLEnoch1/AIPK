package io.sentry.android.replay.capture;

import defpackage.k34;
import defpackage.t31;
import io.sentry.android.replay.ReplayCache;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
public final class BaseCaptureStrategy$persistableAtomicNullable$1 extends Lambda implements t31 {
    final /* synthetic */ String $propertyName;
    final /* synthetic */ BaseCaptureStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCaptureStrategy$persistableAtomicNullable$1(BaseCaptureStrategy baseCaptureStrategy, String str) {
        super(3);
        this.this$0 = baseCaptureStrategy;
        this.$propertyName = str;
    }

    @Override // defpackage.t31
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((String) obj, obj2, obj3);
        return k34.f23233a;
    }

    public final void invoke(String str, Object obj, Object obj2) {
        ReplayCache replayCacheO = this.this$0.o();
        if (replayCacheO != null) {
            replayCacheO.I(this.$propertyName, String.valueOf(obj2));
        }
    }
}
