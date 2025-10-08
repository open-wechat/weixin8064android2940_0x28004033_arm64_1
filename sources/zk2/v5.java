package zk2;

import android.view.View;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingSkuList;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.bu5;
import wq4.la0;

/* loaded from: classes3.dex */
public final class v5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ bu5 f445824d;

    /* renamed from: e */
    public final /* synthetic */ FinderLiveShoppingSkuList f445825e;

    /* renamed from: f */
    public final /* synthetic */ int f445826f;

    public v5(bu5 bu5Var, FinderLiveShoppingSkuList finderLiveShoppingSkuList, int i16) {
        this.f445824d = bu5Var;
        this.f445825e = finderLiveShoppingSkuList;
        this.f445826f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        di5.l onSkuItemClick;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingSkuList$getAndBindItemView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        la0 la0Var = (la0) this.f445824d.getCustom(3);
        FinderLiveShoppingSkuList finderLiveShoppingSkuList = this.f445825e;
        if (la0Var != null && (onSkuItemClick = finderLiveShoppingSkuList.getOnSkuItemClick()) != null) {
            onSkuItemClick.invoke(la0Var);
        }
        int i16 = FinderLiveShoppingSkuList.f118910p;
        finderLiveShoppingSkuList.getClass();
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.u3 u3Var = yc2.u3.I;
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
        jSONObjectO.put(oa.b.INDEX, this.f445826f);
        yc2.p0.Zb(p0Var, u3Var, null, strValueOf, null, null, null, 0, 0L, jSONObjectO, null, null, null, false, null, 16120, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingSkuList$getAndBindItemView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
