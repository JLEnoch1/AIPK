package defpackage;

import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class to5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayMap f26547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayMap f26548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ns3 f26549c;
    private int d;
    private boolean e;

    public final Set a() {
        return this.f26547a.keySet();
    }

    public final void b(pb pbVar, ConnectionResult connectionResult, @Nullable String str) {
        this.f26547a.put(pbVar, connectionResult);
        this.f26548b.put(pbVar, str);
        this.d--;
        if (!connectionResult.E()) {
            this.e = true;
        }
        if (this.d == 0) {
            if (!this.e) {
                this.f26549c.setResult(this.f26548b);
            } else {
                this.f26549c.b(new AvailabilityException(this.f26547a));
            }
        }
    }
}
