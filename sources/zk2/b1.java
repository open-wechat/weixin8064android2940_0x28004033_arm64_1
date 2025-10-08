package zk2;

import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopHotSellView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.cu2;
import wq4.un3;

/* loaded from: classes3.dex */
public final class b1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShopHotSellView f445406d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(FinderLiveShopHotSellView finderLiveShopHotSellView, Continuation continuation) {
        super(2, continuation);
        this.f445406d = finderLiveShopHotSellView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b1(this.f445406d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        b1 b1Var = (b1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        un3 un3Var;
        String string;
        String string2;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int i16 = FinderLiveShopHotSellView.H;
        FinderLiveShopHotSellView finderLiveShopHotSellView = this.f445406d;
        finderLiveShopHotSellView.getClass();
        md2.k4 k4Var = md2.k4.f304092a;
        StringBuilder sb6 = new StringBuilder("reportExpose ");
        cu2 cu2Var = finderLiveShopHotSellView.f118861e;
        sb6.append(cu2Var != null ? cu2Var.getString(1) : null);
        sb6.append(' ');
        cu2 cu2Var2 = finderLiveShopHotSellView.f118861e;
        sb6.append(cu2Var2 != null ? Long.valueOf(cu2Var2.getLong(0)) : null);
        k4Var.M2("FinderLiveShopHotSellView", sb6.toString());
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.u3 u3Var = yc2.u3.f434629y;
        cu2 cu2Var3 = finderLiveShopHotSellView.f118861e;
        String str = "";
        String str2 = (cu2Var3 == null || (string2 = Long.valueOf(cu2Var3.getLong(0)).toString()) == null) ? "" : string2;
        uk2.i3 i3Var = uk2.i3.f373753a;
        r0 r0Var = finderLiveShopHotSellView.f118868o;
        if (r0Var != null && (un3Var = r0Var.f445752b) != null && (string = un3Var.getString(3)) != null) {
            str = string;
        }
        yc2.p0.Zb(p0Var, u3Var, null, str2, null, null, null, 0, 0L, i3Var.n(str, finderLiveShopHotSellView.f118861e), null, null, null, false, null, 16120, null);
        return oh5.f0.f319900a;
    }
}
