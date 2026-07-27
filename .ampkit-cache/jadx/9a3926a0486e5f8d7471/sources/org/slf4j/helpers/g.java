package org.slf4j.helpers;

import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class g implements k5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile k5.b f12710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Queue f12711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f12712d;

    public g(String str, Queue queue, boolean z5) {
        this.f12709a = str;
        this.f12711c = queue;
        this.f12712d = z5;
    }

    public String a() {
        return this.f12709a;
    }

    public void b(k5.b bVar) {
        this.f12710b = bVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f12709a.equals(((g) obj).f12709a);
    }

    public int hashCode() {
        return this.f12709a.hashCode();
    }
}
