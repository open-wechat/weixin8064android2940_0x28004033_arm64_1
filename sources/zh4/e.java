package zh4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import mh4.g1;
import mh4.l1;
import mh4.n1;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import ti4.v;
import wq4.be3;
import wq4.wx6;

/* loaded from: classes9.dex */
public final class e extends v {

    /* renamed from: i, reason: collision with root package name */
    public final String f444934i;

    /* renamed from: m, reason: collision with root package name */
    public g1 f444935m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ai4.b uiComponent) {
        super(uiComponent);
        o.g(uiComponent, "uiComponent");
        this.f444934i = "MicroMsg.WebSearch.TagSearchWebData";
        j1.d().a(4614, this);
        j1.d().a(4858, this);
    }

    @Override // ti4.v
    public void e() {
        super.e();
        j1.d().s(4614, this);
        j1.d().s(4858, this);
    }

    @Override // ti4.v
    public void h(String paramsStr) {
        o.g(paramsStr, "paramsStr");
        try {
            JSONObject jSONObject = new JSONObject(paramsStr);
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            o.f(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                o.d(next);
                map.put(next, jSONObject.opt(next));
            }
            j1.d().g(new n1(g(map)));
        } catch (Exception unused) {
        }
    }

    public final ai4.b k() {
        ti4.o oVar = this.f364784d;
        if (oVar instanceof ai4.b) {
            return (ai4.b) oVar;
        }
        return null;
    }

    @Override // ti4.v, ti4.a, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws JSONException {
        be3 be3Var;
        ai4.b bVarK;
        a aVarC;
        boolean z16;
        a aVarC2;
        a aVarC3;
        super.onSceneEnd(i16, i17, str, n1Var);
        m2.j(this.f444934i, "onSceneEnd errType:%s errCode:%s errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        f0 f0Var = null;
        if (!(n1Var instanceof n1)) {
            if (n1Var instanceof g1) {
                g1 g1Var = (g1) n1Var;
                if (g1Var.f305156h == a() && o.b(n1Var, this.f444935m)) {
                    if (i16 == 0 && i17 == 0 && (be3Var = g1Var.f305155g) != null && (bVarK = k()) != null) {
                        bVarK.u2(be3Var, g1Var.f305157i, g1Var.f305154f.f394701i);
                    }
                    this.f444935m = null;
                    return;
                }
                return;
            }
            return;
        }
        n1 n1Var2 = (n1) n1Var;
        if (n1Var2.f305242g.f305210q == a()) {
            if (i16 != 0 || i17 != 0) {
                ai4.b bVarK2 = k();
                if (bVarK2 == null || (aVarC = bVarK2.c()) == null) {
                    return;
                }
                l1 l1Var = n1Var2.f305242g;
                z16 = l1Var.f305196c == 0;
                String requestId = l1Var.f305218y;
                o.f(requestId, "requestId");
                aVarC.q(z16, "{\"ret\":-1}", requestId);
                return;
            }
            wx6 wx6Var = n1Var2.f305241f;
            if (wx6Var != null) {
                ai4.b bVarK3 = k();
                if (bVarK3 != null && (aVarC3 = bVarK3.c()) != null) {
                    l1 l1Var2 = n1Var2.f305242g;
                    boolean z17 = l1Var2.f305196c == 0;
                    String str2 = wx6Var.f413832f;
                    if (str2 == null) {
                        str2 = "{}";
                    }
                    String requestId2 = l1Var2.f305218y;
                    o.f(requestId2, "requestId");
                    aVarC3.q(z17, str2, requestId2);
                    f0Var = f0.f319900a;
                }
                if (f0Var != null) {
                    return;
                }
            }
            ai4.b bVarK4 = k();
            if (bVarK4 == null || (aVarC2 = bVarK4.c()) == null) {
                return;
            }
            l1 l1Var3 = n1Var2.f305242g;
            z16 = l1Var3.f305196c == 0;
            String requestId3 = l1Var3.f305218y;
            o.f(requestId3, "requestId");
            aVarC2.q(z16, "{\"ret\":-1}", requestId3);
        }
    }
}
