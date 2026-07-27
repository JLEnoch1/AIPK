package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: loaded from: classes3.dex */
public class qp2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    protected final Context f25667a;

    public qp2(@NonNull Context context) {
        this.f25667a = context;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public ApplicationInfo a(@NonNull String str, int i) throws PackageManager.NameNotFoundException {
        return this.f25667a.getPackageManager().getApplicationInfo(str, i);
    }

    @NonNull
    public CharSequence b(@NonNull String str) throws PackageManager.NameNotFoundException {
        Context context = this.f25667a;
        return context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str, 0));
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public PackageInfo c(@NonNull String str, int i) throws PackageManager.NameNotFoundException {
        return this.f25667a.getPackageManager().getPackageInfo(str, i);
    }
}
