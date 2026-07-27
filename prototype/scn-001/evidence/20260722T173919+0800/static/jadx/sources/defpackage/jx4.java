package defpackage;

import android.media.AudioRecord;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class jx4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AudioRecord f23188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m55 f23189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f23190c;
    public final AtomicBoolean d = new AtomicBoolean(false);

    public jx4(AudioRecord audioRecord, int i, m55 m55Var) {
        this.f23188a = audioRecord;
        this.f23190c = new byte[i];
        this.f23189b = m55Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (this.d.get()) {
            AudioRecord audioRecord = this.f23188a;
            byte[] bArr = this.f23190c;
            int i = audioRecord.read(bArr, 0, bArr.length);
            if (i > 0) {
                this.f23189b.b(this.f23190c, i);
            }
        }
        AudioRecord audioRecord2 = this.f23188a;
        if (audioRecord2 != null) {
            audioRecord2.stop();
            this.f23188a.release();
        }
    }
}
