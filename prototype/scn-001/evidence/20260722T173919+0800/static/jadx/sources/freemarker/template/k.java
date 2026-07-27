package freemarker.template;

import defpackage.vt3;

/* JADX INFO: loaded from: classes5.dex */
public interface k extends vt3 {

    public interface a {
        l getKey() throws TemplateModelException;

        l getValue() throws TemplateModelException;
    }

    public interface b {
        boolean hasNext() throws TemplateModelException;

        a next() throws TemplateModelException;
    }

    b keyValuePairIterator() throws TemplateModelException;
}
