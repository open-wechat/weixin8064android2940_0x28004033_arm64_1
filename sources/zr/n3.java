package zr;

import android.os.Handler;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeSuspendingMainProcessTriggerCheckEvent;
import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.plugin.appbrand.app.h9;

/* loaded from: classes8.dex */
public class n3 implements com.tencent.mm.app.r2 {
    @Override // com.tencent.mm.app.r2
    public Handler getHandler() {
        return null;
    }

    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
        if (rg0.j1.a()) {
            v31.b bVar = v31.b.f377998a;
            ((rd5.t0) rd5.t0.f344539d).g(v31.a.f377997d);
            com.tencent.mm.plugin.appbrand.app.k0 k0Var = com.tencent.mm.plugin.appbrand.app.k0.f70805a;
            com.tencent.mm.sdk.platformtools.r4 r4VarA = k0Var.a();
            kotlin.jvm.internal.o.d(r4VarA);
            if (!r4VarA.getBoolean("last_appbrand_switch_short_link_highlight", false)) {
                ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).fa();
                com.tencent.mm.sdk.platformtools.r4 r4VarA2 = k0Var.a();
                kotlin.jvm.internal.o.d(r4VarA2);
                r4VarA2.putBoolean("last_appbrand_switch_short_link_highlight", true);
                com.tencent.mm.sdk.platformtools.m2.j("WxaShortLinkCapacity", "short link highlight change to enable!", null);
            }
            AppBrandRuntimeSuspendingMainProcessTriggerCheckEvent.f70529g.a(false);
            com.tencent.mm.sdk.platformtools.m2.j(PluginAppBrand.TAG, "onAppBackground", null);
        }
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        if (rg0.j1.a()) {
            h9.Sa("onAppForeground:" + str, com.tencent.mm.plugin.appbrand.service.r5.f83588i);
            AppBrandRuntimeSuspendingMainProcessTriggerCheckEvent.f70529g.a(false);
            com.tencent.mm.plugin.appbrand.app.a2.ya(com.tencent.mm.plugin.appbrand.app.n1.f70848e);
            com.tencent.mm.sdk.platformtools.m2.j(PluginAppBrand.TAG, "onAppForeground", null);
        }
    }
}
