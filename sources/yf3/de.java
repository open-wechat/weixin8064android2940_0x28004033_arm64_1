package yf3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class de extends vh5.d {

    /* renamed from: d */
    public Object f435493d;

    /* renamed from: e */
    public boolean f435494e;

    /* renamed from: f */
    public long f435495f;

    /* renamed from: g */
    public /* synthetic */ Object f435496g;

    /* renamed from: h */
    public final /* synthetic */ fe f435497h;

    /* renamed from: i */
    public int f435498i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de(fe feVar, Continuation continuation) {
        super(continuation);
        this.f435497h = feVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f435496g = obj;
        this.f435498i |= Integer.MIN_VALUE;
        return this.f435497h.i(null, null, false, 0L, this);
    }
}
