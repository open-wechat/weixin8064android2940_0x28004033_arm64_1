package y62;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes.dex */
public final class yx extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public View f432293m;

    /* renamed from: n, reason: collision with root package name */
    public d72.c0 f432294n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yx(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onViewMount(android.view.ViewGroup r5) throws org.json.JSONException {
        /*
            r4 = this;
            java.lang.String r0 = "pluginLayout"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.Class<zd2.v0> r5 = zd2.v0.class
            androidx.lifecycle.c1 r0 = r4.business(r5)
            zd2.v0 r0 = (zd2.v0) r0
            int r0 = r0.G1
            r1 = 2048(0x800, float:2.87E-42)
            boolean r0 = ah0.v.y(r0, r1)
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L4a
            androidx.lifecycle.c1 r5 = r4.business(r5)
            zd2.v0 r5 = (zd2.v0) r5
            boolean r5 = r5.P
            if (r5 == 0) goto L4a
            java.lang.Class<zd2.x0> r5 = zd2.x0.class
            androidx.lifecycle.c1 r5 = r4.business(r5)
            zd2.x0 r5 = (zd2.x0) r5
            vh0.i r5 = r5.f444319s
            if (r5 == 0) goto L3b
            vh0.g r5 = r5.f381704b
            if (r5 == 0) goto L3b
            wq4.rz3 r5 = r5.f381695o
            if (r5 == 0) goto L3b
            java.lang.String r5 = r5.f409457z
            goto L3c
        L3b:
            r5 = r2
        L3c:
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r5)
            if (r5 != 0) goto L4a
            boolean r5 = r4.I3()
            if (r5 == 0) goto L4a
            r5 = r1
            goto L4b
        L4a:
            r5 = r3
        L4b:
            if (r5 == 0) goto L85
            r5 = 2131306975(0x7f0929df, float:1.8232164E38)
            android.view.View r5 = r4.F3(r5)
            r4.f432293m = r5
            if (r5 == 0) goto L60
            y62.wx r0 = new y62.wx
            r0.<init>(r4)
            r5.setOnClickListener(r0)
        L60:
            android.view.View r5 = r4.f432293m
            if (r5 == 0) goto L69
            d72.c0 r2 = new d72.c0
            r2.<init>(r5, r4)
        L69:
            r4.f432294n = r2
            y62.xx r5 = new y62.xx
            r5.<init>(r4)
            r4.f208505i = r5
            if (r2 == 0) goto L77
            r2.c(r3)
        L77:
            java.lang.Class<yc2.p0> r5 = yc2.p0.class
            bv4.m r5 = bv4.n0.c(r5)
            yc2.p0 r5 = (yc2.p0) r5
            yc2.j1 r0 = yc2.j1.f434038e
            r5.Db(r0, r1)
            goto L8e
        L85:
            d72.c0 r5 = r4.f432294n
            if (r5 == 0) goto L8e
            r0 = 8
            r5.c(r0)
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.yx.onViewMount(android.view.ViewGroup):void");
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f432293m = null;
        this.f432294n = null;
    }
}
