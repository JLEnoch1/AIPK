package com.baidu.mapapi.search.utils;

import com.google.gson.reflect.a;
import defpackage.sb1;
import defpackage.tb1;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class GsonFactory {
    private static volatile GsonFactory sInstance;
    sb1 gson;

    private GsonFactory() {
        this.gson = null;
        this.gson = new tb1().d(new a<HashMap<String, Object>>() { // from class: com.baidu.mapapi.search.utils.GsonFactory.1
        }.getType(), new MapTypeAdapter()).c().e().b();
    }

    public static GsonFactory getInstance() {
        if (sInstance == null) {
            sInstance = new GsonFactory();
        }
        return sInstance;
    }

    public sb1 getGson() {
        return this.gson;
    }
}
