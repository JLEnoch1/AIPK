package com.baidu.idl.main.facesdk.model;

/* JADX INFO: loaded from: classes.dex */
public class BDFaceInstance {
    private long index = 0;

    private native long nativeCreateInstance();

    private native long nativeGetDefautlInstance();

    private void setIndex(long j) {
        this.index = j;
    }

    public void creatInstance() {
        long jNativeCreateInstance = nativeCreateInstance();
        this.index = jNativeCreateInstance;
        setIndex(jNativeCreateInstance);
    }

    public native int destory();

    public void getDefautlInstance() {
        setIndex(nativeGetDefautlInstance());
    }

    public long getIndex() {
        return this.index;
    }
}
