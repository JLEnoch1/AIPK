package io.sentry.rrweb;

import defpackage.kl2;
import defpackage.mf1;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.tl2;
import defpackage.xq1;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RRWebIncrementalSnapshotEvent extends io.sentry.rrweb.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IncrementalSource f22768c;

    public enum IncrementalSource implements pr1 {
        Mutation,
        MouseMove,
        MouseInteraction,
        Scroll,
        ViewportResize,
        Input,
        TouchMove,
        MediaInteraction,
        StyleSheetRule,
        CanvasMutation,
        Font,
        Log,
        Drag,
        StyleDeclaration,
        Selection,
        AdoptedStyleSheet,
        CustomElement;

        public static final class a implements xq1<IncrementalSource> {
            @Override // defpackage.xq1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public IncrementalSource a(kl2 kl2Var, mf1 mf1Var) throws Exception {
                return IncrementalSource.values()[kl2Var.nextInt()];
            }
        }

        @Override // defpackage.pr1
        public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
            pl2Var.a(ordinal());
        }
    }

    public static final class a {
        public boolean a(RRWebIncrementalSnapshotEvent rRWebIncrementalSnapshotEvent, String str, kl2 kl2Var, mf1 mf1Var) throws Exception {
            if (!str.equals("source")) {
                return false;
            }
            rRWebIncrementalSnapshotEvent.f22768c = (IncrementalSource) tl2.c((IncrementalSource) kl2Var.X(mf1Var, new IncrementalSource.a()), "");
            return true;
        }
    }

    public static final class b {
        public void a(RRWebIncrementalSnapshotEvent rRWebIncrementalSnapshotEvent, pl2 pl2Var, mf1 mf1Var) throws IOException {
            pl2Var.f("source").d(mf1Var, rRWebIncrementalSnapshotEvent.f22768c);
        }
    }

    public RRWebIncrementalSnapshotEvent(IncrementalSource incrementalSource) {
        super(RRWebEventType.IncrementalSnapshot);
        this.f22768c = incrementalSource;
    }
}
