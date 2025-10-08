package zg2;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class d extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f444664d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f444665e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f444666f;

    /* renamed from: g, reason: collision with root package name */
    public int f444667g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, Continuation continuation) {
        super(continuation);
        this.f444666f = eVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f444665e = obj;
        this.f444667g |= Integer.MIN_VALUE;
        return this.f444666f.b(this);
    }
}
