package io.sentry.android.replay;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import defpackage.pn1;
import defpackage.s31;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred(parameters = 0)
public final class SentryReplayModifiers {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SentryReplayModifiers f22546a = new SentryReplayModifiers();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SemanticsPropertyKey<String> f22547b = new SemanticsPropertyKey<>("SentryPrivacy", new s31<String, String, String>() { // from class: io.sentry.android.replay.SentryReplayModifiers$SentryPrivacy$1
        @Override // defpackage.s31
        public final String invoke(String str, String str2) {
            pn1.f(str2, "<anonymous parameter 1>");
            return str;
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f22548c = SemanticsPropertyKey.$stable;

    private SentryReplayModifiers() {
    }

    public final SemanticsPropertyKey<String> a() {
        return f22547b;
    }
}
