package zi5;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public abstract class m {
    public static final j a(Annotation[] annotationArr, sj5.c fqName) {
        Annotation annotation;
        kotlin.jvm.internal.o.g(annotationArr, "<this>");
        kotlin.jvm.internal.o.g(fqName, "fqName");
        int length = annotationArr.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                annotation = null;
                break;
            }
            annotation = annotationArr[i16];
            if (kotlin.jvm.internal.o.b(i.a(ci5.a.b(ci5.a.a(annotation))).b(), fqName)) {
                break;
            }
            i16++;
        }
        if (annotation != null) {
            return new j(annotation);
        }
        return null;
    }

    public static final List b(Annotation[] annotationArr) {
        kotlin.jvm.internal.o.g(annotationArr, "<this>");
        ArrayList arrayList = new ArrayList(annotationArr.length);
        for (Annotation annotation : annotationArr) {
            arrayList.add(new j(annotation));
        }
        return arrayList;
    }
}
