package q2;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface c0 {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final w1.p f12946a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final w1.s f12947b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final IOException f12948c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f12949d;

        public a(w1.p pVar, w1.s sVar, IOException iOException, int i6) {
            this.f12946a = pVar;
            this.f12947b = sVar;
            this.f12948c = iOException;
            this.f12949d = i6;
        }
    }

    void a(long j6);

    long b(a aVar);

    long c(a aVar);

    int d(int i6);
}
