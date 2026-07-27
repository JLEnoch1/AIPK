package defpackage;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.yl;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class y04 extends yl {

    private static final class a implements yl.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final wx3 f28256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final cq2 f28257b = new cq2();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f28258c;
        private final int d;

        public a(int i, wx3 wx3Var, int i2) {
            this.f28258c = i;
            this.f28256a = wx3Var;
            this.d = i2;
        }

        private yl.e c(cq2 cq2Var, long j, long j2) {
            int iA;
            int iA2;
            int iG = cq2Var.g();
            long j3 = -1;
            long j4 = -1;
            long j5 = -9223372036854775807L;
            while (cq2Var.a() >= 188 && (iA2 = (iA = d14.a(cq2Var.e(), cq2Var.f(), iG)) + 188) <= iG) {
                long jC = d14.c(cq2Var, iA, this.f28258c);
                if (jC != -9223372036854775807L) {
                    long jB = this.f28256a.b(jC);
                    if (jB > j) {
                        return j5 == -9223372036854775807L ? yl.e.d(jB, j2) : yl.e.e(j2 + j4);
                    }
                    if (100000 + jB > j) {
                        return yl.e.e(j2 + ((long) iA));
                    }
                    j4 = iA;
                    j5 = jB;
                }
                cq2Var.S(iA2);
                j3 = iA2;
            }
            return j5 != -9223372036854775807L ? yl.e.f(j5, j2 + j3) : yl.e.d;
        }

        @Override // yl.f
        public yl.e a(os0 os0Var, long j) throws IOException {
            long position = os0Var.getPosition();
            int iMin = (int) Math.min(this.d, os0Var.getLength() - position);
            this.f28257b.O(iMin);
            os0Var.o(this.f28257b.e(), 0, iMin);
            return c(this.f28257b, j, position);
        }

        @Override // yl.f
        public void b() {
            this.f28257b.P(p54.f);
        }
    }

    public y04(wx3 wx3Var, long j, long j2, int i, int i2) {
        super(new yl.b(), new a(i, wx3Var, i2), j, 0L, j + 1, 0L, j2, 188L, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_PARAMS);
    }
}
