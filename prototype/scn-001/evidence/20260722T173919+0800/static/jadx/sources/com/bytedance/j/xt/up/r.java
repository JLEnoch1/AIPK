package com.bytedance.j.xt.up;

import android.os.Build;
import com.bytedance.sdk.component.utils.vl;
import com.netease.nimlib.sdk.SDKOptions;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class r {

    private static class j extends com.bytedance.sdk.component.oq.r.cw {
        private InputStream j;
        private List<String> xt;

        j(InputStream inputStream, List<String> list) {
            super("LogcatDump$LogDumperThread");
            this.j = inputStream;
            this.xt = list;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.j));
            int length = 32768;
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        if (!line.startsWith("---------")) {
                            length -= line.getBytes("UTF-8").length;
                            if (length < 0) {
                                break;
                            } else {
                                this.xt.add(line);
                            }
                        }
                    } else {
                        break;
                    }
                } catch (IOException unused) {
                    return;
                } finally {
                    com.bytedance.j.xt.tl.m.j(bufferedReader);
                }
            }
        }
    }

    private static class xt extends com.bytedance.sdk.component.oq.r.cw {
        private Process j;
        private long xt;

        public xt(Process process, long j) {
            super("LogcatDump$TimerThread");
            this.j = process;
            this.xt = j;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                Thread.sleep(this.xt);
            } catch (InterruptedException e) {
                vl.j(e);
            }
            Process process = this.j;
            if (process != null) {
                process.destroy();
            }
        }
    }

    public static List<String> j(int i, int i2) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        String[] strArr = {"logcat", "-t", String.valueOf(i), j(i2)};
        Process processExec = null;
        try {
            processExec = Runtime.getRuntime().exec(strArr);
            new j(processExec.getInputStream(), copyOnWriteArrayList).start();
            new j(processExec.getErrorStream(), copyOnWriteArrayList).start();
            new xt(processExec, SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL).start();
            if (Build.VERSION.SDK_INT >= 26) {
                processExec.waitFor(SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL, TimeUnit.MILLISECONDS);
            } else {
                processExec.waitFor();
            }
        } catch (Throwable th) {
            try {
                vl.j(th);
                if (processExec != null) {
                }
                return copyOnWriteArrayList;
            } catch (Throwable th2) {
                if (processExec != null) {
                    processExec.destroy();
                }
                throw th2;
            }
        }
        processExec.destroy();
        return copyOnWriteArrayList;
    }

    private static String j(int i) {
        return (i < 0 || i >= 6) ? "*:V" : new String[]{"*:V", "*:D", "*:I", "*:W", "*:E", "*:F"}[i];
    }
}
