package defpackage;

import io.sentry.DataCategory;
import io.sentry.clientreport.DiscardReason;
import io.sentry.e1;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public interface ye1 {
    void a(DiscardReason discardReason, DataCategory dataCategory);

    void b(DiscardReason discardReason, DataCategory dataCategory, long j);

    void c(DiscardReason discardReason, e1 e1Var);

    if3 d(if3 if3Var);

    void e(DiscardReason discardReason, if3 if3Var);
}
