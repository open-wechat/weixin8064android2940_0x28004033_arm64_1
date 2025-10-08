package y62;

import android.os.SystemClock;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGameDataView;

/* loaded from: classes3.dex */
public final class ys extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f432278m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f432279n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f432280o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ys(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f432278m = "Finder.LiveVideoBannerController";
        this.f432279n = oh5.h.a(ps.f431499d);
        this.f432280o = oh5.h.a(os.f431436d);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object N3(y62.ys r10, java.lang.String r11, boolean r12, kotlin.coroutines.Continuation r13) {
        /*
            java.lang.Class<com.tencent.mm.plugin.finder.live.plugin.ai> r0 = com.tencent.mm.plugin.finder.live.plugin.ai.class
            com.tencent.mm.plugin.finder.live.plugin.i r1 = r10.E3(r0)
            com.tencent.mm.plugin.finder.live.plugin.ai r1 = (com.tencent.mm.plugin.finder.live.plugin.ai) r1
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L14
            int r1 = r1.u0()
            if (r1 != 0) goto L14
            r1 = r2
            goto L15
        L14:
            r1 = r3
        L15:
            java.lang.Class<com.tencent.mm.plugin.finder.live.plugin.ei> r4 = com.tencent.mm.plugin.finder.live.plugin.ei.class
            java.lang.Class<com.tencent.mm.plugin.finder.live.plugin.bi> r5 = com.tencent.mm.plugin.finder.live.plugin.bi.class
            if (r1 != 0) goto L41
            com.tencent.mm.plugin.finder.live.plugin.i r1 = r10.E3(r5)
            com.tencent.mm.plugin.finder.live.plugin.bi r1 = (com.tencent.mm.plugin.finder.live.plugin.bi) r1
            if (r1 == 0) goto L2b
            int r1 = r1.u0()
            if (r1 != 0) goto L2b
            r1 = r2
            goto L2c
        L2b:
            r1 = r3
        L2c:
            if (r1 != 0) goto L41
            com.tencent.mm.plugin.finder.live.plugin.i r1 = r10.E3(r4)
            com.tencent.mm.plugin.finder.live.plugin.ei r1 = (com.tencent.mm.plugin.finder.live.plugin.ei) r1
            if (r1 == 0) goto L3e
            int r1 = r1.u0()
            if (r1 != 0) goto L3e
            r1 = r2
            goto L3f
        L3e:
            r1 = r3
        L3f:
            if (r1 == 0) goto L42
        L41:
            r3 = r2
        L42:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r11)
            java.lang.String r11 = " gameDataBannerUpdate set to visible:"
            r1.append(r11)
            r1.append(r12)
            java.lang.String r11 = ",gameDynamicVisible:"
            r1.append(r11)
            r1.append(r3)
            java.lang.String r11 = r1.toString()
            r1 = 0
            java.lang.String r6 = r10.f432278m
            com.tencent.mm.sdk.platformtools.m2.j(r6, r11, r1)
            oh5.f0 r11 = oh5.f0.f319900a
            if (r12 == 0) goto Ld4
            if (r3 == 0) goto L9e
            long r6 = android.os.SystemClock.elapsedRealtime()
            oh5.g r12 = r10.f432279n
            r1 = r12
            oh5.n r1 = (oh5.n) r1
            java.lang.Object r1 = r1.getValue()
            y62.ns r1 = (y62.ns) r1
            long r8 = r1.f431366a
            long r6 = r6 - r8
            r8 = 5000(0x1388, double:2.4703E-320)
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r1 >= 0) goto L9e
            r1 = r12
            oh5.n r1 = (oh5.n) r1
            java.lang.Object r1 = r1.getValue()
            y62.ns r1 = (y62.ns) r1
            long r6 = android.os.SystemClock.elapsedRealtime()
            r1.f431366a = r6
            oh5.n r12 = (oh5.n) r12
            java.lang.Object r12 = r12.getValue()
            y62.ns r12 = (y62.ns) r12
            int r1 = r12.f431367b
            int r1 = r1 + r2
            r12.f431367b = r1
        L9e:
            com.tencent.mm.plugin.finder.live.plugin.i r12 = r10.E3(r0)
            com.tencent.mm.plugin.finder.live.plugin.ai r12 = (com.tencent.mm.plugin.finder.live.plugin.ai) r12
            r0 = 8
            if (r12 == 0) goto Lab
            r12.K0(r0)
        Lab:
            com.tencent.mm.plugin.finder.live.plugin.i r12 = r10.E3(r5)
            com.tencent.mm.plugin.finder.live.plugin.bi r12 = (com.tencent.mm.plugin.finder.live.plugin.bi) r12
            if (r12 == 0) goto Lb6
            r12.K0(r0)
        Lb6:
            com.tencent.mm.plugin.finder.live.plugin.i r12 = r10.E3(r4)
            com.tencent.mm.plugin.finder.live.plugin.ei r12 = (com.tencent.mm.plugin.finder.live.plugin.ei) r12
            if (r12 == 0) goto Lc1
            r12.K0(r0)
        Lc1:
            java.lang.Class<y62.ze> r12 = y62.ze.class
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r10 = r10.controller(r12)
            y62.ze r10 = (y62.ze) r10
            if (r10 == 0) goto Ld4
            java.lang.Object r10 = r10.U3(r13)
            uh5.a r12 = uh5.a.f373049d
            if (r10 != r12) goto Ld4
            r11 = r10
        Ld4:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.ys.N3(y62.ys, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void O3(ys ysVar, String str, boolean z16) {
        Boolean boolValueOf;
        ze zeVar = (ze) ysVar.controller(ze.class);
        if (zeVar != null) {
            FinderLiveGameDataView finderLiveGameDataView = zeVar.f432338o;
            boolValueOf = Boolean.valueOf(finderLiveGameDataView != null ? finderLiveGameDataView.isShown() : false);
        } else {
            boolValueOf = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j(ysVar.f432278m, str + " set gameDynamicVisible to " + z16 + ",gameDataCardVisible:" + boolValueOf, null);
        if (z16) {
            if (kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE)) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                oh5.g gVar = ysVar.f432280o;
                if (jElapsedRealtime - ((ns) ((oh5.n) gVar).getValue()).f431366a < 5000) {
                    ((ns) ((oh5.n) gVar).getValue()).f431366a = SystemClock.elapsedRealtime();
                    ((ns) ((oh5.n) gVar).getValue()).f431367b++;
                }
            }
            ze zeVar2 = (ze) ysVar.controller(ze.class);
            if (zeVar2 != null) {
                zeVar2.Q3("gameDynamicVisible");
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        ld2.u.p(this, null, null, new rs(this, null), 3, null);
        ld2.u.p(this, null, null, new ts(this, null), 3, null);
        ld2.u.p(this, null, null, new vs(this, null), 3, null);
        ld2.u.p(this, null, null, new xs(this, null), 3, null);
    }
}
