package com.efs.sdk.memleaksdk.monitor.internal;

import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class ag extends ae {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8366b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8367c = 0;

    private void e() {
        File[] fileArrListFiles;
        if (this.f8367c > a().getMaxOverThresholdCount() || (fileArrListFiles = new File("/proc/self/task").listFiles()) == null) {
            return;
        }
        g.b("UMonitor.Thread", "over threshold dump thread");
        StringBuilder sb = new StringBuilder();
        int length = fileArrListFiles.length;
        int i = 0;
        while (true) {
            Closeable closeable = null;
            if (i < length) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(fileArrListFiles[i], "comm")));
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            sb.append(line);
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        i.a(bufferedReader);
                    } catch (Throwable unused) {
                        closeable = bufferedReader;
                        i.a(closeable);
                    }
                } catch (Throwable unused2) {
                }
                i++;
            } else {
                sb.setLength(sb.length() - 1);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(e.a(e.d()), false);
                    try {
                        fileOutputStream.write(sb.toString().getBytes());
                        i.a(fileOutputStream);
                        return;
                    } catch (Throwable unused3) {
                        closeable = fileOutputStream;
                        i.a(closeable);
                        return;
                    }
                } catch (Throwable unused4) {
                }
            }
        }
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.ae
    public boolean b() {
        int i = ah.e.f8377a;
        if (i <= a().getThreadThreshold() || i < this.f8366b - 50) {
            c();
        } else {
            int i2 = this.f8367c + 1;
            this.f8367c = i2;
            g.c("UMonitor.Thread", String.format(Locale.US, "match: overThresholdCount: %d, threadCount: %d", Integer.valueOf(i2), Integer.valueOf(i)));
            e();
        }
        this.f8366b = i;
        return this.f8367c > a().getMaxOverThresholdCount();
    }

    public void c() {
        this.f8366b = 0;
        this.f8367c = 0;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.ae
    public String d() {
        return "reason_thread";
    }
}
