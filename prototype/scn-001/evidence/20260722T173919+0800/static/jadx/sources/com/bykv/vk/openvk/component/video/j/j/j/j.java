package com.bykv.vk.openvk.component.video.j.j.j;

import android.os.Build;
import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.api.cw.r;
import com.bytedance.sdk.component.utils.vl;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class j implements com.bykv.vk.openvk.component.video.api.j.xt {
    private String j = "video_reward_full";
    private String xt = "video_brand";
    private String cw = "video_splash";
    private String r = "video_default";
    private String up = null;
    private String m = null;
    private String ae = null;
    private String tl = null;
    private String g = null;

    private Set<String> ae() {
        HashSet hashSet = new HashSet();
        for (com.bykv.vk.openvk.component.video.j.j.j jVar : com.bykv.vk.openvk.component.video.j.j.j.j.values()) {
            if (jVar != null && jVar.j() != null) {
                r rVarJ = jVar.j();
                hashSet.add(com.bykv.vk.openvk.component.video.j.up.cw.xt(rVarJ.up(), rVarJ.i()).getAbsolutePath());
                hashSet.add(com.bykv.vk.openvk.component.video.j.up.cw.cw(rVarJ.up(), rVarJ.i()).getAbsolutePath());
            }
        }
        for (com.bykv.vk.openvk.component.video.j.j.xt.xt xtVar : com.bykv.vk.openvk.component.video.j.j.xt.cw.j.values()) {
            if (xtVar != null && xtVar.j() != null) {
                r rVarJ2 = xtVar.j();
                hashSet.add(com.bykv.vk.openvk.component.video.j.up.cw.xt(rVarJ2.up(), rVarJ2.i()).getAbsolutePath());
                hashSet.add(com.bykv.vk.openvk.component.video.j.up.cw.cw(rVarJ2.up(), rVarJ2.i()).getAbsolutePath());
            }
        }
        return hashSet;
    }

    private List<com.bykv.vk.openvk.component.video.api.j.j> m() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.bykv.vk.openvk.component.video.api.j.j(new File(j()).listFiles(), com.bykv.vk.openvk.component.video.j.j.cw()));
        arrayList.add(new com.bykv.vk.openvk.component.video.api.j.j(new File(cw()).listFiles(), com.bykv.vk.openvk.component.video.j.j.xt()));
        arrayList.add(new com.bykv.vk.openvk.component.video.api.j.j(new File(xt()).listFiles(), com.bykv.vk.openvk.component.video.j.j.r()));
        arrayList.add(new com.bykv.vk.openvk.component.video.api.j.j(new File(r()).listFiles(), com.bykv.vk.openvk.component.video.j.j.up()));
        return arrayList;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j.xt
    public String cw() {
        if (this.tl == null) {
            this.tl = this.up + File.separator + this.cw;
            File file = new File(this.tl);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.tl;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j.xt
    public void j(String str) {
        this.up = str;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j.xt
    public String r() {
        if (this.g == null) {
            this.g = this.up + File.separator + this.r;
            File file = new File(this.g);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.g;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j.xt
    public synchronized void up() {
        com.bykv.vk.openvk.component.video.api.m.cw.j("Exec clear video cache ");
        com.bykv.vk.openvk.component.video.api.m.cw.j(this.up);
        List<com.bykv.vk.openvk.component.video.api.j.j> listM = m();
        if (Build.VERSION.SDK_INT >= 23) {
            Set<String> setAe = null;
            for (com.bykv.vk.openvk.component.video.api.j.j jVar : listM) {
                File[] fileArrJ = jVar.j();
                if (fileArrJ != null && fileArrJ.length >= jVar.xt()) {
                    if (setAe == null) {
                        setAe = ae();
                    }
                    int iXt = jVar.xt() - 2;
                    if (iXt < 0) {
                        iXt = 0;
                    }
                    j(jVar.j(), iXt, setAe);
                }
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j.xt
    public String xt() {
        if (this.ae == null) {
            this.ae = this.up + File.separator + this.xt;
            File file = new File(this.ae);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.ae;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j.xt
    public String j() {
        if (this.m == null) {
            this.m = this.up + File.separator + this.j;
            File file = new File(this.m);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.m;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j.xt
    public long xt(r rVar) {
        if (TextUtils.isEmpty(rVar.up()) || TextUtils.isEmpty(rVar.i())) {
            return 0L;
        }
        return com.bykv.vk.openvk.component.video.j.up.cw.j(rVar.up(), rVar.i());
    }

    @Override // com.bykv.vk.openvk.component.video.api.j.xt
    public boolean j(r rVar) {
        if (TextUtils.isEmpty(rVar.up()) || TextUtils.isEmpty(rVar.i())) {
            return false;
        }
        return new File(rVar.up(), rVar.i()).exists();
    }

    private static void j(File[] fileArr, int i, Set<String> set) {
        if (i >= 0 && fileArr != null) {
            try {
                if (fileArr.length > i) {
                    List listAsList = Arrays.asList(fileArr);
                    Collections.sort(listAsList, new Comparator<File>() { // from class: com.bykv.vk.openvk.component.video.j.j.j.j.1
                        @Override // java.util.Comparator
                        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                        public int compare(File file, File file2) {
                            long jLastModified = file2.lastModified() - file.lastModified();
                            if (jLastModified == 0) {
                                return 0;
                            }
                            return jLastModified < 0 ? -1 : 1;
                        }
                    });
                    while (i < listAsList.size()) {
                        File file = (File) listAsList.get(i);
                        if (set != null && !set.contains(file.getAbsolutePath())) {
                            ((File) listAsList.get(i)).delete();
                        }
                        i++;
                    }
                }
            } catch (Throwable th) {
                vl.j(th);
            }
        }
    }
}
