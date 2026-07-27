package io.sentry.android.replay.capture;

import defpackage.c31;
import defpackage.k34;
import defpackage.t31;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
public final class BaseCaptureStrategy$persistableAtomicNullable$2$setValue$1 extends Lambda implements c31<k34> {
    final /* synthetic */ Object $oldValue;
    final /* synthetic */ t31<String, Object, Object, k34> $onChange;
    final /* synthetic */ String $propertyName;
    final /* synthetic */ Object $value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseCaptureStrategy$persistableAtomicNullable$2$setValue$1(t31<? super String, Object, Object, k34> t31Var, String str, Object obj, Object obj2) {
        super(0);
        this.$onChange = t31Var;
        this.$propertyName = str;
        this.$oldValue = obj;
        this.$value = obj2;
    }

    @Override // defpackage.c31
    public /* bridge */ /* synthetic */ k34 invoke() {
        invoke2();
        return k34.f23233a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.$onChange.invoke(this.$propertyName, this.$oldValue, this.$value);
    }
}
