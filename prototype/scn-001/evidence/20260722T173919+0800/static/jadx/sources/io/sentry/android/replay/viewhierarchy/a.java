package io.sentry.android.replay.viewhierarchy;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.view.View;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import defpackage.e31;
import defpackage.i10;
import defpackage.pf2;
import defpackage.pn1;
import defpackage.ra4;
import defpackage.vu3;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.SentryReplayModifiers;
import io.sentry.android.replay.viewhierarchy.b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(26)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f22602a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static WeakReference<LayoutCoordinates> f22603b;

    private a() {
    }

    private final b a(LayoutNode layoutNode, b bVar, int i, boolean z, SentryOptions sentryOptions) {
        TextLayoutInput layoutInput;
        TextStyle style;
        AccessibilityAction accessibilityAction;
        e31 e31Var;
        boolean z2 = false;
        if (!(layoutNode.isPlaced() && layoutNode.isAttached())) {
            return null;
        }
        if (z) {
            f22603b = new WeakReference<>(LayoutCoordinatesKt.findRootCoordinates(layoutNode.getCoordinates()));
        }
        SemanticsConfiguration collapsedSemantics$ui_release = layoutNode.getCollapsedSemantics$ui_release();
        LayoutCoordinates coordinates = layoutNode.getCoordinates();
        WeakReference<LayoutCoordinates> weakReference = f22603b;
        Rect rectA = pf2.a(coordinates, weakReference != null ? weakReference.get() : null);
        boolean z3 = !layoutNode.getOuterCoordinator$ui_release().isTransparent() && (collapsedSemantics$ui_release == null || !collapsedSemantics$ui_release.contains(SemanticsProperties.INSTANCE.getInvisibleToUser())) && rectA.height() > 0 && rectA.width() > 0;
        boolean z4 = collapsedSemantics$ui_release != null && collapsedSemantics$ui_release.contains(SemanticsActions.INSTANCE.getSetText());
        if (!(collapsedSemantics$ui_release != null && collapsedSemantics$ui_release.contains(SemanticsProperties.INSTANCE.getText())) && !z4) {
            Painter painterB = pf2.b(layoutNode);
            if (painterB == null) {
                return new b.C0693b(rectA.left, rectA.top, layoutNode.getWidth(), layoutNode.getHeight(), bVar != null ? bVar.d() : 0.0f, i, bVar, z3 && d(layoutNode, false, sentryOptions), false, z3, rectA);
            }
            boolean z5 = z3 && d(layoutNode, true, sentryOptions);
            if (bVar != null) {
                bVar.l(true);
            }
            return new b.c(rectA.left, rectA.top, layoutNode.getWidth(), layoutNode.getHeight(), bVar != null ? bVar.d() : 0.0f, i, bVar, z5 && pf2.d(painterB), true, z3, rectA);
        }
        boolean z6 = z3 && d(layoutNode, false, sentryOptions);
        if (bVar != null) {
            bVar.l(true);
        }
        ArrayList arrayList = new ArrayList();
        if (collapsedSemantics$ui_release != null && (accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.getOrNull(collapsedSemantics$ui_release, SemanticsActions.INSTANCE.getGetTextLayoutResult())) != null && (e31Var = (e31) accessibilityAction.getAction()) != null) {
        }
        vu3 vu3VarC = pf2.c(layoutNode);
        Color colorA = vu3VarC.a();
        boolean zB = vu3VarC.b();
        TextLayoutResult textLayoutResult = (TextLayoutResult) CollectionsKt___CollectionsKt.O(arrayList);
        Color color = (textLayoutResult == null || (layoutInput = textLayoutResult.getLayoutInput()) == null || (style = layoutInput.getStyle()) == null) ? null : Color.box-impl(style.getColor-0d7_KjU());
        if (color != null) {
            if (color.unbox-impl() == Color.Companion.getUnspecified-0d7_KjU()) {
                z2 = true;
            }
        }
        if (!z2) {
            colorA = color;
        }
        return new b.e((!(arrayList.isEmpty() ^ true) || z4) ? null : new i10((TextLayoutResult) CollectionsKt___CollectionsKt.M(arrayList), zB), colorA != null ? Integer.valueOf(ra4.g(ColorKt.toArgb-8_81llA(colorA.unbox-impl()))) : null, 0, 0, rectA.left, rectA.top, layoutNode.getWidth(), layoutNode.getHeight(), bVar != null ? bVar.d() : 0.0f, i, bVar, z6, true, z3, rectA, 12, null);
    }

    private final String c(LayoutNode layoutNode, boolean z) {
        if (z) {
            return "android.widget.ImageView";
        }
        SemanticsConfiguration collapsedSemantics$ui_release = layoutNode.getCollapsedSemantics$ui_release();
        if (!(collapsedSemantics$ui_release != null && collapsedSemantics$ui_release.contains(SemanticsProperties.INSTANCE.getText()))) {
            SemanticsConfiguration collapsedSemantics$ui_release2 = layoutNode.getCollapsedSemantics$ui_release();
            if (!(collapsedSemantics$ui_release2 != null && collapsedSemantics$ui_release2.contains(SemanticsActions.INSTANCE.getSetText()))) {
                return "android.view.View";
            }
        }
        return "android.widget.TextView";
    }

    private final boolean d(LayoutNode layoutNode, boolean z, SentryOptions sentryOptions) {
        SemanticsConfiguration collapsedSemantics$ui_release = layoutNode.getCollapsedSemantics$ui_release();
        String str = collapsedSemantics$ui_release != null ? (String) SemanticsConfigurationKt.getOrNull(collapsedSemantics$ui_release, SentryReplayModifiers.f22546a.a()) : null;
        if (pn1.a(str, "unmask")) {
            return false;
        }
        if (pn1.a(str, "mask")) {
            return true;
        }
        String strC = c(layoutNode, z);
        if (sentryOptions.getSessionReplay().m().contains(strC)) {
            return false;
        }
        return sentryOptions.getSessionReplay().e().contains(strC);
    }

    private final void e(LayoutNode layoutNode, b bVar, boolean z, SentryOptions sentryOptions) {
        List children$ui_release = layoutNode.getChildren$ui_release();
        if (children$ui_release.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(children$ui_release.size());
        int size = children$ui_release.size();
        for (int i = 0; i < size; i++) {
            LayoutNode layoutNode2 = (LayoutNode) children$ui_release.get(i);
            b bVarA = a(layoutNode2, bVar, i, z, sentryOptions);
            if (bVarA != null) {
                arrayList.add(bVarA);
                e(layoutNode2, bVarA, false, sentryOptions);
            }
        }
        bVar.k(arrayList);
    }

    public final boolean b(View view, b bVar, SentryOptions sentryOptions) {
        LayoutNode root;
        pn1.f(view, "view");
        pn1.f(sentryOptions, "options");
        String name = view.getClass().getName();
        pn1.e(name, "view::class.java.name");
        if (!StringsKt__StringsKt.C(name, "AndroidComposeView", false, 2, null) || bVar == null) {
            return false;
        }
        try {
            Owner owner = view instanceof Owner ? (Owner) view : null;
            if (owner != null && (root = owner.getRoot()) != null) {
                e(root, bVar, true, sentryOptions);
                return true;
            }
            return false;
        } catch (Throwable th) {
            sentryOptions.getLogger().a(SentryLevel.ERROR, th, "Error traversing Compose tree. Most likely you're using an unsupported version of\nandroidx.compose.ui:ui. The minimum supported version is 1.5.0. If it's a newer\nversion, please open a github issue with the version you're using, so we can add\nsupport for it.", new Object[0]);
            return false;
        }
    }
}
