package za3;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ch4;
import wq4.dh4;
import wq4.i72;

/* loaded from: classes2.dex */
public final class s extends a {

    /* renamed from: i */
    public u0 f443182i;

    /* renamed from: m */
    public final com.tencent.mm.modelbase.o f443183m;

    /* renamed from: n */
    public dh4 f443184n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(i72 songInfo, int i16) {
        super(i16);
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6893;
        lVar.f66576c = "/cgi-bin/micromsg-bin/musiclivejoin";
        lVar.f66574a = new ch4();
        lVar.f66575b = new dh4();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f443183m = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MusicLiveJoinReq");
        ((ch4) fVar).f396415e = songInfo;
        m2.j("MicroMsg.Mv.NetSceneMusicMvJoin", "create NetSceneMusicMvJoin: " + songInfo.getString(5) + ' ' + songInfo.getString(0), null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f443182i = callback;
        return dispatch(dispatcher, this.f443183m, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6893;
    }

    @Override // za3.a, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        super.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        m2.j("MicroMsg.Mv.NetSceneMusicMvJoin", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            u0 u0Var = this.f443182i;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            }
            return;
        }
        com.tencent.mm.protobuf.f fVar = this.f443183m.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MusicLiveJoinResp");
        this.f443184n = (dh4) fVar;
        u0 u0Var2 = this.f443182i;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        }
    }
}
