package com.hisign.live.vl.sdk;

import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class THIDFaceLiveResult extends Structure {
    public Pointer data;
    public THIDFaceInspector faceInspector;
    public int height;
    public float liveScore;
    public int liveStatus;
    public int width;

    public static class ByReference extends THIDFaceLiveResult implements Structure.ByReference {
    }

    public static class ByValue extends THIDFaceLiveResult implements Structure.ByValue {
    }

    @Override // com.sun.jna.Structure
    public List<String> getFieldOrder() {
        return Arrays.asList("liveScore", "liveStatus", "faceInspector", MediaFormat.KEY_WIDTH, MediaFormat.KEY_HEIGHT, "data");
    }
}
