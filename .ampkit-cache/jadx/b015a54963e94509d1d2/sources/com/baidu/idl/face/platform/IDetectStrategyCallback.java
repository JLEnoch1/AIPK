package com.baidu.idl.face.platform;

import com.baidu.idl.face.platform.model.ImageInfo;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public interface IDetectStrategyCallback {
    public static final String IMAGE_KEY_BEST_CROP_IMAGE = "bestCropDetectImage_";
    public static final String IMAGE_KEY_BEST_SRC_IMAGE = "bestSrcDetectImage_";

    void onDetectCompletion(FaceStatusNewEnum faceStatusNewEnum, String str, HashMap<String, ImageInfo> map, HashMap<String, ImageInfo> map2);
}
