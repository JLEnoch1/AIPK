package com.baidu.location.indoor.a;

import android.bluetooth.BluetoothDevice;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class e implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BluetoothDevice f4429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f4431c;
    private String d;

    public void a(int i) {
        this.f4430b = i;
    }

    public void a(BluetoothDevice bluetoothDevice) {
        this.f4429a = bluetoothDevice;
    }

    public void a(String str) {
        this.d = str;
    }

    public void a(byte[] bArr) {
        this.f4431c = bArr;
    }

    public String toString() {
        return "BluetoothDeviceBean{bluetoothDevice=" + this.f4429a + ", rssi=" + this.f4430b + ", data=" + Arrays.toString(this.f4431c) + ", time='" + this.d + "'}";
    }
}
