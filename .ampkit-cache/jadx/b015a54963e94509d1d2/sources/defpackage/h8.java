package defpackage;

import android.util.Log;
import io.sentry.SentryLevel;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class h8 implements mf1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f21769a;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21770a;

        static {
            int[] iArr = new int[SentryLevel.values().length];
            f21770a = iArr;
            try {
                iArr[SentryLevel.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21770a[SentryLevel.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21770a[SentryLevel.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21770a[SentryLevel.FATAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21770a[SentryLevel.DEBUG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public h8() {
        this("Sentry");
    }

    private int e(SentryLevel sentryLevel) {
        int i = a.f21770a[sentryLevel.ordinal()];
        if (i == 1) {
            return 4;
        }
        if (i != 2) {
            return i != 4 ? 3 : 7;
        }
        return 5;
    }

    @Override // defpackage.mf1
    public void a(SentryLevel sentryLevel, Throwable th, String str, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            b(sentryLevel, str, th);
        } else {
            b(sentryLevel, String.format(str, objArr), th);
        }
    }

    @Override // defpackage.mf1
    public void b(SentryLevel sentryLevel, String str, Throwable th) {
        int i = a.f21770a[sentryLevel.ordinal()];
        if (i == 1) {
            Log.i(this.f21769a, str, th);
            return;
        }
        if (i == 2) {
            Log.w(this.f21769a, str, th);
            return;
        }
        if (i == 3) {
            Log.e(this.f21769a, str, th);
        } else if (i != 4) {
            Log.d(this.f21769a, str, th);
        } else {
            Log.wtf(this.f21769a, str, th);
        }
    }

    @Override // defpackage.mf1
    public void c(SentryLevel sentryLevel, String str, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            Log.println(e(sentryLevel), this.f21769a, str);
        } else {
            Log.println(e(sentryLevel), this.f21769a, String.format(str, objArr));
        }
    }

    @Override // defpackage.mf1
    public boolean d(SentryLevel sentryLevel) {
        return true;
    }

    public h8(String str) {
        this.f21769a = str;
    }
}
