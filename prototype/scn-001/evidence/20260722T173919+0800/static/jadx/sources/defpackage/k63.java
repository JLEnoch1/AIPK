package defpackage;

import io.sentry.android.replay.ReplayState;

/* JADX INFO: loaded from: classes5.dex */
public final class k63 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile ReplayState f23254a = ReplayState.INITIAL;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23255a;

        static {
            int[] iArr = new int[ReplayState.values().length];
            try {
                iArr[ReplayState.INITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReplayState.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ReplayState.RESUMED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ReplayState.PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ReplayState.STOPPED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ReplayState.CLOSED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f23255a = iArr;
        }
    }

    public final ReplayState a() {
        return this.f23254a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001a A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(io.sentry.android.replay.ReplayState r4) {
        /*
            r3 = this;
            java.lang.String r0 = "newState"
            defpackage.pn1.f(r4, r0)
            io.sentry.android.replay.ReplayState r0 = r3.f23254a
            int[] r1 = k63.a.f23255a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            r2 = 0
            switch(r0) {
                case 1: goto L4c;
                case 2: goto L3f;
                case 3: goto L32;
                case 4: goto L25;
                case 5: goto L1c;
                case 6: goto L1a;
                default: goto L14;
            }
        L14:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L1a:
            r1 = 0
            goto L54
        L1c:
            io.sentry.android.replay.ReplayState r0 = io.sentry.android.replay.ReplayState.STARTED
            if (r4 == r0) goto L54
            io.sentry.android.replay.ReplayState r0 = io.sentry.android.replay.ReplayState.CLOSED
            if (r4 != r0) goto L1a
            goto L54
        L25:
            io.sentry.android.replay.ReplayState r0 = io.sentry.android.replay.ReplayState.RESUMED
            if (r4 == r0) goto L54
            io.sentry.android.replay.ReplayState r0 = io.sentry.android.replay.ReplayState.STOPPED
            if (r4 == r0) goto L54
            io.sentry.android.replay.ReplayState r0 = io.sentry.android.replay.ReplayState.CLOSED
            if (r4 != r0) goto L1a
            goto L54
        L32:
            io.sentry.android.replay.ReplayState r0 = io.sentry.android.replay.ReplayState.PAUSED
            if (r4 == r0) goto L54
            io.sentry.android.replay.ReplayState r0 = io.sentry.android.replay.ReplayState.STOPPED
            if (r4 == r0) goto L54
            io.sentry.android.replay.ReplayState r0 = io.sentry.android.replay.ReplayState.CLOSED
            if (r4 != r0) goto L1a
            goto L54
        L3f:
            io.sentry.android.replay.ReplayState r0 = io.sentry.android.replay.ReplayState.PAUSED
            if (r4 == r0) goto L54
            io.sentry.android.replay.ReplayState r0 = io.sentry.android.replay.ReplayState.STOPPED
            if (r4 == r0) goto L54
            io.sentry.android.replay.ReplayState r0 = io.sentry.android.replay.ReplayState.CLOSED
            if (r4 != r0) goto L1a
            goto L54
        L4c:
            io.sentry.android.replay.ReplayState r0 = io.sentry.android.replay.ReplayState.STARTED
            if (r4 == r0) goto L54
            io.sentry.android.replay.ReplayState r0 = io.sentry.android.replay.ReplayState.CLOSED
            if (r4 != r0) goto L1a
        L54:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k63.b(io.sentry.android.replay.ReplayState):boolean");
    }

    public final boolean c() {
        return this.f23254a == ReplayState.STARTED || this.f23254a == ReplayState.RESUMED;
    }

    public final void d(ReplayState replayState) {
        pn1.f(replayState, "<set-?>");
        this.f23254a = replayState;
    }
}
