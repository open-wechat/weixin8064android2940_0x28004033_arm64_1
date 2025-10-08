package yq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.FaceEffectView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f438485d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FaceEffectView f438486e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f438487f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(FaceEffectView faceEffectView, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f438486e = faceEffectView;
        this.f438487f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c2(this.f438486e, this.f438487f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f438485d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            FaceEffectView faceEffectView = this.f438486e;
            r1 r1Var = faceEffectView.f65508f;
            if (r1Var != null) {
                di5.p pVar = faceEffectView.f65509g;
                this.f438485d = 1;
                if (pVar.invoke(r1Var, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f438487f.invoke();
        return oh5.f0.f319900a;
    }
}
