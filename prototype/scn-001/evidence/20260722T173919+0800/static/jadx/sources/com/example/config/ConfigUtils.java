package com.example.config;

import android.content.Context;
import android.content.res.AssetManager;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.f;
import defpackage.pn1;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes3.dex */
public final class ConfigUtils {
    public static final ConfigUtils INSTANCE = new ConfigUtils();
    private static Context mContext;
    private static String mHost;

    private ConfigUtils() {
    }

    public final Context getApplication() {
        Context context = mContext;
        pn1.c(context);
        return context;
    }

    public final String getHost() {
        return mHost;
    }

    public final String getJson(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            Context context = mContext;
            pn1.c(context);
            AssetManager assets = context.getAssets();
            pn1.c(str);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(assets.open(str)));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return sb.toString();
    }

    public final Context getMContext() {
        return mContext;
    }

    public final String getMHost() {
        return mHost;
    }

    public final void setApplicationContext(Context context) {
        pn1.f(context, f.X);
        mContext = context;
    }

    public final void setHost(String str) {
        pn1.f(str, Constants.KEY_HOST);
        mHost = str;
    }

    public final void setMContext(Context context) {
        mContext = context;
    }

    public final void setMHost(String str) {
        mHost = str;
    }
}
