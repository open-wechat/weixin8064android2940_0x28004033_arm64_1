package zi5;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* loaded from: classes8.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final h f445122d = new h();

    public h() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ParameterizedType it = (ParameterizedType) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Type[] actualTypeArguments = it.getActualTypeArguments();
        kotlin.jvm.internal.o.f(actualTypeArguments, "getActualTypeArguments(...)");
        return ph5.z.B(actualTypeArguments);
    }
}
