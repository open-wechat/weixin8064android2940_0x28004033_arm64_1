package ys0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f439093d;

    /* renamed from: e */
    public final /* synthetic */ d f439094e;

    /* renamed from: f */
    public int f439095f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, Continuation continuation) {
        super(continuation);
        this.f439094e = dVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f439093d = obj;
        this.f439095f |= Integer.MIN_VALUE;
        return this.f439094e.a(0, this);
    }
}
