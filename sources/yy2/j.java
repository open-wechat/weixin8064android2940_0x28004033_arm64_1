package yy2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.os6;
import wq4.ps6;

/* loaded from: classes2.dex */
public class j extends n1 implements l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f440556d;

    /* renamed from: e */
    public final os6 f440557e;

    /* renamed from: f */
    public u0 f440558f = null;

    public j(String str) {
        this.f440556d = null;
        this.f440557e = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new os6();
        lVar.f66575b = new ps6();
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.bio.soter.k.CTRL_INDEX;
        lVar.f66576c = "/cgi-bin/micromsg-bin/wcopurchasepackage";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f440556d = oVarA;
        os6 os6Var = (os6) oVarA.f66620a.f66594a;
        this.f440557e = os6Var;
        os6Var.f406779d = str;
        m2.j("MicroMsg.NetSceneIPCallPurchasePackage", "NetSceneIPCallPurchasePackage ProductID:%s", str);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f440558f = u0Var;
        return dispatch(sVar, this.f440556d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.bio.soter.k.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneIPCallPurchasePackage", "onGYNetEnd, errType: %d, errCode: %d", Integer.valueOf(i17), Integer.valueOf(i18));
        u0 u0Var = this.f440558f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
