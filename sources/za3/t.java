package za3;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.gh4;
import wq4.i72;
import wq4.ih4;
import wq4.jh4;

/* loaded from: classes4.dex */
public final class t extends a {

    /* renamed from: i */
    public u0 f443185i;

    /* renamed from: m */
    public final com.tencent.mm.modelbase.o f443186m;

    /* renamed from: n */
    public jh4 f443187n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(gh4 msg, i72 songInfo, int i16) {
        super(i16);
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6672;
        lVar.f66576c = "/cgi-bin/micromsg-bin/musiclivepostlivemsg";
        lVar.f66574a = new ih4();
        lVar.f66575b = new jh4();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f443186m = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MusicLivePostLiveMsgReq");
        ih4 ih4Var = (ih4) fVar;
        ih4Var.f401585d = msg;
        ih4Var.f401586e = songInfo;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f443185i = callback;
        return dispatch(dispatcher, this.f443186m, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6672;
    }

    @Override // za3.a, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        super.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        m2.j("MicroMsg.Mv.NetSceneMusicMvPostLiveMsg", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            u0 u0Var = this.f443185i;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            }
            return;
        }
        com.tencent.mm.protobuf.f fVar = this.f443186m.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MusicLivePostLiveMsgResp");
        this.f443187n = (jh4) fVar;
        u0 u0Var2 = this.f443185i;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        }
    }
}
