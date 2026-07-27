package io.sentry;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class n1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<T> f22715a;

    n1(List<T> list) {
        this.f22715a = new ArrayList(list == null ? new ArrayList<>(0) : list);
    }

    public List<T> a() {
        return this.f22715a;
    }
}
