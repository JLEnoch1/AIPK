package com.bytedance.sdk.openadsdk.core.oq;

import com.bytedance.sdk.component.utils.vl;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public class xt extends j {
    private volatile boolean cw;
    private int j;
    private int xt;

    public xt(int i, int i2) {
        this.j = 15;
        this.xt = 3;
        if (i <= 0) {
            throw new IllegalArgumentException("Max count must be positive number!");
        }
        this.j = i;
        this.xt = i2;
    }

    private void cw(List<File> list) {
        long jXt = xt(list);
        int size = list.size();
        if (j(jXt, size)) {
            return;
        }
        for (File file : list) {
            long length = file.length();
            if (file.delete()) {
                size--;
                jXt -= length;
                vl.j("TotalCountLruDiskFile", "Cache file " + file + " is deleted because it exceeds cache limit");
            } else {
                vl.j("TotalCountLruDiskFile", "Error deleting file " + file + " for trimming cache");
            }
            if (j(file, jXt, size)) {
                return;
            }
        }
    }

    private void r(List<File> list) {
        if (list != null) {
            try {
                if (list.size() == 0) {
                    return;
                }
                long jXt = xt(list);
                int size = list.size();
                boolean zJ = j(jXt, size);
                if (zJ) {
                    vl.j("splashLoadAd", "不满足删除条件，不执行删除操作(true)".concat(String.valueOf(zJ)));
                    return;
                }
                TreeMap treeMap = new TreeMap();
                for (File file : list) {
                    treeMap.put(Long.valueOf(file.lastModified()), file);
                }
                for (Map.Entry entry : treeMap.entrySet()) {
                    if (entry != null && !zJ) {
                        vl.r("splashLoadAd", "LRUDeleteFile deleting fileTime ".concat(String.valueOf(((Long) entry.getKey()).longValue())));
                        File file2 = (File) entry.getValue();
                        long length = file2.length();
                        if (file2.delete()) {
                            size--;
                            jXt -= length;
                            vl.j("splashLoadAd", "删除 一个 Cache file 当前总个数：".concat(String.valueOf(size)));
                        } else {
                            vl.r("splashLoadAd", "Error deleting file " + file2 + " for trimming cache");
                        }
                        if (j(file2, jXt, size)) {
                            vl.j("splashLoadAd", "停止删除 当前总个数 totalCount：" + size + " 最大值存储上限个数 maxCount " + this.j + " 最小个数 " + this.xt);
                            return;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.oq.j
    protected boolean j(long j, int i) {
        return i <= this.j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.oq.j
    protected boolean j(File file, long j, int i) {
        return i <= this.xt;
    }

    @Override // com.bytedance.sdk.openadsdk.core.oq.j
    protected void j(List<File> list) {
        if (this.cw) {
            r(list);
            this.cw = false;
        } else {
            cw(list);
        }
    }
}
