package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
abstract class k0 extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @CheckForNull
    private transient Set f10682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @CheckForNull
    private transient Collection f10683b;

    k0() {
    }

    abstract Set a();

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.f10682a;
        if (set != null) {
            return set;
        }
        Set setA = a();
        this.f10682a = setA;
        return setA;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.f10683b;
        if (collection != null) {
            return collection;
        }
        j0 j0Var = new j0(this);
        this.f10683b = j0Var;
        return j0Var;
    }
}
