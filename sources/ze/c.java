package ze;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.o1;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.ArrayDeque;
import java.util.Queue;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes12.dex */
public final class c {

    /* renamed from: b */
    public static b f444401b;

    /* renamed from: a */
    public static final c f444400a = new c();

    /* renamed from: c */
    public static final Queue f444402c = new ArrayDeque(2);

    public final void a(t tVar, l lVar, b content) {
        o.g(content, "content");
        String str = z.f182616a;
        if (tVar == null || lVar == null) {
            StringBuilder sb6 = new StringBuilder("appBrandPage == null: ");
            sb6.append(tVar == null);
            sb6.append(", appBrandService == null: ");
            sb6.append(lVar == null);
            m2.j("Luggage.ExtendEditableKeyboardHeightDispatcher", sb6.toString(), null);
            return;
        }
        f444401b = content;
        di5.a aVar = content.f444399d;
        if (aVar != null) {
            aVar.invoke();
        }
        b bVar = f444401b;
        if (bVar != null) {
            o1 o1Var = new o1();
            int i16 = bVar.f444396a > 0 ? bVar.f444397b : 0;
            Integer num = bVar.f444398c;
            if ((num != null ? num.intValue() : -1) < 0) {
                num = null;
            }
            o1Var.s("height", Integer.valueOf(zc1.z.e(i16)));
            if (num != null) {
                o1Var.s("viewId", Integer.valueOf(num.intValue()));
            }
            o1Var.u(lVar);
            o1Var.m();
            o1Var.u(tVar);
            o1Var.m();
        }
        f444401b = null;
    }

    public final boolean b() {
        Queue queue = f444402c;
        if (((ArrayDeque) queue).size() < 2) {
            return true;
        }
        a aVar = (a) n0.U(queue);
        int i16 = aVar != null ? aVar.f444394a : -1;
        a aVar2 = (a) n0.f0(queue);
        return i16 == (aVar2 != null ? aVar2.f444394a : -1);
    }

    public final void c(a action) {
        o.g(action, "action");
        Queue queue = f444402c;
        if (!queue.isEmpty()) {
            if (action.f444395b == ((a) n0.f0(queue)).f444395b) {
                return;
            }
        }
        if (((ArrayDeque) queue).size() == 2) {
            ((ArrayDeque) queue).poll();
        }
        ((ArrayDeque) queue).offer(action);
    }
}
