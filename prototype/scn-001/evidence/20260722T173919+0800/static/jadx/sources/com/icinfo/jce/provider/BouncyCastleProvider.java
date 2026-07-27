package com.icinfo.jce.provider;

import com.litepal_n.crud.LitePalSupport;
import defpackage.do4;
import defpackage.eq4;
import defpackage.gq4;
import defpackage.mu4;
import defpackage.uo4;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class BouncyCastleProvider extends Provider implements eq4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final mu4 f12980a = new do4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f12981b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f12982c = {"PBEPBKDF2", "PBEPKCS12", "TLSKDF"};
    public static final String[] d = {"SipHash", "Poly1305"};
    public static final String[] e = {LitePalSupport.AES, "ARC4", "Blowfish", "Camellia", "CAST5", "CAST6", "ChaCha", "DES", "DESede", "GOST28147", "Grainv1", "Grain128", "HC128", "HC256", "IDEA", "Noekeon", "RC2", "RC5", "RC6", "Rijndael", "Salsa20", "SEED", "Serpent", "Shacal2", "Skipjack", "SM4", "TEA", "Twofish", "Threefish", "VMPC", "VMPCKSA3", "XTEA", "XSalsa20", "OpenSSLPBKDF"};
    public static final String[] f = {"X509", "IES"};
    public static final String[] g = {"DSA", "DH", "EC", "RSA", "GOST", "ECGOST", "ElGamal", "DSTU4145", "SM2"};
    public static final String[] h = {"GOST3411", "Keccak", "MD2", "MD4", LitePalSupport.MD5, "SHA1", "RIPEMD128", "RIPEMD160", "RIPEMD256", "RIPEMD320", "SHA224", "SHA256", "SHA384", "SHA512", "SHA3", "Skein", "SM3", "Tiger", "Whirlpool", "Blake2b"};
    public static final String[] i = {"BC", "BCFKS", "PKCS12"};
    public static final String[] j = {"DRBG"};

    public class a implements PrivilegedAction {
        public a() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            BouncyCastleProvider bouncyCastleProvider = BouncyCastleProvider.this;
            bouncyCastleProvider.a("com.icinfo.jcajce.provider.digest.", BouncyCastleProvider.h);
            bouncyCastleProvider.a("com.icinfo.jcajce.provider.symmetric.", BouncyCastleProvider.f12982c);
            bouncyCastleProvider.a("com.icinfo.jcajce.provider.symmetric.", BouncyCastleProvider.d);
            bouncyCastleProvider.a("com.icinfo.jcajce.provider.symmetric.", BouncyCastleProvider.e);
            bouncyCastleProvider.a("com.icinfo.jcajce.provider.asymmetric.", BouncyCastleProvider.f);
            bouncyCastleProvider.a("com.icinfo.jcajce.provider.asymmetric.", BouncyCastleProvider.g);
            bouncyCastleProvider.a("com.icinfo.jcajce.provider.keystore.", BouncyCastleProvider.i);
            bouncyCastleProvider.a("com.icinfo.jcajce.provider.drbg.", BouncyCastleProvider.j);
            bouncyCastleProvider.put("X509Store.CERTIFICATE/COLLECTION", "com.icinfo.jce.provider.X509StoreCertCollection");
            bouncyCastleProvider.put("X509Store.ATTRIBUTECERTIFICATE/COLLECTION", "com.icinfo.jce.provider.X509StoreAttrCertCollection");
            bouncyCastleProvider.put("X509Store.CRL/COLLECTION", "com.icinfo.jce.provider.X509StoreCRLCollection");
            bouncyCastleProvider.put("X509Store.CERTIFICATEPAIR/COLLECTION", "com.icinfo.jce.provider.X509StoreCertPairCollection");
            bouncyCastleProvider.put("X509Store.CERTIFICATE/LDAP", "com.icinfo.jce.provider.X509StoreLDAPCerts");
            bouncyCastleProvider.put("X509Store.CRL/LDAP", "com.icinfo.jce.provider.X509StoreLDAPCRLs");
            bouncyCastleProvider.put("X509Store.ATTRIBUTECERTIFICATE/LDAP", "com.icinfo.jce.provider.X509StoreLDAPAttrCerts");
            bouncyCastleProvider.put("X509Store.CERTIFICATEPAIR/LDAP", "com.icinfo.jce.provider.X509StoreLDAPCertPairs");
            bouncyCastleProvider.put("X509StreamParser.CERTIFICATE", "com.icinfo.jce.provider.X509CertParser");
            bouncyCastleProvider.put("X509StreamParser.ATTRIBUTECERTIFICATE", "com.icinfo.jce.provider.X509AttrCertParser");
            bouncyCastleProvider.put("X509StreamParser.CRL", "com.icinfo.jce.provider.X509CRLParser");
            bouncyCastleProvider.put("X509StreamParser.CERTIFICATEPAIR", "com.icinfo.jce.provider.X509CertPairParser");
            bouncyCastleProvider.put("Cipher.BROKENPBEWITHMD5ANDDES", "com.icinfo.jce.provider.BrokenJCEBlockCipher$BrokePBEWithMD5AndDES");
            bouncyCastleProvider.put("Cipher.BROKENPBEWITHSHA1ANDDES", "com.icinfo.jce.provider.BrokenJCEBlockCipher$BrokePBEWithSHA1AndDES");
            bouncyCastleProvider.put("Cipher.OLDPBEWITHSHAANDTWOFISH-CBC", "com.icinfo.jce.provider.BrokenJCEBlockCipher$OldPBEWithSHAAndTwofish");
            bouncyCastleProvider.put("CertPathValidator.RFC3281", "com.icinfo.jce.provider.PKIXAttrCertPathValidatorSpi");
            bouncyCastleProvider.put("CertPathBuilder.RFC3281", "com.icinfo.jce.provider.PKIXAttrCertPathBuilderSpi");
            bouncyCastleProvider.put("CertPathValidator.RFC3280", "com.icinfo.jce.provider.PKIXCertPathValidatorSpi");
            bouncyCastleProvider.put("CertPathBuilder.RFC3280", "com.icinfo.jce.provider.PKIXCertPathBuilderSpi");
            bouncyCastleProvider.put("CertPathValidator.PKIX", "com.icinfo.jce.provider.PKIXCertPathValidatorSpi");
            bouncyCastleProvider.put("CertPathBuilder.PKIX", "com.icinfo.jce.provider.PKIXCertPathBuilderSpi");
            bouncyCastleProvider.put("CertStore.Collection", "com.icinfo.jce.provider.CertStoreCollectionSpi");
            bouncyCastleProvider.put("CertStore.LDAP", "com.icinfo.jce.provider.X509LDAPCertStoreSpi");
            bouncyCastleProvider.put("CertStore.Multi", "com.icinfo.jce.provider.MultiCertStoreSpi");
            bouncyCastleProvider.put("Alg.Alias.CertStore.X509LDAP", "LDAP");
            return null;
        }
    }

    public BouncyCastleProvider() {
        super("BC", 1.56d, "BouncyCastle Security Provider v1.56");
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
                    ((gq4) clsLoadClass.newInstance()).a(this);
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
