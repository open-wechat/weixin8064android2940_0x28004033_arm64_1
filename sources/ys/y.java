package ys;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f439086d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f439087e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g73.a f439088f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i73.n f439089g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ js.a0 f439090h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e0 f439091i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(kotlin.jvm.internal.c0 c0Var, g73.a aVar, i73.n nVar, js.a0 a0Var, e0 e0Var, Continuation continuation) {
        super(2, continuation);
        this.f439087e = c0Var;
        this.f439088f = aVar;
        this.f439089g = nVar;
        this.f439090h = a0Var;
        this.f439091i = e0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y(this.f439087e, this.f439088f, this.f439089g, this.f439090h, this.f439091i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0142 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0147  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ys.y.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
