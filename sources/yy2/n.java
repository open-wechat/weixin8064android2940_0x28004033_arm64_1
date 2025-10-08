package yy2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.w1;
import wq4.u25;
import wq4.v25;

/* loaded from: classes5.dex */
public class n extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f440567d;

    /* renamed from: e, reason: collision with root package name */
    public final u25 f440568e;

    /* renamed from: f, reason: collision with root package name */
    public u0 f440569f = null;

    public n(int i16, long j16, long j17, int i17) {
        this.f440567d = null;
        this.f440568e = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new u25();
        lVar.f66575b = new v25();
        lVar.f66577d = 723;
        lVar.f66576c = "/cgi-bin/micromsg-bin/pstnshutdown";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f440567d = oVarA;
        long jCurrentTimeMillis = System.currentTimeMillis();
        u25 u25Var = (u25) oVarA.f66620a.f66594a;
        this.f440568e = u25Var;
        u25Var.f411243d = w1.s();
        u25Var.f411244e = i16;
        u25Var.f411245f = j16;
        u25Var.f411247h = j17;
        u25Var.f411248i = i17;
        u25Var.f411246g = jCurrentTimeMillis;
        m2.j("MicroMsg.NetSceneIPCallShutDown", "roomId: %d, roomKey: %d, callSeq: %d, status: %d, timestamp: %d", Integer.valueOf(i16), Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(i17), Long.valueOf(jCurrentTimeMillis));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f440569f = u0Var;
        return dispatch(sVar, this.f440567d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 723;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneIPCallShutDown", "onGYNetEnd, errType: %d, errCode: %d", Integer.valueOf(i17), Integer.valueOf(i18));
        u0 u0Var = this.f440569f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
