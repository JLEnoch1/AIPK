package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class wk6 {
    private static final Uri f = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f27459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f27460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final ComponentName f27461c;
    private final int d;
    private final boolean e;

    public wk6(ComponentName componentName, int i) {
        this.f27459a = null;
        this.f27460b = null;
        mz2.k(componentName);
        this.f27461c = componentName;
        this.d = 4225;
        this.e = false;
    }

    @Nullable
    public final ComponentName a() {
        return this.f27461c;
    }

    public final Intent b(Context context) {
        Bundle bundleCall;
        if (this.f27459a == null) {
            return new Intent().setComponent(this.f27461c);
        }
        if (this.e) {
            Bundle bundle = new Bundle();
            bundle.putString("serviceActionBundleKey", this.f27459a);
            try {
                bundleCall = context.getContentResolver().call(f, "serviceIntentCall", (String) null, bundle);
            } catch (IllegalArgumentException e) {
                Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e.toString()));
                bundleCall = null;
            }
            intent = bundleCall != null ? (Intent) bundleCall.getParcelable("serviceResponseIntentKey") : null;
            if (intent == null) {
                Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(this.f27459a)));
            }
        }
        return intent == null ? new Intent(this.f27459a).setPackage(this.f27460b) : intent;
    }

    @Nullable
    public final String c() {
        return this.f27460b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wk6)) {
            return false;
        }
        wk6 wk6Var = (wk6) obj;
        return rl2.a(this.f27459a, wk6Var.f27459a) && rl2.a(this.f27460b, wk6Var.f27460b) && rl2.a(this.f27461c, wk6Var.f27461c) && this.e == wk6Var.e;
    }

    public final int hashCode() {
        return rl2.b(this.f27459a, this.f27460b, this.f27461c, 4225, Boolean.valueOf(this.e));
    }

    public final String toString() {
        String str = this.f27459a;
        if (str != null) {
            return str;
        }
        mz2.k(this.f27461c);
        return this.f27461c.flattenToString();
    }

    public wk6(String str, int i, boolean z) {
        this(str, "com.google.android.gms", 4225, false);
    }

    public wk6(String str, String str2, int i, boolean z) {
        mz2.e(str);
        this.f27459a = str;
        mz2.e(str2);
        this.f27460b = str2;
        this.f27461c = null;
        this.d = 4225;
        this.e = z;
    }
}
