package za3;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ng4;
import wq4.og4;

/* loaded from: classes2.dex */
public final class e extends a {

    /* renamed from: i, reason: collision with root package name */
    public u0 f443132i;

    /* renamed from: m, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f443133m;

    /* renamed from: n, reason: collision with root package name */
    public final String f443134n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String app_name, String entity_id, int i16) {
        super(i16);
        kotlin.jvm.internal.o.g(app_name, "app_name");
        kotlin.jvm.internal.o.g(entity_id, "entity_id");
        this.f443134n = "MicroMsg.NetSceneMusicInterAction@" + hashCode();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 8967;
        lVar.f66576c = "/cgi-bin/micromsg-bin/musiclivegetinteractioninfo";
        lVar.f66574a = new ng4();
        lVar.f66575b = new og4();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f443133m = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MusicLiveGetInteractionInfoReq");
        ng4 ng4Var = (ng4) fVar;
        ng4Var.f405640d = app_name;
        ng4Var.f405641e = entity_id;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f443132i = u0Var;
        return dispatch(sVar, this.f443133m, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 8967;
    }

    @Override // za3.a, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f443132i;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        m2.j(this.f443134n, "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
    }
}
