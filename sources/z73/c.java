package z73;

import android.util.Size;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f442334d;

    /* renamed from: e */
    public final /* synthetic */ b83.c f442335e;

    /* renamed from: f */
    public final /* synthetic */ m f442336f;

    /* renamed from: g */
    public final /* synthetic */ g83.c f442337g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b83.c cVar, m mVar, g83.c cVar2, Continuation continuation) {
        super(2, continuation);
        this.f442335e = cVar;
        this.f442336f = mVar;
        this.f442337g = cVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f442335e, this.f442336f, this.f442337g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f442334d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            b83.d dVarA = this.f442335e.a();
            if (dVarA == null) {
                return null;
            }
            e83.d dVar = this.f442336f.f442382f;
            Size drawSize = dVarA.getSize();
            g83.c cVar = this.f442337g;
            kotlin.jvm.internal.o.g(cVar, "<this>");
            kotlin.jvm.internal.o.g(drawSize, "drawSize");
            e83.e eVar = new e83.e(cVar.f236764b, drawSize, cVar.f236765c);
            this.f442334d = 1;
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
        return (e83.f) obj;
    }
}
