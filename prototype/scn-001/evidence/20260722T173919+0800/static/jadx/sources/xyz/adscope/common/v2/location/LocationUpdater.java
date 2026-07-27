package xyz.adscope.common.v2.location;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import com.baidu.platform.comapi.map.MapController;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import xyz.adscope.common.v2.dev.info.PermissionUtil;
import xyz.adscope.common.v2.location.ILocation;

/* JADX INFO: loaded from: classes6.dex */
class LocationUpdater implements ILocationHolder {
    private final Context mContext;
    private ILocation mLocalLocation;
    private boolean mUpdatePermissionGranted = false;

    private static class LastKnownLocation implements ILocation {
        private final Location mLastKnownLocation;

        @Override // xyz.adscope.common.v2.location.ILocation
        public ILocation.CoordinateType getCoordinateType() {
            return ILocation.CoordinateType.WGS_84;
        }

        @Override // xyz.adscope.common.v2.location.ILocation
        public double getLatitude() {
            return this.mLastKnownLocation.getLatitude();
        }

        @Override // xyz.adscope.common.v2.location.ILocation
        public long getLocationTimestamp() {
            return this.mLastKnownLocation.getTime();
        }

        @Override // xyz.adscope.common.v2.location.ILocation
        public double getLongitude() {
            return this.mLastKnownLocation.getLongitude();
        }

        private LastKnownLocation(Location location) {
            this.mLastKnownLocation = location;
        }
    }

    LocationUpdater(Context context) {
        this.mContext = context.getApplicationContext();
    }

    private boolean isPermissionGranted() {
        Context context = this.mContext;
        if (context != null) {
            return PermissionUtil.isPermissionGranted(context, "android.permission.ACCESS_FINE_LOCATION") || PermissionUtil.isPermissionGranted(this.mContext, "android.permission.ACCESS_COARSE_LOCATION");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getLastKnownLocation$0(Location location, Location location2) {
        return Long.compare(location2.getTime(), location.getTime());
    }

    @Override // xyz.adscope.common.v2.location.ILocationHolder
    @SuppressLint({"MissingPermission"})
    public ILocation getLastKnownLocation() {
        android.location.LocationManager locationManager;
        if (this.mUpdatePermissionGranted && isPermissionGranted() && (locationManager = (android.location.LocationManager) this.mContext.getSystemService(MapController.LOCATION_LAYER_TAG)) != null) {
            List<String> providers = locationManager.getProviders(true);
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = providers.iterator();
            while (it.hasNext()) {
                Location lastKnownLocation = locationManager.getLastKnownLocation(it.next());
                if (lastKnownLocation != null) {
                    arrayList.add(lastKnownLocation);
                }
            }
            if (!arrayList.isEmpty()) {
                Collections.sort(arrayList, new Comparator() { // from class: xyz.adscope.common.v2.location.a
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return LocationUpdater.lambda$getLastKnownLocation$0((Location) obj, (Location) obj2);
                    }
                });
                return new LastKnownLocation((Location) arrayList.get(0));
            }
        }
        return this.mLocalLocation;
    }

    @Override // xyz.adscope.common.v2.location.ILocationHolder
    public void setLocalLocation(ILocation iLocation) {
        this.mLocalLocation = iLocation;
    }

    @Override // xyz.adscope.common.v2.location.ILocationHolder
    public void updatePermissionGranted() {
        this.mUpdatePermissionGranted = true;
    }
}
