package defpackage;

import com.umeng.analytics.pro.f;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.a;
import io.sentry.rrweb.b;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class pt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f25315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReplayCache f25316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Date f25317c;
    private final int d;
    private final long e;
    private final SentryReplayEvent.ReplayType f;
    private final String g;
    private final List<b> h;

    /* JADX WARN: Multi-variable type inference failed */
    public pt1(a aVar, ReplayCache replayCache, Date date, int i, long j, SentryReplayEvent.ReplayType replayType, String str, List<? extends b> list) {
        pn1.f(aVar, "recorderConfig");
        pn1.f(replayCache, "cache");
        pn1.f(date, "timestamp");
        pn1.f(replayType, "replayType");
        pn1.f(list, f.ax);
        this.f25315a = aVar;
        this.f25316b = replayCache;
        this.f25317c = date;
        this.d = i;
        this.e = j;
        this.f = replayType;
        this.g = str;
        this.h = list;
    }

    public final ReplayCache a() {
        return this.f25316b;
    }

    public final long b() {
        return this.e;
    }

    public final List<b> c() {
        return this.h;
    }

    public final int d() {
        return this.d;
    }

    public final a e() {
        return this.f25315a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pt1)) {
            return false;
        }
        pt1 pt1Var = (pt1) obj;
        return pn1.a(this.f25315a, pt1Var.f25315a) && pn1.a(this.f25316b, pt1Var.f25316b) && pn1.a(this.f25317c, pt1Var.f25317c) && this.d == pt1Var.d && this.e == pt1Var.e && this.f == pt1Var.f && pn1.a(this.g, pt1Var.g) && pn1.a(this.h, pt1Var.h);
    }

    public final SentryReplayEvent.ReplayType f() {
        return this.f;
    }

    public final String g() {
        return this.g;
    }

    public final Date h() {
        return this.f25317c;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.f25315a.hashCode() * 31) + this.f25316b.hashCode()) * 31) + this.f25317c.hashCode()) * 31) + this.d) * 31) + lr4.a(this.e)) * 31) + this.f.hashCode()) * 31;
        String str = this.g;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.h.hashCode();
    }

    public String toString() {
        return "LastSegmentData(recorderConfig=" + this.f25315a + ", cache=" + this.f25316b + ", timestamp=" + this.f25317c + ", id=" + this.d + ", duration=" + this.e + ", replayType=" + this.f + ", screenAtStart=" + this.g + ", events=" + this.h + ')';
    }
}
