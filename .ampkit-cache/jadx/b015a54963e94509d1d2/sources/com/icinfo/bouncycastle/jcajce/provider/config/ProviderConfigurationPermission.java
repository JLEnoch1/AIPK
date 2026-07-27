package com.icinfo.bouncycastle.jcajce.provider.config;

import defpackage.lx4;
import java.security.BasicPermission;
import java.security.Permission;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes4.dex */
public class ProviderConfigurationPermission extends BasicPermission {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12912b;

    public ProviderConfigurationPermission(String str, String str2) {
        super(str, str2);
        this.f12911a = str2;
        this.f12912b = a(str2);
    }

    public final int a(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(lx4.a(str), " ,");
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            if (strNextToken.equals("threadlocalecimplicitlyca")) {
                i |= 1;
            } else if (strNextToken.equals("ecimplicitlyca")) {
                i |= 2;
            } else if (strNextToken.equals("threadlocaldhdefaultparams")) {
                i |= 4;
            } else if (strNextToken.equals("dhdefaultparams")) {
                i |= 8;
            } else if (strNextToken.equals("all")) {
                i |= 15;
            }
        }
        if (i != 0) {
            return i;
        }
        throw new IllegalArgumentException("unknown permissions passed to mask");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ProviderConfigurationPermission)) {
            return false;
        }
        ProviderConfigurationPermission providerConfigurationPermission = (ProviderConfigurationPermission) obj;
        return this.f12912b == providerConfigurationPermission.f12912b && getName().equals(providerConfigurationPermission.getName());
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public String getActions() {
        return this.f12911a;
    }

    public int hashCode() {
        return getName().hashCode() + this.f12912b;
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public boolean implies(Permission permission) {
        if (!(permission instanceof ProviderConfigurationPermission) || !getName().equals(permission.getName())) {
            return false;
        }
        int i = this.f12912b;
        int i2 = ((ProviderConfigurationPermission) permission).f12912b;
        return (i & i2) == i2;
    }
}
