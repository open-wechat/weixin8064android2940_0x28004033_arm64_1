package z73;

import android.util.Size;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes13.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f442343d;

    /* renamed from: e */
    public /* synthetic */ Object f442344e;

    /* renamed from: f */
    public final /* synthetic */ d83.c f442345f;

    /* renamed from: g */
    public final /* synthetic */ m f442346g;

    /* renamed from: h */
    public final /* synthetic */ r f442347h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(d83.c cVar, m mVar, r rVar, Continuation continuation) {
        super(2, continuation);
        this.f442345f = cVar;
        this.f442346g = mVar;
        this.f442347h = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        e eVar = new e(this.f442345f, this.f442346g, this.f442347h, continuation);
        eVar.f442344e = obj;
        return eVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((b83.c) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objC;
        Object objC2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f442343d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            b83.c cVar = (b83.c) this.f442344e;
            r rVar = this.f442347h;
            m mVar = this.f442346g;
            d83.c cVar2 = this.f442345f;
            if (cVar2 == null) {
                b83.d dVarA = cVar.a();
                if (dVarA != null) {
                    c83.d dVar = mVar.f442383g;
                    p pVar = (p) rVar;
                    Size drawSize = dVarA.getSize();
                    boolean z16 = pVar.f442389d;
                    e83.g renderInfo = pVar.f442386b;
                    if (z16) {
                        renderInfo = e83.g.a(renderInfo, 0, 0, 0, !renderInfo.f219767d, false, 23, null);
                    }
                    kotlin.jvm.internal.o.g(drawSize, "drawSize");
                    kotlin.jvm.internal.o.g(renderInfo, "renderInfo");
                    c83.e eVar = new c83.e(renderInfo, drawSize, pVar.f442388c.f298746e, true);
                    this.f442343d = 1;
                    objC2 = dVar.c(eVar, this);
                    if (objC2 == aVar) {
                        return aVar;
                    }
                    return (c83.f) objC2;
                }
            } else {
                b83.d dVarA2 = cVar.a();
                if (dVarA2 != null) {
                    c83.d dVar2 = mVar.f442383g;
                    Size drawSize2 = dVarA2.getSize();
                    p pVar2 = (p) rVar;
                    boolean z17 = pVar2.f442389d;
                    e83.g renderInfo2 = pVar2.f442386b;
                    if (z17) {
                        renderInfo2 = e83.g.a(renderInfo2, 0, 0, 0, !renderInfo2.f219767d, false, 23, null);
                    }
                    kotlin.jvm.internal.o.g(drawSize2, "drawSize");
                    kotlin.jvm.internal.o.g(renderInfo2, "renderInfo");
                    c83.e eVar2 = new c83.e(renderInfo2, drawSize2, cVar2.f209021c, false);
                    this.f442343d = 2;
                    objC = dVar2.c(eVar2, this);
                    if (objC == aVar) {
                        return aVar;
                    }
                }
            }
        } else {
            if (i16 == 1) {
                ResultKt.throwOnFailure(obj);
                objC2 = obj;
                return (c83.f) objC2;
            }
            if (i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objC = obj;
        }
        return null;
    }
}
