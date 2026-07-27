package defpackage;

import com.google.android.exoplayer2.v0;

/* JADX INFO: loaded from: classes3.dex */
public interface wq3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final wq3 f27532a = new a();

    class a implements wq3 {
        a() {
        }

        @Override // defpackage.wq3
        public boolean a(v0 v0Var) {
            String str = v0Var.l;
            return "text/vtt".equals(str) || "text/x-ssa".equals(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-subrip".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/cea-608".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/cea-708".equals(str) || "application/dvbsubs".equals(str) || "application/pgs".equals(str) || "text/x-exoplayer-cues".equals(str);
        }

        @Override // defpackage.wq3
        public vq3 b(v0 v0Var) {
            String str = v0Var.l;
            if (str != null) {
                switch (str) {
                    case "application/dvbsubs":
                        return new vm0(v0Var.n);
                    case "application/pgs":
                        return new xt2();
                    case "application/x-mp4-vtt":
                        return new kc2();
                    case "text/vtt":
                        return new kd4();
                    case "application/x-quicktime-tx3g":
                        return new l14(v0Var.n);
                    case "text/x-ssa":
                        return new oo3(v0Var.n);
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new lv(str, v0Var.D, 16000L);
                    case "text/x-exoplayer-cues":
                        return new cs0();
                    case "application/cea-708":
                        return new nv(v0Var.D, v0Var.n);
                    case "application/x-subrip":
                        return new nq3();
                    case "application/ttml+xml":
                        return new e14();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }
    }

    boolean a(v0 v0Var);

    vq3 b(v0 v0Var);
}
