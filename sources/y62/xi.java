package y62;

import android.view.View;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.a42;

/* loaded from: classes7.dex */
public final class xi extends qb2.y8 {

    /* renamed from: b */
    public final /* synthetic */ kj f432171b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi(kj kjVar, Class cls) {
        super(cls);
        this.f432171b = kjVar;
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) throws JSONException {
        a42 result = (a42) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        kj kjVar = this.f432171b;
        kjVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(kjVar.f431118m, "updateVisitorHeatTips " + result.getInteger(1) + ", lastStatus:" + kjVar.f431120o, null);
        if (result.getInteger(1) == 0) {
            ah0.v.V(new ej(kjVar));
            return;
        }
        View viewP3 = kjVar.P3();
        if (viewP3 != null && viewP3.getVisibility() == 8) {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            yc2.q3 q3Var = yc2.q3.N1;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 1);
            yc2.p0.Ma(p0Var, q3Var, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        }
        kotlinx.coroutines.q2 q2Var = kjVar.f431121p;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kjVar.f431121p = null;
        ah0.v.V(new jj(kjVar, result));
    }
}
