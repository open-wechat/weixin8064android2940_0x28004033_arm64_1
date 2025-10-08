package yy2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.w1;
import wq4.w25;
import wq4.x25;

/* loaded from: classes5.dex */
public class o extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f440570d;

    /* renamed from: e, reason: collision with root package name */
    public final w25 f440571e;

    /* renamed from: f, reason: collision with root package name */
    public x25 f440572f = null;

    /* renamed from: g, reason: collision with root package name */
    public u0 f440573g;

    public o(int i16, long j16, int i17, long j17, boolean z16) {
        this.f440570d = null;
        this.f440571e = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new w25();
        lVar.f66575b = new x25();
        lVar.f66577d = 819;
        lVar.f66576c = "/cgi-bin/micromsg-bin/pstnsync";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f440570d = oVarA;
        long jCurrentTimeMillis = System.currentTimeMillis();
        w25 w25Var = (w25) oVarA.f66620a.f66594a;
        this.f440571e = w25Var;
        w25Var.f413098d = w1.s();
        w25Var.f413099e = i16;
        w25Var.f413100f = j16;
        w25Var.f413101g = jCurrentTimeMillis;
        w25Var.f413102h = i17;
        w25Var.f413103i = j17;
        if (z16) {
            w25Var.f413104m = 1;
        } else {
            w25Var.f413104m = 0;
        }
        m2.j("MicroMsg.NetSceneIPCallSync", "roomId: %d, roomKey: %d, syncKey: %d, callSeq: %d,dataFlag: %d, timestamp: %d", Integer.valueOf(i16), Long.valueOf(j16), Integer.valueOf(i17), Long.valueOf(j17), Integer.valueOf(w25Var.f413104m), Long.valueOf(jCurrentTimeMillis));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f440573g = u0Var;
        return dispatch(sVar, this.f440570d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 819;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneIPCallSync", "onGYNetEnd, errType: %d, errCode: %d", Integer.valueOf(i17), Integer.valueOf(i18));
        this.f440572f = (x25) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f440573g.onSceneEnd(i17, i18, str, this);
    }
}
