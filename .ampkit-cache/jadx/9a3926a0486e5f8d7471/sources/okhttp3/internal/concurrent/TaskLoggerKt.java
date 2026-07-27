package okhttp3.internal.concurrent;

import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.u;
import okhttp3.internal.http2.Http2Connection;
import p4.a;

/* JADX INFO: loaded from: classes.dex */
public final class TaskLoggerKt {
    public static final String formatDuration(long j6) {
        StringBuilder sb;
        long j7;
        long j8;
        long j9;
        if (j6 > -999500000) {
            if (j6 > -999500) {
                if (j6 <= 0) {
                    sb = new StringBuilder();
                    j9 = j6 - ((long) 500);
                } else if (j6 < 999500) {
                    sb = new StringBuilder();
                    j9 = j6 + ((long) 500);
                } else if (j6 < 999500000) {
                    sb = new StringBuilder();
                    j8 = j6 + ((long) 500000);
                } else {
                    sb = new StringBuilder();
                    j7 = j6 + ((long) 500000000);
                }
                sb.append(j9 / ((long) 1000));
                sb.append(" µs");
                String string = sb.toString();
                u uVar = u.f11531a;
                String str = String.format("%6s", Arrays.copyOf(new Object[]{string}, 1));
                l.c(str, "format(format, *args)");
                return str;
            }
            sb = new StringBuilder();
            j8 = j6 - ((long) 500000);
            sb.append(j8 / ((long) 1000000));
            sb.append(" ms");
            String string2 = sb.toString();
            u uVar2 = u.f11531a;
            String str2 = String.format("%6s", Arrays.copyOf(new Object[]{string2}, 1));
            l.c(str2, "format(format, *args)");
            return str2;
        }
        sb = new StringBuilder();
        j7 = j6 - ((long) 500000000);
        sb.append(j7 / ((long) Http2Connection.DEGRADED_PONG_TIMEOUT_NS));
        sb.append(" s ");
        String string22 = sb.toString();
        u uVar22 = u.f11531a;
        String str22 = String.format("%6s", Arrays.copyOf(new Object[]{string22}, 1));
        l.c(str22, "format(format, *args)");
        return str22;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void log(Task task, TaskQueue taskQueue, String str) {
        Logger logger = TaskRunner.Companion.getLogger();
        StringBuilder sb = new StringBuilder();
        sb.append(taskQueue.getName$okhttp());
        sb.append(' ');
        u uVar = u.f11531a;
        String str2 = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        l.c(str2, "format(format, *args)");
        sb.append(str2);
        sb.append(": ");
        sb.append(task.getName());
        logger.fine(sb.toString());
    }

    public static final <T> T logElapsed(Task task, TaskQueue taskQueue, a aVar) {
        long jNanoTime;
        l.d(task, "task");
        l.d(taskQueue, "queue");
        l.d(aVar, "block");
        boolean zIsLoggable = TaskRunner.Companion.getLogger().isLoggable(Level.FINE);
        if (zIsLoggable) {
            jNanoTime = taskQueue.getTaskRunner$okhttp().getBackend().nanoTime();
            log(task, taskQueue, "starting");
        } else {
            jNanoTime = -1;
        }
        try {
            T t5 = (T) aVar.invoke();
            k.b(1);
            if (zIsLoggable) {
                log(task, taskQueue, l.i("finished run in ", formatDuration(taskQueue.getTaskRunner$okhttp().getBackend().nanoTime() - jNanoTime)));
            }
            k.a(1);
            return t5;
        } catch (Throwable th) {
            k.b(1);
            if (zIsLoggable) {
                log(task, taskQueue, l.i("failed a run in ", formatDuration(taskQueue.getTaskRunner$okhttp().getBackend().nanoTime() - jNanoTime)));
            }
            k.a(1);
            throw th;
        }
    }

    public static final void taskLog(Task task, TaskQueue taskQueue, a aVar) {
        l.d(task, "task");
        l.d(taskQueue, "queue");
        l.d(aVar, "messageBlock");
        if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
            log(task, taskQueue, (String) aVar.invoke());
        }
    }
}
