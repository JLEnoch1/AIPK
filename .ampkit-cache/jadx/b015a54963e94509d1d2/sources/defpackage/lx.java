package defpackage;

import io.sentry.DataCategory;
import io.sentry.SentryItemType;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.clientreport.DiscardReason;
import io.sentry.e1;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class lx implements ye1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ze1 f24043a = new sg();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SentryOptions f24044b;

    public lx(SentryOptions sentryOptions) {
        this.f24044b = sentryOptions;
    }

    private DataCategory f(SentryItemType sentryItemType) {
        return SentryItemType.Event.equals(sentryItemType) ? DataCategory.Error : SentryItemType.Session.equals(sentryItemType) ? DataCategory.Session : SentryItemType.Transaction.equals(sentryItemType) ? DataCategory.Transaction : SentryItemType.UserFeedback.equals(sentryItemType) ? DataCategory.UserReport : SentryItemType.Profile.equals(sentryItemType) ? DataCategory.Profile : SentryItemType.Statsd.equals(sentryItemType) ? DataCategory.MetricBucket : SentryItemType.Attachment.equals(sentryItemType) ? DataCategory.Attachment : SentryItemType.CheckIn.equals(sentryItemType) ? DataCategory.Monitor : SentryItemType.ReplayVideo.equals(sentryItemType) ? DataCategory.Replay : DataCategory.Default;
    }

    private void g(String str, String str2, Long l) {
        this.f24043a.a(new kx(str, str2), l);
    }

    private void i(jx jxVar) {
        if (jxVar == null) {
            return;
        }
        for (li0 li0Var : jxVar.a()) {
            g(li0Var.c(), li0Var.a(), li0Var.b());
        }
    }

    @Override // defpackage.ye1
    public void a(DiscardReason discardReason, DataCategory dataCategory) {
        b(discardReason, dataCategory, 1L);
    }

    @Override // defpackage.ye1
    public void b(DiscardReason discardReason, DataCategory dataCategory, long j) {
        try {
            g(discardReason.getReason(), dataCategory.getCategory(), Long.valueOf(j));
        } catch (Throwable th) {
            this.f24044b.getLogger().a(SentryLevel.ERROR, th, "Unable to record lost event.", new Object[0]);
        }
    }

    @Override // defpackage.ye1
    public void c(DiscardReason discardReason, e1 e1Var) {
        lh3 lh3VarH;
        if (e1Var == null) {
            return;
        }
        try {
            SentryItemType type = e1Var.G().getType();
            if (SentryItemType.ClientReport.equals(type)) {
                try {
                    i(e1Var.D(this.f24044b.getSerializer()));
                } catch (Exception unused) {
                    this.f24044b.getLogger().c(SentryLevel.ERROR, "Unable to restore counts from previous client report.", new Object[0]);
                }
            } else {
                DataCategory dataCategoryF = f(type);
                if (dataCategoryF.equals(DataCategory.Transaction) && (lh3VarH = e1Var.H(this.f24044b.getSerializer())) != null) {
                    g(discardReason.getReason(), DataCategory.Span.getCategory(), Long.valueOf(((long) lh3VarH.q0().size()) + 1));
                }
                g(discardReason.getReason(), dataCategoryF.getCategory(), 1L);
            }
        } catch (Throwable th) {
            this.f24044b.getLogger().a(SentryLevel.ERROR, th, "Unable to record lost envelope item.", new Object[0]);
        }
    }

    @Override // defpackage.ye1
    public if3 d(if3 if3Var) {
        jx jxVarH = h();
        if (jxVarH == null) {
            return if3Var;
        }
        try {
            this.f24044b.getLogger().c(SentryLevel.DEBUG, "Attaching client report to envelope.", new Object[0]);
            ArrayList arrayList = new ArrayList();
            Iterator<e1> it = if3Var.c().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            arrayList.add(e1.x(this.f24044b.getSerializer(), jxVarH));
            return new if3(if3Var.b(), arrayList);
        } catch (Throwable th) {
            this.f24044b.getLogger().a(SentryLevel.ERROR, th, "Unable to attach client report to envelope.", new Object[0]);
            return if3Var;
        }
    }

    @Override // defpackage.ye1
    public void e(DiscardReason discardReason, if3 if3Var) {
        if (if3Var == null) {
            return;
        }
        try {
            Iterator<e1> it = if3Var.c().iterator();
            while (it.hasNext()) {
                c(discardReason, it.next());
            }
        } catch (Throwable th) {
            this.f24044b.getLogger().a(SentryLevel.ERROR, th, "Unable to record lost envelope.", new Object[0]);
        }
    }

    jx h() {
        Date dateC = b90.c();
        List<li0> listB = this.f24043a.b();
        if (listB.isEmpty()) {
            return null;
        }
        return new jx(dateC, listB);
    }
}
