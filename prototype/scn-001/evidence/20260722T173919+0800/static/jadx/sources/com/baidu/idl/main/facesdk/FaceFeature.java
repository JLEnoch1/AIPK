package com.baidu.idl.main.facesdk;

import android.content.Context;
import android.util.Log;
import com.baidu.idl.main.facesdk.callback.Callback;
import com.baidu.idl.main.facesdk.model.BDFaceImageInstance;
import com.baidu.idl.main.facesdk.model.BDFaceInstance;
import com.baidu.idl.main.facesdk.model.BDFaceSDKCommon;
import com.baidu.idl.main.facesdk.model.Feature;
import com.baidu.idl.main.facesdk.utils.FileUitls;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FaceFeature {
    private static final String TAG = "FaceFeature";
    private BDFaceInstance bdFaceInstance;

    public FaceFeature(BDFaceInstance bDFaceInstance) {
        if (bDFaceInstance == null) {
            return;
        }
        this.bdFaceInstance = bDFaceInstance;
    }

    private native float nativeFeature(long j, int i, BDFaceImageInstance bDFaceImageInstance, float[] fArr, byte[] bArr);

    private native float nativeFeatureCompare(long j, int i, byte[] bArr, byte[] bArr2, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public native int nativeFeatureModelInit(long j, byte[] bArr, int i);

    private native ArrayList<Feature> nativeFeatureSearch(long j, byte[] bArr, int i, int i2, int i3);

    private native float nativeRGBDFeature(long j, int i, BDFaceImageInstance bDFaceImageInstance, BDFaceImageInstance bDFaceImageInstance2, float[] fArr, byte[] bArr);

    private native int nativeUninitModel(long j);

    private native int nativefeaturePush(List<? extends Feature> list);

    public float feature(BDFaceSDKCommon.FeatureType featureType, BDFaceImageInstance bDFaceImageInstance, float[] fArr, byte[] bArr) {
        if (featureType == null || fArr == null || bArr == null || bDFaceImageInstance == null || fArr.length < 0) {
            Log.v(TAG, "Parameter is null");
            return -1.0f;
        }
        long index = this.bdFaceInstance.getIndex();
        if (index == 0) {
            return -1.0f;
        }
        return nativeFeature(index, featureType.ordinal(), bDFaceImageInstance, fArr, bArr);
    }

    public float featureCompare(BDFaceSDKCommon.FeatureType featureType, byte[] bArr, byte[] bArr2, boolean z) {
        if (featureType == null || bArr == null || bArr2 == null) {
            Log.v(TAG, "Parameter is null");
            return -1.0f;
        }
        long index = this.bdFaceInstance.getIndex();
        if (index == 0) {
            return -1.0f;
        }
        return nativeFeatureCompare(index, featureType.ordinal(), bArr, bArr2, z ? 1 : 0);
    }

    public int featurePush(List<? extends Feature> list) {
        throw new RuntimeException("face sdk use aikl error");
    }

    public float featureRGBD(BDFaceSDKCommon.FeatureType featureType, BDFaceImageInstance bDFaceImageInstance, BDFaceImageInstance bDFaceImageInstance2, float[] fArr, byte[] bArr) {
        if (featureType == null || fArr == null || bArr == null || bDFaceImageInstance == null || bDFaceImageInstance2 == null || fArr.length < 0) {
            Log.v(TAG, "Parameter is null");
            return -1.0f;
        }
        long index = this.bdFaceInstance.getIndex();
        if (index == 0) {
            return -1.0f;
        }
        return nativeRGBDFeature(index, featureType.ordinal(), bDFaceImageInstance, bDFaceImageInstance2, fArr, bArr);
    }

    public ArrayList<Feature> featureSearch(byte[] bArr, BDFaceSDKCommon.FeatureType featureType, int i, boolean z) {
        throw new RuntimeException("face sdk use aikl error");
    }

    public void initModel(final Context context, final String str, final String str2, String str3, final Callback callback) {
        FaceQueue.getInstance().execute(new Runnable() { // from class: com.baidu.idl.main.facesdk.FaceFeature.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                int iNativeFeatureModelInit;
                if (context == null) {
                    callback.onResponse(1, "没有初始化上下文");
                    return;
                }
                long index = FaceFeature.this.bdFaceInstance.getIndex();
                if (index == 0) {
                    return;
                }
                byte[] modelContent = FileUitls.getModelContent(context, str);
                int iNativeFeatureModelInit2 = -1;
                if (modelContent.length != 0) {
                    iNativeFeatureModelInit = FaceFeature.this.nativeFeatureModelInit(index, modelContent, BDFaceSDKCommon.FeatureType.BDFACE_FEATURE_TYPE_ID_PHOTO.ordinal());
                    if (iNativeFeatureModelInit != 0) {
                        callback.onResponse(iNativeFeatureModelInit, "证件照识别模型加载失败");
                        return;
                    }
                } else {
                    iNativeFeatureModelInit = -1;
                }
                byte[] modelContent2 = FileUitls.getModelContent(context, str2);
                if (modelContent2.length != 0 && (iNativeFeatureModelInit2 = FaceFeature.this.nativeFeatureModelInit(index, modelContent2, BDFaceSDKCommon.FeatureType.BDFACE_FEATURE_TYPE_LIVE_PHOTO.ordinal())) != 0) {
                    callback.onResponse(iNativeFeatureModelInit2, "Vis 识别模型加载失败");
                    return;
                }
                if (iNativeFeatureModelInit == 0 || iNativeFeatureModelInit2 == 0) {
                    callback.onResponse(0, "识别模型加载成功");
                } else {
                    callback.onResponse(1, "识别模型加载失败");
                }
                Log.v(FaceFeature.TAG, "FaceFeature initModel");
            }
        });
    }

    public int uninitModel() {
        long index = this.bdFaceInstance.getIndex();
        if (index == 0) {
            return -1;
        }
        return nativeUninitModel(index);
    }

    public FaceFeature() {
        BDFaceInstance bDFaceInstance = new BDFaceInstance();
        this.bdFaceInstance = bDFaceInstance;
        bDFaceInstance.getDefautlInstance();
    }

    public void initModel(final Context context, final String str, final String str2, final String str3, final String str4, final Callback callback) {
        FaceQueue.getInstance().execute(new Runnable() { // from class: com.baidu.idl.main.facesdk.FaceFeature.2
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                if (str.length() == 0 && str2.length() == 0 && str3.length() == 0 && str4.length() == 0) {
                    Log.v(FaceFeature.TAG, "FaceFeature未设置模型路径");
                    callback.onResponse(1, "FaceFeature未设置模型路径");
                    return;
                }
                if (context == null) {
                    callback.onResponse(1, "没有初始化上下文");
                    return;
                }
                long index = FaceFeature.this.bdFaceInstance.getIndex();
                if (index == 0) {
                    return;
                }
                if (str.length() != 0) {
                    byte[] modelContent = FileUitls.getModelContent(context, str);
                    if (modelContent.length == 0) {
                        Log.v(FaceFeature.TAG, "证件照识别模型读取失败");
                        callback.onResponse(-1, "证件照识别模型读取失败");
                        return;
                    }
                    int iNativeFeatureModelInit = FaceFeature.this.nativeFeatureModelInit(index, modelContent, BDFaceSDKCommon.FeatureType.BDFACE_FEATURE_TYPE_ID_PHOTO.ordinal());
                    if (iNativeFeatureModelInit != 0) {
                        Log.v(FaceFeature.TAG, "证件照识别模型加载失败: " + iNativeFeatureModelInit);
                        callback.onResponse(iNativeFeatureModelInit, "证件照识别模型加载失败");
                        return;
                    }
                }
                if (str2.length() != 0) {
                    byte[] modelContent2 = FileUitls.getModelContent(context, str2);
                    if (modelContent2.length == 0) {
                        Log.v(FaceFeature.TAG, "生活照识别模型读取失败");
                        callback.onResponse(-1, "生活照识别模型读取失败");
                        return;
                    }
                    int iNativeFeatureModelInit2 = FaceFeature.this.nativeFeatureModelInit(index, modelContent2, BDFaceSDKCommon.FeatureType.BDFACE_FEATURE_TYPE_LIVE_PHOTO.ordinal());
                    if (iNativeFeatureModelInit2 != 0) {
                        Log.v(FaceFeature.TAG, "生活照识别模型加载失败: " + iNativeFeatureModelInit2);
                        callback.onResponse(iNativeFeatureModelInit2, "生活照识别模型加载失败");
                        return;
                    }
                }
                if (str3.length() != 0) {
                    byte[] modelContent3 = FileUitls.getModelContent(context, str3);
                    if (modelContent3.length == 0) {
                        Log.v(FaceFeature.TAG, "Nir识别模型读取失败");
                        callback.onResponse(-1, "Nir识别模型读取失败");
                        return;
                    }
                    int iNativeFeatureModelInit3 = FaceFeature.this.nativeFeatureModelInit(index, modelContent3, BDFaceSDKCommon.FeatureType.BDFACE_FEATURE_TYPE_NIR.ordinal());
                    if (iNativeFeatureModelInit3 != 0) {
                        Log.v(FaceFeature.TAG, "Nir识别模型加载失败: " + iNativeFeatureModelInit3);
                        callback.onResponse(iNativeFeatureModelInit3, "Nir识别模型加载失败");
                        return;
                    }
                }
                if (str4.length() != 0) {
                    byte[] modelContent4 = FileUitls.getModelContent(context, str4);
                    if (modelContent4.length == 0) {
                        Log.v(FaceFeature.TAG, "rgbd识别模型读取失败");
                        callback.onResponse(-1, "rgbd识别模型读取失败");
                        return;
                    }
                    int iNativeFeatureModelInit4 = FaceFeature.this.nativeFeatureModelInit(index, modelContent4, BDFaceSDKCommon.FeatureType.BDFACE_FEATURE_TYPE_RGBD.ordinal());
                    if (iNativeFeatureModelInit4 != 0) {
                        Log.v(FaceFeature.TAG, "rgbd识别模型加载失败: " + iNativeFeatureModelInit4);
                        callback.onResponse(iNativeFeatureModelInit4, "rgbd识别模型加载失败");
                        return;
                    }
                }
                Log.v(FaceFeature.TAG, "FaceFeature initModel");
                callback.onResponse(0, "识别模型加载成功");
            }
        });
    }
}
