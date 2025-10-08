package zf4;

import bv4.n0;
import com.tencent.mm.autogen.events.ECardJsApiCheckEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.j4;
import java.util.HashMap;
import rg0.j1;

/* loaded from: classes.dex */
public class i extends com.tencent.mm.sdk.event.n {
    public i() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        String[] strArrSplit;
        ECardJsApiCheckEvent eCardJsApiCheckEvent = (ECardJsApiCheckEvent) iEvent;
        yf4.g gVar = (yf4.g) n0.c(yf4.g.class);
        gVar.getClass();
        j4 j4Var = eCardJsApiCheckEvent.f51443g;
        HashMap map = new HashMap();
        if (!x8.K0(j4Var.f213249d) && (strArrSplit = j4Var.f213249d.split("&")) != null && strArrSplit.length > 0) {
            for (int i16 = 0; i16 < strArrSplit.length; i16++) {
                if (!x8.K0(strArrSplit[i16])) {
                    String[] strArrSplit2 = strArrSplit[i16].split("=");
                    if (strArrSplit2.length == 2 && !x8.K0(strArrSplit2[0])) {
                        map.put(strArrSplit2[0], strArrSplit2[1]);
                    }
                }
            }
        }
        String str = (String) map.get("extradata");
        m2.j("MicroMsg.SubCoreECard", "start openECard, extraData: %s, packageExt: %s", str, map);
        jf4.d dVar = new jf4.d(j4Var.f213246a, j4Var.f213247b, j4Var.f213248c, j4Var.f213249d, j4Var.f213251f, j4Var.f213250e, j4Var.f213252g, 15, "openECard", j4Var.f213258m);
        j1.i();
        j1.n().f345592b.a(580, new yf4.e(gVar, j4Var, eCardJsApiCheckEvent, str));
        j1.i();
        j1.n().f345592b.g(dVar);
        return false;
    }
}
