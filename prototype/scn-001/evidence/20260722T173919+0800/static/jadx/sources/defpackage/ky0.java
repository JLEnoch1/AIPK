package defpackage;

import android.util.Property;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ky0<T> extends Property<T, Float> {
    public ky0(String str) {
        super(Float.class, str);
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void set(T t, Float f) {
        b(t, f.floatValue());
    }

    public abstract void b(T t, float f);
}
