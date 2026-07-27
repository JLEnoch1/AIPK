package com.hisign.live.vl.sdk;

import com.sun.jna.Structure;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class THIDFacePose extends Structure {
    public float pitch;
    public float roll;
    public float yaw;

    public static class ByReference extends THIDFacePose implements Structure.ByReference {
    }

    public static class ByValue extends THIDFacePose implements Structure.ByValue {
    }

    public THIDFacePose() {
    }

    @Override // com.sun.jna.Structure
    public List<String> getFieldOrder() {
        return Arrays.asList("yaw", "pitch", "roll");
    }

    public THIDFacePose(THIDPoint tHIDPoint, THIDPoint tHIDPoint2, THIDPoint tHIDPoint3, THIDPoint tHIDPoint4, THIDPoint tHIDPoint5) {
        this.yaw = this.yaw;
        this.pitch = this.pitch;
        this.roll = this.roll;
    }
}
