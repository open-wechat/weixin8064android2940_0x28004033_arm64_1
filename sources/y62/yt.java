package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class yt extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f432281m;

    /* renamed from: n, reason: collision with root package name */
    public int f432282n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f432281m = oh5.h.a(xt.f432193d);
        this.f432282n = -1;
    }

    public final boolean N3() {
        return ((Boolean) ((oh5.n) this.f432281m).getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0204  */
    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onFloatMode() {
        /*
            Method dump skipped, instructions count: 594
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.yt.onFloatMode():void");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStartFromWindow() {
        sh0.u uVar;
        super.onLiveStartFromWindow();
        com.tencent.mm.sdk.platformtools.m2.j("LiveVisitorLowBitrateController", "onLiveStartFromWindow: enableMiniWindowLowBitrate=" + N3() + ", qualityCfgBeforeMiniWindow=" + this.f432282n, null);
        if (!N3() || this.f432282n <= -1) {
            return;
        }
        ei0.v0 v0VarD3 = D3();
        ni0.s sVar = v0VarD3 instanceof ni0.s ? (ni0.s) v0VarD3 : null;
        Boolean boolValueOf = (sVar == null || (uVar = sVar.G1) == null) ? null : Boolean.valueOf(sh0.u.k(uVar, this.f432282n, null, false, ((h62.z) business(h62.z.class)).C3(), 6, null));
        this.f432282n = -1;
        com.tencent.mm.sdk.platformtools.m2.j("LiveVisitorLowBitrateController", "onLiveStartFromWindow: switch back quality, switchSuccess=" + boolValueOf, null);
    }
}
