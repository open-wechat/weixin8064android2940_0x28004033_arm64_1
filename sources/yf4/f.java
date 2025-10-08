package yf4;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.autogen.events.ECardJsApiCheckEvent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.k4;
import com.tencent.mm.sdk.platformtools.m2;
import mq4.x;

/* loaded from: classes.dex */
public class f implements com.tencent.mm.wallet_core.g {

    /* renamed from: a, reason: collision with root package name */
    public final ECardJsApiCheckEvent f436163a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f436164b;

    public f(g gVar, ECardJsApiCheckEvent eCardJsApiCheckEvent) {
        this.f436164b = gVar;
        this.f436163a = eCardJsApiCheckEvent;
    }

    @Override // com.tencent.mm.wallet_core.g
    public Intent onProcessEnd(int i16, Bundle bundle) {
        m2.j("MicroMsg.SubCoreECard", "open process end: %s", Integer.valueOf(i16));
        ECardJsApiCheckEvent eCardJsApiCheckEvent = this.f436163a;
        if (i16 == -1) {
            eCardJsApiCheckEvent.f51444h.f213383a = 0;
            g0.INSTANCE.c(14954, x.f306284a, "openEcard:ok");
        } else {
            eCardJsApiCheckEvent.f51444h.f213383a = -1;
            if (!x.c()) {
                g0.INSTANCE.c(14954, x.f306284a, "openEcard:fail");
            }
        }
        ((k4) eCardJsApiCheckEvent.f51443g.f213257l).run();
        if (!x.c()) {
            x.f306284a = null;
        }
        this.f436164b.f436165d = null;
        Intent intent = new Intent();
        intent.putExtras(bundle);
        return intent;
    }
}
