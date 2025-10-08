package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class q1 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f441704d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ boolean f441705e;

    /* renamed from: f, reason: collision with root package name */
    public Object f441706f;

    /* renamed from: g, reason: collision with root package name */
    public Object f441707g;

    /* renamed from: h, reason: collision with root package name */
    public int f441708h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ t1 f441709i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(t1 t1Var, f4 f4Var, Continuation continuation) {
        super(3, continuation);
        this.f441709i = t1Var;
    }

    @Override // di5.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Continuation continuation = (Continuation) obj3;
        kotlin.jvm.internal.o.g(continuation, "continuation");
        q1 q1Var = new q1(this.f441709i, null, continuation);
        q1Var.f441704d = (m1) obj;
        q1Var.f441705e = zBooleanValue;
        return q1Var.invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0100 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00bf -> B:29:0x00c3). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.q1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
