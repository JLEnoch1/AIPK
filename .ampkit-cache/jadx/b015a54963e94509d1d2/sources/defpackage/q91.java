package defpackage;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
class q91 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f25487a;

    q91(Context context) {
        this.f25487a = context;
    }

    private static Geocoder a(Context context, @Nullable Locale locale) {
        return locale != null ? new Geocoder(context, locale) : new Geocoder(context);
    }

    List<Address> b(String str, Locale locale) throws IOException {
        return a(this.f25487a, locale).getFromLocationName(str, 5);
    }

    List<Address> c(double d, double d2, Locale locale) throws IOException {
        return a(this.f25487a, locale).getFromLocation(d, d2, 5);
    }
}
