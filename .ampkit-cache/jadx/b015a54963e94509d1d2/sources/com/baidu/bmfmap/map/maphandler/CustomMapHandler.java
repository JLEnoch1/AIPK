package com.baidu.bmfmap.map.maphandler;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.bmfmap.BMFMapController;
import com.baidu.mapapi.map.CustomMapStyleCallBack;
import com.baidu.mapapi.map.MapCustomStyleOptions;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.cj;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.view.FlutterMain;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CustomMapHandler extends BMapHandler {
    public CustomMapHandler(BMFMapController bMFMapController) {
        super(bMFMapController);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d3 A[Catch: IOException -> 0x00cf, TRY_LEAVE, TryCatch #5 {IOException -> 0x00cf, blocks: (B:47:0x00cb, B:51:0x00d3), top: B:63:0x00cb }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String getCustomStyleFilePath(Context context, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        InputStream inputStreamOpen;
        byte[] bArr;
        InputStream inputStream = null;
        try {
        } catch (IOException e) {
            Log.e("TAG", "Close stream failed", e);
        }
        if (str.isEmpty()) {
            return null;
        }
        try {
            try {
                str = FlutterMain.getLookupKeyForAsset(str);
                try {
                    inputStreamOpen = context.getAssets().open(str);
                    try {
                        try {
                            bArr = new byte[inputStreamOpen.available()];
                            inputStreamOpen.read(bArr);
                            context = context.getCacheDir().getAbsolutePath();
                            try {
                                String strSubstring = str.substring(0, str.lastIndexOf(HXBridgeUtil.SPLIT_MARK));
                                File file = new File(context + HXBridgeUtil.SPLIT_MARK + str);
                                if (file.exists()) {
                                    file.delete();
                                }
                                File file2 = new File(context + HXBridgeUtil.SPLIT_MARK + strSubstring);
                                if (!file2.exists()) {
                                    file2.mkdirs();
                                }
                                file.createNewFile();
                                fileOutputStream = new FileOutputStream(file);
                            } catch (IOException e2) {
                                e = e2;
                                fileOutputStream = null;
                            }
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = null;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        context = 0;
                        fileOutputStream = null;
                    }
                } catch (IOException e4) {
                    e = e4;
                    context = 0;
                    fileOutputStream = null;
                }
            } catch (IOException e5) {
                e = e5;
                context = 0;
                str = null;
                fileOutputStream = null;
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
        try {
            fileOutputStream.write(bArr);
            inputStreamOpen.close();
            fileOutputStream.close();
        } catch (IOException e6) {
            e = e6;
            inputStream = inputStreamOpen;
            context = context;
            try {
                Log.e("TAG", "Copy file failed", e);
                if (inputStream != null) {
                    inputStream.close();
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
            } catch (Throwable th3) {
                th = th3;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e7) {
                        Log.e("TAG", "Close stream failed", e7);
                        throw th;
                    }
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = inputStreamOpen;
            if (inputStream != null) {
            }
            if (fileOutputStream != null) {
            }
            throw th;
        }
        return context + HXBridgeUtil.SPLIT_MARK + str;
    }

    private void setCustomMapStyleEnable(MethodCall methodCall, MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey(cj.q)) {
            result.success(Boolean.FALSE);
            return;
        }
        boolean zBooleanValue = ((Boolean) map.get(cj.q)).booleanValue();
        BMFMapController bMFMapController = this.mMapController;
        if (bMFMapController == null || bMFMapController.getFlutterMapViewWrapper() == null) {
            return;
        }
        this.mMapController.getFlutterMapViewWrapper().setCustomMapStyleEnable(zBooleanValue);
        result.success(Boolean.TRUE);
    }

    private void setCustomMapStylePath(Context context, MethodCall methodCall, MethodChannel.Result result) throws Throwable {
        Map map = (Map) methodCall.arguments();
        if (map == null || context == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (!map.containsKey(FileAttachment.KEY_PATH) || !map.containsKey(Constants.KEY_MODE)) {
            result.success(Boolean.FALSE);
            return;
        }
        String str = (String) map.get(FileAttachment.KEY_PATH);
        if (str.isEmpty()) {
            result.success(Boolean.FALSE);
            return;
        }
        String customStyleFilePath = getCustomStyleFilePath(context, str);
        if (TextUtils.isEmpty(customStyleFilePath)) {
            result.success(Boolean.FALSE);
            return;
        }
        BMFMapController bMFMapController = this.mMapController;
        if (bMFMapController == null || bMFMapController.getFlutterMapViewWrapper() == null) {
            return;
        }
        this.mMapController.getFlutterMapViewWrapper().setCustomMapStylePath(customStyleFilePath);
        result.success(Boolean.TRUE);
    }

    private void setMapCustomStyle(MethodCall methodCall, final MethodChannel.Result result) {
        Map map = (Map) methodCall.arguments();
        if (map == null) {
            result.success(Boolean.FALSE);
            return;
        }
        if (map.containsKey("customMapStyleOption")) {
            Map map2 = (Map) map.get("customMapStyleOption");
            if (map2.containsKey("customMapStyleID") && map2.containsKey("customMapStyleFilePath")) {
                String str = (String) map2.get("customMapStyleID");
                String str2 = (String) map2.get("customMapStyleFilePath");
                if (str.isEmpty() && str2.isEmpty()) {
                    return;
                }
                MapCustomStyleOptions mapCustomStyleOptions = new MapCustomStyleOptions();
                mapCustomStyleOptions.customStyleId(str);
                mapCustomStyleOptions.localCustomStylePath(str2);
                final HashMap map3 = new HashMap();
                BMFMapController bMFMapController = this.mMapController;
                if (bMFMapController == null || bMFMapController.getFlutterMapViewWrapper() == null) {
                    return;
                }
                this.mMapController.getFlutterMapViewWrapper().setMapCustomStyle(mapCustomStyleOptions, new CustomMapStyleCallBack() { // from class: com.baidu.bmfmap.map.maphandler.CustomMapHandler.1
                    @Override // com.baidu.mapapi.map.CustomMapStyleCallBack
                    public boolean onCustomMapStyleLoadFailed(int i, String str3, String str4) {
                        map3.put("errorCode", String.valueOf(i));
                        map3.put("errorPath", str4);
                        result.success(map3);
                        return false;
                    }

                    @Override // com.baidu.mapapi.map.CustomMapStyleCallBack
                    public boolean onCustomMapStyleLoadSuccess(boolean z, String str3) {
                        map3.put("styHasUpdate", String.valueOf(z));
                        map3.put("successPath", str3);
                        result.success(map3);
                        return false;
                    }

                    @Override // com.baidu.mapapi.map.CustomMapStyleCallBack
                    public boolean onPreLoadLastCustomMapStyle(String str3) {
                        map3.put("preloadPath", str3);
                        result.success(map3);
                        return false;
                    }
                });
            }
        }
    }

    @Override // com.baidu.bmfmap.map.maphandler.BMapHandler
    public void handlerMethodCallResult(Context context, MethodCall methodCall, MethodChannel.Result result) throws Throwable {
        if (methodCall == null) {
            result.success(Boolean.FALSE);
        }
        String str = methodCall.method;
        if (TextUtils.isEmpty(str)) {
            result.success(Boolean.FALSE);
            return;
        }
        str.hashCode();
        switch (str) {
            case "flutter_bmfmap/map/setCustomMapStyleWithOption":
                setMapCustomStyle(methodCall, result);
                break;
            case "flutter_bmfmap/map/setCustomMapStylePath":
                setCustomMapStylePath(context, methodCall, result);
                break;
            case "flutter_bmfmap/map/setCustomMapStyleEnable":
                setCustomMapStyleEnable(methodCall, result);
                break;
        }
    }
}
