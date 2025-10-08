package zk5;

import kotlin.Result;

/* loaded from: classes.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ kotlinx.coroutines.q f445981d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(kotlinx.coroutines.q qVar) {
        super(1);
        this.f445981d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Result.Companion companion = Result.INSTANCE;
        oh5.f0 f0Var = oh5.f0.f319900a;
        ((kotlinx.coroutines.r) this.f445981d).resumeWith(Result.m311constructorimpl(f0Var));
        return f0Var;
    }
}
