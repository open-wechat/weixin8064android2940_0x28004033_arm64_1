package zl3;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import yq4.d1;

/* loaded from: classes9.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f446188d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vl3.f f446189e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(vl3.f fVar, Continuation continuation) {
        super(2, continuation);
        this.f446189e = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f446189e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f446188d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                d1 d1Var = new d1();
                vl3.f fVar = this.f446189e;
                d1Var.f438710d = ((vl3.g) fVar).f384325d.f438784d;
                yq4.g gVar = ((vl3.g) fVar).f384325d.f438786f;
                d1Var.f438712f = gVar != null ? gVar.f438729d : null;
                yq4.f0 f0Var = ((vl3.g) fVar).f384325d.f438785e;
                d1Var.f438711e = f0Var != null ? f0Var.f438720d : null;
                bm3.c cVar = new bm3.c(d1Var);
                this.f446188d = 1;
                if (ch0.h.a(cVar, 0L, null, this, 3, null) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.RingtoneHistoryManager", "doDeleteHistoryRingBack failed: " + e16.getMessage(), null);
        }
        return f0.f319900a;
    }
}
