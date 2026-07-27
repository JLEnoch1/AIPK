package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.rtsp.h;

/* JADX INFO: loaded from: classes3.dex */
public final class eg0 {
    @Nullable
    public z93 a(h hVar) {
        String str = (String) mf.e(hVar.f9908c.l);
        str.hashCode();
        switch (str) {
            case "audio/mp4a-latm":
                return new u93(hVar);
            case "audio/ac3":
                return new v93(hVar);
            case "video/avc":
                return new x93(hVar);
            default:
                return null;
        }
    }
}
