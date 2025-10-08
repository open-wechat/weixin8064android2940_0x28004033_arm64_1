package za3;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.i72;
import wq4.lg4;
import wq4.mg4;

/* loaded from: classes9.dex */
public final class j extends a {

    /* renamed from: r, reason: collision with root package name */
    public static final i f443145r = new i(null);

    /* renamed from: i, reason: collision with root package name */
    public final i72 f443146i;

    /* renamed from: m, reason: collision with root package name */
    public final int f443147m;

    /* renamed from: n, reason: collision with root package name */
    public final int f443148n;

    /* renamed from: o, reason: collision with root package name */
    public u0 f443149o;

    /* renamed from: p, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f443150p;

    /* renamed from: q, reason: collision with root package name */
    public mg4 f443151q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(i72 songInfo, int i16, int i17, int i18) {
        super(i18);
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        this.f443146i = songInfo;
        this.f443147m = i16;
        this.f443148n = i17;
        lg4 lg4Var = new lg4();
        lg4Var.f404045d = songInfo.getString(5);
        lg4Var.f404046e = songInfo.getString(0);
        lg4Var.f404047f = songInfo.getString(1);
        lg4Var.f404049h = songInfo.getString(2);
        lg4Var.f404048g = songInfo.getString(4);
        lg4Var.f404050i = i16;
        lg4Var.f404051m = songInfo;
        this.f443150p = f443145r.a(lg4Var);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f443149o = callback;
        return dispatch(dispatcher, this.f443150p, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5904;
    }

    @Override // za3.a, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        super.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        m2.j("MicroMsg.Mv.NetSceneMusicMvGetBeatTrack", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            u0 u0Var = this.f443149o;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            }
            return;
        }
        com.tencent.mm.protobuf.f fVar = this.f443150p.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MusicLiveGetBeatTrackResp");
        this.f443151q = (mg4) fVar;
        u0 u0Var2 = this.f443149o;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        }
    }
}
