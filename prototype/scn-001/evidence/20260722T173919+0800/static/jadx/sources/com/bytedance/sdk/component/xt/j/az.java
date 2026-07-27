package com.bytedance.sdk.component.xt.j;

/* JADX INFO: loaded from: classes2.dex */
public class az {
    public oq cw;
    private String j;
    public j m;
    public String r;
    public byte[] up;
    private String xt;

    public enum j {
        STRING_TYPE,
        BYTE_ARRAY_TYPE,
        FILE_TYPE
    }

    public az() {
    }

    public String j() {
        return this.j;
    }

    public String xt() {
        return this.xt;
    }

    public az(oq oqVar, String str, j jVar) {
        this.cw = oqVar;
        this.r = str;
        this.m = jVar;
    }

    public static az j(oq oqVar, String str) {
        return new az(oqVar, str, j.STRING_TYPE);
    }

    public static az j(oq oqVar, byte[] bArr) {
        return new az(oqVar, bArr, j.BYTE_ARRAY_TYPE);
    }

    public static az j(oq oqVar, byte[] bArr, String str, String str2) {
        return new az(oqVar, bArr, str, str2, j.FILE_TYPE);
    }

    public az(oq oqVar, byte[] bArr, String str, String str2, j jVar) {
        this.cw = oqVar;
        this.up = bArr;
        this.xt = str;
        this.j = str2;
        this.m = jVar;
    }

    public az(oq oqVar, byte[] bArr, j jVar) {
        this.cw = oqVar;
        this.up = bArr;
        this.m = jVar;
    }
}
