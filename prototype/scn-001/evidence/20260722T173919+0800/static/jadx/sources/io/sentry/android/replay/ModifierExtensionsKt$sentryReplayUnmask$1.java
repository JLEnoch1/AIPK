package io.sentry.android.replay;

import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import defpackage.e31;
import defpackage.k34;
import defpackage.pn1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class ModifierExtensionsKt$sentryReplayUnmask$1 extends Lambda implements e31<SemanticsPropertyReceiver, k34> {
    public static final ModifierExtensionsKt$sentryReplayUnmask$1 INSTANCE = new ModifierExtensionsKt$sentryReplayUnmask$1();

    ModifierExtensionsKt$sentryReplayUnmask$1() {
        super(1);
    }

    @Override // defpackage.e31
    public /* bridge */ /* synthetic */ k34 invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        invoke2(semanticsPropertyReceiver);
        return k34.f23233a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        pn1.f(semanticsPropertyReceiver, "$this$semantics");
        semanticsPropertyReceiver.set(SentryReplayModifiers.f22546a.a(), "unmask");
    }
}
