package zk2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f445492d;

    /* renamed from: e, reason: collision with root package name */
    public Object f445493e;

    /* renamed from: f, reason: collision with root package name */
    public int f445494f;

    /* renamed from: g, reason: collision with root package name */
    public int f445495g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ qb2.l4 f445496h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ l f445497i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f445498m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(qb2.l4 l4Var, l lVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f445496h = l4Var;
        this.f445497i = lVar;
        this.f445498m = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f445496h, this.f445497i, this.f445498m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00f9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x010f -> B:38:0x00e7). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zk2.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
