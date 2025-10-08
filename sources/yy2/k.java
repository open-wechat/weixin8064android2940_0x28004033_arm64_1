package yy2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.q25;
import wq4.r25;

/* loaded from: classes4.dex */
public class k extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f440559d;

    /* renamed from: e, reason: collision with root package name */
    public final q25 f440560e;

    /* renamed from: f, reason: collision with root package name */
    public r25 f440561f = null;

    /* renamed from: g, reason: collision with root package name */
    public u0 f440562g = null;

    public k(int i16, long j16, long j17) {
        this.f440559d = null;
        this.f440560e = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new q25();
        lVar.f66575b = new r25();
        lVar.f66577d = 726;
        lVar.f66576c = "/cgi-bin/micromsg-bin/pstnredirect";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f440559d = oVarA;
        q25 q25Var = (q25) oVarA.f66620a.f66594a;
        this.f440560e = q25Var;
        q25Var.f407966d = i16;
        q25Var.f407967e = j16;
        q25Var.f407968f = j17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f440562g = u0Var;
        return dispatch(sVar, this.f440559d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 726;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneIPCallRedirect", "onGYNetEnd, errType: %d, errCode: %d", Integer.valueOf(i17), Integer.valueOf(i18));
        this.f440561f = (r25) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        u0 u0Var = this.f440562g;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
