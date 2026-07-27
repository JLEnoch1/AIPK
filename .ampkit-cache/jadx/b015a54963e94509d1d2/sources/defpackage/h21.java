package defpackage;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okio.b;

/* JADX INFO: loaded from: classes5.dex */
public class h21 extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f21724a;

    public h21(b bVar) {
        pn1.f(bVar, "delegate");
        this.f21724a = bVar;
    }

    public final b a() {
        return this.f21724a;
    }

    public final h21 b(b bVar) {
        pn1.f(bVar, "delegate");
        this.f21724a = bVar;
        return this;
    }

    @Override // okio.b
    public b clearDeadline() {
        return this.f21724a.clearDeadline();
    }

    @Override // okio.b
    public b clearTimeout() {
        return this.f21724a.clearTimeout();
    }

    @Override // okio.b
    public long deadlineNanoTime() {
        return this.f21724a.deadlineNanoTime();
    }

    @Override // okio.b
    public boolean hasDeadline() {
        return this.f21724a.hasDeadline();
    }

    @Override // okio.b
    public void throwIfReached() throws IOException {
        this.f21724a.throwIfReached();
    }

    @Override // okio.b
    public b timeout(long j, TimeUnit timeUnit) {
        pn1.f(timeUnit, "unit");
        return this.f21724a.timeout(j, timeUnit);
    }

    @Override // okio.b
    public long timeoutNanos() {
        return this.f21724a.timeoutNanos();
    }

    @Override // okio.b
    public b deadlineNanoTime(long j) {
        return this.f21724a.deadlineNanoTime(j);
    }
}
