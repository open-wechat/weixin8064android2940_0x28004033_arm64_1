package ys0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f439096d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f439097e;

    /* renamed from: f, reason: collision with root package name */
    public int f439098f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, Continuation continuation) {
        super(continuation);
        this.f439097e = dVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f439096d = obj;
        this.f439098f |= Integer.MIN_VALUE;
        return this.f439097e.b(this);
    }
}
