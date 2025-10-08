package z73;

import android.util.Size;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes13.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f442356d;

    /* renamed from: e */
    public Object f442357e;

    /* renamed from: f */
    public int f442358f;

    /* renamed from: g */
    public /* synthetic */ Object f442359g;

    /* renamed from: h */
    public final /* synthetic */ m f442360h;

    /* renamed from: i */
    public final /* synthetic */ r f442361i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar, r rVar, Continuation continuation) {
        super(2, continuation);
        this.f442360h = mVar;
        this.f442361i = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h hVar = new h(this.f442360h, this.f442361i, continuation);
        hVar.f442359g = obj;
        return hVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((b83.c) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        r rVar;
        Object objC;
        Size drawSize;
        e83.d dVar;
        Object objC2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f442358f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            b83.d dVarA = ((b83.c) this.f442359g).a();
            if (dVarA == null) {
                return null;
            }
            m mVar = this.f442360h;
            e83.d dVar2 = mVar.f442382f;
            Size size = dVarA.getSize();
            rVar = this.f442361i;
            String str = ((n) rVar).f442385a;
            this.f442359g = size;
            this.f442356d = rVar;
            this.f442357e = dVar2;
            this.f442358f = 1;
            objC = mVar.f442379c.c(str, this);
            if (objC == aVar) {
                return aVar;
            }
            drawSize = size;
            dVar = dVar2;
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objC2 = obj;
                return (e83.f) objC2;
            }
            dVar = (e83.d) this.f442357e;
            r rVar2 = (r) this.f442356d;
            drawSize = (Size) this.f442359g;
            ResultKt.throwOnFailure(obj);
            rVar = rVar2;
            objC = obj;
        }
        f83.e yuvTextureGroupWrapper = (f83.e) objC;
        kotlin.jvm.internal.o.g(rVar, "<this>");
        kotlin.jvm.internal.o.g(drawSize, "drawSize");
        kotlin.jvm.internal.o.g(yuvTextureGroupWrapper, "yuvTextureGroupWrapper");
        e83.g gVar = yuvTextureGroupWrapper.f227343f;
        if (gVar == null) {
            gVar = new e83.g(0, 0, 0, false, false, 24, null);
        }
        e83.e eVar = new e83.e(gVar, drawSize, yuvTextureGroupWrapper);
        this.f442359g = null;
        this.f442356d = null;
        this.f442357e = null;
        this.f442358f = 2;
        objC2 = dVar.c(eVar, this);
        if (objC2 == aVar) {
            return aVar;
        }
        return (e83.f) objC2;
    }
}
