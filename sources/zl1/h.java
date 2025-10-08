package zl1;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class h extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f446028d;

    /* renamed from: e */
    public final /* synthetic */ i f446029e;

    /* renamed from: f */
    public int f446030f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, Continuation continuation) {
        super(continuation);
        this.f446029e = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f446028d = obj;
        this.f446030f |= Integer.MIN_VALUE;
        return this.f446029e.e(this);
    }
}
