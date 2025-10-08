package zd2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class v4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f444269d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f444270e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a5 f444271f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(a5 a5Var, Continuation continuation) {
        super(2, continuation);
        this.f444271f = a5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        v4 v4Var = new v4(this.f444271f, continuation);
        v4Var.f444270e = obj;
        return v4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x009e -> B:24:0x00a1). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.v4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
