package zz1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import rg0.j1;
import wq4.cm0;
import wq4.dm0;

/* loaded from: classes9.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f448342d;

    /* renamed from: e, reason: collision with root package name */
    public int f448343e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ cm0 f448344f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(cm0 cm0Var, Continuation continuation) {
        super(2, continuation);
        this.f448344f = cm0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f448344f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f448343e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            cm0 cm0Var = this.f448344f;
            this.f448342d = cm0Var;
            this.f448343e = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = cm0Var;
            lVar.f66575b = new dm0();
            lVar.f66576c = "/cgi-bin/micromsg-bin/favsync";
            lVar.f66577d = 400;
            lVar.f66578e = 195;
            lVar.f66579f = 1000000195;
            lVar.f66580g = false;
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FavSyncRequest");
            cm0 cm0Var2 = (cm0) fVar;
            cm0Var2.f396554d = cm0Var.f396554d;
            cm0Var2.f396555e = cm0Var.f396555e;
            j1.d().g(new d(oVarA, new g(new e(rVar, "/cgi-bin/micromsg-bin/favsync"))));
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
