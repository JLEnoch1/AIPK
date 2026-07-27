package defpackage;

import freemarker.template.TemplateModelException;
import freemarker.template.l;

/* JADX INFO: loaded from: classes5.dex */
public interface hu3 extends l {
    ou3 getChildNodes() throws TemplateModelException;

    String getNodeName() throws TemplateModelException;

    String getNodeType() throws TemplateModelException;

    hu3 getParentNode() throws TemplateModelException;

    String l() throws TemplateModelException;
}
