package com.baidu.idl.face.platform.decode;

import android.graphics.Bitmap;
import android.util.Log;
import com.baidu.idl.face.platform.FaceConfig;
import com.baidu.idl.face.platform.FaceSDKManager;
import com.baidu.idl.face.platform.model.FaceExtInfo;
import com.baidu.idl.face.platform.model.ImageInfo;
import com.baidu.idl.face.platform.utils.BitmapUtils;
import com.baidu.idl.main.facesdk.FaceInfo;
import com.baidu.idl.main.facesdk.model.BDFaceImageInstance;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class FaceModuleNew {
    private static final String TAG = "FaceModuleNew";
    private FaceConfig mFaceConfig;
    private FaceExtInfo mFaceExtInfo;
    private FaceExtInfo[] mFaceExtInfos;

    public ArrayList<ImageInfo> getDetectBestCropImageList(FaceExtInfo faceExtInfo, BDFaceImageInstance bDFaceImageInstance) {
        if (faceExtInfo == null) {
            Log.e(TAG, "faceInfo == null");
            return null;
        }
        if (bDFaceImageInstance == null) {
            Log.e(TAG, "cropInstance == null");
            return null;
        }
        ArrayList<ImageInfo> arrayList = new ArrayList<>();
        ImageInfo imageInfo = new ImageInfo();
        Bitmap instaceBmp = BitmapUtils.getInstaceBmp(bDFaceImageInstance);
        FaceConfig faceConfig = this.mFaceConfig;
        int secType = faceConfig != null ? faceConfig.getSecType() : 0;
        byte[] bArrCompressImage = FaceSDKManager.getInstance().compressImage(instaceBmp, 90);
        String strBitmapToBase64 = FaceSDKManager.getInstance().bitmapToBase64(bArrCompressImage);
        if (strBitmapToBase64 != null && strBitmapToBase64.length() > 0) {
            strBitmapToBase64 = strBitmapToBase64.replace("\\/", HXBridgeUtil.SPLIT_MARK);
        }
        imageInfo.setBase64(strBitmapToBase64);
        if (secType == 1) {
            imageInfo.setSecBase64(FaceSDKManager.getInstance().imageSec(bArrCompressImage).replaceAll("\n", ""));
        }
        arrayList.add(imageInfo);
        if (instaceBmp != null) {
            instaceBmp.recycle();
        }
        return arrayList;
    }

    public ArrayList<ImageInfo> getDetectBestSrcImageList(FaceExtInfo faceExtInfo, BDFaceImageInstance bDFaceImageInstance) {
        int secType;
        Bitmap bitmapScaleImage;
        if (faceExtInfo == null) {
            Log.e(TAG, "faceInfo == null");
            return null;
        }
        if (bDFaceImageInstance == null) {
            Log.e(TAG, "imageInstance == null");
            return null;
        }
        ArrayList<ImageInfo> arrayList = new ArrayList<>();
        ImageInfo imageInfo = new ImageInfo();
        Bitmap instaceBmp = BitmapUtils.getInstaceBmp(bDFaceImageInstance);
        if (this.mFaceConfig != null) {
            bitmapScaleImage = FaceSDKManager.getInstance().scaleImage(instaceBmp, this.mFaceConfig.getScale());
            secType = this.mFaceConfig.getSecType();
        } else {
            secType = 0;
            bitmapScaleImage = instaceBmp;
        }
        byte[] bArrCompressImage = FaceSDKManager.getInstance().compressImage(bitmapScaleImage, 90);
        String strBitmapToBase64 = FaceSDKManager.getInstance().bitmapToBase64(bArrCompressImage);
        if (strBitmapToBase64 != null && strBitmapToBase64.length() > 0) {
            strBitmapToBase64 = strBitmapToBase64.replace("\\/", HXBridgeUtil.SPLIT_MARK);
        }
        imageInfo.setBase64(strBitmapToBase64);
        if (secType == 1) {
            imageInfo.setSecBase64(FaceSDKManager.getInstance().imageSec(bArrCompressImage).replaceAll("\n", ""));
        }
        arrayList.add(imageInfo);
        if (bitmapScaleImage != null) {
            bitmapScaleImage.recycle();
        }
        if (instaceBmp != null) {
            instaceBmp.recycle();
        }
        return arrayList;
    }

    public FaceExtInfo[] getFaceExtInfo(FaceInfo[] faceInfoArr) {
        if (this.mFaceExtInfos == null) {
            this.mFaceExtInfos = new FaceExtInfo[1];
            this.mFaceExtInfo = new FaceExtInfo();
        }
        if (faceInfoArr == null || faceInfoArr.length <= 0) {
            this.mFaceExtInfos[0] = null;
        } else {
            if (this.mFaceExtInfo == null) {
                this.mFaceExtInfo = new FaceExtInfo();
            }
            this.mFaceExtInfo.addFaceInfo(faceInfoArr[0]);
            this.mFaceExtInfos[0] = this.mFaceExtInfo;
        }
        return this.mFaceExtInfos;
    }

    public void setFaceConfig(FaceConfig faceConfig) {
        this.mFaceConfig = faceConfig;
    }
}
