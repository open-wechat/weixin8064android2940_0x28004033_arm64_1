package zk2;

import android.view.View;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingSkuList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class w5 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ FinderLiveShoppingSkuList f445839a;

    /* renamed from: b */
    public final /* synthetic */ int f445840b;

    public w5(FinderLiveShoppingSkuList finderLiveShoppingSkuList, int i16) {
        this.f445839a = finderLiveShoppingSkuList;
        this.f445840b = i16;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            int i16 = FinderLiveShoppingSkuList.f118910p;
            FinderLiveShoppingSkuList finderLiveShoppingSkuList = this.f445839a;
            finderLiveShoppingSkuList.getClass();
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            yc2.u3 u3Var = yc2.u3.H;
            qd2.m0 m0Var = finderLiveShoppingSkuList.f118916i;
            if (m0Var == null) {
                kotlin.jvm.internal.o.o("item");
                throw null;
            }
            String strValueOf = String.valueOf(m0Var.f335607w);
            uk2.i3 i3Var = uk2.i3.f373753a;
            qd2.m0 m0Var2 = finderLiveShoppingSkuList.f118916i;
            if (m0Var2 == null) {
                kotlin.jvm.internal.o.o("item");
                throw null;
            }
            JSONObject jSONObjectO = i3Var.o(m0Var2.f335606v);
            jSONObjectO.put(oa.b.INDEX, this.f445840b);
            yc2.p0.Zb(p0Var, u3Var, null, strValueOf, null, null, null, 0, 0L, jSONObjectO, null, null, null, false, null, 16120, null);
        }
    }
}
