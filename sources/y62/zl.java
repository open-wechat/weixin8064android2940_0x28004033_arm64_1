package y62;

import android.widget.FrameLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class zl extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f432355d;

    /* renamed from: e */
    public final /* synthetic */ dm f432356e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zl(dm dmVar, Continuation continuation) {
        super(2, continuation);
        this.f432356e = dmVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new zl(this.f432356e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((zl) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f432355d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f432355d = 1;
            if (kotlinx.coroutines.j1.b(1000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        dm dmVar = this.f432356e;
        FrameLayout frameLayoutN3 = dmVar.N3();
        if ((frameLayoutN3 != null ? frameLayoutN3.getChildCount() : 0) <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j(dmVar.f430471m, "[checkRootGone]", null);
            FrameLayout frameLayoutN32 = dmVar.N3();
            if (frameLayoutN32 != null) {
                frameLayoutN32.setVisibility(8);
            }
        }
        return oh5.f0.f319900a;
    }
}
