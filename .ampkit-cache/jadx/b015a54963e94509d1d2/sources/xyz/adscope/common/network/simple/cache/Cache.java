package xyz.adscope.common.network.simple.cache;

import java.io.Serializable;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes6.dex */
public class Cache implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f28186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f28187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Headers f28188c;
    private byte[] d;
    private long e;

    public byte[] getBody() {
        return this.d;
    }

    public int getCode() {
        return this.f28187b;
    }

    public long getExpires() {
        return this.e;
    }

    public Headers getHeaders() {
        return this.f28188c;
    }

    public String getKey() {
        return this.f28186a;
    }

    public void setBody(byte[] bArr) {
        this.d = bArr;
    }

    public void setCode(int i) {
        this.f28187b = i;
    }

    public void setExpires(long j) {
        this.e = j;
    }

    public void setHeaders(Headers headers) {
        this.f28188c = headers;
    }

    public void setKey(String str) {
        this.f28186a = str;
    }
}
