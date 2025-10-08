package zx;

import com.tencent.mm.R;
import com.tencent.mm.feature.ecs.jsapi.SelectContactEcsActionHandler$IPCSingleUserInfo;
import com.tencent.mm.feature.ecs.jsapi.SelectContactEcsActionHandler$IPCUserTicket;
import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import iw.i;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import nt0.s1;
import nx.a1;
import ox.i2;
import ox.j2;
import ox.u1;
import ox.v1;
import ux.y0;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lzx/a0;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/feature/ecs/jsapi/SelectContactEcsActionHandler$IPCUserTicket;", "Lcom/tencent/mm/feature/ecs/jsapi/SelectContactEcsActionHandler$IPCSingleUserInfo;", "<init>", "()V", "plugin-ecs_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
public final class a0 implements j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        u1 u1Var;
        SelectContactEcsActionHandler$IPCUserTicket selectContactEcsActionHandler$IPCUserTicket = (SelectContactEcsActionHandler$IPCUserTicket) obj;
        String userName = selectContactEcsActionHandler$IPCUserTicket != null ? selectContactEcsActionHandler$IPCUserTicket.f62202d : null;
        if (d3.d4(userName)) {
            m2.j("MicroMsg.SelectContactEcsActionHandler", "IPCGetExclusiveSelectedUserInfo, select contact is open im", null);
            if (rVar != null) {
                rVar.a(new SelectContactEcsActionHandler$IPCSingleUserInfo("", "", a3.f181960a.getResources().getString(R.string.nce)));
                return;
            }
            return;
        }
        boolean z16 = false;
        if ((userName == null || userName.length() == 0) || !d3.B4(userName)) {
            if (rVar != null) {
                rVar.a(new SelectContactEcsActionHandler$IPCSingleUserInfo("", "", a3.f181960a.getResources().getString(R.string.ncd)));
                return;
            }
            return;
        }
        String strGa = ((y0) ((v1) bv4.n0.c(v1.class))).ga(selectContactEcsActionHandler$IPCUserTicket.f62203e);
        kotlin.jvm.internal.o.g(userName, "userName");
        if (d3.E4(strGa)) {
            ((hw.a) ((i) bv4.n0.c(i.class))).getClass();
            List listM = s1.m(strGa);
            kotlin.jvm.internal.o.d(listM);
            if (!listM.isEmpty()) {
                Iterator it = listM.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((String) it.next()).equals(userName)) {
                        z16 = true;
                        break;
                    }
                }
            }
        } else {
            m2.j("MicroMsg.EcsUtil", "isInChatRoomList, chatroom:" + strGa + " is not group", null);
        }
        if (!z16) {
            m2.j("MicroMsg.SelectContactEcsActionHandler", "IPCGetExclusiveSelectedUserInf, select contact is not in group", null);
            if (rVar != null) {
                rVar.a(new SelectContactEcsActionHandler$IPCSingleUserInfo("", "", a3.f181960a.getResources().getString(R.string.ncc)));
                return;
            }
            return;
        }
        y0 y0Var = (y0) ((v1) bv4.n0.c(v1.class));
        y0Var.aa();
        StringBuilder sb6 = new StringBuilder("updateSendGiftSessionRecipientUsername passedTicket:");
        String str = selectContactEcsActionHandler$IPCUserTicket.f62203e;
        sb6.append(str);
        m2.j("MicroMsg.EcsGiftSendSessionMgr", sb6.toString(), null);
        if (y0Var.da(str) && (u1Var = (u1) y0Var.ma().get(str)) != null) {
            u1Var.f322804a = userName;
        }
        i2 i2VarAa = ((a1) ((j2) bv4.n0.c(j2.class))).aa(userName, strGa);
        if (rVar != null) {
            rVar.a(new SelectContactEcsActionHandler$IPCSingleUserInfo(i2VarAa.f322781a, i2VarAa.f322782b, ""));
        }
    }
}
