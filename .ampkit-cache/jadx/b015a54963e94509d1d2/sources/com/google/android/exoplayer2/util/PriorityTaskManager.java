package com.google.android.exoplayer2.util;

import defpackage.p54;
import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes3.dex */
public final class PriorityTaskManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f10183a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PriorityQueue<Integer> f10184b = new PriorityQueue<>(10, Collections.reverseOrder());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10185c = Integer.MIN_VALUE;

    public static class PriorityTooLowException extends IOException {
        public PriorityTooLowException(int i, int i2) {
            super("Priority too low [priority=" + i + ", highest=" + i2 + "]");
        }
    }

    public void a(int i) {
        synchronized (this.f10183a) {
            this.f10184b.add(Integer.valueOf(i));
            this.f10185c = Math.max(this.f10185c, i);
        }
    }

    public void b(int i) throws PriorityTooLowException {
        synchronized (this.f10183a) {
            if (this.f10185c != i) {
                throw new PriorityTooLowException(i, this.f10185c);
            }
        }
    }

    public void c(int i) {
        synchronized (this.f10183a) {
            this.f10184b.remove(Integer.valueOf(i));
            this.f10185c = this.f10184b.isEmpty() ? Integer.MIN_VALUE : ((Integer) p54.j(this.f10184b.peek())).intValue();
            this.f10183a.notifyAll();
        }
    }
}
