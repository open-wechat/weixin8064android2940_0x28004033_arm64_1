package yp0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public Object f438269d;

    /* renamed from: e */
    public Object f438270e;

    /* renamed from: f */
    public /* synthetic */ Object f438271f;

    /* renamed from: g */
    public final /* synthetic */ h f438272g;

    /* renamed from: h */
    public int f438273h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(h hVar, Continuation continuation) {
        super(continuation);
        this.f438272g = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f438271f = obj;
        this.f438273h |= Integer.MIN_VALUE;
        return h.a(this.f438272g, null, null, this);
    }
}
