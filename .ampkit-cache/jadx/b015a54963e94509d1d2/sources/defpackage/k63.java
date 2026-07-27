package defpackage;

import io.sentry.android.replay.ReplayState;
import kotlin.NoWhenBranchMatchedException;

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
    */
    public final boolean b(ReplayState replayState) {
        pn1.f(replayState, "newState");
        switch (a.f23255a[this.f23254a.ordinal()]) {
            case 1:
                return replayState == ReplayState.STARTED || replayState == ReplayState.CLOSED;
            case 2:
                if (replayState == ReplayState.PAUSED || replayState == ReplayState.STOPPED || replayState == ReplayState.CLOSED) {
                    return true;
                }
                break;
            case 3:
                if (replayState == ReplayState.PAUSED || replayState == ReplayState.STOPPED || replayState == ReplayState.CLOSED) {
                    return true;
                }
                break;
            case 4:
                if (replayState == ReplayState.RESUMED || replayState == ReplayState.STOPPED || replayState == ReplayState.CLOSED) {
                    return true;
                }
                break;
            case 5:
                if (replayState == ReplayState.STARTED || replayState == ReplayState.CLOSED) {
                    return true;
                }
                break;
            case 6:
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean c() {
        return this.f23254a == ReplayState.STARTED || this.f23254a == ReplayState.RESUMED;
    }

    public final void d(ReplayState replayState) {
        pn1.f(replayState, "<set-?>");
        this.f23254a = replayState;
    }
}
