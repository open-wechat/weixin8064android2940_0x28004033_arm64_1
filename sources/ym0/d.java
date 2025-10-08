package ym0;

import java.util.ArrayList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class d extends q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final d f437765d = new d();

    public d() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        ArrayList request = (ArrayList) obj;
        ArrayList result = (ArrayList) obj2;
        ArrayList sessionType = (ArrayList) obj3;
        o.g(request, "request");
        o.g(result, "result");
        o.g(sessionType, "sessionType");
        c.f437762q = request;
        c.f437763r = result;
        c.f437764s = sessionType;
        return f0.f319900a;
    }
}
