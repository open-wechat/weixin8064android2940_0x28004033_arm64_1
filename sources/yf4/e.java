package yf4;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.autogen.events.ECardJsApiCheckEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.k4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.j4;
import mq4.x;
import rg0.j1;

/* loaded from: classes.dex */
public class e implements u0 {

    /* renamed from: d */
    public final /* synthetic */ j4 f436159d;

    /* renamed from: e */
    public final /* synthetic */ ECardJsApiCheckEvent f436160e;

    /* renamed from: f */
    public final /* synthetic */ String f436161f;

    /* renamed from: g */
    public final /* synthetic */ g f436162g;

    public e(g gVar, j4 j4Var, ECardJsApiCheckEvent eCardJsApiCheckEvent, String str) {
        this.f436162g = gVar;
        this.f436159d = j4Var;
        this.f436160e = eCardJsApiCheckEvent;
        this.f436161f = str;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        j1.i();
        j1.n().f345592b.s(580, this);
        ECardJsApiCheckEvent eCardJsApiCheckEvent = this.f436160e;
        if (i16 != 0 || i17 != 0) {
            m2.e("MicroMsg.SubCoreECard", "jsapi check fail", null);
            eCardJsApiCheckEvent.f51444h.f213383a = -1;
            ((k4) eCardJsApiCheckEvent.f51443g.f213257l).run();
            return;
        }
        m2.j("MicroMsg.SubCoreECard", "jsapi check success", null);
        x.f306284a = ((jf4.d) n1Var).K();
        Context context = (Context) this.f436159d.f213255j.get();
        if (context == null || !(context instanceof Activity)) {
            eCardJsApiCheckEvent.f51444h.f213383a = -1;
            ((k4) eCardJsApiCheckEvent.f51443g.f213257l).run();
            return;
        }
        g gVar = this.f436162g;
        gVar.f436165d = new f(gVar, eCardJsApiCheckEvent);
        int iO = x8.O(eCardJsApiCheckEvent.f51443g.f213254i, 0);
        j4 j4Var = eCardJsApiCheckEvent.f51443g;
        ag4.f.d(iO, j4Var.f213256k, j4Var.f213253h, this.f436161f, context, gVar.f436165d);
    }
}
