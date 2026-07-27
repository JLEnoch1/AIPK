package defpackage;

import com.google.android.exoplayer2.v0;

/* JADX INFO: loaded from: classes3.dex */
public interface ea2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ea2 f20426a = new a();

    class a implements ea2 {
        a() {
        }

        @Override // defpackage.ea2
        public boolean a(v0 v0Var) {
            String str = v0Var.l;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }

        @Override // defpackage.ea2
        public da2 b(v0 v0Var) {
            String str = v0Var.l;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new zd();
                    case "application/x-icy":
                        return new gh1();
                    case "application/id3":
                        return new ih1();
                    case "application/x-emsg":
                        return new vp0();
                    case "application/x-scte35":
                        return new com.google.android.exoplayer2.metadata.scte35.a();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }
    }

    boolean a(v0 v0Var);

    da2 b(v0 v0Var);
}
