package zl2;

import com.tencent.mm.plugin.finder.assist.l9;
import com.tencent.mm.plugin.finder.assist.r8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.kl5;
import wq4.pl5;

/* loaded from: classes11.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l9 f446077d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j0 f446078e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r8 f446079f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(l9 l9Var, j0 j0Var, r8 r8Var, Continuation continuation) {
        super(2, continuation);
        this.f446077d = l9Var;
        this.f446078e = j0Var;
        this.f446079f = r8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f446077d, this.f446078e, this.f446079f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g0 g0Var = (g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        g0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        j0 j0Var = this.f446078e;
        int i16 = j0Var.f446094p;
        kl5 kl5Var = new kl5();
        pl5 pl5Var = new pl5();
        pl5Var.f407451h = i16;
        kl5Var.f403234h = pl5Var;
        byte[] byteArray = kl5Var.toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        l9 l9Var = this.f446077d;
        l9Var.f96882b = byteArray;
        super/*zl2.o0*/.G3(l9Var, this.f446079f);
        return oh5.f0.f319900a;
    }
}
