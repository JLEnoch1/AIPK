package com.hisign.live.vl.sdk;

import com.sun.jna.Structure;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class THIDFaceInspector extends Structure {
    public int actionState;
    public int eyeState;
    public int faceNum;
    public THIDFacePoint facePoint;
    public THIDFacePose facePose;
    public THIDFaceRect faceRect;
    public int faceType;
    public int mouthState;

    public static class ByReference extends THIDFaceInspector implements Structure.ByReference {
    }

    public static class ByValue extends THIDFaceInspector implements Structure.ByValue {
    }

    public THIDFaceInspector() {
    }

    @Override // com.sun.jna.Structure
    public List<String> getFieldOrder() {
        return Arrays.asList("faceNum", "actionState", "mouthState", "eyeState", "faceType", "faceRect", "facePoint", "facePose");
    }

    public THIDFaceInspector(int i, int i2, int i3, int i4, int i5, THIDFaceRect tHIDFaceRect, THIDFacePoint tHIDFacePoint, THIDFacePose tHIDFacePose) {
        this.faceNum = i;
        this.actionState = i2;
        this.mouthState = i3;
        this.eyeState = i4;
        this.faceType = i5;
        this.faceRect = tHIDFaceRect;
        this.facePoint = tHIDFacePoint;
        this.facePose = tHIDFacePose;
    }
}
