package com.baidu.location.b;

import android.util.Base64;
import com.baidu.location.Jni;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.litepal_n.crud.LitePalSupport;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f4109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String[] f4110b;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static m f4111a = new m();
    }

    private m() {
        this.f4109a = false;
        this.f4110b = null;
        try {
            String str = Jni.getldkaiv();
            if (str == null || !str.contains(HiAnalyticsConstant.REPORT_VAL_SEPARATOR)) {
                return;
            }
            String[] strArrSplit = str.split("\\|");
            this.f4110b = strArrSplit;
            if (strArrSplit == null || strArrSplit.length != 2) {
                return;
            }
            this.f4109a = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static m a() {
        return a.f4111a;
    }

    public synchronized String a(String str) {
        if (this.f4109a) {
            try {
                IvParameterSpec ivParameterSpec = new IvParameterSpec(this.f4110b[1].getBytes("UTF-8"));
                SecretKeySpec secretKeySpec = new SecretKeySpec(this.f4110b[0].getBytes("UTF-8"), LitePalSupport.AES);
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
                cipher.init(1, secretKeySpec, ivParameterSpec);
                return Base64.encodeToString(cipher.doFinal(str.getBytes()), 0);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        return null;
    }

    public synchronized String b(String str) {
        if (!this.f4109a) {
            return null;
        }
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(this.f4110b[1].getBytes("UTF-8"));
            SecretKeySpec secretKeySpec = new SecretKeySpec(this.f4110b[0].getBytes("UTF-8"), LitePalSupport.AES);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return new String(cipher.doFinal(Base64.decode(str, 0)), "UTF-8");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean b() {
        return this.f4109a;
    }
}
