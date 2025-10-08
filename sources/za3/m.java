package za3;

import android.os.SystemClock;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import g32.i4;
import wq4.vz0;
import wq4.wz0;
import xa3.y;

/* loaded from: classes2.dex */
public final class m extends a {

    /* renamed from: i */
    public final long f443158i;

    /* renamed from: m */
    public final String f443159m;

    /* renamed from: n */
    public final int f443160n;

    /* renamed from: o */
    public final String f443161o;

    /* renamed from: p */
    public u0 f443162p;

    /* renamed from: q */
    public final com.tencent.mm.modelbase.o f443163q;

    /* renamed from: r */
    public wz0 f443164r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(long j16, String nonceId, int i16, int i17) {
        super(i17);
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        this.f443158i = j16;
        this.f443159m = nonceId;
        this.f443160n = i16;
        String str = "MicroMsg.NetSceneMusicMvGetFinderFeedDetail@" + hashCode();
        this.f443161o = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3763;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetcommentdetail";
        lVar.f66574a = new vz0();
        lVar.f66575b = new wz0();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f443163q = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetCommentDetailRequest");
        vz0 vz0Var = (vz0) fVar;
        vz0Var.set(1, Long.valueOf(j16));
        vz0Var.set(11, nonceId);
        vz0Var.set(3, 1);
        vz0Var.set(20, i4.f235504a.m());
        m2.j(str, "FinderGetCommentDetail feedId:%s, nonceId:%s", Long.valueOf(j16), nonceId);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f443162p = callback;
        return dispatch(dispatcher, this.f443163q, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3763;
    }

    @Override // za3.a, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        super.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        m2.j(this.f443161o, "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            u0 u0Var = this.f443162p;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            }
            return;
        }
        com.tencent.mm.protobuf.f fVar = this.f443163q.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetCommentDetailResponse");
        this.f443164r = (wz0) fVar;
        wz0 wz0Var = new wz0();
        wz0 wz0Var2 = this.f443164r;
        wz0Var.parseFrom(wz0Var2 != null ? wz0Var2.toByteArray() : null);
        y yVar = y.f422004a;
        String nonceId = this.f443159m;
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        StringBuilder sb6 = new StringBuilder("putFinderFeedDetail, feedId:");
        long j16 = this.f443158i;
        sb6.append(j16);
        sb6.append(", nonceId:");
        sb6.append(nonceId);
        sb6.append(", response:");
        sb6.append(wz0Var.hashCode());
        sb6.append(",timestamp:");
        sb6.append(jElapsedRealtime);
        m2.j("MicroMsg.Mv.MusicMvCgiRetCache", sb6.toString(), null);
        y.f422005b.put(new xa3.f(j16, nonceId), new xa3.e(wz0Var, jElapsedRealtime));
        yVar.a(jElapsedRealtime);
        u0 u0Var2 = this.f443162p;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        }
    }
}
