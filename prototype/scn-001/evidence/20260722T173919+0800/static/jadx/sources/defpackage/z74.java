package defpackage;

import android.media.MediaPlayer;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class z74 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z74 f28641a = new z74();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f28642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f28643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f28644c;

        public a(Integer num, Integer num2, Integer num3) {
            this.f28642a = num;
            this.f28643b = num2;
            this.f28644c = num3;
        }

        public final Integer a() {
            return this.f28644c;
        }

        public final Integer b() {
            return this.f28643b;
        }

        public final Integer c() {
            return this.f28642a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return pn1.a(this.f28642a, aVar.f28642a) && pn1.a(this.f28643b, aVar.f28643b) && pn1.a(this.f28644c, aVar.f28644c);
        }

        public int hashCode() {
            Integer num = this.f28642a;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.f28643b;
            int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.f28644c;
            return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
        }

        public String toString() {
            return "VideoInfo(width=" + this.f28642a + ", height=" + this.f28643b + ", duration=" + this.f28644c + ')';
        }
    }

    private z74() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(MediaPlayer mediaPlayer, int i, int i2) {
        return true;
    }

    public final a b(String str) throws IOException {
        pn1.f(str, FileAttachment.KEY_PATH);
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setDataSource(str);
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: y74
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                return z74.c(mediaPlayer2, i, i2);
            }
        });
        try {
            mediaPlayer.prepare();
            mediaPlayer.getVideoHeight();
            a aVar = new a(Integer.valueOf(mediaPlayer.getVideoWidth()), Integer.valueOf(mediaPlayer.getVideoHeight()), Integer.valueOf(mediaPlayer.getDuration()));
            mediaPlayer.stop();
            mediaPlayer.release();
            return aVar;
        } catch (Throwable unused) {
            mediaPlayer.release();
            return new a(null, null, null);
        }
    }
}
