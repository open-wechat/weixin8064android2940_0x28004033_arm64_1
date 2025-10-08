package zt;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.Map;
import nt0.ac;
import wq4.b4;

/* loaded from: classes4.dex */
public class h0 implements ac {
    @Override // nt0.ac
    public void D0(com.tencent.mm.modelbase.p0 p0Var) {
        b4 b4Var = p0Var.f66635a;
        if (b4Var == null) {
            m2.e("BizSysCmdMsgListener", "AddMsg is null.", null);
            return;
        }
        String strG = yy0.j1.g(b4Var.f395287h);
        if (x8.K0(strG)) {
            m2.e("BizSysCmdMsgListener", "msg content is null", null);
            return;
        }
        Map mapC = da.c(strG, "sysmsg", null);
        if (mapC == null || mapC.size() <= 0) {
            m2.e("BizSysCmdMsgListener", "receiveMessage, no sysmsg", null);
            return;
        }
        if (!"mmbizattrappsvr_BizAttrSync".equalsIgnoreCase((String) mapC.get(".sysmsg.$type"))) {
            m2.e("BizSysCmdMsgListener", "receiveMessage, type not BizAttrSync.", null);
            return;
        }
        int iO = x8.O((String) mapC.get(".sysmsg.mmbizattrappsvr_BizAttrSync.openflag"), 0);
        m2.j("BizSysCmdMsgListener", "BizAttrSync openFlag : %d.", Integer.valueOf(iO));
        rg0.j1.u().d().x(y2.USERINFO_BIZ_ATTR_SYNC_OPEN_FLAG_INT, Integer.valueOf(iO));
        rg0.j1.u().d().i(true);
    }

    @Override // nt0.ac
    public void U0(com.tencent.mm.modelbase.r0 r0Var) {
    }
}
