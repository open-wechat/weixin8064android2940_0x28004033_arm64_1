package zd2;

import java.util.List;
import wq4.py3;

/* loaded from: classes3.dex */
public final class a5 extends e {

    /* renamed from: o, reason: collision with root package name */
    public static int f443570o = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_COMMENT_INTERVAL_SPEED_INT_SYNC, 400);

    /* renamed from: f, reason: collision with root package name */
    public volatile py3 f443571f;

    /* renamed from: g, reason: collision with root package name */
    public di5.l f443572g;

    /* renamed from: h, reason: collision with root package name */
    public final List f443573h;

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f443574i;

    /* renamed from: m, reason: collision with root package name */
    public final u4 f443575m;

    /* renamed from: n, reason: collision with root package name */
    public kotlinx.coroutines.q2 f443576n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        py3 py3Var = new py3();
        py3Var.set(0, 100);
        py3Var.set(10, Integer.valueOf(rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_COMMENT_INTERVAL_INT_SYNC, 400)));
        py3Var.set(11, Integer.valueOf(rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_COMMENT_INTERVAL_COUNT_INT_SYNC, 1)));
        py3Var.set(12, Integer.valueOf(rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_COMMENT_INTERVAL_SPEED_INT_SYNC, 400)));
        this.f443571f = py3Var;
        this.f443573h = ph5.c0.i(1, 20002, 20032, 20034, 20035);
        com.tencent.mm.sdk.platformtools.q3 q3Var = new com.tencent.mm.sdk.platformtools.q3("MMFinder.LiveMsgSpeedControlSlice_HANDLER");
        q3Var.setLogging(false);
        this.f443574i = q3Var;
        this.f443575m = new u4();
    }

    public final void A3(di5.l onMsgInCacheTimeExpired) {
        kotlin.jvm.internal.o.g(onMsgInCacheTimeExpired, "onMsgInCacheTimeExpired");
        this.f443572g = onMsgInCacheTimeExpired;
    }

    public final void B3() {
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveMsgSpeedControlSlice", "[onMiniWindow]", null);
        kotlinx.coroutines.q2 q2Var = this.f443576n;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f443576n = null;
        this.f443574i.removeCallbacksAndMessages(null);
        this.f443572g = null;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveMsgSpeedControlSlice", "[onCleared]", null);
        kotlinx.coroutines.q2 q2Var = this.f443576n;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f443576n = null;
        this.f443574i.removeCallbacksAndMessages(null);
        ah0.v.K("MMFinder.LiveMsgSpeedControlSlice", true, new z4(this));
        this.f443572g = null;
    }
}
