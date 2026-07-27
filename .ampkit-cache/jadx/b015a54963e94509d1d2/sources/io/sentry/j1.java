package io.sentry;

import defpackage.eh3;
import defpackage.fh3;
import defpackage.gh3;
import defpackage.hh3;
import defpackage.tl2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gh3 f22681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SentryOptions f22682b;

    public j1(gh3 gh3Var, SentryOptions sentryOptions) {
        this.f22681a = (gh3) tl2.c(gh3Var, "The SentryStackTraceFactory is required.");
        this.f22682b = (SentryOptions) tl2.c(sentryOptions, "The SentryOptions is required");
    }

    private hh3 d(boolean z, StackTraceElement[] stackTraceElementArr, Thread thread) {
        hh3 hh3Var = new hh3();
        hh3Var.w(thread.getName());
        hh3Var.x(Integer.valueOf(thread.getPriority()));
        hh3Var.u(Long.valueOf(thread.getId()));
        hh3Var.s(Boolean.valueOf(thread.isDaemon()));
        hh3Var.z(thread.getState().name());
        hh3Var.q(Boolean.valueOf(z));
        List<eh3> listA = this.f22681a.a(stackTraceElementArr, false);
        if (this.f22682b.isAttachStacktrace() && listA != null && !listA.isEmpty()) {
            fh3 fh3Var = new fh3(listA);
            fh3Var.e(Boolean.TRUE);
            hh3Var.y(fh3Var);
        }
        return hh3Var;
    }

    List<hh3> a() {
        HashMap map = new HashMap();
        Thread threadCurrentThread = Thread.currentThread();
        map.put(threadCurrentThread, threadCurrentThread.getStackTrace());
        return c(map, null, false);
    }

    List<hh3> b(List<Long> list, boolean z) {
        return c(Thread.getAllStackTraces(), list, z);
    }

    List<hh3> c(Map<Thread, StackTraceElement[]> map, List<Long> list, boolean z) {
        Thread threadCurrentThread = Thread.currentThread();
        if (map.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!map.containsKey(threadCurrentThread)) {
            map.put(threadCurrentThread, threadCurrentThread.getStackTrace());
        }
        for (Map.Entry<Thread, StackTraceElement[]> entry : map.entrySet()) {
            Thread key = entry.getKey();
            arrayList.add(d((key == threadCurrentThread && !z) || (list != null && list.contains(Long.valueOf(key.getId()))), entry.getValue(), entry.getKey()));
        }
        return arrayList;
    }
}
