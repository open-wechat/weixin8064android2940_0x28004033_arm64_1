package yy2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.vh3;
import wq4.wh3;

/* loaded from: classes.dex */
public class d extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f440536d;

    /* renamed from: e, reason: collision with root package name */
    public wh3 f440537e = null;

    /* renamed from: f, reason: collision with root package name */
    public u0 f440538f;

    public d() {
        this.f440536d = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new vh3();
        lVar.f66575b = new wh3();
        lVar.f66577d = 288;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getwcogiftcardlist";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f440536d = oVarA;
        m2.j("MicroMsg.NetSceneIPCallGetGiftCardList", "NetSceneIPCallGetGiftCardList", null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f440538f = u0Var;
        return dispatch(sVar, this.f440536d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 288;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneIPCallGetGiftCardList", "onGYNetEnd, errType: %d, errCode: %d", Integer.valueOf(i17), Integer.valueOf(i18));
        this.f440537e = (wh3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        u0 u0Var = this.f440538f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
