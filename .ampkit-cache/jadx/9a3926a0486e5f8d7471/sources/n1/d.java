package n1;

import com.google.android.exoplayer2.s0;

/* JADX INFO: loaded from: classes.dex */
public interface d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f12396a = new a();

    class a implements d {
        a() {
        }

        @Override // n1.d
        public boolean a(s0 s0Var) {
            String str = s0Var.f4184n;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }

        @Override // n1.d
        public c b(s0 s0Var) {
            String str = s0Var.f4184n;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new o1.b();
                    case "application/x-icy":
                        return new r1.a();
                    case "application/id3":
                        return new s1.h();
                    case "application/x-emsg":
                        return new p1.b();
                    case "application/x-scte35":
                        return new t1.c();
                }
            }
            String strValueOf = String.valueOf(str);
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
        }
    }

    boolean a(s0 s0Var);

    c b(s0 s0Var);
}
