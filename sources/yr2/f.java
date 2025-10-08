package yr2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.appbrand.jsapi.pay.j1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.kc;
import wq4.iv2;
import wq4.u63;
import wq4.v63;

/* loaded from: classes7.dex */
public final class f extends com.tencent.mm.modelbase.i {

    /* renamed from: m */
    public final String f438951m = "MicroMsg.CgiGetForceNotifyInfoList";

    public f() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new u63();
        lVar.f66575b = new v63();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getforcepush";
        lVar.f66577d = j1.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        v63 resp = (v63) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        boolean zA = rg0.j1.a();
        String str2 = this.f438951m;
        if (!zA) {
            m2.e(str2, "account nor ready", null);
            return;
        }
        m2.j(str2, "CgiGetForceNotifyInfoList errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 0 || i17 != 0) {
            m2.e(str2, "report fail", null);
            return;
        }
        LinkedList linkedList = resp.f412284d;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                iv2 iv2Var = (iv2) it.next();
                j jVar = new j();
                jVar.field_UserName = iv2Var.f401904i;
                jVar.field_ExpiredTime = iv2Var.f401901f * 1000;
                jVar.field_CreateTime = iv2Var.f401900e * 1000;
                int i18 = 0;
                if (!(kc.c() >= jVar.field_ExpiredTime)) {
                    i18 = 1;
                }
                jVar.field_Status = i18;
                jVar.field_ExtInfo = iv2Var.f401905m;
                jVar.field_Description = iv2Var.f401902g;
                jVar.field_UserIcon = iv2Var.f401903h;
                jVar.field_ForcePushId = iv2Var.f401899d;
                m2.j(str2, "ret:%s item:%s", Boolean.valueOf(zr2.a.f447209d.replace(jVar)), jVar);
            }
        }
    }
}
