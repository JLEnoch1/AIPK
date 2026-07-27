package defpackage;

import com.baseflow.geolocator.location.LocationAccuracy;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class hy1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LocationAccuracy f22037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f22038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f22039c;

    private hy1(LocationAccuracy locationAccuracy, long j, long j2) {
        this.f22037a = locationAccuracy;
        this.f22038b = j;
        this.f22039c = j2;
    }

    public static hy1 d(Map<String, Object> map) {
        if (map == null) {
            return new hy1(LocationAccuracy.best, 0L, PushUIConfig.dismissTime);
        }
        Integer num = (Integer) map.get("accuracy");
        Integer num2 = (Integer) map.get("distanceFilter");
        Integer num3 = (Integer) map.get("timeInterval");
        LocationAccuracy locationAccuracy = LocationAccuracy.best;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                locationAccuracy = LocationAccuracy.lowest;
            } else if (iIntValue == 1) {
                locationAccuracy = LocationAccuracy.low;
            } else if (iIntValue == 2) {
                locationAccuracy = LocationAccuracy.medium;
            } else if (iIntValue == 3) {
                locationAccuracy = LocationAccuracy.high;
            } else if (iIntValue == 5) {
                locationAccuracy = LocationAccuracy.bestForNavigation;
            }
        }
        return new hy1(locationAccuracy, num2 != null ? num2.intValue() : 0L, num3 != null ? num3.intValue() : PushUIConfig.dismissTime);
    }

    public LocationAccuracy a() {
        return this.f22037a;
    }

    public long b() {
        return this.f22038b;
    }

    public long c() {
        return this.f22039c;
    }
}
