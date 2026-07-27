package kotlin.jvm.internal;

import defpackage.ms1;
import defpackage.nw1;
import kotlin.KotlinNothingValueException;

/* JADX INFO: loaded from: classes5.dex */
public class LocalVariableReference extends PropertyReference0 {
    @Override // kotlin.jvm.internal.PropertyReference0
    public Object get() {
        nw1.b();
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.internal.CallableReference
    public ms1 getOwner() {
        nw1.b();
        throw new KotlinNothingValueException();
    }
}
