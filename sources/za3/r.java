package za3;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ah4;
import wq4.bh4;

/* loaded from: classes4.dex */
public final class r extends a {

    /* renamed from: i */
    public u0 f443179i;

    /* renamed from: m */
    public final com.tencent.mm.modelbase.o f443180m;

    /* renamed from: n */
    public bh4 f443181n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(String songId, com.tencent.mm.protobuf.g cookie, boolean z16, int i16) {
        super(i16);
        kotlin.jvm.internal.o.g(songId, "songId");
        kotlin.jvm.internal.o.g(cookie, "cookie");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6820;
        lVar.f66576c = "/cgi-bin/micromsg-bin/musicliveheartbeat";
        lVar.f66574a = new ah4();
        lVar.f66575b = new bh4();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f443180m = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MusicLiveHeartbeatReq");
        ah4 ah4Var = (ah4) fVar;
        ah4Var.f394792d = songId;
        ah4Var.f394793e = cookie;
        ah4Var.f394794f = z16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f443179i = callback;
        return dispatch(dispatcher, this.f443180m, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6820;
    }

    @Override // za3.a, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        super.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        m2.j("MicroMsg.Mv.NetSceneMusicMvHeartbeat", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            u0 u0Var = this.f443179i;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            }
            return;
        }
        com.tencent.mm.protobuf.f fVar = this.f443180m.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MusicLiveHeartbeatResp");
        this.f443181n = (bh4) fVar;
        u0 u0Var2 = this.f443179i;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        }
    }
}
