package z61;

import com.tencent.mm.plugin.appbrand.jsapi.a6;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class b extends a6 {
    static {
        String str = z.f182616a;
        a6.f74275g = vs4.c.a();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.a6
    public boolean B(y env) {
        o.g(env, "env");
        if (env.e0().shouldInLargeScreenCompatMode()) {
            return true;
        }
        nb1.g gVarE0 = env.e0();
        return (gVarE0 instanceof nb1.o) && (((nb1.o) gVarE0).f309632e instanceof com.tencent.mm.plugin.appbrand.widget.halfscreen.f);
    }
}
