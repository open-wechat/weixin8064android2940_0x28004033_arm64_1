package zk5;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class a implements y {

    /* renamed from: a, reason: collision with root package name */
    public final k f445931a;

    /* renamed from: b, reason: collision with root package name */
    public Object f445932b = l.f445967d;

    public a(k kVar) {
        this.f445931a = kVar;
    }

    public Object a(Continuation continuation) {
        Object obj = this.f445932b;
        kotlinx.coroutines.internal.l0 l0Var = l.f445967d;
        boolean z16 = false;
        if (obj != l0Var) {
            if (obj instanceof e0) {
                e0 e0Var = (e0) obj;
                if (e0Var.f445946g != null) {
                    Throwable thA = e0Var.A();
                    int i16 = kotlinx.coroutines.internal.k0.f293156a;
                    throw thA;
                }
            } else {
                z16 = true;
            }
            return Boolean.valueOf(z16);
        }
        k kVar = this.f445931a;
        Object objD = kVar.D();
        this.f445932b = objD;
        if (objD != l0Var) {
            if (objD instanceof e0) {
                e0 e0Var2 = (e0) objD;
                if (e0Var2.f445946g != null) {
                    Throwable thA2 = e0Var2.A();
                    int i17 = kotlinx.coroutines.internal.k0.f293156a;
                    throw thA2;
                }
            } else {
                z16 = true;
            }
            return Boolean.valueOf(z16);
        }
        kotlinx.coroutines.r rVarA = kotlinx.coroutines.t.a(uh5.f.b(continuation));
        d dVar = new d(this, rVarA);
        while (true) {
            if (kVar.x(dVar)) {
                rVarA.l(new f(kVar, dVar));
                break;
            }
            Object objD2 = kVar.D();
            this.f445932b = objD2;
            if (objD2 instanceof e0) {
                e0 e0Var3 = (e0) objD2;
                if (e0Var3.f445946g == null) {
                    Result.Companion companion = Result.INSTANCE;
                    rVarA.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
                } else {
                    Result.Companion companion2 = Result.INSTANCE;
                    rVarA.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(e0Var3.A())));
                }
            } else if (objD2 != l0Var) {
                Boolean bool = Boolean.TRUE;
                di5.l lVar = kVar.f445979d;
                rVarA.r(bool, lVar != null ? new kotlinx.coroutines.internal.c0(lVar, objD2, rVarA.f293222e) : null);
            }
        }
        Object objI = rVarA.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public Object b() throws Throwable {
        Object obj = this.f445932b;
        if (obj instanceof e0) {
            Throwable thA = ((e0) obj).A();
            int i16 = kotlinx.coroutines.internal.k0.f293156a;
            throw thA;
        }
        kotlinx.coroutines.internal.l0 l0Var = l.f445967d;
        if (obj == l0Var) {
            throw new IllegalStateException("'hasNext' should be called prior to 'next' invocation");
        }
        this.f445932b = l0Var;
        return obj;
    }
}
