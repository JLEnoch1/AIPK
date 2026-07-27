package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class e2 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Comparable f10789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f10790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ h2 f10791c;

    e2(h2 h2Var, Comparable comparable, Object obj) {
        this.f10791c = h2Var;
        this.f10789a = comparable;
        this.f10790b = obj;
    }

    private static final boolean c(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public final Comparable a() {
        return this.f10789a;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f10789a.compareTo(((e2) obj).f10789a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return c(this.f10789a, entry.getKey()) && c(this.f10790b, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f10789a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f10790b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f10789a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f10790b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f10791c.o();
        Object obj2 = this.f10790b;
        this.f10790b = obj;
        return obj2;
    }

    public final String toString() {
        return String.valueOf(this.f10789a) + ContainerUtils.KEY_VALUE_DELIMITER + String.valueOf(this.f10790b);
    }
}
