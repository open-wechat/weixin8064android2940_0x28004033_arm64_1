package z73;

import android.util.Size;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes13.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f442352d;

    /* renamed from: e */
    public /* synthetic */ Object f442353e;

    /* renamed from: f */
    public final /* synthetic */ m f442354f;

    /* renamed from: g */
    public final /* synthetic */ f83.c f442355g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(m mVar, f83.c cVar, Continuation continuation) {
        super(2, continuation);
        this.f442354f = mVar;
        this.f442355g = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        g gVar = new g(this.f442354f, this.f442355g, continuation);
        gVar.f442353e = obj;
        return gVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((b83.c) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f442352d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            b83.d dVarA = ((b83.c) this.f442353e).a();
            if (dVarA == null) {
                return null;
            }
            c83.d dVar = this.f442354f.f442383g;
            Size drawSize = dVarA.getSize();
            f83.c cVar = this.f442355g;
            kotlin.jvm.internal.o.g(cVar, "<this>");
            kotlin.jvm.internal.o.g(drawSize, "drawSize");
            e83.g gVar = cVar.f227334c;
            if (gVar == null) {
                gVar = new e83.g(0, 0, 0, false, false, 24, null);
            }
            c83.e eVar = new c83.e(gVar, drawSize, cVar.f227333b.f298746e, true);
            this.f442352d = 1;
            obj = dVar.c(eVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return (c83.f) obj;
    }
}
