package com.icinfo.bouncycastle.jce.provider;

import com.litepal_n.crud.LitePalSupport;
import defpackage.mt4;
import defpackage.so4;
import defpackage.uo4;
import defpackage.vo4;
import defpackage.xn4;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class BouncyCastleProvider extends Provider implements so4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final mt4 f12913a = new xn4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f12914b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f12915c = {"PBEPBKDF2", "PBEPKCS12"};
    public static final String[] d = {"SipHash"};
    public static final String[] e = {LitePalSupport.AES, "ARC4", "Blowfish", "Camellia", "CAST5", "CAST6", "ChaCha", "DES", "DESede", "GOST28147", "Grainv1", "Grain128", "HC128", "HC256", "IDEA", "Noekeon", "RC2", "RC5", "RC6", "Rijndael", "Salsa20", "SEED", "Serpent", "Shacal2", "Skipjack", "TEA", "Twofish", "Threefish", "VMPC", "VMPCKSA3", "XTEA", "XSalsa20"};
    public static final String[] f = {"X509", "IES"};
    public static final String[] g = {"DSA", "DH", "EC", "RSA", "GOST", "ECGOST", "ElGamal", "DSTU4145"};
    public static final String[] h = {"GOST3411", "MD2", "MD4", LitePalSupport.MD5, "SHA1", "RIPEMD128", "RIPEMD160", "RIPEMD256", "RIPEMD320", "SHA224", "SHA256", "SHA384", "SHA512", "SHA3", "Skein", "SM3", "Tiger", "Whirlpool"};
    public static final String[] i = {"BC", "PKCS12"};

    public class a implements PrivilegedAction {
        public a() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            BouncyCastleProvider bouncyCastleProvider = BouncyCastleProvider.this;
            bouncyCastleProvider.a("com.icinfo.bouncycastle.jcajce.provider.digest.", BouncyCastleProvider.h);
            bouncyCastleProvider.a("com.icinfo.bouncycastle.jcajce.provider.symmetric.", BouncyCastleProvider.f12915c);
            bouncyCastleProvider.a("com.icinfo.bouncycastle.jcajce.provider.symmetric.", BouncyCastleProvider.d);
            bouncyCastleProvider.a("com.icinfo.bouncycastle.jcajce.provider.symmetric.", BouncyCastleProvider.e);
            bouncyCastleProvider.a("com.icinfo.bouncycastle.jcajce.provider.asymmetric.", BouncyCastleProvider.f);
            bouncyCastleProvider.a("com.icinfo.bouncycastle.jcajce.provider.asymmetric.", BouncyCastleProvider.g);
            bouncyCastleProvider.a("com.icinfo.bouncycastle.jcajce.provider.keystore.", BouncyCastleProvider.i);
            bouncyCastleProvider.put("X509Store.CERTIFICATE/COLLECTION", "com.icinfo.bouncycastle.jce.provider.X509StoreCertCollection");
            bouncyCastleProvider.put("X509Store.ATTRIBUTECERTIFICATE/COLLECTION", "com.icinfo.bouncycastle.jce.provider.X509StoreAttrCertCollection");
            bouncyCastleProvider.put("X509Store.CRL/COLLECTION", "com.icinfo.bouncycastle.jce.provider.X509StoreCRLCollection");
            bouncyCastleProvider.put("X509Store.CERTIFICATEPAIR/COLLECTION", "com.icinfo.bouncycastle.jce.provider.X509StoreCertPairCollection");
            bouncyCastleProvider.put("X509Store.CERTIFICATE/LDAP", "com.icinfo.bouncycastle.jce.provider.X509StoreLDAPCerts");
            bouncyCastleProvider.put("X509Store.CRL/LDAP", "com.icinfo.bouncycastle.jce.provider.X509StoreLDAPCRLs");
            bouncyCastleProvider.put("X509Store.ATTRIBUTECERTIFICATE/LDAP", "com.icinfo.bouncycastle.jce.provider.X509StoreLDAPAttrCerts");
            bouncyCastleProvider.put("X509Store.CERTIFICATEPAIR/LDAP", "com.icinfo.bouncycastle.jce.provider.X509StoreLDAPCertPairs");
            bouncyCastleProvider.put("X509StreamParser.CERTIFICATE", "com.icinfo.bouncycastle.jce.provider.X509CertParser");
            bouncyCastleProvider.put("X509StreamParser.ATTRIBUTECERTIFICATE", "com.icinfo.bouncycastle.jce.provider.X509AttrCertParser");
            bouncyCastleProvider.put("X509StreamParser.CRL", "com.icinfo.bouncycastle.jce.provider.X509CRLParser");
            bouncyCastleProvider.put("X509StreamParser.CERTIFICATEPAIR", "com.icinfo.bouncycastle.jce.provider.X509CertPairParser");
            bouncyCastleProvider.put("Cipher.BROKENPBEWITHMD5ANDDES", "com.icinfo.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithMD5AndDES");
            bouncyCastleProvider.put("Cipher.BROKENPBEWITHSHA1ANDDES", "com.icinfo.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithSHA1AndDES");
            bouncyCastleProvider.put("Cipher.OLDPBEWITHSHAANDTWOFISH-CBC", "com.icinfo.bouncycastle.jce.provider.BrokenJCEBlockCipher$OldPBEWithSHAAndTwofish");
            bouncyCastleProvider.put("CertPathValidator.RFC3281", "com.icinfo.bouncycastle.jce.provider.PKIXAttrCertPathValidatorSpi");
            bouncyCastleProvider.put("CertPathBuilder.RFC3281", "com.icinfo.bouncycastle.jce.provider.PKIXAttrCertPathBuilderSpi");
            bouncyCastleProvider.put("CertPathValidator.RFC3280", "com.icinfo.bouncycastle.jce.provider.PKIXCertPathValidatorSpi");
            bouncyCastleProvider.put("CertPathBuilder.RFC3280", "com.icinfo.bouncycastle.jce.provider.PKIXCertPathBuilderSpi");
            bouncyCastleProvider.put("CertPathValidator.PKIX", "com.icinfo.bouncycastle.jce.provider.PKIXCertPathValidatorSpi");
            bouncyCastleProvider.put("CertPathBuilder.PKIX", "com.icinfo.bouncycastle.jce.provider.PKIXCertPathBuilderSpi");
            bouncyCastleProvider.put("CertStore.Collection", "com.icinfo.bouncycastle.jce.provider.CertStoreCollectionSpi");
            bouncyCastleProvider.put("CertStore.LDAP", "com.icinfo.bouncycastle.jce.provider.X509LDAPCertStoreSpi");
            bouncyCastleProvider.put("CertStore.Multi", "com.icinfo.bouncycastle.jce.provider.MultiCertStoreSpi");
            bouncyCastleProvider.put("Alg.Alias.CertStore.X509LDAP", "LDAP");
            return null;
        }
    }

    public BouncyCastleProvider() {
        super("BC", 1.51d, "BouncyCastle Security Provider v1.51");
        AccessController.doPrivileged(new a());
    }

    public final void a(String str, String[] strArr) {
        Class<?> clsLoadClass;
        for (int i2 = 0; i2 != strArr.length; i2++) {
            try {
                ClassLoader classLoader = BouncyCastleProvider.class.getClassLoader();
                clsLoadClass = classLoader != null ? classLoader.loadClass(str + strArr[i2] + "$Mappings") : Class.forName(str + strArr[i2] + "$Mappings");
            } catch (ClassNotFoundException unused) {
                clsLoadClass = null;
            }
            if (clsLoadClass != null) {
                try {
                    ((vo4) clsLoadClass.newInstance()).a(this);
                } catch (Exception e2) {
                    StringBuilder sbA = uo4.a("cannot create instance of ", str);
                    sbA.append(strArr[i2]);
                    sbA.append("$Mappings : ");
                    sbA.append(e2);
                    throw new InternalError(sbA.toString());
                }
            }
        }
    }
}
