package com.netease.nimlib.sdk.nos.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class NosThumbParam implements Serializable {
    public int height;
    public ThumbType thumb = ThumbType.Crop;
    public int width;

    public enum ThumbType implements Serializable {
        Internal,
        Crop,
        External
    }
}
