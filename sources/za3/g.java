package za3;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.hg4;
import wq4.i72;
import wq4.ig4;

/* loaded from: classes2.dex */
public final class g extends a {

    /* renamed from: i */
    public final String f443137i;

    /* renamed from: m */
    public u0 f443138m;

    /* renamed from: n */
    public final com.tencent.mm.modelbase.o f443139n;

    /* renamed from: o */
    public ig4 f443140o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i72 songInfo, int i16) {
        super(i16);
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        this.f443137i = "MicroMsg.Mv.NetSceneMusicMvCheckPermission";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 5286;
        lVar.f66576c = "/cgi-bin/micromsg-bin/musiclivecheckpermission";
        lVar.f66574a = new hg4();
        lVar.f66575b = new ig4();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MusicLiveCheckPermissionReq");
        ((hg4) fVar).f400781e = songInfo;
        this.f443139n = oVarA;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f443138m = u0Var;
        return dispatch(sVar, this.f443139n, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5286;
    }

    @Override // za3.a, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        super.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        m2.j(this.f443137i, "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            u0 u0Var = this.f443138m;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            }
            return;
        }
        com.tencent.mm.modelbase.o oVar = this.f443139n;
        com.tencent.mm.protobuf.f fVar = oVar != null ? oVar.f66621b.f66604a : null;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MusicLiveCheckPermissionResp");
        this.f443140o = (ig4) fVar;
        u0 u0Var2 = this.f443138m;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        }
    }
}
