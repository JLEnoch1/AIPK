package defpackage;

import com.icinfo.crypto.prng.SP800SecureRandom;
import com.icinfo.crypto.prng.X931SecureRandom;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes4.dex */
public class on4 implements n25 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecureRandom f24879a;

    public class a implements rx4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f24880a;

        public a(int i) {
            this.f24880a = i;
        }

        public int a() {
            return this.f24880a;
        }

        public byte[] b() {
            SecureRandom secureRandom = on4.this.f24879a;
            if (!(secureRandom instanceof SP800SecureRandom) && !(secureRandom instanceof X931SecureRandom)) {
                return secureRandom.generateSeed((this.f24880a + 7) / 8);
            }
            byte[] bArr = new byte[(this.f24880a + 7) / 8];
            secureRandom.nextBytes(bArr);
            return bArr;
        }
    }

    public on4(SecureRandom secureRandom, boolean z) {
        this.f24879a = secureRandom;
    }

    @Override // defpackage.n25
    public rx4 get(int i) {
        return new a(i);
    }
}
