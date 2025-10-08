package zk2;

import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopPromoteContainer;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class p1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f445717d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShopPromoteContainer f445718e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.i f445719f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ sf2.j5 f445720g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(FinderLiveShopPromoteContainer finderLiveShopPromoteContainer, com.tencent.mm.plugin.finder.live.plugin.i iVar, sf2.j5 j5Var, Continuation continuation) {
        super(2, continuation);
        this.f445718e = finderLiveShopPromoteContainer;
        this.f445719f = iVar;
        this.f445720g = j5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p1(this.f445718e, this.f445719f, this.f445720g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x01e8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0215 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0235  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r55) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 662
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zk2.p1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
