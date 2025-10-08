package zk2;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class a2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ sf2.j5 f445382d;

    public a2(sf2.j5 j5Var) {
        this.f445382d = j5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/view/FinderLiveShopPromoteContainer$setRecordPlayView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sf2.j5 j5Var = this.f445382d;
        if (j5Var instanceof qd2.m0) {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            yc2.u3 u3Var = yc2.u3.T;
            String strValueOf = String.valueOf(((qd2.m0) j5Var).f335606v.getLong(0));
            JSONObject jSONObjectO = uk2.i3.f373753a.o(((qd2.m0) j5Var).f335606v);
            jSONObjectO.put("if_explaining", ((qd2.m0) j5Var).f335606v.getInteger(10));
            jSONObjectO.put("if_bttn_click", "1");
            yc2.p0.Zb(p0Var, u3Var, null, strValueOf, null, null, null, 0, 0L, jSONObjectO, null, null, null, false, null, 16120, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShopPromoteContainer$setRecordPlayView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
