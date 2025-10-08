package za3;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.r11;
import wq4.rq0;
import wq4.s11;

/* loaded from: classes2.dex */
public final class n extends a {

    /* renamed from: i, reason: collision with root package name */
    public u0 f443165i;

    /* renamed from: m, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f443166m;

    /* renamed from: n, reason: collision with root package name */
    public s11 f443167n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String finderUserName, com.tencent.mm.protobuf.g gVar) {
        super(0, 1, null);
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3965;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetlikedlist";
        lVar.f66574a = new r11();
        lVar.f66575b = new s11();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f443166m = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLikedListRequest");
        r11 r11Var = (r11) fVar;
        r11Var.set(1, 0L);
        r11Var.set(2, finderUserName);
        r11Var.set(3, gVar);
        r11Var.set(5, "");
        r11Var.set(6, 0);
        rq0 rq0Var = new rq0();
        rq0Var.set(1, 93);
        r11Var.set(4, rq0Var);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f443165i = callback;
        return dispatch(dispatcher, this.f443166m, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3965;
    }

    @Override // za3.a, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        super.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        m2.j("MicroMsg.Mv.NetSceneMusicMvGetFinderLikeFeed", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            u0 u0Var = this.f443165i;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            }
            return;
        }
        com.tencent.mm.protobuf.f fVar = this.f443166m.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLikedListResponse");
        this.f443167n = (s11) fVar;
        u0 u0Var2 = this.f443165i;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        }
    }
}
