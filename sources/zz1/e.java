package zz1;

import bv4.n0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import g02.x0;
import kotlin.Result;
import kotlin.ResultKt;
import oh5.f0;
import vz1.g4;
import wq4.dm0;

/* loaded from: classes9.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f448341d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(kotlinx.coroutines.q qVar, String str) {
        super(1);
        this.f448341d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a it = (a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("[doScene] errorType = ");
        int i16 = it.f448320a;
        sb6.append(i16);
        sb6.append(", errorCode = ");
        int i17 = it.f448321b;
        sb6.append(i17);
        sb6.append(", errorMsg = ");
        String str = it.f448322c;
        sb6.append(str);
        m2.j("MicroMsg.FavSyncRequestWrapper", sb6.toString(), null);
        boolean z16 = i16 == 0 && i17 == 0;
        if (((x0) ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Mb()).f234706g) {
            m2.e("MicroMsg.FavSyncRequestWrapper", "[doScene] sending item, return", null);
        } else {
            kotlinx.coroutines.q qVar = this.f448341d;
            if (z16) {
                m2.j("MicroMsg.FavSyncRequestWrapper", "[doScene] favSync cgi success", null);
                kotlinx.coroutines.r rVar = (kotlinx.coroutines.r) qVar;
                if (rVar.m()) {
                    v0 v0Var = it.f448323d;
                    kotlin.jvm.internal.o.e(v0Var, "null cannot be cast to non-null type com.tencent.mm.modelbase.CommReqResp");
                    com.tencent.mm.protobuf.f fVar = ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
                    kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FavSyncResponse");
                    rVar.resumeWith(Result.m311constructorimpl((dm0) fVar));
                }
            } else {
                m2.e("MicroMsg.FavSyncRequestWrapper", "[doScene] favsync cgi fail, error type = " + i16 + ", errorCode = " + i17, null);
                Result.Companion companion = Result.INSTANCE;
                ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new b("/cgi-bin/micromsg-bin/favsync", i16, i17, str))));
            }
        }
        return f0.f319900a;
    }
}
