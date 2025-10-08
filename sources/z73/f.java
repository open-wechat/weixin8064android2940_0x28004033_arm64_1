package z73;

import android.util.Size;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes13.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f442348d;

    /* renamed from: e */
    public /* synthetic */ Object f442349e;

    /* renamed from: f */
    public final /* synthetic */ m f442350f;

    /* renamed from: g */
    public final /* synthetic */ f83.f f442351g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(m mVar, f83.f fVar, Continuation continuation) {
        super(2, continuation);
        this.f442350f = mVar;
        this.f442351g = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        f fVar = new f(this.f442350f, this.f442351g, continuation);
        fVar.f442349e = obj;
        return fVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((b83.c) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objC;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f442348d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            b83.d dVarA = ((b83.c) this.f442349e).a();
            lm0.c cVar = null;
            if (dVarA == null) {
                return null;
            }
            c83.d dVar = this.f442350f.f442383g;
            Size drawSize = dVarA.getSize();
            f83.f fVar = this.f442351g;
            kotlin.jvm.internal.o.g(fVar, "<this>");
            kotlin.jvm.internal.o.g(drawSize, "drawSize");
            e83.g gVar = fVar.f227348e;
            if (gVar == null) {
                gVar = new e83.g(0, 0, 0, false, false, 24, null);
            }
            if (fVar.f227346c) {
                f83.d dVar2 = fVar.f227345b;
                if (dVar2.f227336b) {
                    cVar = dVar2.f227335a;
                }
            }
            c83.e eVar = new c83.e(gVar, drawSize, cVar != null ? cVar.f298746e : 0, false);
            this.f442348d = 1;
            objC = dVar.c(eVar, this);
            if (objC == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objC = obj;
        }
        return (c83.f) objC;
    }
}
