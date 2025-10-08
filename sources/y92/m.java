package y92;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.mic.panel.FinderLiveMicGiftMemberPanelTabView;
import kotlin.coroutines.Continuation;
import qb2.h4;
import wq4.m21;

/* loaded from: classes3.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m21 f433106d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveMicGiftMemberPanelTabView f433107e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h4 f433108f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f433109g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ qa2.k f433110h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f433111i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ xd2.p f433112m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.i f433113n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(m21 m21Var, FinderLiveMicGiftMemberPanelTabView finderLiveMicGiftMemberPanelTabView, h4 h4Var, boolean z16, qa2.k kVar, boolean z17, xd2.p pVar, com.tencent.mm.plugin.finder.live.plugin.i iVar, Continuation continuation) {
        super(2, continuation);
        this.f433106d = m21Var;
        this.f433107e = finderLiveMicGiftMemberPanelTabView;
        this.f433108f = h4Var;
        this.f433109g = z16;
        this.f433110h = kVar;
        this.f433111i = z17;
        this.f433112m = pVar;
        this.f433113n = iVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f433106d, this.f433107e, this.f433108f, this.f433109g, this.f433110h, this.f433111i, this.f433112m, this.f433113n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        m mVar = (m) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        mVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x022e  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r37) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1024
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y92.m.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
