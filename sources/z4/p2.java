package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class p2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f441687d;

    /* renamed from: e */
    public Object f441688e;

    /* renamed from: f */
    public Object f441689f;

    /* renamed from: g */
    public int f441690g;

    /* renamed from: h */
    public final /* synthetic */ y2 f441691h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(y2 y2Var, Continuation continuation) {
        super(2, continuation);
        this.f441691h = y2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        p2 p2Var = new p2(this.f441691h, completion);
        p2Var.f441687d = obj;
        return p2Var;
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((p2) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:?, code lost:
    
        throw null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ca  */
    /* JADX WARN: Type inference failed for: r0v11, types: [kotlinx.coroutines.sync.d] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.p2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
