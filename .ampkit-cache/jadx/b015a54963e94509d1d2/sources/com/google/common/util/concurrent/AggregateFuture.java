package com.google.common.util.concurrent;

import com.google.common.collect.ImmutableCollection;
import com.google.errorprone.annotations.ForOverride;
import com.google.errorprone.annotations.OverridingMethodsMustInvokeSuper;
import defpackage.gv1;
import defpackage.nz2;
import defpackage.r34;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
abstract class AggregateFuture<InputT, OutputT> extends b<OutputT> {
    private static final Logger m = Logger.getLogger(AggregateFuture.class.getName());

    @CheckForNull
    private ImmutableCollection<? extends gv1<? extends InputT>> l;

    enum ReleaseResourcesReason {
        OUTPUT_FUTURE_DONE,
        ALL_INPUT_FUTURES_PROCESSED
    }

    @ForOverride
    @OverridingMethodsMustInvokeSuper
    void G(ReleaseResourcesReason releaseResourcesReason) {
        nz2.p(releaseResourcesReason);
        this.l = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final void n() {
        super.n();
        ImmutableCollection<? extends gv1<? extends InputT>> immutableCollection = this.l;
        G(ReleaseResourcesReason.OUTPUT_FUTURE_DONE);
        if (isCancelled() && (immutableCollection != null)) {
            boolean zF = F();
            r34<? extends gv1<? extends InputT>> it = immutableCollection.iterator();
            while (it.hasNext()) {
                it.next().cancel(zF);
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    @CheckForNull
    protected final String z() {
        ImmutableCollection<? extends gv1<? extends InputT>> immutableCollection = this.l;
        if (immutableCollection == null) {
            return super.z();
        }
        String strValueOf = String.valueOf(immutableCollection);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 8);
        sb.append("futures=");
        sb.append(strValueOf);
        return sb.toString();
    }
}
