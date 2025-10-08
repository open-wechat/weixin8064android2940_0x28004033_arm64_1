package yy2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import nd4.d0;
import nt0.w1;
import wq4.n25;
import wq4.o25;

/* loaded from: classes9.dex */
public class i extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f440552d;

    /* renamed from: e, reason: collision with root package name */
    public final n25 f440553e;

    /* renamed from: f, reason: collision with root package name */
    public o25 f440554f = null;

    /* renamed from: g, reason: collision with root package name */
    public u0 f440555g = null;

    public i(String str, String str2, int i16, int i17, int i18) {
        this.f440552d = null;
        this.f440553e = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new n25();
        lVar.f66575b = new o25();
        lVar.f66577d = 991;
        lVar.f66576c = "/cgi-bin/micromsg-bin/pstninvite";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f440552d = oVarA;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iE = d0.e(a3.f181960a);
        n25 n25Var = (n25) oVarA.f66620a.f66594a;
        n25Var.f405328d = w1.s();
        n25Var.f405329e = str2;
        n25Var.f405333i = str;
        n25Var.f405332h = i16;
        n25Var.f405330f = iE;
        n25Var.f405334m = 1;
        n25Var.f405331g = jCurrentTimeMillis;
        n25Var.f405335n = i17;
        n25Var.f405336o = i18;
        this.f440553e = n25Var;
        m2.j("MicroMsg.NetSceneIPCallInvite", "toUsername: %s, phoneNumber: %s, invitedId: %s, netType: %d, dialScene: %d, countryType: %d", str, str2, Integer.valueOf(i16), Integer.valueOf(iE), Integer.valueOf(i17), Integer.valueOf(i18));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f440555g = u0Var;
        return dispatch(sVar, this.f440552d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 991;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneIPCallInvite", "onGYNetEnd, errType: %d, errCode: %d", Integer.valueOf(i17), Integer.valueOf(i18));
        this.f440554f = (o25) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i17 == 0 || i18 == 0) {
            u0 u0Var = this.f440555g;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            }
            return;
        }
        u0 u0Var2 = this.f440555g;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        }
    }
}
