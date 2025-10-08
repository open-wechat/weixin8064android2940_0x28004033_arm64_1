package zi5;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public final class n extends k implements jj5.e {

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f445138b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(sj5.g gVar, Object[] values) {
        super(gVar, null);
        kotlin.jvm.internal.o.g(values, "values");
        this.f445138b = values;
    }

    public List a() {
        Object[] objArr = this.f445138b;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            kotlin.jvm.internal.o.d(obj);
            arrayList.add(i.e(obj.getClass()) ? new c0(null, (Enum) obj) : obj instanceof Annotation ? new l(null, (Annotation) obj) : obj instanceof Object[] ? new n(null, (Object[]) obj) : obj instanceof Class ? new y(null, (Class) obj) : new e0(null, obj));
        }
        return arrayList;
    }
}
