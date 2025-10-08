package zd2;

import kotlin.coroutines.Continuation;
import wq4.ny2;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class g1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f443786d;

    public g1(l1 l1Var) {
        this.f443786d = l1Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        zw2 zw2Var;
        zw2 zw2Var2;
        ny2 ny2Var = (ny2) obj;
        l1 l1Var = this.f443786d;
        String str = l1Var.f443904f;
        StringBuilder sb6 = new StringBuilder("#initPrepareData gameAppInfo collect: name=");
        sb6.append((ny2Var == null || (zw2Var2 = (zw2) ny2Var.getCustom(1)) == null) ? null : zw2Var2.getString(1));
        sb6.append(" game_type=");
        sb6.append((ny2Var == null || (zw2Var = (zw2) ny2Var.getCustom(1)) == null) ? null : new Integer(zw2Var.getInteger(13)));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (ny2Var != null) {
            v0 v0Var = (v0) l1Var.business(v0.class);
            zw2 zw2Var3 = (zw2) ny2Var.getCustom(1);
            v0Var.Q4 = zw2Var3 != null ? zw2Var3.getString(0) : null;
            v0 v0Var2 = (v0) l1Var.business(v0.class);
            zw2 zw2Var4 = (zw2) ny2Var.getCustom(1);
            v0Var2.O4 = zw2Var4 != null && zw2Var4.getInteger(13) == 1;
            ((z0) l1Var.business(z0.class)).J3(ny2Var);
        }
        l1Var.I3(ny2Var);
        return oh5.f0.f319900a;
    }
}
