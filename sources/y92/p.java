package y92;

import com.tencent.mm.plugin.finder.live.mic.panel.FinderLiveMicGiftMemberPanelTabView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import qb2.h4;
import wq4.m21;

/* loaded from: classes3.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f433130d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m82.h f433131e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderLiveMicGiftMemberPanelTabView f433132f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h4 f433133g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f433134h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ qa2.k f433135i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f433136m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ xd2.p f433137n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.i f433138o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(m82.h hVar, Continuation continuation, FinderLiveMicGiftMemberPanelTabView finderLiveMicGiftMemberPanelTabView, h4 h4Var, boolean z16, qa2.k kVar, boolean z17, xd2.p pVar, com.tencent.mm.plugin.finder.live.plugin.i iVar) {
        super(2, continuation);
        this.f433131e = hVar;
        this.f433132f = finderLiveMicGiftMemberPanelTabView;
        this.f433133g = h4Var;
        this.f433134h = z16;
        this.f433135i = kVar;
        this.f433136m = z17;
        this.f433137n = pVar;
        this.f433138o = iVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f433131e, continuation, this.f433132f, this.f433133g, this.f433134h, this.f433135i, this.f433136m, this.f433137n, this.f433138o);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f433130d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m21 m21Var = (m21) ((m82.i) this.f433131e).f303345b;
            StringBuilder sb6 = new StringBuilder("getMicMemberList success, isShowing: ");
            FinderLiveMicGiftMemberPanelTabView finderLiveMicGiftMemberPanelTabView = this.f433132f;
            q2 q2Var = finderLiveMicGiftMemberPanelTabView.f105830p;
            if (q2Var == null) {
                kotlin.jvm.internal.o.o("panel");
                throw null;
            }
            sb6.append(((w) q2Var).o());
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicGiftMemberPanelTabView", sb6.toString(), null);
            q2 q2Var2 = finderLiveMicGiftMemberPanelTabView.f105830p;
            if (q2Var2 == null) {
                kotlin.jvm.internal.o.o("panel");
                throw null;
            }
            if (((w) q2Var2).o()) {
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
                m mVar = new m(m21Var, this.f433132f, this.f433133g, this.f433134h, this.f433135i, this.f433136m, this.f433137n, this.f433138o, null);
                this.f433130d = 1;
                if (kotlinx.coroutines.l.g(f3Var, mVar, this) == aVar) {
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
