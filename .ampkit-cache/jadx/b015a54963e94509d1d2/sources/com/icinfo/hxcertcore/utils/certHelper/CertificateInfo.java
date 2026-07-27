package com.icinfo.hxcertcore.utils.certHelper;

import defpackage.ko4;

/* JADX INFO: loaded from: classes4.dex */
public class CertificateInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12964c;
    public String d;
    public String e;
    public String f;
    public String g;

    public String toString() {
        StringBuilder sbA = ko4.a("CertificateInfo{serialNumber='");
        sbA.append(this.f12962a);
        sbA.append('\'');
        sbA.append(", issuerDN='");
        sbA.append(this.f12963b);
        sbA.append('\'');
        sbA.append(", CN='");
        sbA.append(this.f12964c);
        sbA.append('\'');
        sbA.append(", issuerCn='");
        sbA.append(this.d);
        sbA.append('\'');
        sbA.append(", subjectDN='");
        sbA.append(this.e);
        sbA.append('\'');
        sbA.append(", startDate='");
        sbA.append(this.f);
        sbA.append('\'');
        sbA.append(", finalDate='");
        sbA.append(this.g);
        sbA.append('\'');
        sbA.append(", givenName='");
        sbA.append((String) null);
        sbA.append('\'');
        sbA.append(", commonName='");
        sbA.append((String) null);
        sbA.append('\'');
        sbA.append(", uniscid='");
        sbA.append((String) null);
        sbA.append('\'');
        sbA.append(", zch='");
        sbA.append((String) null);
        sbA.append('\'');
        sbA.append(", zzjgdm='");
        sbA.append((String) null);
        sbA.append('\'');
        sbA.append(", corpid='");
        sbA.append((String) null);
        sbA.append('\'');
        sbA.append('}');
        return sbA.toString();
    }
}
