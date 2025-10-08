package zz1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f448441d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f448442e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f448443f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f448444g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.a f448445h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(a0 a0Var, int i16, int i17, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f448442e = a0Var;
        this.f448443f = i16;
        this.f448444g = i17;
        this.f448445h = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y(this.f448442e, this.f448443f, this.f448444g, this.f448445h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f448441d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f448441d = 1;
            if (this.f448442e.S3(this.f448443f, this.f448444g, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f448445h.invoke();
        return f0.f319900a;
    }
}
