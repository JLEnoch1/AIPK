package com.baidu.mapauto.auth.net;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f5198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f5200c;
    public Exception d = null;

    public final String toString() {
        StringBuilder sbA = com.baidu.mapauto.auth.a.a("NetBodyStringResponse{httpCode=");
        sbA.append(this.f5198a);
        sbA.append(", httpMessage='");
        sbA.append(this.f5199b);
        sbA.append('\'');
        sbA.append(", body='");
        sbA.append(this.f5200c);
        sbA.append('\'');
        sbA.append(", httpException=");
        sbA.append(this.d);
        sbA.append('}');
        return sbA.toString();
    }
}
