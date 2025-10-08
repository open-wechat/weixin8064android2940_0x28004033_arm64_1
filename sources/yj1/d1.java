package yj1;

import com.tencent.mm.plugin.brandservice.conversation.ui.BizFansSettingUI;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;

/* loaded from: classes3.dex */
public final class d1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f437189d;

    /* renamed from: e */
    public final /* synthetic */ BizFansSettingUI f437190e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(BizFansSettingUI bizFansSettingUI, Continuation continuation) {
        super(2, continuation);
        this.f437190e = bizFansSettingUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d1(this.f437190e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f437189d;
        try {
        } catch (Exception e16) {
            m2.e("BizFans.BizFansSettingUI", "e = " + e16.getMessage(), null);
        }
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f437189d = 1;
            if (kotlinx.coroutines.j1.b(800L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        c1 c1Var = new c1(this.f437190e, null);
        this.f437189d = 2;
        if (kotlinx.coroutines.l.g(f3Var, c1Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
