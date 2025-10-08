package ys;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f439004d;

    /* renamed from: e, reason: collision with root package name */
    public int f439005e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ js.a0 f439006f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e0 f439007g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(js.a0 a0Var, e0 e0Var, Continuation continuation) {
        super(2, continuation);
        this.f439006f = a0Var;
        this.f439007g = e0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f439006f, this.f439007g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ad A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ys.a0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
