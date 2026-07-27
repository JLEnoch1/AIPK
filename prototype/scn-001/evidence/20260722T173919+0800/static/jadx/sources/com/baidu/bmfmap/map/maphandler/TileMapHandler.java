package com.baidu.bmfmap.map.maphandler;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.bmfmap.BMFMapController;
import com.baidu.bmfmap.utils.Constants;
import com.baidu.bmfmap.utils.Env;
import com.baidu.bmfmap.utils.IOStreamUtils;
import com.baidu.bmfmap.utils.converter.TypeConverter;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.FileTileProvider;
import com.baidu.mapapi.map.Tile;
import com.baidu.mapapi.map.TileOverlay;
import com.baidu.mapapi.map.TileOverlayOptions;
import com.baidu.mapapi.map.TileProvider;
import com.baidu.mapapi.map.UrlTileProvider;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.Closeable;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class TileMapHandler extends BMapHandler {
    private static final int MAX_LEVEL = 21;
    private static final int MIN_LEVEL = 4;
    private static final String TAG = "TileMapHandler";
    private static final int TILE_TMP = 20971520;
    private int mMaxLevel;
    private int mMinLevel;
    private Tile mOfflineTile;
    private HashMap<String, TileOverlay> mTileOverlayMap;
    private int mTileTmp;
    private String mUrlString;

    public static class TileType {
        public static final int FILE_TILE_PROVIDER_ASYNC = 1;
        public static final int FILE_TILE_PROVIDER_SYNC = 2;
        public static final int URL_TILE_PROVIDER = 0;
    }

    public TileMapHandler(BMFMapController bMFMapController) {
        super(bMFMapController);
        this.mMaxLevel = 21;
        this.mMinLevel = 4;
        this.mTileTmp = TILE_TMP;
        this.mTileOverlayMap = new HashMap<>();
    }

    private void addTile(Context context, MethodCall methodCall, MethodChannel.Result result) {
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "addTile enter");
        }
        BaiduMap baiduMap = this.mMapController.getBaiduMap();
        if (baiduMap == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "null == mBaiduMap");
            }
            result.success(Boolean.FALSE);
            return;
        }
        Map<String, Object> map = (Map) methodCall.arguments();
        if (map == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument is null");
            }
            result.success(Boolean.FALSE);
            return;
        }
        TileOverlayOptions tileOverlayOptions = new TileOverlayOptions();
        String str = (String) new TypeConverter().getValue(map, "id");
        if (str == null) {
            result.success(Boolean.FALSE);
            return;
        }
        Integer num = (Integer) new TypeConverter().getValue(map, "maxZoom");
        if (num != null) {
            this.mMaxLevel = num.intValue();
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "maxZoom:" + num);
            }
        }
        Integer num2 = (Integer) new TypeConverter().getValue(map, "minZoom");
        if (num != null) {
            this.mMinLevel = num2.intValue();
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "minZoom:" + num2);
            }
        }
        Integer num3 = (Integer) new TypeConverter().getValue(map, "maxTileTmp");
        if (num3 != null) {
            this.mTileTmp = num3.intValue();
        }
        Map<String, Object> map2 = (Map) new TypeConverter().getValue(map, "visibleMapBounds");
        if (map2 == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "null == visibleMapBounds");
                return;
            }
            return;
        }
        LatLngBounds latLngBoundsVisibleMapBoundsImp = visibleMapBoundsImp(map2);
        if (latLngBoundsVisibleMapBoundsImp == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "null == latLngBounds");
                return;
            }
            return;
        }
        tileOverlayOptions.setPositionFromBounds(latLngBoundsVisibleMapBoundsImp);
        TileProvider tileProvider = getTileProvider(context, map);
        if (tileProvider == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "null == tileProvider");
            }
            result.success(Boolean.FALSE);
        } else {
            tileOverlayOptions.tileProvider(tileProvider);
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "addTile success");
            }
            this.mTileOverlayMap.put(str, baiduMap.addTileLayer(tileOverlayOptions));
            result.success(Boolean.TRUE);
        }
    }

    private TileProvider getFileTileProvider(final Context context) {
        return new FileTileProvider() { // from class: com.baidu.bmfmap.map.maphandler.TileMapHandler.1
            @Override // com.baidu.mapapi.map.TileProvider
            public int getMaxDisLevel() {
                return 0;
            }

            @Override // com.baidu.mapapi.map.TileProvider
            public int getMinDisLevel() {
                return 0;
            }

            @Override // com.baidu.mapapi.map.FileTileProvider
            public Tile getTile(int i, int i2, int i3) throws Throwable {
                Bitmap fromAssets = TileMapHandler.this.getFromAssets(context, "flutter_assets/resoures/bmflocaltileimage/" + i3 + HXBridgeUtil.SPLIT_MARK + i3 + HXBridgeUtil.UNDERLINE_STR + i + HXBridgeUtil.UNDERLINE_STR + i2 + ".jpg");
                if (fromAssets == null) {
                    return null;
                }
                TileMapHandler.this.mOfflineTile = new Tile(fromAssets.getWidth(), fromAssets.getHeight(), TileMapHandler.this.toRawData(fromAssets));
                fromAssets.recycle();
                return TileMapHandler.this.mOfflineTile;
            }
        };
    }

    private TileProvider getTileProvider(Context context, Map<String, Object> map) {
        Integer num = (Integer) new TypeConverter().getValue(map, "tileLoadType");
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return getUrlTileProvider(context, map);
        }
        if (iIntValue == 1 || iIntValue == 2) {
            return getFileTileProvider(context);
        }
        return null;
    }

    private TileProvider getUrlTileProvider(Context context, Map<String, Object> map) {
        Object obj;
        if (!map.containsKey("url") || (obj = map.get("url")) == null) {
            return null;
        }
        this.mUrlString = (String) obj;
        return new UrlTileProvider() { // from class: com.baidu.bmfmap.map.maphandler.TileMapHandler.2
            @Override // com.baidu.mapapi.map.TileProvider
            public int getMaxDisLevel() {
                return TileMapHandler.this.mMaxLevel;
            }

            @Override // com.baidu.mapapi.map.TileProvider
            public int getMinDisLevel() {
                return TileMapHandler.this.mMinLevel;
            }

            @Override // com.baidu.mapapi.map.UrlTileProvider
            public String getTileUrl() {
                return TileMapHandler.this.mUrlString;
            }
        };
    }

    private void removeTile(Context context, MethodCall methodCall, MethodChannel.Result result) {
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "removeTile enter");
        }
        Map<String, Object> map = (Map) methodCall.arguments();
        if (map == null) {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, "argument is null");
            }
            result.success(Boolean.FALSE);
            return;
        }
        String str = (String) new TypeConverter().getValue(map, "id");
        if (TextUtils.isEmpty(str)) {
            result.success(Boolean.FALSE);
            return;
        }
        TileOverlay tileOverlay = this.mTileOverlayMap.get(str);
        if (tileOverlay == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "remove tile success");
        }
        tileOverlay.removeTileOverlay();
        result.success(Boolean.TRUE);
    }

    private LatLngBounds visibleMapBoundsImp(Map<String, Object> map) {
        if (map.containsKey("northeast") && map.containsKey("southwest")) {
            HashMap map2 = (HashMap) map.get("northeast");
            HashMap map3 = (HashMap) map.get("southwest");
            if (map2 != null && map3 != null && map2.containsKey("latitude") && map2.containsKey("longitude") && map3.containsKey("latitude") && map3.containsKey("longitude")) {
                Double d = (Double) map2.get("latitude");
                Double d2 = (Double) map2.get("longitude");
                Double d3 = (Double) map3.get("latitude");
                Double d4 = (Double) map3.get("longitude");
                if (d != null && d2 != null && d3 != null && d4 != null) {
                    LatLng latLng = new LatLng(d.doubleValue(), d2.doubleValue());
                    LatLng latLng2 = new LatLng(d3.doubleValue(), d4.doubleValue());
                    LatLngBounds.Builder builder = new LatLngBounds.Builder();
                    builder.include(latLng);
                    builder.include(latLng2);
                    return builder.build();
                }
            }
        }
        return null;
    }

    public Bitmap getFromAssets(Context context, String str) throws Throwable {
        InputStream inputStream;
        InputStream inputStreamOpen;
        AssetManager assets = context.getAssets();
        InputStream inputStream2 = null;
        try {
            if (Env.DEBUG.booleanValue()) {
                Log.d(TAG, str);
            }
            inputStreamOpen = assets.open(str);
        } catch (Exception e) {
            e = e;
            inputStream = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
            IOStreamUtils.closeSilently((Closeable) inputStreamOpen);
            return bitmapDecodeStream;
        } catch (Exception e2) {
            inputStream = inputStreamOpen;
            e = e2;
            try {
                e.printStackTrace();
                IOStreamUtils.closeSilently((Closeable) inputStream);
                return null;
            } catch (Throwable th2) {
                th = th2;
                inputStream2 = inputStream;
                IOStreamUtils.closeSilently((Closeable) inputStream2);
                throw th;
            }
        } catch (Throwable th3) {
            inputStream2 = inputStreamOpen;
            th = th3;
            IOStreamUtils.closeSilently((Closeable) inputStream2);
            throw th;
        }
    }

    @Override // com.baidu.bmfmap.map.maphandler.BMapHandler
    public void handlerMethodCallResult(Context context, MethodCall methodCall, MethodChannel.Result result) {
        if (Env.DEBUG.booleanValue()) {
            Log.d(TAG, "handlerMethodCallResult enter");
        }
        String str = methodCall.method;
        str.hashCode();
        if (str.equals(Constants.MethodProtocol.TileMapProtocol.sAddTileMapMethod)) {
            addTile(context, methodCall, result);
        } else if (str.equals(Constants.MethodProtocol.TileMapProtocol.sRemoveTileMapMethod)) {
            removeTile(context, methodCall, result);
        }
    }

    byte[] toRawData(Bitmap bitmap) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getWidth() * bitmap.getHeight() * 4);
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        byteBufferAllocate.clear();
        return bArrArray;
    }
}
