package com.hisign.live.vl.sdk;

import com.sun.jna.Structure;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class THIDPoint extends Structure {
    public float x;
    public float y;

    public static class ByReference extends THIDPoint implements Structure.ByReference {
    }

    public static class ByValue extends THIDPoint implements Structure.ByValue {
    }

    public THIDPoint() {
    }

    @Override // com.sun.jna.Structure
    public List<String> getFieldOrder() {
        return Arrays.asList("x", "y");
    }

    public THIDPoint(float f, float f2) {
        this.x = f;
        this.y = f2;
    }
}
