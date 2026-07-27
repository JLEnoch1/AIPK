package com.example.config.model;

import defpackage.pn1;

/* JADX INFO: loaded from: classes3.dex */
public final class Schema {
    private String schemaClientPath;
    private String schemaHomePath;
    private String schemaHostName;
    private String schemaProtocol;
    private String universeLinkHost;

    public Schema(String str, String str2, String str3, String str4, String str5) {
        pn1.f(str, "schemaProtocol");
        pn1.f(str2, "schemaClientPath");
        pn1.f(str3, "universeLinkHost");
        pn1.f(str4, "schemaHostName");
        pn1.f(str5, "schemaHomePath");
        this.schemaProtocol = str;
        this.schemaClientPath = str2;
        this.universeLinkHost = str3;
        this.schemaHostName = str4;
        this.schemaHomePath = str5;
    }

    public static /* synthetic */ Schema copy$default(Schema schema, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = schema.schemaProtocol;
        }
        if ((i & 2) != 0) {
            str2 = schema.schemaClientPath;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = schema.universeLinkHost;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = schema.schemaHostName;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = schema.schemaHomePath;
        }
        return schema.copy(str, str6, str7, str8, str5);
    }

    public final String component1() {
        return this.schemaProtocol;
    }

    public final String component2() {
        return this.schemaClientPath;
    }

    public final String component3() {
        return this.universeLinkHost;
    }

    public final String component4() {
        return this.schemaHostName;
    }

    public final String component5() {
        return this.schemaHomePath;
    }

    public final Schema copy(String str, String str2, String str3, String str4, String str5) {
        pn1.f(str, "schemaProtocol");
        pn1.f(str2, "schemaClientPath");
        pn1.f(str3, "universeLinkHost");
        pn1.f(str4, "schemaHostName");
        pn1.f(str5, "schemaHomePath");
        return new Schema(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Schema)) {
            return false;
        }
        Schema schema = (Schema) obj;
        return pn1.a(this.schemaProtocol, schema.schemaProtocol) && pn1.a(this.schemaClientPath, schema.schemaClientPath) && pn1.a(this.universeLinkHost, schema.universeLinkHost) && pn1.a(this.schemaHostName, schema.schemaHostName) && pn1.a(this.schemaHomePath, schema.schemaHomePath);
    }

    public final String getSchemaClientPath() {
        return this.schemaClientPath;
    }

    public final String getSchemaHomePath() {
        return this.schemaHomePath;
    }

    public final String getSchemaHostName() {
        return this.schemaHostName;
    }

    public final String getSchemaProtocol() {
        return this.schemaProtocol;
    }

    public final String getUniverseLinkHost() {
        return this.universeLinkHost;
    }

    public int hashCode() {
        return (((((((this.schemaProtocol.hashCode() * 31) + this.schemaClientPath.hashCode()) * 31) + this.universeLinkHost.hashCode()) * 31) + this.schemaHostName.hashCode()) * 31) + this.schemaHomePath.hashCode();
    }

    public final void setSchemaClientPath(String str) {
        pn1.f(str, "<set-?>");
        this.schemaClientPath = str;
    }

    public final void setSchemaHomePath(String str) {
        pn1.f(str, "<set-?>");
        this.schemaHomePath = str;
    }

    public final void setSchemaHostName(String str) {
        pn1.f(str, "<set-?>");
        this.schemaHostName = str;
    }

    public final void setSchemaProtocol(String str) {
        pn1.f(str, "<set-?>");
        this.schemaProtocol = str;
    }

    public final void setUniverseLinkHost(String str) {
        pn1.f(str, "<set-?>");
        this.universeLinkHost = str;
    }

    public String toString() {
        return "Schema(schemaProtocol=" + this.schemaProtocol + ", schemaClientPath=" + this.schemaClientPath + ", universeLinkHost=" + this.universeLinkHost + ", schemaHostName=" + this.schemaHostName + ", schemaHomePath=" + this.schemaHomePath + ')';
    }
}
