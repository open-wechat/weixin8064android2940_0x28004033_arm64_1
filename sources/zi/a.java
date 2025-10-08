package zi;

import di5.l;
import java.util.Map;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final a f444937d = new a();

    public a() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map.Entry it = (Map.Entry) obj;
        o.g(it, "it");
        return ((String) it.getKey()) + " = " + ((String) it.getValue());
    }
}
