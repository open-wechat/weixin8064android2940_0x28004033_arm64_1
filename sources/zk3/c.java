package zk3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.finder.e1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.tb6;
import wq4.ub6;

/* loaded from: classes8.dex */
public class c extends a {

    /* renamed from: t */
    public ub6 f445908t;

    public c(String str) {
        l lVar = new l();
        lVar.f66574a = new tb6();
        lVar.f66575b = new ub6();
        lVar.f66577d = e1.CTRL_INDEX;
        lVar.f66576c = "/cgi-bin/mmpay-bin/transferphonedelhisrcvr";
        o oVarA = lVar.a();
        this.f445904r = oVarA;
        ((tb6) oVarA.f66620a.f66594a).f410662d = str;
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitGetHomePage", "do scene NetSceneMobileRemitDeleteRecord rcvr_id:%s ", str);
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitGetHomePage", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        ub6 ub6Var = (ub6) ((o) v0Var).f66621b.f66604a;
        this.f445908t = ub6Var;
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitGetHomePage", "ret_code: %s, ret_msg: %s", Integer.valueOf(ub6Var.f411476d), this.f445908t.f411477e);
        u0 u0Var = this.f445905s;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        ub6 ub6Var = (ub6) ((o) v0Var).f66621b.f66604a;
        this.f200671f = ub6Var.f411476d;
        this.f200673h = ub6Var.f411477e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return e1.CTRL_INDEX;
    }
}
