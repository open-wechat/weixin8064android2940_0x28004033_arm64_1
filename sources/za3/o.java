package za3;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.pg4;
import wq4.qg4;
import wq4.rg4;

/* loaded from: classes8.dex */
public final class o extends a {

    /* renamed from: i, reason: collision with root package name */
    public u0 f443168i;

    /* renamed from: m, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f443169m;

    /* renamed from: n, reason: collision with root package name */
    public rg4 f443170n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(iv0.r wrapper, int i16) {
        super(i16);
        kotlin.jvm.internal.o.g(wrapper, "wrapper");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6448;
        lVar.f66576c = "/cgi-bin/micromsg-bin/musiclivegetjoinmembershipinfo";
        lVar.f66574a = new pg4();
        lVar.f66575b = new rg4();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f443169m = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MusicLiveGetJoinMembershipInfoReq");
        qg4 qg4Var = new qg4();
        qg4Var.f408254d = wrapper.f272620t;
        qg4Var.f408255e = wrapper.P;
        ((pg4) fVar).f407357d = qg4Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f443168i = callback;
        return dispatch(dispatcher, this.f443169m, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6448;
    }

    @Override // za3.a, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        super.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        m2.j("MicroMsg.Mv.NetSceneMusicMvGetJoinMemberShip", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            u0 u0Var = this.f443168i;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            }
            return;
        }
        com.tencent.mm.protobuf.f fVar = this.f443169m.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MusicLiveGetJoinMembershipInfoResp");
        this.f443170n = (rg4) fVar;
        u0 u0Var2 = this.f443168i;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        }
    }
}
