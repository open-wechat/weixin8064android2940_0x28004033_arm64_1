package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class y3 extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f432211m;

    /* renamed from: n, reason: collision with root package name */
    public ac5.d f432212n;

    /* renamed from: o, reason: collision with root package name */
    public long f432213o;

    /* renamed from: p, reason: collision with root package name */
    public float f432214p;

    /* renamed from: q, reason: collision with root package name */
    public float f432215q;

    /* renamed from: r, reason: collision with root package name */
    public float f432216r;

    /* renamed from: s, reason: collision with root package name */
    public float f432217s;

    /* renamed from: t, reason: collision with root package name */
    public kotlinx.coroutines.q2 f432218t;

    /* renamed from: u, reason: collision with root package name */
    public kotlinx.coroutines.q2 f432219u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f432211m = "FinderLiveVisitorPerformanceDetectorController";
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        if (((f12.r2) ((ac5.o) bv4.n0.c(ac5.o.class))).isEnable()) {
            if (((f12.r2) ((ac5.o) bv4.n0.c(ac5.o.class))).isEnable()) {
                kotlinx.coroutines.q2 q2Var = ac2.k.f2423h;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
                kotlinx.coroutines.q2 q2Var2 = ac2.k.f2424i;
                if (q2Var2 != null) {
                    kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
                }
                kotlinx.coroutines.q2 q2Var3 = ac2.k.f2425j;
                if (q2Var3 != null) {
                    kotlinx.coroutines.o2.a(q2Var3, null, 1, null);
                }
                kotlinx.coroutines.q2 q2Var4 = ac2.k.f2426k;
                if (q2Var4 != null) {
                    kotlinx.coroutines.o2.a(q2Var4, null, 1, null);
                }
                ac2.c.f2366a.a();
            }
            this.f432213o = System.currentTimeMillis();
            this.f432219u = ld2.u.d(this, null, null, new v3(this, null), 3, null);
            this.f432218t = ld2.u.d(this, null, null, new x3(this, null), 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0301  */
    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLiveDeactivate() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 867
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.y3.onLiveDeactivate():void");
    }
}
