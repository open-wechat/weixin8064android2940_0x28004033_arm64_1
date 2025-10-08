package zk3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.xb6;
import wq4.yb6;

/* loaded from: classes10.dex */
public class h extends a {

    /* renamed from: w */
    public static final /* synthetic */ int f445913w = 0;

    /* renamed from: t */
    public final String f445914t;

    /* renamed from: u */
    public final String f445915u;

    /* renamed from: v */
    public yb6 f445916v;

    public h(String str, String str2, String str3, int i16) {
        l lVar = new l();
        lVar.f66574a = new xb6();
        lVar.f66575b = new yb6();
        lVar.f66577d = 1495;
        lVar.f66576c = "/cgi-bin/mmpay-bin/transferphonegetrcvr";
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f445904r = oVarA;
        xb6 xb6Var = (xb6) oVarA.f66620a.f66594a;
        xb6Var.f414190d = str;
        xb6Var.f414191e = str2;
        xb6Var.f414192f = str3;
        xb6Var.f414193g = i16;
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitGetRecvInfo", "do scene NetSceneMobileRemitGetRecvInfo phone:%s rcvr_id:%s input_type:%s", str, str2, Integer.valueOf(i16));
        this.f445914t = str2;
        this.f445915u = str;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitGetRecvInfo", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        yb6 yb6Var = (yb6) ((o) v0Var).f66621b.f66604a;
        this.f445916v = yb6Var;
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitGetRecvInfo", "ret_code: %s, ret_msg: %s", Integer.valueOf(yb6Var.f415086d), this.f445916v.f415087e);
        u0 u0Var = this.f445905s;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        yb6 yb6Var = (yb6) ((o) v0Var).f66621b.f66604a;
        this.f200671f = yb6Var.f415086d;
        this.f200673h = yb6Var.f415087e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1495;
    }
}
