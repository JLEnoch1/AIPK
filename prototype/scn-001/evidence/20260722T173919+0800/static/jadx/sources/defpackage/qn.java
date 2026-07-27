package defpackage;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class qn {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final xa1 f25636c = new xa1("StreamingFormatChecker", "");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedList f25637a = new LinkedList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f25638b = -1;

    public void a(@NonNull kl1 kl1Var) {
        if (kl1Var.f() != -1) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f25637a.add(Long.valueOf(jElapsedRealtime));
        if (this.f25637a.size() > 5) {
            this.f25637a.removeFirst();
        }
        if (this.f25637a.size() != 5 || jElapsedRealtime - ((Long) mz2.k((Long) this.f25637a.peekFirst())).longValue() >= PushUIConfig.dismissTime) {
            return;
        }
        long j = this.f25638b;
        if (j == -1 || jElapsedRealtime - j >= TimeUnit.SECONDS.toMillis(5L)) {
            this.f25638b = jElapsedRealtime;
            f25636c.f("StreamingFormatChecker", "ML Kit has detected that you seem to pass camera frames to the detector as a Bitmap object. This is inefficient. Please use YUV_420_888 format for camera2 API or NV21 format for (legacy) camera API and directly pass down the byte array to ML Kit.");
        }
    }
}
