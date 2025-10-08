package yy2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.l25;
import wq4.m25;

/* loaded from: classes4.dex */
public class h extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f440549d;

    /* renamed from: e, reason: collision with root package name */
    public final l25 f440550e;

    /* renamed from: f, reason: collision with root package name */
    public u0 f440551f = null;

    public h(int i16, long j16, long j17) {
        this.f440549d = null;
        this.f440550e = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new l25();
        lVar.f66575b = new m25();
        lVar.f66577d = 824;
        lVar.f66576c = "/cgi-bin/micromsg-bin/pstnheartbeat";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f440549d = oVarA;
        long jCurrentTimeMillis = System.currentTimeMillis();
        l25 l25Var = (l25) oVarA.f66620a.f66594a;
        this.f440550e = l25Var;
        l25Var.f403688d = i16;
        l25Var.f403689e = j16;
        l25Var.f403691g = j17;
        l25Var.f403690f = jCurrentTimeMillis;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f440551f = u0Var;
        return dispatch(sVar, this.f440549d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 824;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneIPCallHeartBeat", "onGYNetEnd, errType: %d, errCode: %d", Integer.valueOf(i17), Integer.valueOf(i18));
        u0 u0Var = this.f440551f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
