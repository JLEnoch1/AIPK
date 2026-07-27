package defpackage;

import android.content.Context;
import android.media.SoundPool;
import com.luck.picture.lib.R;

/* JADX INFO: loaded from: classes4.dex */
public class va4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static va4 f27027c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SoundPool f27028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27029b;

    public static va4 a() {
        if (f27027c == null) {
            synchronized (va4.class) {
                if (f27027c == null) {
                    f27027c = new va4();
                }
            }
        }
        return f27027c;
    }

    private void c(Context context) {
        if (this.f27028a == null) {
            SoundPool soundPool = new SoundPool(1, 4, 0);
            this.f27028a = soundPool;
            this.f27029b = soundPool.load(context.getApplicationContext(), R.raw.picture_music, 1);
        }
    }

    public void b(Context context) {
        c(context);
    }

    public void d() {
        SoundPool soundPool = this.f27028a;
        if (soundPool != null) {
            soundPool.play(this.f27029b, 0.1f, 0.5f, 0, 1, 1.0f);
        }
    }

    public void e() {
        try {
            SoundPool soundPool = this.f27028a;
            if (soundPool != null) {
                soundPool.release();
                this.f27028a = null;
            }
            f27027c = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
