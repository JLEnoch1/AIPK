package e2;

import com.google.android.exoplayer2.s0;

/* JADX INFO: loaded from: classes.dex */
public interface i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f9674a = new a();

    class a implements i {
        a() {
        }

        @Override // e2.i
        public boolean a(s0 s0Var) {
            String str = s0Var.f4184n;
            return "text/vtt".equals(str) || "text/x-ssa".equals(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-subrip".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/cea-608".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/cea-708".equals(str) || "application/dvbsubs".equals(str) || "application/pgs".equals(str);
        }

        @Override // e2.i
        public g b(s0 s0Var) {
            String str = s0Var.f4184n;
            if (str != null) {
                switch (str) {
                    case "application/dvbsubs":
                        return new g2.a(s0Var.f4186p);
                    case "application/pgs":
                        return new h2.a();
                    case "application/x-mp4-vtt":
                        return new n2.b();
                    case "text/vtt":
                        return new n2.h();
                    case "application/x-quicktime-tx3g":
                        return new m2.a(s0Var.f4186p);
                    case "text/x-ssa":
                        return new j2.a(s0Var.f4186p);
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new f2.a(str, s0Var.F, 16000L);
                    case "application/cea-708":
                        return new f2.c(s0Var.F, s0Var.f4186p);
                    case "application/x-subrip":
                        return new k2.a();
                    case "application/ttml+xml":
                        return new l2.b();
                }
            }
            String strValueOf = String.valueOf(str);
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
        }
    }

    boolean a(s0 s0Var);

    g b(s0 s0Var);
}
