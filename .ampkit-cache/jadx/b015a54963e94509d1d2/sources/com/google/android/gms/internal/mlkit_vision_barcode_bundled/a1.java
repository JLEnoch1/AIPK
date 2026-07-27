package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.d16;
import defpackage.p26;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class a1 implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map.Entry f10776a;

    public final d16 a() {
        return (d16) this.f10776a.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f10776a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (((d16) this.f10776a.getValue()) == null) {
            return null;
        }
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof p26) {
            return ((d16) this.f10776a.getValue()).c((p26) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }
}
