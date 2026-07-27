package com.efs.sdk.memleaksdk.monitor.internal;

import android.system.Os;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class ab extends ae {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8361b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8362c = 0;

    private int e() {
        File[] fileArrListFiles = new File("/proc/self/fd").listFiles();
        if (fileArrListFiles != null) {
            return fileArrListFiles.length;
        }
        return 0;
    }

    private void f() {
        File[] fileArrListFiles;
        FileOutputStream fileOutputStream;
        if (this.f8362c <= a().getMaxOverThresholdCount() && (fileArrListFiles = new File("/proc/self/fd").listFiles()) != null) {
            g.b("UMonitor.Fd", "over threshold dump fd if need.");
            StringBuilder sb = new StringBuilder();
            for (File file : fileArrListFiles) {
                try {
                    sb.append(Os.readlink(file.getPath()));
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                } catch (Throwable unused) {
                }
            }
            sb.setLength(sb.length() - 1);
            try {
                fileOutputStream = new FileOutputStream(e.a(e.e()), false);
                try {
                    fileOutputStream.write(sb.toString().getBytes());
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                fileOutputStream = null;
            }
            i.a(fileOutputStream);
        }
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.ae
    public boolean b() {
        int iE = e();
        if (iE <= a().getFdThreshold() || iE < this.f8361b - 50) {
            c();
        } else {
            int i = this.f8362c + 1;
            this.f8362c = i;
            g.c("UMonitor.Fd", String.format(Locale.US, "match: overThresholdCount: %d, fdCount: %d", Integer.valueOf(i), Integer.valueOf(iE)));
            f();
        }
        this.f8361b = iE;
        return this.f8362c >= a().getMaxOverThresholdCount();
    }

    public void c() {
        this.f8361b = 0;
        this.f8362c = 0;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.ae
    public String d() {
        return "reason_fd";
    }
}
