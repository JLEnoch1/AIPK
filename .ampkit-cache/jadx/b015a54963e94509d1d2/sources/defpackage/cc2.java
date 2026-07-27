package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class cc2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<a> f2462b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2464b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f2465c;
        public final long d;

        public a(String str, String str2, long j, long j2) {
            this.f2463a = str;
            this.f2464b = str2;
            this.f2465c = j;
            this.d = j2;
        }
    }

    public cc2(long j, List<a> list) {
        this.f2461a = j;
        this.f2462b = list;
    }

    @Nullable
    public MotionPhotoMetadata a(long j) {
        long j2;
        if (this.f2462b.size() < 2) {
            return null;
        }
        long j3 = j;
        long j4 = -1;
        long j5 = -1;
        long j6 = -1;
        long j7 = -1;
        boolean z = false;
        for (int size = this.f2462b.size() - 1; size >= 0; size--) {
            a aVar = this.f2462b.get(size);
            boolean zEquals = "video/mp4".equals(aVar.f2463a) | z;
            if (size == 0) {
                j3 -= aVar.d;
                j2 = 0;
            } else {
                j2 = j3 - aVar.f2465c;
            }
            long j8 = j3;
            j3 = j2;
            if (!zEquals || j3 == j8) {
                z = zEquals;
            } else {
                j7 = j8 - j3;
                j6 = j3;
                z = false;
            }
            if (size == 0) {
                j4 = j3;
                j5 = j8;
            }
        }
        if (j6 == -1 || j7 == -1 || j4 == -1 || j5 == -1) {
            return null;
        }
        return new MotionPhotoMetadata(j4, j5, this.f2461a, j6, j7);
    }
}
