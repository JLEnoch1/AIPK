package defpackage;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class f00<T> implements z90<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class<? extends T> f20657a;

    public f00(@NonNull Class<? extends T> cls) {
        this.f20657a = cls;
    }

    @Override // defpackage.z90
    public T a() throws IllegalAccessException, InstantiationException {
        return this.f20657a.newInstance();
    }
}
