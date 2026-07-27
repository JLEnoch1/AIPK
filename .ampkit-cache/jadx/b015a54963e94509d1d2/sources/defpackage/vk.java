package defpackage;

import defpackage.by2;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
abstract class vk<T extends by2> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue<T> f27140a = o54.f(20);

    vk() {
    }

    abstract T a();

    T b() {
        T tPoll = this.f27140a.poll();
        return tPoll == null ? (T) a() : tPoll;
    }

    public void c(T t) {
        if (this.f27140a.size() < 20) {
            this.f27140a.offer(t);
        }
    }
}
