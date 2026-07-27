package com.xiaomi.mipush.sdk;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19257a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    String f241a = "";

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return !TextUtils.isEmpty(wVar.f241a) && wVar.f241a.equals(this.f241a);
    }
}
