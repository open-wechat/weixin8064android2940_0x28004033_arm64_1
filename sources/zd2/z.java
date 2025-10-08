package zd2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class z extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f444358d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f444359e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e0 f444360f;

    /* renamed from: g, reason: collision with root package name */
    public int f444361g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(e0 e0Var, Continuation continuation) {
        super(continuation);
        this.f444360f = e0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f444359e = obj;
        this.f444361g |= Integer.MIN_VALUE;
        return this.f444360f.E3(null, this);
    }
}
