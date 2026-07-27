package com.ut.mini.base;

import com.ut.mini.sdkevents.UTMI1010_2001Event;

/* JADX INFO: loaded from: classes5.dex */
public class UTMIVariables {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static UTMIVariables f18967a = new UTMIVariables();
    private String ar = null;
    private String ao = null;
    private String as = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private UTMI1010_2001Event f160a = null;
    private boolean T = false;

    public static UTMIVariables getInstance() {
        return f18967a;
    }

    public String getH5RefPage() {
        return this.ar;
    }

    public String getH5Url() {
        return this.as;
    }

    public String getRefPage() {
        return this.ao;
    }

    public synchronized UTMI1010_2001Event getUTMI1010_2001EventInstance() {
        return this.f160a;
    }

    public synchronized boolean isAliyunOSPlatform() {
        return this.T;
    }

    public void setH5RefPage(String str) {
        this.ar = str;
    }

    public void setH5Url(String str) {
        this.as = str;
    }

    public void setRefPage(String str) {
        this.ao = str;
    }

    public synchronized void setToAliyunOSPlatform() {
        this.T = true;
    }

    public synchronized void setUTMI1010_2001EventInstance(UTMI1010_2001Event uTMI1010_2001Event) {
        this.f160a = uTMI1010_2001Event;
    }
}
