package zk2;

import android.graphics.Rect;
import android.view.View;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.b15;
import wq4.nj3;

/* loaded from: classes3.dex */
public final class l3 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ m3 f445640a;

    /* renamed from: b */
    public final /* synthetic */ Object f445641b;

    public l3(m3 m3Var, Object obj) {
        this.f445640a = m3Var;
        this.f445641b = obj;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            m3 m3Var = this.f445640a;
            Rect rectQ = ah0.v.q(m3Var.f445661i);
            boolean z17 = true;
            boolean z18 = rectQ.width() > 0 && rectQ.height() > 0;
            if (m3Var.f445657e.getLiveRole() == 0 && z18) {
                Object obj = this.f445641b;
                nj3 nj3Var = (nj3) ((qd2.m0) obj).f335606v.getCustom(62);
                String string = nj3Var != null ? nj3Var.getString(1) : null;
                int i16 = (string == null || string.length() == 0) ? 1 : 0;
                uk2.i3 i3Var = uk2.i3.f373753a;
                JSONObject jSONObjectO = i3Var.o(((qd2.m0) obj).f335606v);
                jSONObjectO.put("if_explaining", ((qd2.m0) obj).G);
                jSONObjectO.put("product_tag", m3Var.getPlugin().x1((qd2.m0) obj));
                jSONObjectO.put("is_gift_show", i16 ^ 1);
                b15 b15Var = (b15) ((qd2.m0) obj).f335606v.getCustom(71);
                String string2 = b15Var != null ? b15Var.getString(0) : null;
                if (string2 != null && string2.length() != 0) {
                    z17 = false;
                }
                if (z17) {
                    string2 = ((qd2.m0) obj).K;
                }
                jSONObjectO.put("buy_btn_word", string2);
                String str = m3Var.f445660h;
                StringBuilder sb6 = new StringBuilder("product_button_info button_wording:");
                b15 b15Var2 = (b15) ((qd2.m0) obj).f335606v.getCustom(71);
                sb6.append(b15Var2 != null ? b15Var2.getString(0) : null);
                sb6.append(", button_wording:");
                sb6.append(((qd2.m0) obj).K);
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                i3Var.j(jSONObjectO, ((qd2.m0) obj).f335606v.getList(55));
                bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                yc2.p0.Zb((yc2.p0) mVarC, yc2.u3.f434607e, null, ah0.v.t(((qd2.m0) obj).f335607w), null, null, null, 0, 0L, jSONObjectO, null, null, null, false, null, 16120, null);
            }
        }
    }
}
