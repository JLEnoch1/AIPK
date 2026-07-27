package freemarker.core;

import defpackage.bj4;
import defpackage.hj4;
import defpackage.ij4;
import freemarker.template.SimpleHash;
import freemarker.template.SimpleSequence;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class APINotSupportedTemplateException extends TemplateException {
    APINotSupportedTemplateException(Environment environment, f5 f5Var, freemarker.template.l lVar) {
        super(null, environment, f5Var, buildDescription(environment, f5Var, lVar));
    }

    protected static j8 buildDescription(Environment environment, f5 f5Var, freemarker.template.l lVar) {
        j8 j8VarB = new j8("The value doesn't support ?api. See requirements in the FreeMarker Manual. (FTL type: ", new bj4(lVar), ", TemplateModel class: ", new hj4(lVar.getClass()), ", ObjectWapper: ", new ij4(environment.Y()), ")").b(f5Var);
        if (f5Var.Y()) {
            j8VarB.h("Only adapted Java objects can possibly have API, not values created inside templates.");
        } else {
            freemarker.template.h hVarY = environment.Y();
            if ((hVarY instanceof freemarker.template.b) && ((lVar instanceof SimpleHash) || (lVar instanceof SimpleSequence))) {
                freemarker.template.b bVar = (freemarker.template.b) hVarY;
                if (!bVar.S()) {
                    j8VarB.i("In the FreeMarker configuration, \"", "object_wrapper", "\" is a DefaultObjectWrapper with its \"useAdaptersForContainers\" property set to false. Setting it to true might solves this problem.");
                    if (bVar.r().intValue() < freemarker.template.n.e) {
                        j8VarB.h("Setting DefaultObjectWrapper's \"incompatibleImprovements\" to 2.3.22 or higher will change the default value of \"useAdaptersForContainers\" to true.");
                    }
                } else if ((lVar instanceof SimpleSequence) && bVar.R()) {
                    j8VarB.i("In the FreeMarker configuration, \"", "object_wrapper", "\" is a DefaultObjectWrapper with its \"forceLegacyNonListCollections\" property set to true. If you are trying to access the API of a non-List Collection, setting the \"forceLegacyNonListCollections\" property to false might solves this problem.");
                }
            }
        }
        return j8VarB;
    }
}
