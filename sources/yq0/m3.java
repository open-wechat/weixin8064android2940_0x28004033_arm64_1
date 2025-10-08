package yq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.MakeupView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class m3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f438573d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MakeupView f438574e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f438575f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(MakeupView makeupView, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f438574e = makeupView;
        this.f438575f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m3(this.f438574e, this.f438575f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f438573d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MakeupView makeupView = this.f438574e;
            b3 b3Var = makeupView.f65524f;
            if (b3Var != null) {
                di5.p pVar = makeupView.f65525g;
                this.f438573d = 1;
                if (pVar.invoke(b3Var, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f438575f.invoke();
        return oh5.f0.f319900a;
    }
}
