package yp0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f438278d;

    /* renamed from: e, reason: collision with root package name */
    public Object f438279e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f438280f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f438281g;

    /* renamed from: h, reason: collision with root package name */
    public int f438282h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h hVar, Continuation continuation) {
        super(continuation);
        this.f438281g = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f438280f = obj;
        this.f438282h |= Integer.MIN_VALUE;
        return this.f438281g.c(null, null, this);
    }
}
