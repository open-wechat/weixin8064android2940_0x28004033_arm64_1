package yy2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.j25;
import wq4.k25;

/* loaded from: classes4.dex */
public class b extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f440530d;

    /* renamed from: e, reason: collision with root package name */
    public k25 f440531e = null;

    /* renamed from: f, reason: collision with root package name */
    public u0 f440532f;

    public b(String str, String str2, String str3, String str4, int i16) {
        this.f440530d = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new j25();
        lVar.f66575b = new k25();
        lVar.f66577d = 807;
        lVar.f66576c = "/cgi-bin/micromsg-bin/pstnchecknumber";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f440530d = oVarA;
        j25 j25Var = (j25) oVarA.f66620a.f66594a;
        j25Var.f402054d = str;
        j25Var.f402056f = str2;
        j25Var.f402058h = str3;
        j25Var.f402057g = str4;
        j25Var.f402059i = i16;
        m2.j("MicroMsg.NetSceneIPCallCheckNumber", "NetSceneIPCallCheckNumber pureNumber:%s,lastCountry:%s,osCountry:%s,simCountry:%s,dialScene:%d", str, str2, str3, str4, Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f440532f = u0Var;
        return dispatch(sVar, this.f440530d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 807;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneIPCallCheckNumber", "onGYNetEnd, errType: %d, errCode: %d", Integer.valueOf(i17), Integer.valueOf(i18));
        this.f440531e = (k25) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        u0 u0Var = this.f440532f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
