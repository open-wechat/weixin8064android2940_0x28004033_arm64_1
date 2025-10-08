package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.LinkedHashMap;
import wq4.gk1;
import wq4.v61;

/* loaded from: classes3.dex */
public final class z1 extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public ac5.d f432298m;

    /* renamed from: n, reason: collision with root package name */
    public ac5.d f432299n;

    /* renamed from: o, reason: collision with root package name */
    public int f432300o;

    /* renamed from: p, reason: collision with root package name */
    public int f432301p;

    /* renamed from: q, reason: collision with root package name */
    public String f432302q;

    /* renamed from: r, reason: collision with root package name */
    public String f432303r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f432304s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f432302q = "";
        this.f432303r = "";
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        ac5.d dVar = this.f432298m;
        if (dVar != null) {
            dVar.cancel();
        }
        ac5.d dVar2 = this.f432299n;
        if (dVar2 != null) {
            dVar2.cancel();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveEnd() {
        super.onLiveEnd();
        ac5.d dVar = this.f432298m;
        if (dVar != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("sourceType", Integer.valueOf(this.f432300o));
            linkedHashMap.put("subSourceType", Integer.valueOf(this.f432301p));
            linkedHashMap.put("gameName", this.f432302q);
            linkedHashMap.put("gamePackage", this.f432303r);
            linkedHashMap.put("isScreenCastSuspend", Boolean.valueOf(this.f432304s));
            dVar.a(linkedHashMap);
        }
        this.f432298m = null;
        ac5.d dVar2 = this.f432299n;
        if (dVar2 != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("sourceType", Integer.valueOf(this.f432300o));
            linkedHashMap2.put("subSourceType", Integer.valueOf(this.f432301p));
            linkedHashMap2.put("gameName", this.f432302q);
            linkedHashMap2.put("gamePackage", this.f432303r);
            linkedHashMap2.put("isScreenCastSuspend", Boolean.valueOf(this.f432304s));
            dVar2.a(linkedHashMap2);
        }
        this.f432299n = null;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        this.f432300o = ((zd2.x0) business(zd2.x0.class)).f444317q.getInteger(12);
        this.f432301p = ((zd2.x0) business(zd2.x0.class)).f444317q.getInteger(76);
        gk1 gk1Var = ((zd2.v0) business(zd2.v0.class)).f444216s2;
        String string = gk1Var != null ? gk1Var.getString(3) : null;
        if (string == null) {
            string = "";
        }
        this.f432302q = string;
        gk1 gk1Var2 = ((zd2.v0) business(zd2.v0.class)).f444216s2;
        if (gk1Var2 != null) {
            gk1Var2.getString(2);
        }
        gk1 gk1Var3 = ((zd2.v0) business(zd2.v0.class)).f444216s2;
        String string2 = gk1Var3 != null ? gk1Var3.getString(6) : null;
        this.f432303r = string2 != null ? string2 : "";
        ac5.d dVarAa = ((ll2.i) ((ac5.n) bv4.n0.c(ac5.n.class))).aa(ac5.c.f2441d, ac5.a.f2437m);
        dVarAa.start();
        this.f432298m = dVarAa;
        ac5.d dVarAa2 = ((ll2.i) ((ac5.n) bv4.n0.c(ac5.n.class))).aa(ac5.c.f2442e, ac5.a.f2438n);
        dVarAa2.start();
        this.f432299n = dVarAa2;
    }
}
