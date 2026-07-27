package com.alibaba.sdk.android.utils.crashdefend;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class c implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3623a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f139a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3624b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f142b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f143b;
    public int crashCount;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3625c = 0;
    public volatile boolean d = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public SDKMessageCallback f140a = null;

    public Object clone() {
        try {
            return (c) super.clone();
        } catch (CloneNotSupportedException e) {
            Log.e("CrashSDK", "clone fail:", e);
            return null;
        }
    }
}
