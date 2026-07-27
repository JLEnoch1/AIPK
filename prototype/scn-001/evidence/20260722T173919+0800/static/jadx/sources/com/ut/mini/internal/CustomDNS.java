package com.ut.mini.internal;

/* JADX INFO: loaded from: classes5.dex */
public class CustomDNS {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IDnsResolver f18974a;

    public interface IDnsResolver {
        String[] resolveUrl(String str);
    }

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final CustomDNS f18975a = new CustomDNS();
    }

    public static CustomDNS instance() {
        return a.f18975a;
    }

    public String[] resolveUrl(String str) {
        IDnsResolver iDnsResolver = this.f18974a;
        if (iDnsResolver != null) {
            return iDnsResolver.resolveUrl(str);
        }
        return null;
    }

    public void setDnsResolver(IDnsResolver iDnsResolver) {
        this.f18974a = iDnsResolver;
    }

    private CustomDNS() {
        this.f18974a = null;
    }
}
