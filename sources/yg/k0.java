package yg;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class k0 implements dh.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f436424a;

    public k0(l0 l0Var) {
        this.f436424a = l0Var;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        l0 l0Var = this.f436424a;
        o0 o0Var = l0Var.f436432b;
        Map map = o0Var.f436471c.f15822f;
        j0 j0Var = new j0(this, (o2) obj);
        dh.n1 n1Var = l0Var.f436431a;
        c1 c1Var = o0Var.f436472d;
        b1 b1Var = o0Var.f436470b;
        b1Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c1Var.u(j1.class, new z0(b1Var, c1Var, j0Var, n1Var, linkedHashMap));
        map.put("JiffyUid", linkedHashMap);
    }
}
