package com.example.config.model;

import defpackage.pn1;

/* JADX INFO: loaded from: classes3.dex */
public final class LogHost {
    private String configHostURL;
    private String requestHostURL;

    public LogHost(String str, String str2) {
        pn1.f(str, "configHostURL");
        pn1.f(str2, "requestHostURL");
        this.configHostURL = str;
        this.requestHostURL = str2;
    }

    public static /* synthetic */ LogHost copy$default(LogHost logHost, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = logHost.configHostURL;
        }
        if ((i & 2) != 0) {
            str2 = logHost.requestHostURL;
        }
        return logHost.copy(str, str2);
    }

    public final String component1() {
        return this.configHostURL;
    }

    public final String component2() {
        return this.requestHostURL;
    }

    public final LogHost copy(String str, String str2) {
        pn1.f(str, "configHostURL");
        pn1.f(str2, "requestHostURL");
        return new LogHost(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogHost)) {
            return false;
        }
        LogHost logHost = (LogHost) obj;
        return pn1.a(this.configHostURL, logHost.configHostURL) && pn1.a(this.requestHostURL, logHost.requestHostURL);
    }

    public final String getConfigHostURL() {
        return this.configHostURL;
    }

    public final String getRequestHostURL() {
        return this.requestHostURL;
    }

    public int hashCode() {
        return (this.configHostURL.hashCode() * 31) + this.requestHostURL.hashCode();
    }

    public final void setConfigHostURL(String str) {
        pn1.f(str, "<set-?>");
        this.configHostURL = str;
    }

    public final void setRequestHostURL(String str) {
        pn1.f(str, "<set-?>");
        this.requestHostURL = str;
    }

    public String toString() {
        return "LogHost(configHostURL=" + this.configHostURL + ", requestHostURL=" + this.requestHostURL + ')';
    }
}
