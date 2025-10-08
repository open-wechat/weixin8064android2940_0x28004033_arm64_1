package zk3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.hc6;
import wq4.ic6;

/* loaded from: classes8.dex */
public class i extends a {

    /* renamed from: t */
    public ic6 f445917t;

    public i(String str, String str2, String str3, String str4, int i16, String str5, String str6) {
        l lVar = new l();
        lVar.f66574a = new hc6();
        lVar.f66575b = new ic6();
        lVar.f66577d = 1903;
        lVar.f66576c = "/cgi-bin/mmpay-bin/transferphonesuccpage";
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f445904r = oVarA;
        hc6 hc6Var = (hc6) oVarA.f66620a.f66594a;
        hc6Var.f400734d = str;
        hc6Var.f400735e = str2;
        hc6Var.f400736f = str3;
        hc6Var.f400737g = str4;
        hc6Var.f400738h = i16;
        hc6Var.f400739i = str5;
        hc6Var.f400740m = str6;
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitGetSuccPage", "do scene NetSceneMobileRemitGetSuccPage out_trade_no:%s trans_id:%s rcvr_openid:%s rcvr_token:%s amount:%s placeorder_token:%s placeorder_ext:%s", str, str2, str3, str4, Integer.valueOf(i16), str5, str6);
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitGetSuccPage", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        ic6 ic6Var = (ic6) ((o) v0Var).f66621b.f66604a;
        this.f445917t = ic6Var;
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitGetSuccPage", "ret_code: %s, ret_msg: %s", Integer.valueOf(ic6Var.f401486d), this.f445917t.f401487e);
        u0 u0Var = this.f445905s;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        ic6 ic6Var = (ic6) ((o) v0Var).f66621b.f66604a;
        this.f200671f = ic6Var.f401486d;
        this.f200673h = ic6Var.f401487e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1903;
    }
}
