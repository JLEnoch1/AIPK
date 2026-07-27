package io.sentry.protocol;

import defpackage.kl2;
import defpackage.mf1;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.xq1;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class DebugImage implements pr1 {
    public static final String JVM = "jvm";
    public static final String PROGUARD = "proguard";
    private String arch;
    private String codeFile;
    private String codeId;
    private String debugFile;
    private String debugId;
    private String imageAddr;
    private Long imageSize;
    private String type;
    private Map<String, Object> unknown;
    private String uuid;

    public static final class a implements xq1<DebugImage> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DebugImage a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            DebugImage debugImage = new DebugImage();
            kl2Var.beginObject();
            HashMap map = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "debug_file":
                        debugImage.debugFile = kl2Var.f0();
                        break;
                    case "image_addr":
                        debugImage.imageAddr = kl2Var.f0();
                        break;
                    case "image_size":
                        debugImage.imageSize = kl2Var.Y();
                        break;
                    case "code_file":
                        debugImage.codeFile = kl2Var.f0();
                        break;
                    case "arch":
                        debugImage.arch = kl2Var.f0();
                        break;
                    case "type":
                        debugImage.type = kl2Var.f0();
                        break;
                    case "uuid":
                        debugImage.uuid = kl2Var.f0();
                        break;
                    case "debug_id":
                        debugImage.debugId = kl2Var.f0();
                        break;
                    case "code_id":
                        debugImage.codeId = kl2Var.f0();
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        kl2Var.a0(mf1Var, map, strNextName);
                        break;
                }
            }
            kl2Var.endObject();
            debugImage.setUnknown(map);
            return debugImage;
        }
    }

    public String getArch() {
        return this.arch;
    }

    public String getCodeFile() {
        return this.codeFile;
    }

    public String getCodeId() {
        return this.codeId;
    }

    public String getDebugFile() {
        return this.debugFile;
    }

    public String getDebugId() {
        return this.debugId;
    }

    public String getImageAddr() {
        return this.imageAddr;
    }

    public Long getImageSize() {
        return this.imageSize;
    }

    public String getType() {
        return this.type;
    }

    public Map<String, Object> getUnknown() {
        return this.unknown;
    }

    public String getUuid() {
        return this.uuid;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.uuid != null) {
            pl2Var.f("uuid").h(this.uuid);
        }
        if (this.type != null) {
            pl2Var.f("type").h(this.type);
        }
        if (this.debugId != null) {
            pl2Var.f("debug_id").h(this.debugId);
        }
        if (this.debugFile != null) {
            pl2Var.f("debug_file").h(this.debugFile);
        }
        if (this.codeId != null) {
            pl2Var.f("code_id").h(this.codeId);
        }
        if (this.codeFile != null) {
            pl2Var.f("code_file").h(this.codeFile);
        }
        if (this.imageAddr != null) {
            pl2Var.f("image_addr").h(this.imageAddr);
        }
        if (this.imageSize != null) {
            pl2Var.f("image_size").j(this.imageSize);
        }
        if (this.arch != null) {
            pl2Var.f("arch").h(this.arch);
        }
        Map<String, Object> map = this.unknown;
        if (map != null) {
            for (String str : map.keySet()) {
                pl2Var.f(str).d(mf1Var, this.unknown.get(str));
            }
        }
        pl2Var.endObject();
    }

    public void setArch(String str) {
        this.arch = str;
    }

    public void setCodeFile(String str) {
        this.codeFile = str;
    }

    public void setCodeId(String str) {
        this.codeId = str;
    }

    public void setDebugFile(String str) {
        this.debugFile = str;
    }

    public void setDebugId(String str) {
        this.debugId = str;
    }

    public void setImageAddr(String str) {
        this.imageAddr = str;
    }

    public void setImageSize(Long l) {
        this.imageSize = l;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUnknown(Map<String, Object> map) {
        this.unknown = map;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public void setImageSize(long j) {
        this.imageSize = Long.valueOf(j);
    }
}
