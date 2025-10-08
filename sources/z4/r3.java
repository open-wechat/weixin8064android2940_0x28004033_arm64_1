package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class r3 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f441738d;

    /* renamed from: e */
    public int f441739e;

    /* renamed from: f */
    public Object f441740f;

    /* renamed from: g */
    public final /* synthetic */ s3 f441741g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(s3 s3Var, Continuation continuation) {
        super(continuation);
        this.f441741g = s3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441738d = obj;
        this.f441739e |= Integer.MIN_VALUE;
        return this.f441741g.emit(null, this);
    }
}
