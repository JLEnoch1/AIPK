package androidx.core.location;

import android.location.Location;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
public final class LocationKt {
    public static final double component1(Location location) {
        pn1.f(location, "<this>");
        return location.getLatitude();
    }

    public static final double component2(Location location) {
        pn1.f(location, "<this>");
        return location.getLongitude();
    }
}
