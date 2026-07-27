package com.baidu.bmfmap.map.overlayhandler;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.baidu.bmfmap.BMFMapController;
import com.baidu.bmfmap.cluster.clustering.Cluster;
import com.baidu.bmfmap.cluster.clustering.ClusterItem;
import com.baidu.bmfmap.cluster.clustering.ClusterManager;
import com.baidu.bmfmap.map.MapListener;
import com.baidu.bmfmap.utils.Constants;
import com.baidu.bmfmap.utils.Env;
import com.baidu.bmfmap.utils.converter.FlutterDataConveter;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.model.LatLng;
import com.huawei.hms.push.constant.RemoteMessageConst;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MarkerClusterHandler extends OverlayHandler implements ClusterManager.OnClusterClickListener<MyItem>, ClusterManager.OnClusterItemClickListener<MyItem> {
    private static final String TAG = "MarkerClusterHandler";
    private ClusterManager mClusterManager;

    public class MyItem implements ClusterItem {
        private Bundle mExtraInfo;
        private final BitmapDescriptor mIcon;
        private final LatLng mPosition;

        @Override // com.baidu.bmfmap.cluster.clustering.ClusterItem
        public BitmapDescriptor getBitmapDescriptor() {
            return this.mIcon;
        }

        @Override // com.baidu.bmfmap.cluster.clustering.ClusterItem
        public Bundle getExtras() {
            return this.mExtraInfo;
        }

        @Override // com.baidu.bmfmap.cluster.clustering.ClusterItem
        public LatLng getPosition() {
            return this.mPosition;
        }

        private MyItem(LatLng latLng, BitmapDescriptor bitmapDescriptor, Bundle bundle) {
            this.mPosition = latLng;
            this.mIcon = bitmapDescriptor;
            this.mExtraInfo = bundle;
        }
    }

    public MarkerClusterHandler(BMFMapController bMFMapController) {
        super(bMFMapController);
        this.mClusterManager = new ClusterManager(bMFMapController.getContext(), this.mBaiduMap);
        MapListener mapListener = bMFMapController.getMapListener();
        if (mapListener != null) {
            mapListener.setOnClusterMarkerClickListener(this.mClusterManager);
            mapListener.setOnClusterMapStatusChangeListener(this.mClusterManager);
            this.mClusterManager.setOnClusterClickListener(this);
            this.mClusterManager.setOnClusterItemClickListener(this);
        }
    }

    private boolean addClusters(MethodCall methodCall) {
        Map map;
        LatLng latLngMapToLatlng;
        Bitmap bitmapDecodeByteArray;
        BitmapDescriptor bitmapDescriptorFromBitmap;
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "addClusters enter");
        }
        if (methodCall == null || this.mClusterManager == null || (map = (Map) methodCall.arguments()) == null || !map.containsKey("clusterInfos")) {
            return false;
        }
        List<Map> list = (List) map.get("clusterInfos");
        ArrayList arrayList = new ArrayList();
        for (Map map2 : list) {
            if (map2 != null && (latLngMapToLatlng = FlutterDataConveter.mapToLatlng((Map) map2.get("coordinate"))) != null) {
                String str = map2.containsKey(RemoteMessageConst.Notification.ICON) ? (String) map2.get(RemoteMessageConst.Notification.ICON) : null;
                byte[] bArr = map2.containsKey("iconData") ? (byte[]) map2.get("iconData") : null;
                if (!TextUtils.isEmpty(str)) {
                    bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromAsset("flutter_assets/" + str);
                } else {
                    if (bArr == null || bArr.length <= 0 || (bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length)) == null) {
                        return false;
                    }
                    bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromBitmap(bitmapDecodeByteArray);
                }
                if (bitmapDescriptorFromBitmap == null) {
                    return false;
                }
                Bundle bundle = new Bundle();
                if (!TextUtils.isEmpty(str)) {
                    bundle.putString(RemoteMessageConst.Notification.ICON, str);
                }
                if (bArr != null && bArr.length > 0) {
                    bundle.putByteArray("iconData", bArr);
                }
                arrayList.add(new MyItem(latLngMapToLatlng, bitmapDescriptorFromBitmap, bundle));
            }
        }
        if (arrayList.size() != 0) {
            this.mClusterManager.addItems(arrayList);
            return true;
        }
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "items is null");
        }
        return false;
    }

    private boolean cleanCluster(MethodCall methodCall) {
        ClusterManager clusterManager;
        if (methodCall == null || (clusterManager = this.mClusterManager) == null) {
            return false;
        }
        clusterManager.clearItems();
        this.mClusterManager.cluster();
        return true;
    }

    private HashMap<String, Object> getClusterInfo(LatLng latLng, Bundle bundle, boolean z) {
        HashMap<String, Object> map = new HashMap<>();
        HashMap<String, Object> map2 = new HashMap<>();
        HashMap map3 = new HashMap();
        map3.put("latitude", Double.valueOf(latLng.latitude));
        map3.put("longitude", Double.valueOf(latLng.longitude));
        map2.put("coordinate", map3);
        String string = bundle.getString(RemoteMessageConst.Notification.ICON);
        byte[] byteArray = bundle.getByteArray("iconData");
        if (TextUtils.isEmpty(string) && (byteArray == null || byteArray.length <= 0)) {
            return null;
        }
        if (!TextUtils.isEmpty(string)) {
            map2.put(RemoteMessageConst.Notification.ICON, string);
        }
        HashMap map4 = new HashMap();
        if (byteArray != null && byteArray.length > 0) {
            map4.put("data", byteArray);
            map2.put("iconData", map4);
        }
        if (!z) {
            return map2;
        }
        map.put("clusterInfo", map2);
        return map;
    }

    private boolean setMaxDistanceZoom(MethodCall methodCall) {
        Map map;
        Integer num;
        if (methodCall == null || this.mClusterManager == null || (map = (Map) methodCall.arguments()) == null || !map.containsKey("maxDistanceInDP") || (num = (Integer) map.get("maxDistanceInDP")) == null) {
            return false;
        }
        this.mClusterManager.setMaxDistanceZoom(num.intValue());
        return true;
    }

    private boolean updateCluster(MethodCall methodCall) {
        ClusterManager clusterManager;
        if (methodCall == null || (clusterManager = this.mClusterManager) == null) {
            return false;
        }
        clusterManager.clearItems();
        boolean zAddClusters = addClusters(methodCall);
        if (zAddClusters) {
            this.mClusterManager.cluster();
        }
        return zAddClusters;
    }

    @Override // com.baidu.bmfmap.map.overlayhandler.OverlayHandler
    public void handlerMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        boolean zUpdateCluster;
        if (methodCall == null) {
            result.success(Boolean.FALSE);
            return;
        }
        String str = methodCall.method;
        if (TextUtils.isEmpty(str)) {
            result.success(Boolean.FALSE);
            return;
        }
        str.hashCode();
        zUpdateCluster = false;
        switch (str) {
            case "flutter_bmfmap/marker/updateClusters":
                zUpdateCluster = updateCluster(methodCall);
                break;
            case "flutter_bmfmap/marker/cleanCluster":
                zUpdateCluster = cleanCluster(methodCall);
                break;
            case "flutter_bmfmap/marker/setClusterMaxZoomDistance":
                zUpdateCluster = setMaxDistanceZoom(methodCall);
                break;
            case "flutter_bmfmap/marker/setClusterCoordinates":
                zUpdateCluster = addClusters(methodCall);
                break;
        }
        result.success(Boolean.valueOf(zUpdateCluster));
    }

    @Override // com.baidu.bmfmap.cluster.clustering.ClusterManager.OnClusterClickListener
    public boolean onClusterClick(Cluster<MyItem> cluster) {
        if (this.mMapController == null) {
            return false;
        }
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        MethodChannel methodChannel = this.mMapController.getMethodChannel();
        if (cluster == null || methodChannel == null) {
            return false;
        }
        for (T t : cluster.getItems()) {
            LatLng position = t.getPosition();
            Bundle extras = t.getExtras();
            if (position != null && extras != null) {
                arrayList.add(getClusterInfo(position, extras, false));
            }
        }
        map.put("clusterInfoList", arrayList);
        map.put("size", Integer.valueOf(cluster.getSize()));
        methodChannel.invokeMethod(Constants.MethodProtocol.ClusterProtocol.CLUSTER_CLICK_METHOD, map, new MethodChannel.Result() { // from class: com.baidu.bmfmap.map.overlayhandler.MarkerClusterHandler.1
            @Override // io.flutter.plugin.common.MethodChannel.Result
            public void error(@NonNull String str, @Nullable String str2, @Nullable Object obj) {
                if (Env.DEBUG.booleanValue()) {
                    Log.d(MarkerClusterHandler.TAG, "onClusterClick error:  errorCode : " + str + " errorMessage: " + str2);
                }
            }

            @Override // io.flutter.plugin.common.MethodChannel.Result
            public void notImplemented() {
            }

            @Override // io.flutter.plugin.common.MethodChannel.Result
            public void success(@Nullable Object obj) {
                if (Env.DEBUG.booleanValue()) {
                    Log.d(MarkerClusterHandler.TAG, "onClusterClick methodChannel is success: ");
                }
            }
        });
        return true;
    }

    @Override // com.baidu.bmfmap.cluster.clustering.ClusterManager.OnClusterItemClickListener
    public boolean onClusterItemClick(MyItem myItem) {
        HashMap<String, Object> clusterInfo;
        BMFMapController bMFMapController = this.mMapController;
        if (bMFMapController == null) {
            return false;
        }
        MethodChannel methodChannel = bMFMapController.getMethodChannel();
        if (myItem != null && methodChannel != null) {
            LatLng position = myItem.getPosition();
            Bundle extras = myItem.getExtras();
            if (position == null || extras == null || (clusterInfo = getClusterInfo(position, extras, true)) == null) {
                return false;
            }
            methodChannel.invokeMethod(Constants.MethodProtocol.ClusterProtocol.CLUSTER_CLICK_ITEM_METHOD, clusterInfo, new MethodChannel.Result() { // from class: com.baidu.bmfmap.map.overlayhandler.MarkerClusterHandler.2
                @Override // io.flutter.plugin.common.MethodChannel.Result
                public void error(@NonNull String str, @Nullable String str2, @Nullable Object obj) {
                    if (Env.DEBUG.booleanValue()) {
                        Log.d(MarkerClusterHandler.TAG, "onClusterItemClick error:  errorCode : " + str + " errorMessage: " + str2);
                    }
                }

                @Override // io.flutter.plugin.common.MethodChannel.Result
                public void notImplemented() {
                }

                @Override // io.flutter.plugin.common.MethodChannel.Result
                public void success(@Nullable Object obj) {
                    if (Env.DEBUG.booleanValue()) {
                        Log.d(MarkerClusterHandler.TAG, "onClusterItemClick methodChannel is success: ");
                    }
                }
            });
            return true;
        }
        return false;
    }
}
