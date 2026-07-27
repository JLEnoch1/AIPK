package com.baidu.mapauto.auth.net;

import com.baidu.mapauto.auth.AuthCore;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<String, Object> f5203c;
    public HostnameVerifier d;

    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f5205b;
        public HostnameVerifier d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5204a = 5000;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HashMap f5206c = new HashMap();

        public final a a(AuthCore.a aVar) {
            this.d = aVar;
            return this;
        }

        public final a a(HashMap map) {
            this.f5206c.clear();
            this.f5206c.putAll(map);
            return this;
        }

        public final c a() {
            return new c(this.f5205b, this.f5204a, this.f5206c, this.d);
        }

        public final a b() {
            this.f5205b = "https://api.map.baidu.com";
            return this;
        }

        public final a c() {
            this.f5204a = 10000;
            return this;
        }

        public final a d() {
            return this;
        }
    }

    public c(String str, int i, HashMap map, HostnameVerifier hostnameVerifier) {
        this.f5202b = str;
        this.f5201a = i;
        this.f5203c = map;
        this.d = hostnameVerifier;
    }
}
