package yd2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f434925d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f434926e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f434927f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String str, long j16, Continuation continuation) {
        super(2, continuation);
        this.f434926e = str;
        this.f434927f = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f434926e, this.f434927f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f434925d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = p1.f293216c;
            j jVar = new j(this.f434926e, this.f434927f, null);
            this.f434925d = 1;
            if (kotlinx.coroutines.l.g(o0Var, jVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
