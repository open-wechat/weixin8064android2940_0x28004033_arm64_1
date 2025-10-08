package y62;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import wq4.en1;
import wq4.g21;
import wq4.v61;

/* loaded from: classes.dex */
public final class zn extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f432357m;

    /* renamed from: n, reason: collision with root package name */
    public en1 f432358n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.widget.zs f432359o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f432357m = "LivePrizeController";
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object N3(y62.zn r17, kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.zn.N3(y62.zn, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final com.tencent.mm.plugin.finder.live.widget.zs O3() {
        com.tencent.mm.plugin.finder.live.widget.zs zsVar = this.f432359o;
        if (zsVar == null) {
            if (this.f208501e != null) {
                Context contextB3 = B3();
                LiveRoomControllerStore store = getStore();
                com.tencent.mm.plugin.finder.live.view.kc kcVar = this.f208501e;
                kotlin.jvm.internal.o.e(kcVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
                zsVar = new com.tencent.mm.plugin.finder.live.widget.zs(contextB3, store, (com.tencent.mm.plugin.finder.live.view.k0) kcVar);
            } else {
                zsVar = null;
            }
            this.f432359o = zsVar;
        }
        return zsVar;
    }

    public final void P3() {
        if (md2.k4.f304092a.C1(getStore().getLiveRoomData())) {
            ld2.u.p(this, null, null, new xn(this, null), 3, null);
        }
    }

    public final void Q3() {
        if (md2.k4.f304092a.C1(getStore().getLiveRoomData())) {
            com.tencent.mm.plugin.finder.live.widget.zs zsVarO3 = O3();
            boolean z16 = false;
            if (zsVarO3 != null && zsVarO3.C()) {
                z16 = true;
            }
            if (z16) {
                ld2.u.p(this, null, null, new yn(this, null), 3, null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveMsg(g21 g21Var) {
        super.onLiveMsg(g21Var);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f432359o = null;
    }
}
