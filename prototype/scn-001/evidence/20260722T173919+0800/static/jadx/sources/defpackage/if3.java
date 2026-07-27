package defpackage;

import io.sentry.Session;
import io.sentry.e1;
import io.sentry.p0;
import java.io.IOException;
import java.util.ArrayList;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class if3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p0 f22213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Iterable<e1> f22214b;

    public if3(p0 p0Var, Iterable<e1> iterable) {
        this.f22213a = (p0) tl2.c(p0Var, "SentryEnvelopeHeader is required.");
        this.f22214b = (Iterable) tl2.c(iterable, "SentryEnvelope items are required.");
    }

    public static if3 a(hg1 hg1Var, Session session, ld3 ld3Var) throws IOException {
        tl2.c(hg1Var, "Serializer is required.");
        tl2.c(session, "session is required.");
        return new if3(null, ld3Var, e1.C(hg1Var, session));
    }

    public p0 b() {
        return this.f22213a;
    }

    public Iterable<e1> c() {
        return this.f22214b;
    }

    public if3(mg3 mg3Var, ld3 ld3Var, e1 e1Var) {
        tl2.c(e1Var, "SentryEnvelopeItem is required.");
        this.f22213a = new p0(mg3Var, ld3Var);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(e1Var);
        this.f22214b = arrayList;
    }
}
