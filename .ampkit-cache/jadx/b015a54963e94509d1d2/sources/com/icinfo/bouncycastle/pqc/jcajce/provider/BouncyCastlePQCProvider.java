package com.icinfo.bouncycastle.pqc.jcajce.provider;

import defpackage.so4;
import defpackage.uo4;
import defpackage.vo4;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class BouncyCastlePQCProvider extends Provider implements so4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f12921a;

    public class a implements PrivilegedAction {
        public a() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            Class<?> cls;
            BouncyCastlePQCProvider bouncyCastlePQCProvider = BouncyCastlePQCProvider.this;
            String[] strArr = BouncyCastlePQCProvider.f12921a;
            bouncyCastlePQCProvider.getClass();
            String[] strArr2 = BouncyCastlePQCProvider.f12921a;
            int i = 0;
            while (true) {
                Class<?> cls2 = null;
                if (i == strArr2.length) {
                    return null;
                }
                try {
                    ClassLoader classLoader = bouncyCastlePQCProvider.getClass().getClassLoader();
                    if (classLoader != null) {
                        cls = classLoader.loadClass("com.icinfo.bouncycastle.pqc.jcajce.provider." + strArr2[i] + "$Mappings");
                    } else {
                        cls = Class.forName("com.icinfo.bouncycastle.pqc.jcajce.provider." + strArr2[i] + "$Mappings");
                    }
                    cls2 = cls;
                } catch (ClassNotFoundException unused) {
                }
                if (cls2 != null) {
                    try {
                        ((vo4) cls2.newInstance()).a(bouncyCastlePQCProvider);
                    } catch (Exception e) {
                        StringBuilder sbA = uo4.a("cannot create instance of ", "com.icinfo.bouncycastle.pqc.jcajce.provider.");
                        sbA.append(strArr2[i]);
                        sbA.append("$Mappings : ");
                        sbA.append(e);
                        throw new InternalError(sbA.toString());
                    }
                }
                i++;
            }
        }
    }

    static {
        new HashMap();
        f12921a = new String[]{"Rainbow", "McEliece"};
    }

    public BouncyCastlePQCProvider() {
        super("BCPQC", 1.5d, "BouncyCastle Post-Quantum Security Provider v1.50");
        AccessController.doPrivileged(new a());
    }
}
