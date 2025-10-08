package y92;

import com.tencent.mm.plugin.finder.live.mic.panel.FinderLiveMicGiftMemberPanelTabView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;

/* loaded from: classes3.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f433123d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m82.h f433124e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderLiveMicGiftMemberPanelTabView f433125f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(m82.h hVar, Continuation continuation, FinderLiveMicGiftMemberPanelTabView finderLiveMicGiftMemberPanelTabView) {
        super(2, continuation);
        this.f433124e = hVar;
        this.f433125f = finderLiveMicGiftMemberPanelTabView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f433124e, continuation, this.f433125f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f433123d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m82.a aVar2 = (m82.a) ((m82.b) this.f433124e).f303333b;
            StringBuilder sb6 = new StringBuilder("getMicMemberList fail, isShowing: ");
            FinderLiveMicGiftMemberPanelTabView finderLiveMicGiftMemberPanelTabView = this.f433125f;
            q2 q2Var = finderLiveMicGiftMemberPanelTabView.f105830p;
            if (q2Var == null) {
                kotlin.jvm.internal.o.o("panel");
                throw null;
            }
            sb6.append(((w) q2Var).o());
            sb6.append(" error: ");
            sb6.append(aVar2);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicGiftMemberPanelTabView", sb6.toString(), null);
            q2 q2Var2 = finderLiveMicGiftMemberPanelTabView.f105830p;
            if (q2Var2 == null) {
                kotlin.jvm.internal.o.o("panel");
                throw null;
            }
            if (((w) q2Var2).o()) {
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
                n nVar = new n(finderLiveMicGiftMemberPanelTabView, null);
                this.f433123d = 1;
                if (kotlinx.coroutines.l.g(f3Var, nVar, this) == aVar) {
                    return aVar;
                }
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
