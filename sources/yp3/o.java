package yp3;

import com.tencent.mm.autogen.events.ConfigUpdatedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import rd5.t0;

/* loaded from: classes.dex */
public final class o extends com.tencent.mm.sdk.event.n {
    public o() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ConfigUpdatedEvent event = (ConfigUpdatedEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        if (!kotlin.jvm.internal.o.b(event.f51420g.f213570a, "clicfg_oneshot_file_list")) {
            return false;
        }
        try {
            String strIa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ia("clicfg_oneshot_file_list", "");
            if (!(strIa == null || strIa.length() == 0)) {
                r4 r4VarH = r4.H("oneshot_action");
                if (!kotlin.jvm.internal.o.b(strIa, r4VarH.getString("file_list", null))) {
                    r4VarH.A("file_list", strIa);
                    ((t0) t0.f344539d).g(n.f438377d);
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.ListFile", e16, "Cannot list files", new Object[0]);
        }
        return true;
    }
}
