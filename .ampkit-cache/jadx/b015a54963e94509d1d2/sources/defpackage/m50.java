package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.VisibleForTesting;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class m50 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m50 f24097b = new m50();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Integer> f24098a = new ArrayList();

    private m50() {
    }

    public static m50 a() {
        return f24097b;
    }

    @VisibleForTesting
    String b() {
        return "/sys/devices/system/cpu";
    }

    public synchronized List<Integer> c() {
        if (!this.f24098a.isEmpty()) {
            return this.f24098a;
        }
        File[] fileArrListFiles = new File(b()).listFiles();
        if (fileArrListFiles == null) {
            return new ArrayList();
        }
        for (File file : fileArrListFiles) {
            if (file.getName().matches("cpu[0-9]+")) {
                File file2 = new File(file, "cpufreq/cpuinfo_max_freq");
                if (file2.exists() && file2.canRead()) {
                    try {
                        String strC = mw0.c(file2);
                        if (strC != null) {
                            this.f24098a.add(Integer.valueOf((int) (Long.parseLong(strC.trim()) / 1000)));
                        }
                    } catch (IOException | NumberFormatException unused) {
                    }
                }
            }
        }
        return this.f24098a;
    }
}
