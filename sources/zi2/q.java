package zi2;

import android.os.SystemClock;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import rg0.j1;
import wq4.ni2;
import wq4.tk2;
import wq4.uk2;

/* loaded from: classes2.dex */
public final class q extends n1 implements u0, l0, g {

    /* renamed from: g, reason: collision with root package name */
    public static int f445059g = 180000;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.o f445061e;

    /* renamed from: d, reason: collision with root package name */
    public long f445060d = SystemClock.uptimeMillis();

    /* renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f445062f = new AtomicBoolean(false);

    @Override // zi2.g
    public void B() {
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119276w7).getValue()).p()).intValue() == 0) {
            m2.s("PreloadGlobalInfoFetcher", "fetch return for disable", null);
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - this.f445060d;
        if (jUptimeMillis < f445059g) {
            m2.s("PreloadGlobalInfoFetcher", "fetch return for invalid interval:" + jUptimeMillis + " < " + f445059g, null);
            return;
        }
        AtomicBoolean atomicBoolean = this.f445062f;
        if (atomicBoolean.get()) {
            m2.s("PreloadGlobalInfoFetcher", "fetch return for isRequesting", null);
            return;
        }
        m2.j("PreloadGlobalInfoFetcher", "fetch start", null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        tk2 tk2Var = new tk2();
        i4 i4Var = i4.f235504a;
        tk2Var.set(1, i4Var.a(j61.n1.CTRL_INDEX));
        tk2Var.set(2, i4Var.m());
        lVar.f66574a = tk2Var;
        lVar.f66575b = new uk2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderrefreshpreloadinfo";
        lVar.f66577d = j61.n1.CTRL_INDEX;
        this.f445061e = lVar.a();
        j1.d().a(j61.n1.CTRL_INDEX, this);
        j1.d().g(this);
        atomicBoolean.set(true);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        return dispatch(sVar, this.f445061e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return j61.n1.CTRL_INDEX;
    }

    @Override // zi2.g
    public void l() {
        this.f445060d = SystemClock.uptimeMillis();
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        setHasCallbackToQueue(true);
        onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        this.f445062f.set(false);
        j1.d().s(j61.n1.CTRL_INDEX, this);
        if (i16 != 0 || i17 != 0) {
            m2.e("PreloadGlobalInfoFetcher", "onSceneEnd handle MMFinderFunc_FinderRefreshPreloadInfo error", null);
            return;
        }
        com.tencent.mm.modelbase.o oVar = this.f445061e;
        kotlin.jvm.internal.o.d(oVar);
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderRefreshPreloadInfoResponse");
        uk2 uk2Var = (uk2) fVar;
        if (uk2Var.getInteger(2) > 0) {
            f445059g = uk2Var.getInteger(2) * 1000;
        }
        m2.j("PreloadGlobalInfoFetcher", "onSceneEnd min_refresh_interval:" + uk2Var.getInteger(2), null);
        a.f445003a.b((ni2) uk2Var.getCustom(1), new LinkedList(), j61.n1.CTRL_INDEX);
    }
}
