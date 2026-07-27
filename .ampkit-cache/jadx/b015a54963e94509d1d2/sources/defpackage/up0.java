package defpackage;

import androidx.core.location.LocationRequestCompat;
import com.bykv.vk.component.ttvideo.player.C;

/* JADX INFO: loaded from: classes5.dex */
public final class up0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final sr3 f26857a = new sr3("REMOVED_TASK");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final sr3 f26858b = new sr3("CLOSED_EMPTY");

    public static final long c(long j) {
        return j / C.MICROS_PER_SECOND;
    }

    public static final long d(long j) {
        if (j <= 0) {
            return 0L;
        }
        return j >= 9223372036854L ? LocationRequestCompat.PASSIVE_INTERVAL : C.MICROS_PER_SECOND * j;
    }
}
