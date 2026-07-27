package defpackage;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import com.google.android.gms.location.LocationSettingsRequest;

/* JADX INFO: loaded from: classes3.dex */
public class li3 extends b<a.d.c> {
    public li3(@NonNull Context context) {
        super(context, ry1.f26031c, (a.d) null, new j9());
    }

    public Task1<sy1> x(LocationSettingsRequest locationSettingsRequest) {
        return rr2.a(ry1.f.a(e(), locationSettingsRequest), new sy1());
    }
}
