package za3;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import fk2.f3;
import g32.i4;
import nt0.kc;
import ph5.b0;
import wq4.e81;
import wq4.f81;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class h extends a {

    /* renamed from: o */
    public static long f443141o;

    /* renamed from: i */
    public u0 f443142i;

    /* renamed from: m */
    public final com.tencent.mm.modelbase.o f443143m;

    /* renamed from: n */
    public final long f443144n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(long j16, String finderNonceId, boolean z16) {
        super(0, 1, null);
        kotlin.jvm.internal.o.g(finderNonceId, "finderNonceId");
        long jC = kc.c();
        this.f443144n = jC;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3710;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlike";
        lVar.f66574a = new e81();
        lVar.f66575b = new f81();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f443143m = oVarA;
        long j17 = f443141o;
        if (jC < j17) {
            f443141o = 1 + j17;
            this.f443144n = j17;
        }
        f443141o = this.f443144n;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLikeRequest");
        e81 e81Var = (e81) fVar;
        e81Var.set(1, Long.valueOf(j16));
        e81Var.set(2, 0L);
        e81Var.set(3, Integer.valueOf(z16 ? 3 : 4));
        e81Var.set(4, Long.valueOf(this.f443144n));
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        e81Var.set(11, np2.c.e(context));
        e81Var.set(7, 91);
        e81Var.set(8, finderNonceId);
        e81Var.set(11, "");
        e81Var.set(12, 0);
        e81Var.set(13, 0);
        i4 i4Var = i4.f235504a;
        rq0 rq0VarA = i4Var.a(3710);
        rq0VarA.set(1, 91);
        rq0VarA.set(3, 1);
        e81Var.set(9, rq0VarA);
        e81Var.set(10, ((f3) n0.c(f3.class)).Md(j16, 91));
        i4Var.h((rq0) e81Var.getCustom(9), b0.c(new oh5.l(91, Long.valueOf(j16))), null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f443142i = callback;
        return dispatch(dispatcher, this.f443143m, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3710;
    }

    @Override // za3.a, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        super.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        m2.j("MicroMsg.Mv.NetSceneMusicMvMVFinderLike", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            u0 u0Var = this.f443142i;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            }
            return;
        }
        com.tencent.mm.protobuf.f fVar = this.f443143m.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLikeResponse");
        u0 u0Var2 = this.f443142i;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        }
        xp2.d dVar = xp2.d.f425846a;
        dVar.h(i17, i18, str);
        String string = a3.f181960a.getString(R.string.d1i);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        dVar.d(i17, i18, string);
        String string2 = a3.f181960a.getString(R.string.d1h);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        dVar.f(i17, i18, string2);
    }
}
