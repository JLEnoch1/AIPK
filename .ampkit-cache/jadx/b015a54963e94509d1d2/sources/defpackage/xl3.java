package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import androidx.compose.runtime.internal.StabilityInferred;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred(parameters = 0)
public final class xl3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f27800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediaMuxer f27801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f27802c;
    private int d;
    private int e;
    private long f;

    public xl3(String str, float f) {
        pn1.f(str, FileAttachment.KEY_PATH);
        this.f27800a = (long) (TimeUnit.SECONDS.toMicros(1L) / f);
        this.f27801b = new MediaMuxer(str, 0);
    }

    public long a() {
        if (this.e == 0) {
            return 0L;
        }
        return TimeUnit.MILLISECONDS.convert(this.f + this.f27800a, TimeUnit.MICROSECONDS);
    }

    public boolean b() {
        return this.f27802c;
    }

    public void c(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        pn1.f(byteBuffer, "encodedData");
        pn1.f(bufferInfo, "bufferInfo");
        long j = this.f27800a;
        int i = this.e;
        this.e = i + 1;
        long j2 = j * ((long) i);
        this.f = j2;
        bufferInfo.presentationTimeUs = j2;
        this.f27801b.writeSampleData(this.d, byteBuffer, bufferInfo);
    }

    public void d() {
        this.f27801b.stop();
        this.f27801b.release();
    }

    public void e(MediaFormat mediaFormat) {
        pn1.f(mediaFormat, "videoFormat");
        this.d = this.f27801b.addTrack(mediaFormat);
        this.f27801b.start();
        this.f27802c = true;
    }
}
