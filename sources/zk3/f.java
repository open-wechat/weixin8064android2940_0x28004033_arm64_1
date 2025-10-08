package zk3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.vb6;
import wq4.wb6;

/* loaded from: classes10.dex */
public class f extends a {

    /* renamed from: u */
    public static final /* synthetic */ int f445911u = 0;

    /* renamed from: t */
    public wb6 f445912t;

    public f(String str, String str2) {
        l lVar = new l();
        lVar.f66574a = new vb6();
        lVar.f66575b = new wb6();
        lVar.f66577d = 2993;
        lVar.f66576c = "/cgi-bin/mmpay-bin/transferphonegethisrcvrs";
        o oVarA = lVar.a();
        this.f445904r = oVarA;
        vb6 vb6Var = (vb6) oVarA.f66620a.f66594a;
        vb6Var.f412401d = str;
        vb6Var.f412402e = str2;
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitGetRecord", "do scene NetSceneMobileRemitGetRecord last_id:%s homepage_ext:%s", str, str2);
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitGetRecord", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        wb6 wb6Var = (wb6) ((o) v0Var).f66621b.f66604a;
        this.f445912t = wb6Var;
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitGetRecord", "ret_code: %s, ret_msg: %s", Integer.valueOf(wb6Var.f413274d), this.f445912t.f413275e);
        u0 u0Var = this.f445905s;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        wb6 wb6Var = (wb6) ((o) v0Var).f66621b.f66604a;
        this.f200671f = wb6Var.f413274d;
        this.f200673h = wb6Var.f413275e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2993;
    }
}
