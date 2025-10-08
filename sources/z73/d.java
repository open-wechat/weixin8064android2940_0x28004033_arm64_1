package z73;

import android.util.Size;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes13.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f442338d;

    /* renamed from: e */
    public /* synthetic */ Object f442339e;

    /* renamed from: f */
    public final /* synthetic */ d83.c f442340f;

    /* renamed from: g */
    public final /* synthetic */ m f442341g;

    /* renamed from: h */
    public final /* synthetic */ r f442342h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(d83.c cVar, m mVar, r rVar, Continuation continuation) {
        super(2, continuation);
        this.f442340f = cVar;
        this.f442341g = mVar;
        this.f442342h = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        d dVar = new d(this.f442340f, this.f442341g, this.f442342h, continuation);
        dVar.f442339e = obj;
        return dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((b83.c) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f442338d;
        if (i16 != 0) {
            if (i16 == 1) {
                ResultKt.throwOnFailure(obj);
                return (c83.f) obj;
            }
            if (i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return null;
        }
        ResultKt.throwOnFailure(obj);
        b83.d dVarA = ((b83.c) this.f442339e).a();
        if (dVarA != null) {
            d83.c cVar = this.f442340f;
            m mVar = this.f442341g;
            if (cVar == null) {
                c83.d dVar = mVar.f442383g;
                p pVar = (p) this.f442342h;
                Size drawSize = dVarA.getSize();
                e83.g renderInfo = pVar.f442386b;
                kotlin.jvm.internal.o.g(drawSize, "drawSize");
                kotlin.jvm.internal.o.g(renderInfo, "renderInfo");
                c83.e eVar = new c83.e(renderInfo, drawSize, pVar.f442388c.f298746e, true);
                this.f442338d = 1;
                obj = dVar.c(eVar, this);
                if (obj == aVar) {
                    return aVar;
                }
                return (c83.f) obj;
            }
            c83.d dVar2 = mVar.f442383g;
            Size drawSize2 = dVarA.getSize();
            kotlin.jvm.internal.o.g(drawSize2, "drawSize");
            e83.g renderInfo2 = cVar.f209020b;
            kotlin.jvm.internal.o.g(renderInfo2, "renderInfo");
            c83.e eVar2 = new c83.e(renderInfo2, drawSize2, cVar.f209021c, false);
            this.f442338d = 2;
            if (dVar2.c(eVar2, this) == aVar) {
                return aVar;
            }
        }
        return null;
    }
}
