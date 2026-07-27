package com.hisign.live.vl.sdk;

import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.sun.jna.Structure;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class THIDFaceRect extends Structure {
    public float confidence;
    public float height;
    public float width;
    public float x;
    public float y;

    public static class ByReference extends THIDFaceRect implements Structure.ByReference {
    }

    public static class ByValue extends THIDFaceRect implements Structure.ByValue {
    }

    public THIDFaceRect() {
    }

    @Override // com.sun.jna.Structure
    public List<String> getFieldOrder() {
        return Arrays.asList("x", "y", MediaFormat.KEY_WIDTH, MediaFormat.KEY_HEIGHT, "confidence");
    }

    public THIDFaceRect(float f, float f2, float f3, float f4, float f5) {
        this.x = f;
        this.y = f2;
        this.width = f3;
        this.height = f4;
        this.confidence = f5;
    }
}
