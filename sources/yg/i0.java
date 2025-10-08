package yg;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class i0 implements dh.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f436411a;

    public i0(l0 l0Var) {
        this.f436411a = l0Var;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        o2 o2Var = (o2) obj;
        Map map = ((bh.g) o2Var.f436476c).f15822f;
        l0 l0Var = this.f436411a;
        o0 o0Var = l0Var.f436432b;
        b1 b1Var = o0Var.f436470b;
        h0 h0Var = new h0(this, o2Var);
        dh.n1 n1Var = l0Var.f436431a;
        c1 c1Var = o0Var.f436472d;
        b1Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c1Var.u(j1.class, new z0(b1Var, c1Var, h0Var, n1Var, linkedHashMap));
        map.put("TimeUid", linkedHashMap);
    }
}
