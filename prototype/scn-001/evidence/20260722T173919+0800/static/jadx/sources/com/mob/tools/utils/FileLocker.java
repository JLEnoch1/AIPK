package com.mob.tools.utils;

import android.os.SystemClock;
import com.mob.commons.v;
import com.mob.tools.MobLog;
import com.mob.tools.proguard.PublicMemberKeeper;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;

/* JADX INFO: loaded from: classes4.dex */
public class FileLocker implements PublicMemberKeeper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FileOutputStream f13985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FileLock f13986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FileChannel f13987c;

    private boolean a(boolean z) throws Throwable {
        if (z) {
            this.f13986b = this.f13987c.lock();
        } else {
            this.f13986b = this.f13987c.tryLock();
        }
        return this.f13986b != null;
    }

    public synchronized boolean lock(boolean z) {
        return lock(z, z ? 1000L : 500L, 16L);
    }

    public synchronized void release() {
        if (this.f13985a == null) {
            return;
        }
        unlock();
        v.a(this.f13987c, this.f13985a);
        this.f13987c = null;
        this.f13985a = null;
    }

    public synchronized void setLockFile(String str) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            this.f13985a = fileOutputStream;
            this.f13987c = fileOutputStream.getChannel();
        } catch (Throwable unused) {
            v.a(this.f13987c, this.f13985a);
        }
    }

    public synchronized void unlock() {
        FileLock fileLock = this.f13986b;
        if (fileLock == null) {
            return;
        }
        try {
            fileLock.release();
        } catch (Throwable unused) {
        }
        this.f13986b = null;
    }

    public synchronized boolean lock(boolean z, long j, long j2) {
        boolean zA;
        if (this.f13985a == null) {
            return false;
        }
        try {
            return a(z);
        } catch (Throwable th) {
            if (j <= 0 || !((th instanceof OverlappingFileLockException) || (th instanceof IOException))) {
                MobLog.getInstance().w(th);
            } else {
                long jElapsedRealtime = SystemClock.elapsedRealtime() + j;
                while (true) {
                    if (j <= 0) {
                        zA = false;
                        break;
                    }
                    try {
                        Thread.sleep(j2);
                    } catch (Throwable unused) {
                    }
                    try {
                        j = jElapsedRealtime - SystemClock.elapsedRealtime();
                        zA = a(z);
                        break;
                    } catch (Throwable th2) {
                        if (!(th2 instanceof OverlappingFileLockException) && !(th2 instanceof IOException)) {
                            MobLog.getInstance().w(th);
                            j = -1;
                        } else if (j <= 0) {
                            MobLog.getInstance().w("OverlappingFileLockException or IOExcept timeout");
                        }
                    }
                }
                if (j > 0) {
                    return zA;
                }
            }
            FileLock fileLock = this.f13986b;
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (Throwable unused2) {
                }
                this.f13986b = null;
            }
            v.a(this.f13987c, this.f13985a);
            return false;
        }
    }

    public synchronized void lock(Runnable runnable, boolean z) {
        if (lock(z) && runnable != null) {
            runnable.run();
        }
    }
}
