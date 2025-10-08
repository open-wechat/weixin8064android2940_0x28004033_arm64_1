package zd2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class q4 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f444014d;

    /* renamed from: e, reason: collision with root package name */
    public Object f444015e;

    /* renamed from: f, reason: collision with root package name */
    public Object f444016f;

    /* renamed from: g, reason: collision with root package name */
    public Object f444017g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f444018h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ r4 f444019i;

    /* renamed from: m, reason: collision with root package name */
    public int f444020m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(r4 r4Var, Continuation continuation) {
        super(continuation);
        this.f444019i = r4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f444018h = obj;
        this.f444020m |= Integer.MIN_VALUE;
        return this.f444019i.D3(null, null, false, this);
    }
}
