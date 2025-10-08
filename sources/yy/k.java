package yy;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class k extends vh5.d {

    /* renamed from: d */
    public Object f440362d;

    /* renamed from: e */
    public Object f440363e;

    /* renamed from: f */
    public Object f440364f;

    /* renamed from: g */
    public Object f440365g;

    /* renamed from: h */
    public Object f440366h;

    /* renamed from: i */
    public /* synthetic */ Object f440367i;

    /* renamed from: m */
    public final /* synthetic */ n f440368m;

    /* renamed from: n */
    public int f440369n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(n nVar, Continuation continuation) {
        super(continuation);
        this.f440368m = nVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f440367i = obj;
        this.f440369n |= Integer.MIN_VALUE;
        return this.f440368m.a(null, null, null, null, this);
    }
}
