package zi5;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* loaded from: classes11.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final g f445120d = new g();

    public g() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ParameterizedType it = (ParameterizedType) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Type ownerType = it.getOwnerType();
        if (ownerType instanceof ParameterizedType) {
            return (ParameterizedType) ownerType;
        }
        return null;
    }
}
