package com.mob.mcl.c;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class c implements Future<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final CountDownLatch f13592a = new CountDownLatch(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<e> f13593b = new AtomicReference<>();

    @Override // java.util.concurrent.Future
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e get() throws ExecutionException, InterruptedException {
        this.f13592a.await();
        return this.f13593b.get();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f13592a.getCount() == 0;
    }

    @Override // java.util.concurrent.Future
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.f13592a.await(j, timeUnit)) {
            return this.f13593b.get();
        }
        throw new TimeoutException("tcp get msg timeout");
    }

    public void a(e eVar) {
        synchronized (this.f13592a) {
            this.f13593b.set(eVar);
            this.f13592a.countDown();
        }
    }
}
