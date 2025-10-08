package yy2;

import c61.s;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.h25;
import wq4.i25;

/* loaded from: classes5.dex */
public class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f440527d;

    /* renamed from: e, reason: collision with root package name */
    public final h25 f440528e;

    /* renamed from: f, reason: collision with root package name */
    public u0 f440529f = null;

    public a(int i16, long j16, String str, String str2, int i17, long j17) {
        this.f440527d = null;
        this.f440528e = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new h25();
        lVar.f66575b = new i25();
        lVar.f66577d = s.CTRL_INDEX;
        lVar.f66576c = "/cgi-bin/micromsg-bin/pstncancelinvite";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f440527d = oVarA;
        long jCurrentTimeMillis = System.currentTimeMillis();
        h25 h25Var = (h25) oVarA.f66620a.f66594a;
        this.f440528e = h25Var;
        h25Var.f400480d = i16;
        h25Var.f400481e = j16;
        h25Var.f400482f = str;
        h25Var.f400483g = jCurrentTimeMillis;
        h25Var.f400484h = i17;
        h25Var.f400485i = str2;
        h25Var.f400486m = j17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f440529f = u0Var;
        return dispatch(sVar, this.f440527d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return s.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneIPCallCancel", "errType: %d, errCode: %d", Integer.valueOf(i17), Integer.valueOf(i18));
        u0 u0Var = this.f440529f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
