package zg2;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class i extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f444675d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f444676e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f444677f;

    /* renamed from: g, reason: collision with root package name */
    public int f444678g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, Continuation continuation) {
        super(continuation);
        this.f444677f = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f444676e = obj;
        this.f444678g |= Integer.MIN_VALUE;
        return this.f444677f.b(this);
    }
}
