package com.secret.prettyhezi.Server;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class u extends w {
    public a data;

    public static class a implements Serializable {
        public int[] inbox;
        public b[] items;
    }

    public static class b implements Serializable {
        public long id;
        public String name;
    }
}
