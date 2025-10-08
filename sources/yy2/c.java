package yy2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.th3;
import wq4.uh3;

/* loaded from: classes2.dex */
public class c extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f440533d;

    /* renamed from: e, reason: collision with root package name */
    public uh3 f440534e = null;

    /* renamed from: f, reason: collision with root package name */
    public u0 f440535f = null;

    public c() {
        this.f440533d = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new th3();
        lVar.f66575b = new uh3();
        lVar.f66577d = 746;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getwcocallinfo";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f440533d = oVarA;
        m2.j("MicroMsg.NetSceneIPCallGetCallInfo", "NetSceneIPCallGetCallInfo", null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f440535f = u0Var;
        return dispatch(sVar, this.f440533d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 746;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneIPCallGetCallInfo", "onGYNetEnd, errType: %d, errCode: %d", Integer.valueOf(i17), Integer.valueOf(i18));
        this.f440534e = (uh3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        u0 u0Var = this.f440535f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
