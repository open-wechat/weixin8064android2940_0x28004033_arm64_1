package zs;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class h extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f447238d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f447239e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f447240f;

    /* renamed from: g, reason: collision with root package name */
    public int f447241g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l lVar, Continuation continuation) {
        super(continuation);
        this.f447240f = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f447239e = obj;
        this.f447241g |= Integer.MIN_VALUE;
        return this.f447240f.c(this);
    }
}
