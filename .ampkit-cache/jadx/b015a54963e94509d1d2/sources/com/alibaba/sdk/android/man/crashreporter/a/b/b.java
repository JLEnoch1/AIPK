package com.alibaba.sdk.android.man.crashreporter.a.b;

import com.alibaba.sdk.android.man.crashreporter.MotuCrashReporter;
import com.alibaba.sdk.android.man.crashreporter.ReporterConfigure;
import java.lang.Thread;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Lock f3376a = new ReentrantLock();

    /* JADX WARN: Removed duplicated region for block: B:56:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0104 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String a(Map<Thread, StackTraceElement[]> map) {
        int i;
        int i2;
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        Thread key;
        String name;
        f3376a.lock();
        try {
            if (map != null) {
                try {
                    StringBuffer stringBuffer = new StringBuffer();
                    ReporterConfigure configure = MotuCrashReporter.getInstance().getConfigure();
                    if (configure != null) {
                        i = configure.enableMaxThreadNumber;
                        i2 = configure.enableMaxThreadStackTraceNumber;
                        if (i == 0) {
                            return "";
                        }
                    } else {
                        i = 15;
                        i2 = 15;
                    }
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = map.entrySet().iterator();
                    int i3 = 0;
                    while (it2.hasNext()) {
                        Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                        if (next == null || (key = next.getKey()) == null) {
                            it = it2;
                            i3++;
                            if (i3 < i) {
                                break;
                            }
                            it2 = it;
                        } else {
                            String name2 = key.getName();
                            if (name2 == null || !name2.equals("ANR-WatchDog")) {
                                int priority = key.getPriority();
                                long id = key.getId();
                                Thread.State state = key.getState();
                                String strName = state != null ? state.name() : "";
                                ThreadGroup threadGroup = key.getThreadGroup();
                                if (threadGroup != null) {
                                    name = threadGroup.getName();
                                    if (name.equals("system")) {
                                    }
                                } else {
                                    name = "";
                                }
                                String name3 = key.getClass().getName();
                                ClassLoader contextClassLoader = key.getContextClassLoader();
                                it = it2;
                                stringBuffer.append(String.format("name:%s prio:%d tid:%d \n|state:%s \n|group:%s \n|class:%s \n|classLoader:%s\n", name2, Integer.valueOf(priority), Long.valueOf(id), strName, name, name3, contextClassLoader != null ? contextClassLoader.toString() : ""));
                                StackTraceElement[] value = next.getValue();
                                if (value != null && i2 != 0) {
                                    stringBuffer.append("|stackTrace:\n ");
                                    int length = value.length;
                                    int i4 = 0;
                                    int i5 = 0;
                                    while (i4 < length) {
                                        StackTraceElement stackTraceElement = value[i4];
                                        if (stackTraceElement != null) {
                                            stringBuffer.append(String.format("%s\n", stackTraceElement.toString()));
                                        }
                                        int i6 = i5 + 1;
                                        if (i6 >= i2) {
                                            break;
                                        }
                                        i4++;
                                        i5 = i6;
                                    }
                                }
                                stringBuffer.append("\n");
                                i3++;
                                if (i3 < i) {
                                }
                            }
                        }
                    }
                    return stringBuffer.toString();
                } catch (Exception e) {
                    com.alibaba.sdk.android.man.crashreporter.b.a.d("serialization failed.", e);
                }
            }
            return "";
        } finally {
            f3376a.unlock();
        }
    }
}
