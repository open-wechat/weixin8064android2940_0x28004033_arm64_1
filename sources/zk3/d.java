package zk3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.bc6;
import wq4.cc6;

/* loaded from: classes10.dex */
public class d extends a {

    /* renamed from: u */
    public static final /* synthetic */ int f445909u = 0;

    /* renamed from: t */
    public cc6 f445910t;

    public d(boolean z16) {
        l lVar = new l();
        lVar.f66574a = new bc6();
        lVar.f66575b = new cc6();
        lVar.f66577d = 2952;
        lVar.f66576c = "/cgi-bin/mmpay-bin/transferphonehomepage";
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f445904r = oVarA;
        ((bc6) oVarA.f66620a.f66594a).f395453d = z16;
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitGetHomePage", "do scene NetSceneMobileRemitGetHomePage, is signed\uff1a%s", Boolean.valueOf(z16));
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitGetHomePage", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        cc6 cc6Var = (cc6) ((o) v0Var).f66621b.f66604a;
        this.f445910t = cc6Var;
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitGetHomePage", "ret_code: %s, ret_msg: %s", Integer.valueOf(cc6Var.f396315d), this.f445910t.f396316e);
        u0 u0Var = this.f445905s;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        cc6 cc6Var = (cc6) ((o) v0Var).f66621b.f66604a;
        this.f200671f = cc6Var.f396315d;
        this.f200673h = cc6Var.f396316e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2952;
    }
}
