package zk5;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class j extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f445954d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f445955e;

    /* renamed from: f, reason: collision with root package name */
    public int f445956f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, Continuation continuation) {
        super(continuation);
        this.f445955e = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f445954d = obj;
        this.f445956f |= Integer.MIN_VALUE;
        Object objJ = this.f445955e.j(this);
        return objJ == uh5.a.f373049d ? objJ : new c0(objJ);
    }
}
