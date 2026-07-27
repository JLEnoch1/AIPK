package defpackage;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmSession;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class td4 {
    private static long a(Map<String, String> map, String str) {
        if (map == null) {
            return -9223372036854775807L;
        }
        try {
            String str2 = map.get(str);
            if (str2 != null) {
                return Long.parseLong(str2);
            }
            return -9223372036854775807L;
        } catch (NumberFormatException unused) {
            return -9223372036854775807L;
        }
    }

    @Nullable
    public static Pair<Long, Long> b(DrmSession drmSession) {
        Map<String, String> mapF = drmSession.f();
        if (mapF == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(a(mapF, "LicenseDurationRemaining")), Long.valueOf(a(mapF, "PlaybackDurationRemaining")));
    }
}
