package yj1;

import com.tencent.mm.plugin.brandservice.conversation.ui.BizFansSettingUI;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;

/* loaded from: classes4.dex */
public final class g1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f437204d;

    /* renamed from: e */
    public final /* synthetic */ BizFansSettingUI f437205e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(BizFansSettingUI bizFansSettingUI, Continuation continuation) {
        super(2, continuation);
        this.f437205e = bizFansSettingUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g1(this.f437205e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f437204d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q2 q2Var = this.f437205e.f88535n;
            this.f437204d = 1;
            if (((b3) q2Var).S(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
