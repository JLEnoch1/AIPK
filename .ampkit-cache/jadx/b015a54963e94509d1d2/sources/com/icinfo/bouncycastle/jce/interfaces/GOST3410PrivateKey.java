package com.icinfo.bouncycastle.jce.interfaces;

import java.math.BigInteger;
import java.security.PrivateKey;

/* JADX INFO: loaded from: classes4.dex */
public interface GOST3410PrivateKey extends PrivateKey {
    BigInteger getX();
}
