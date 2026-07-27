package androidx.window.embedding;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import androidx.webkit.ProxyConfig;
import androidx.window.core.ExperimentalWindowApi;
import defpackage.pn1;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.p;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalWindowApi
public final class MatcherUtils {
    public static final MatcherUtils INSTANCE = new MatcherUtils();
    public static final boolean sDebugMatchers = false;
    public static final String sMatchersTag = "SplitRuleResolution";

    private MatcherUtils() {
    }

    private final boolean wildcardMatch(String str, String str2) {
        if (!StringsKt__StringsKt.C(str2, ProxyConfig.MATCH_ALL_SCHEMES, false, 2, null)) {
            return false;
        }
        if (pn1.a(str2, ProxyConfig.MATCH_ALL_SCHEMES)) {
            return true;
        }
        if (!(StringsKt__StringsKt.L(str2, ProxyConfig.MATCH_ALL_SCHEMES, 0, false, 6, null) == StringsKt__StringsKt.R(str2, ProxyConfig.MATCH_ALL_SCHEMES, 0, false, 6, null) && p.n(str2, ProxyConfig.MATCH_ALL_SCHEMES, false, 2, null))) {
            throw new IllegalArgumentException("Name pattern with a wildcard must only contain a single wildcard in the end".toString());
        }
        String strSubstring = str2.substring(0, str2.length() - 1);
        pn1.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return p.z(str, strSubstring, false, 2, null);
    }

    public final boolean areActivityOrIntentComponentsMatching$window_release(Activity activity, ComponentName componentName) {
        ComponentName component;
        pn1.f(activity, "activity");
        pn1.f(componentName, "ruleComponent");
        if (areComponentsMatching$window_release(activity.getComponentName(), componentName)) {
            return true;
        }
        Intent intent = activity.getIntent();
        if (intent == null || (component = intent.getComponent()) == null) {
            return false;
        }
        return INSTANCE.areComponentsMatching$window_release(component, componentName);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean areComponentsMatching$window_release(ComponentName componentName, ComponentName componentName2) {
        boolean z;
        boolean z2;
        pn1.f(componentName2, "ruleComponent");
        if (componentName == null) {
            return pn1.a(componentName2.getPackageName(), ProxyConfig.MATCH_ALL_SCHEMES) && pn1.a(componentName2.getClassName(), ProxyConfig.MATCH_ALL_SCHEMES);
        }
        pn1.e(componentName.toString(), "activityComponent.toString()");
        if (!(!StringsKt__StringsKt.C(r3, ProxyConfig.MATCH_ALL_SCHEMES, false, 2, null))) {
            throw new IllegalArgumentException("Wildcard can only be part of the rule.".toString());
        }
        if (!pn1.a(componentName.getPackageName(), componentName2.getPackageName())) {
            String packageName = componentName.getPackageName();
            pn1.e(packageName, "activityComponent.packageName");
            String packageName2 = componentName2.getPackageName();
            pn1.e(packageName2, "ruleComponent.packageName");
            z = wildcardMatch(packageName, packageName2);
        }
        if (!pn1.a(componentName.getClassName(), componentName2.getClassName())) {
            String className = componentName.getClassName();
            pn1.e(className, "activityComponent.className");
            String className2 = componentName2.getClassName();
            pn1.e(className2, "ruleComponent.className");
            z2 = wildcardMatch(className, className2);
        }
        return z && z2;
    }
}
