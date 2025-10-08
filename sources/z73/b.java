package z73;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f442329d;

    /* renamed from: e */
    public Object f442330e;

    /* renamed from: f */
    public int f442331f;

    /* renamed from: g */
    public final /* synthetic */ m f442332g;

    /* renamed from: h */
    public final /* synthetic */ r f442333h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(m mVar, r rVar, Continuation continuation) {
        super(2, continuation);
        this.f442332g = mVar;
        this.f442333h = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f442332g, this.f442333h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        g83.a aVar;
        q qVar;
        uh5.a aVar2 = uh5.a.f373049d;
        int i16 = this.f442331f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m mVar = this.f442332g;
            g83.a aVar3 = mVar.f442381e;
            r rVar = this.f442333h;
            q qVar2 = (q) rVar;
            f83.j jVar = mVar.f442379c;
            String str = ((q) rVar).f442385a;
            this.f442329d = aVar3;
            this.f442330e = qVar2;
            this.f442331f = 1;
            obj = jVar.c(str, this);
            if (obj == aVar2) {
                return aVar2;
            }
            aVar = aVar3;
            qVar = qVar2;
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qVar = (q) this.f442330e;
            aVar = (g83.a) this.f442329d;
            ResultKt.throwOnFailure(obj);
        }
        f83.e yuvTextureGroupWrapper = (f83.e) obj;
        kotlin.jvm.internal.o.g(qVar, "<this>");
        kotlin.jvm.internal.o.g(yuvTextureGroupWrapper, "yuvTextureGroupWrapper");
        g83.b bVar = new g83.b(qVar.f442391c, qVar.f442386b, yuvTextureGroupWrapper);
        this.f442329d = null;
        this.f442330e = null;
        this.f442331f = 2;
        obj = aVar.c(bVar, this);
        return obj == aVar2 ? aVar2 : obj;
    }
}
