package yy2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.xh3;
import wq4.yh3;

/* loaded from: classes2.dex */
public class e extends n1 implements l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f440539d;

    /* renamed from: e */
    public yh3 f440540e = null;

    /* renamed from: f */
    public u0 f440541f = null;

    public e() {
        this.f440539d = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new xh3();
        lVar.f66575b = new yh3();
        lVar.f66577d = 831;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getwcopackageproductlist";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f440539d = oVarA;
        m2.j("MicroMsg.NetSceneIPCallGetPackageProductList", "NetSceneIPCallGetPackageProductList", null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f440541f = u0Var;
        return dispatch(sVar, this.f440539d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 831;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneIPCallGetPackageProductList", "onGYNetEnd, errType: %d, errCode: %d", Integer.valueOf(i17), Integer.valueOf(i18));
        this.f440540e = (yh3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        u0 u0Var = this.f440541f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
