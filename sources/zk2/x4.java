package zk2;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class x4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f445856d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f445857e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b5 f445858f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(kotlin.jvm.internal.h0 h0Var, b5 b5Var, Continuation continuation) {
        super(2, continuation);
        this.f445857e = h0Var;
        this.f445858f = b5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x4(this.f445857e, this.f445858f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f445856d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f445856d = 1;
            if (kotlinx.coroutines.j1.b(1000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        MMActivity mMActivity = this.f445858f.f445416h;
        this.f445857e.f292782d = com.tencent.mm.ui.widget.dialog.r3.g(mMActivity, mMActivity.getString(R.string.ggc), false, 0, null);
        return oh5.f0.f319900a;
    }
}
