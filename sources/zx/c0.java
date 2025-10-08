package zx;

import com.tencent.mm.R;
import com.tencent.mm.feature.ecs.jsapi.SelectContactEcsActionHandler$IPCUserInfo;
import com.tencent.mm.feature.ecs.jsapi.SelectContactEcsActionHandler$IPCUserTicket;
import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.d3;
import iw.i;
import kotlin.Metadata;
import nx.a1;
import ox.i2;
import ox.j2;
import ox.v1;
import ux.y0;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lzx/c0;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/feature/ecs/jsapi/SelectContactEcsActionHandler$IPCUserTicket;", "Lcom/tencent/mm/feature/ecs/jsapi/SelectContactEcsActionHandler$IPCUserInfo;", "<init>", "()V", "plugin-ecs_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
public final class c0 implements j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        SelectContactEcsActionHandler$IPCUserTicket userTicket = (SelectContactEcsActionHandler$IPCUserTicket) obj;
        kotlin.jvm.internal.o.g(userTicket, "userTicket");
        String str = userTicket.f62202d;
        int i16 = 0;
        if (!d3.B4(str) && !d3.A4(str)) {
            if (rVar != null) {
                int i17 = uy.c.f376844a;
                rVar.a(new SelectContactEcsActionHandler$IPCUserInfo("", "", 0, 1, a3.f181960a.getResources().getString(R.string.ncd)));
                return;
            }
            return;
        }
        ((y0) ((v1) bv4.n0.c(v1.class))).sa(str, userTicket.f62203e);
        bv4.m mVarC = bv4.n0.c(j2.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        i2 i2VarAa = ((a1) ((j2) mVarC)).aa(str, null);
        if (d3.A4(str)) {
            int i18 = uy.c.f376844a;
            i16 = 1;
        } else {
            int i19 = uy.c.f376844a;
        }
        int iAa = d3.A4(str) ? ((hw.a) ((i) bv4.n0.c(i.class))).aa(str) : 1;
        if (rVar != null) {
            rVar.a(new SelectContactEcsActionHandler$IPCUserInfo(i2VarAa.f322781a, i2VarAa.f322782b, Integer.valueOf(i16), Integer.valueOf(iAa), ""));
        }
    }
}
