package androidx.window.embedding;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import androidx.webkit.ProxyConfig;
import androidx.window.core.ExperimentalWindowApi;
import defpackage.pn1;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalWindowApi
public final class SplitPairFilter {
    private final ComponentName primaryActivityName;
    private final String secondaryActivityIntentAction;
    private final ComponentName secondaryActivityName;

    /* JADX WARN: Removed duplicated region for block: B:13:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SplitPairFilter(ComponentName componentName, ComponentName componentName2, String str) {
        boolean z;
        boolean z2;
        Object obj;
        CharSequence charSequence;
        String str2;
        int i;
        boolean z3;
        boolean z4;
        pn1.f(componentName, "primaryActivityName");
        pn1.f(componentName2, "secondaryActivityName");
        this.primaryActivityName = componentName;
        this.secondaryActivityName = componentName2;
        this.secondaryActivityIntentAction = str;
        String packageName = componentName.getPackageName();
        pn1.e(packageName, "primaryActivityName.packageName");
        String className = componentName.getClassName();
        pn1.e(className, "primaryActivityName.className");
        String packageName2 = componentName2.getPackageName();
        pn1.e(packageName2, "secondaryActivityName.packageName");
        String className2 = componentName2.getClassName();
        pn1.e(className2, "secondaryActivityName.className");
        boolean z5 = true;
        if (packageName.length() == 0) {
            z = false;
        } else {
            if (!(packageName2.length() == 0)) {
                z = true;
            }
        }
        if (!z) {
            throw new IllegalArgumentException("Package name must not be empty".toString());
        }
        if (className.length() == 0) {
            z2 = false;
        } else {
            if (!(className2.length() == 0)) {
                z2 = true;
            }
        }
        if (!z2) {
            throw new IllegalArgumentException("Activity class name must not be empty.".toString());
        }
        if (!(!StringsKt__StringsKt.C(packageName, ProxyConfig.MATCH_ALL_SCHEMES, false, 2, null) || StringsKt__StringsKt.L(packageName, ProxyConfig.MATCH_ALL_SCHEMES, 0, false, 6, null) == packageName.length() + (-1))) {
            throw new IllegalArgumentException("Wildcard in package name is only allowed at the end.".toString());
        }
        if (StringsKt__StringsKt.C(className, ProxyConfig.MATCH_ALL_SCHEMES, false, 2, null)) {
            obj = null;
            i = 2;
            charSequence = ProxyConfig.MATCH_ALL_SCHEMES;
            z3 = false;
            str2 = className2;
            if (StringsKt__StringsKt.L(className, ProxyConfig.MATCH_ALL_SCHEMES, 0, false, 6, null) != className.length() - 1) {
                z4 = false;
            }
            if (z4) {
                throw new IllegalArgumentException("Wildcard in class name is only allowed at the end.".toString());
            }
            if (!(!StringsKt__StringsKt.C(packageName2, charSequence, z3, i, obj) || StringsKt__StringsKt.L(packageName2, ProxyConfig.MATCH_ALL_SCHEMES, 0, false, 6, null) == packageName2.length() + (-1))) {
                throw new IllegalArgumentException("Wildcard in package name is only allowed at the end.".toString());
            }
            if (StringsKt__StringsKt.C(str2, charSequence, z3, i, obj) && StringsKt__StringsKt.L(str2, ProxyConfig.MATCH_ALL_SCHEMES, 0, false, 6, null) != str2.length() - 1) {
                z5 = false;
            }
            if (!z5) {
                throw new IllegalArgumentException("Wildcard in class name is only allowed at the end.".toString());
            }
            return;
        }
        obj = null;
        charSequence = ProxyConfig.MATCH_ALL_SCHEMES;
        str2 = className2;
        i = 2;
        z3 = false;
        z4 = true;
        if (z4) {
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SplitPairFilter)) {
            return false;
        }
        SplitPairFilter splitPairFilter = (SplitPairFilter) obj;
        return pn1.a(this.primaryActivityName, splitPairFilter.primaryActivityName) && pn1.a(this.secondaryActivityName, splitPairFilter.secondaryActivityName) && pn1.a(this.secondaryActivityIntentAction, splitPairFilter.secondaryActivityIntentAction);
    }

    public final ComponentName getPrimaryActivityName() {
        return this.primaryActivityName;
    }

    public final String getSecondaryActivityIntentAction() {
        return this.secondaryActivityIntentAction;
    }

    public final ComponentName getSecondaryActivityName() {
        return this.secondaryActivityName;
    }

    public int hashCode() {
        int iHashCode = ((this.primaryActivityName.hashCode() * 31) + this.secondaryActivityName.hashCode()) * 31;
        String str = this.secondaryActivityIntentAction;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean matchesActivityIntentPair(Activity activity, Intent intent) {
        pn1.f(activity, "primaryActivity");
        pn1.f(intent, "secondaryActivityIntent");
        ComponentName componentName = activity.getComponentName();
        MatcherUtils matcherUtils = MatcherUtils.INSTANCE;
        if (!matcherUtils.areComponentsMatching$window_release(componentName, this.primaryActivityName) || !matcherUtils.areComponentsMatching$window_release(intent.getComponent(), this.secondaryActivityName)) {
            return false;
        }
        String str = this.secondaryActivityIntentAction;
        return str == null || pn1.a(str, intent.getAction());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean matchesActivityPair(Activity activity, Activity activity2) {
        boolean z;
        pn1.f(activity, "primaryActivity");
        pn1.f(activity2, "secondaryActivity");
        MatcherUtils matcherUtils = MatcherUtils.INSTANCE;
        boolean z2 = matcherUtils.areComponentsMatching$window_release(activity.getComponentName(), this.primaryActivityName) && matcherUtils.areComponentsMatching$window_release(activity2.getComponentName(), this.secondaryActivityName);
        if (activity2.getIntent() == null) {
            return z2;
        }
        if (z2) {
            Intent intent = activity2.getIntent();
            pn1.e(intent, "secondaryActivity.intent");
            z = matchesActivityIntentPair(activity, intent);
        }
        return z;
    }

    public String toString() {
        return "SplitPairFilter{primaryActivityName=" + this.primaryActivityName + ", secondaryActivityName=" + this.secondaryActivityName + ", secondaryActivityAction=" + ((Object) this.secondaryActivityIntentAction) + '}';
    }
}
