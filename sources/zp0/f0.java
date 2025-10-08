package zp0;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f446570d;

    /* renamed from: e */
    public final /* synthetic */ List f446571e;

    /* renamed from: f */
    public final /* synthetic */ pq0.a0 f446572f;

    /* renamed from: g */
    public final /* synthetic */ v0 f446573g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(List list, pq0.a0 a0Var, v0 v0Var, Continuation continuation) {
        super(2, continuation);
        this.f446571e = list;
        this.f446572f = a0Var;
        this.f446573g = v0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(this.f446571e, this.f446572f, this.f446573g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:351:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0372 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0379  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 903
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zp0.f0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
