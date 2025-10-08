package zk2;

import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f445442d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f445443e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShopHotSellView f445444f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0 f445445g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(FinderLiveShopHotSellView finderLiveShopHotSellView, r0 r0Var, Continuation continuation) {
        super(2, continuation);
        this.f445444f = finderLiveShopHotSellView;
        this.f445445g = r0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c1 c1Var = new c1(this.f445444f, this.f445445g, continuation);
        c1Var.f445443e = obj;
        return c1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0181 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0165 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x017f -> B:53:0x0182). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zk2.c1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
