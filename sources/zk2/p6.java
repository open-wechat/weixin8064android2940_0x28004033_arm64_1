package zk2;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.type.IPCString;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p6 implements com.tencent.mm.plugin.appbrand.widget.d0 {
    public static final Object e(p6 p6Var, String str, boolean z16, Continuation continuation) {
        p6Var.getClass();
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        us4.n nVar = new us4.n(rVar);
        try {
            lf0.g gVar = new lf0.g(str);
            gVar.r("isFirstReq", z16);
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            str = string;
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderProductAutoScrollWidget", "fetch data, append isFirstReq failed", null);
        }
        com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.a3.f181961b, new IPCString(str), l6.class, new o6(nVar));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.d0
    public int a() {
        return R.id.r_1;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.d0
    public void b(Context context, String data, di5.l onWidgetCreated) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(onWidgetCreated, "onWidgetCreated");
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new n6(this, data, context, onWidgetCreated, null), 3, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.d0
    public RelativeLayout.LayoutParams c() {
        return new RelativeLayout.LayoutParams(-1, -2);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.d0
    public View d(Context context, String data) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(data, "data");
        com.tencent.mm.sdk.platformtools.m2.j("FinderProductAutoScrollWidget", "create widget with data ".concat(data), null);
        return new View(context);
    }
}
