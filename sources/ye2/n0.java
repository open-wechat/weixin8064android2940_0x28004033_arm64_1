package ye2;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class n0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f435172d;

    /* renamed from: e, reason: collision with root package name */
    public int f435173e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f435174f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p0 f435175g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(p0 p0Var, Continuation continuation) {
        super(2, continuation);
        this.f435175g = p0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        n0 n0Var = new n0(this.f435175g, continuation);
        n0Var.f435174f = obj;
        return n0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004c A[Catch: Exception -> 0x0074, TryCatch #1 {Exception -> 0x0074, blocks: (B:17:0x0046, B:19:0x004c, B:21:0x0052, B:23:0x006b, B:32:0x0090, B:35:0x009d, B:26:0x0076, B:28:0x0081), top: B:44:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006b A[Catch: Exception -> 0x0074, TryCatch #1 {Exception -> 0x0074, blocks: (B:17:0x0046, B:19:0x004c, B:21:0x0052, B:23:0x006b, B:32:0x0090, B:35:0x009d, B:26:0x0076, B:28:0x0081), top: B:44:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0076 A[Catch: Exception -> 0x0074, TryCatch #1 {Exception -> 0x0074, blocks: (B:17:0x0046, B:19:0x004c, B:21:0x0052, B:23:0x006b, B:32:0x0090, B:35:0x009d, B:26:0x0076, B:28:0x0081), top: B:44:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0090 A[Catch: Exception -> 0x0074, TryCatch #1 {Exception -> 0x0074, blocks: (B:17:0x0046, B:19:0x004c, B:21:0x0052, B:23:0x006b, B:32:0x0090, B:35:0x009d, B:26:0x0076, B:28:0x0081), top: B:44:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b4 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00b2 -> B:44:0x0046). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ye2.n0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
