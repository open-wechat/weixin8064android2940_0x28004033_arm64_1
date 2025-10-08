package za3;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.i72;
import wq4.yg4;
import wq4.zg4;

/* loaded from: classes4.dex */
public final class q extends a {

    /* renamed from: i */
    public final String f443175i;

    /* renamed from: m */
    public u0 f443176m;

    /* renamed from: n */
    public final com.tencent.mm.modelbase.o f443177n;

    /* renamed from: o */
    public zg4 f443178o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(i72 songInfo, int i16) {
        super(i16);
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        this.f443175i = "MicroMsg.Mv.NetSceneMusicMvGetSongStatus";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 5292;
        lVar.f66576c = "/cgi-bin/micromsg-bin/musiclivegetsongstatus";
        lVar.f66574a = new yg4();
        lVar.f66575b = new zg4();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MusicLiveGetSongStatusReq");
        yg4 yg4Var = (yg4) fVar;
        yg4Var.f415166d = songInfo.getString(5);
        yg4Var.f415167e = songInfo.getString(3);
        yg4Var.f415168f = songInfo.getString(4);
        yg4Var.f415169g = songInfo;
        this.f443177n = oVarA;
        m2.j("MicroMsg.Mv.NetSceneMusicMvGetSongStatus", "create NetSceneMusicMvGetSongStatus " + songInfo.getString(5) + ' ' + songInfo.getString(0) + ' ' + songInfo.getString(1), null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f443176m = u0Var;
        return dispatch(sVar, this.f443177n, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5292;
    }

    @Override // za3.a, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        super.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        m2.j(this.f443175i, "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            u0 u0Var = this.f443176m;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            }
            return;
        }
        com.tencent.mm.modelbase.o oVar = this.f443177n;
        com.tencent.mm.protobuf.f fVar = oVar != null ? oVar.f66621b.f66604a : null;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MusicLiveGetSongStatusResp");
        this.f443178o = (zg4) fVar;
        u0 u0Var2 = this.f443176m;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        }
    }
}
