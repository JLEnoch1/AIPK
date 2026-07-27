package defpackage;

import io.sentry.SentryOptions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class gh3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SentryOptions f21558a;

    public gh3(SentryOptions sentryOptions) {
        this.f21558a = sentryOptions;
    }

    public List<eh3> a(StackTraceElement[] stackTraceElementArr, boolean z) {
        if (stackTraceElementArr == null || stackTraceElementArr.length <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            if (stackTraceElement != null) {
                String className = stackTraceElement.getClassName();
                if (z || !className.startsWith("io.sentry.") || className.startsWith("io.sentry.samples.") || className.startsWith("io.sentry.mobile.")) {
                    eh3 eh3Var = new eh3();
                    eh3Var.u(b(className));
                    eh3Var.x(className);
                    eh3Var.t(stackTraceElement.getMethodName());
                    eh3Var.s(stackTraceElement.getFileName());
                    if (stackTraceElement.getLineNumber() >= 0) {
                        eh3Var.v(Integer.valueOf(stackTraceElement.getLineNumber()));
                    }
                    eh3Var.y(Boolean.valueOf(stackTraceElement.isNativeMethod()));
                    arrayList.add(eh3Var);
                    if (arrayList.size() >= 100) {
                        break;
                    }
                }
            }
        }
        Collections.reverse(arrayList);
        return arrayList;
    }

    public Boolean b(String str) {
        if (str == null || str.isEmpty()) {
            return Boolean.TRUE;
        }
        Iterator<String> it = this.f21558a.getInAppIncludes().iterator();
        while (it.hasNext()) {
            if (str.startsWith(it.next())) {
                return Boolean.TRUE;
            }
        }
        Iterator<String> it2 = this.f21558a.getInAppExcludes().iterator();
        while (it2.hasNext()) {
            if (str.startsWith(it2.next())) {
                return Boolean.FALSE;
            }
        }
        return null;
    }
}
