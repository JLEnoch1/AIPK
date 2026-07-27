package com.alibaba.sdk.android.push.util;

import com.alibaba.sdk.android.ams.common.logger.AmsLogger;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AmsLogger f3607c = AmsLogger.getLogger("MPS:SyncTool");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Lock f3608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Condition f3609b;

    public c() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f3608a = reentrantLock;
        this.f3609b = reentrantLock.newCondition();
    }

    public void a() {
        this.f3608a.lock();
        try {
            this.f3609b.signal();
        } finally {
            this.f3608a.unlock();
        }
    }

    public void a(int i) {
        this.f3608a.lock();
        try {
            try {
                this.f3609b.await(i, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                f3607c.e("await error:", e);
            }
        } finally {
            this.f3608a.unlock();
        }
    }
}
