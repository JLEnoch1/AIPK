package io.sentry.android.ndk;

import androidx.core.location.LocationRequestCompat;
import defpackage.cf1;
import defpackage.tl2;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.protocol.DebugImage;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements cf1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile List<DebugImage> f22528c;
    private static final Object d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SentryOptions f22529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NativeModuleListLoader f22530b;

    public a(SentryAndroidOptions sentryAndroidOptions, NativeModuleListLoader nativeModuleListLoader) {
        this.f22529a = (SentryOptions) tl2.c(sentryAndroidOptions, "The SentryAndroidOptions is required.");
        this.f22530b = (NativeModuleListLoader) tl2.c(nativeModuleListLoader, "The NativeModuleListLoader is required.");
    }

    private Set<DebugImage> c(List<DebugImage> list, Set<String> set) {
        HashSet hashSet = new HashSet();
        int i = 0;
        while (i < list.size()) {
            DebugImage debugImage = list.get(i);
            i++;
            DebugImage debugImage2 = i < list.size() ? list.get(i) : null;
            String imageAddr = debugImage2 != null ? debugImage2.getImageAddr() : null;
            Iterator<String> it = set.iterator();
            while (true) {
                if (it.hasNext()) {
                    try {
                        long j = Long.parseLong(it.next().replace("0x", ""), 16);
                        String imageAddr2 = debugImage.getImageAddr();
                        if (imageAddr2 != null) {
                            long j2 = Long.parseLong(imageAddr2.replace("0x", ""), 16);
                            Long imageSize = debugImage.getImageSize();
                            long jLongValue = imageSize != null ? imageSize.longValue() + j2 : imageAddr != null ? Long.parseLong(imageAddr.replace("0x", ""), 16) : LocationRequestCompat.PASSIVE_INTERVAL;
                            if (j >= j2 && j < jLongValue) {
                                hashSet.add(debugImage);
                                break;
                            }
                        } else {
                            continue;
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        return hashSet;
    }

    @Override // defpackage.cf1
    public Set<DebugImage> a(Set<String> set) {
        synchronized (d) {
            List<DebugImage> listB = b();
            if (listB == null) {
                return null;
            }
            if (set.isEmpty()) {
                return null;
            }
            Set<DebugImage> setC = c(listB, set);
            if (!setC.isEmpty()) {
                return setC;
            }
            this.f22529a.getLogger().c(SentryLevel.WARNING, "No debug images found for any of the %d addresses.", Integer.valueOf(set.size()));
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043 A[Catch: all -> 0x0047, DONT_GENERATE, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:12:0x0034, B:13:0x0043, B:7:0x0008, B:9:0x0010), top: B:21:0x0003, inners: #0 }] */
    @Override // defpackage.cf1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<io.sentry.protocol.DebugImage> b() {
        /*
            r7 = this;
            java.lang.Object r0 = io.sentry.android.ndk.a.d
            monitor-enter(r0)
            java.util.List<io.sentry.protocol.DebugImage> r1 = io.sentry.android.ndk.a.f22528c     // Catch: java.lang.Throwable -> L47
            if (r1 != 0) goto L43
            r1 = 0
            io.sentry.android.ndk.NativeModuleListLoader r2 = r7.f22530b     // Catch: java.lang.Throwable -> L33
            io.sentry.protocol.DebugImage[] r2 = r2.a()     // Catch: java.lang.Throwable -> L33
            if (r2 == 0) goto L43
            java.util.List r2 = java.util.Arrays.asList(r2)     // Catch: java.lang.Throwable -> L33
            io.sentry.android.ndk.a.f22528c = r2     // Catch: java.lang.Throwable -> L33
            io.sentry.SentryOptions r2 = r7.f22529a     // Catch: java.lang.Throwable -> L33
            mf1 r2 = r2.getLogger()     // Catch: java.lang.Throwable -> L33
            io.sentry.SentryLevel r3 = io.sentry.SentryLevel.DEBUG     // Catch: java.lang.Throwable -> L33
            java.lang.String r4 = "Debug images loaded: %d"
            r5 = 1
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L33
            java.util.List<io.sentry.protocol.DebugImage> r6 = io.sentry.android.ndk.a.f22528c     // Catch: java.lang.Throwable -> L33
            int r6 = r6.size()     // Catch: java.lang.Throwable -> L33
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L33
            r5[r1] = r6     // Catch: java.lang.Throwable -> L33
            r2.c(r3, r4, r5)     // Catch: java.lang.Throwable -> L33
            goto L43
        L33:
            r2 = move-exception
            io.sentry.SentryOptions r3 = r7.f22529a     // Catch: java.lang.Throwable -> L47
            mf1 r3 = r3.getLogger()     // Catch: java.lang.Throwable -> L47
            io.sentry.SentryLevel r4 = io.sentry.SentryLevel.ERROR     // Catch: java.lang.Throwable -> L47
            java.lang.String r5 = "Failed to load debug images."
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L47
            r3.a(r4, r2, r5, r1)     // Catch: java.lang.Throwable -> L47
        L43:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            java.util.List<io.sentry.protocol.DebugImage> r0 = io.sentry.android.ndk.a.f22528c
            return r0
        L47:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.ndk.a.b():java.util.List");
    }
}
