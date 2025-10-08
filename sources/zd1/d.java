package zd1;

import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.mm.plugin.appbrand.jsapi.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class d extends n0 {
    public static final int CTRL_INDEX = 1227;
    public static final String NAME = "sheetModeWindowStateChangedEvent";

    public final void x(x service, e state) {
        o.g(service, "service");
        o.g(state, "state");
        m2.j("MicroMsg.JsApiSheetModeWindowStateChangedEvent", "[dispatchEvent] state=" + state, null);
        int iOrdinal = state.ordinal();
        if (iOrdinal == 0) {
            u(service);
            HashMap map = new HashMap();
            map.put("state", "fullPage");
            t(map);
            m();
            return;
        }
        if (iOrdinal != 1) {
            return;
        }
        u(service);
        HashMap map2 = new HashMap();
        map2.put("state", "halfPage");
        t(map2);
        m();
    }
}
