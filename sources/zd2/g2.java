package zd2;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import wq4.cs1;
import wq4.du0;
import wq4.ez5;
import wq4.hk1;
import wq4.ny2;
import wq4.sf1;
import wq4.zy2;

/* loaded from: classes3.dex */
public final class g2 extends e {

    /* renamed from: f */
    public final String f443787f;

    /* renamed from: g */
    public int f443788g;

    /* renamed from: h */
    public cs1 f443789h;

    /* renamed from: i */
    public int f443790i;

    /* renamed from: m */
    public qb2.p f443791m;

    /* renamed from: n */
    public boolean f443792n;

    /* renamed from: o */
    public boolean f443793o;

    /* renamed from: p */
    public FinderJumpInfo f443794p;

    /* renamed from: q */
    public boolean f443795q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f443787f = "LiveGamePostSlice@" + hashCode();
        this.f443789h = new cs1();
        this.f443791m = new qb2.p();
    }

    public final void A3(ny2 gameUserInfo) {
        kotlin.jvm.internal.o.g(gameUserInfo, "gameUserInfo");
        StringBuilder sb6 = new StringBuilder("[initFromGameUserInfo] = ");
        zy2 zy2Var = (zy2) gameUserInfo.getCustom(5);
        sb6.append(zy2Var != null ? ah0.b0.g(zy2Var) : null);
        String string = sb6.toString();
        String str = this.f443787f;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        zy2 zy2Var2 = (zy2) gameUserInfo.getCustom(5);
        if (zy2Var2 != null) {
            ((g2) business(g2.class)).f443788g = zy2Var2.getInteger(2);
            g2 g2Var = (g2) business(g2.class);
            cs1 cs1Var = new cs1();
            cs1Var.set(0, Integer.valueOf(zy2Var2.getInteger(3)));
            cs1Var.set(1, Integer.valueOf(zy2Var2.getInteger(4)));
            g2Var.f443789h = cs1Var;
            ((g2) business(g2.class)).f443790i = zy2Var2.getInteger(5);
            qb2.p pVar = ((g2) business(g2.class)).f443791m;
            sf1 sf1Var = (sf1) zy2Var2.getCustom(6);
            pVar.l(sf1Var != null ? sf1Var.getList(1) : null);
            ((g2) business(g2.class)).B3(zy2Var2.getInteger(8) != 1);
            com.tencent.mm.sdk.platformtools.m2.j(str, "[saveFuncSwitchFlag] flags = " + zy2Var2.getLong(9), null);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GAME_LIVE_FUNC_SWITCH_FLAG_LONG_SYNC, Long.valueOf(zy2Var2.getLong(9)));
            g2 g2Var2 = (g2) business(g2.class);
            ez5 ez5Var = (ez5) zy2Var2.getCustom(12);
            g2Var2.f443795q = ez5Var != null ? ez5Var.getBoolean(2) : false;
            com.tencent.mm.sdk.platformtools.m2.j(str, "[saveGameLiveGlobalFlag] flags = " + zy2Var2.getInteger(15), null);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GAME_LIVE_GLOBAL_FLAG_INT_SYNC, Integer.valueOf(zy2Var2.getInteger(15)));
            g2 g2Var3 = (g2) business(g2.class);
            du0 du0Var = (du0) zy2Var2.getCustom(10);
            g2Var3.f443793o = ah0.v.y(du0Var != null ? du0Var.getInteger(1) : 0, 16);
            ((v0) business(v0.class)).R5.setValue(Boolean.valueOf(zy2Var2.getBoolean(13)));
            ((v0) business(v0.class)).S5 = (hk1) zy2Var2.getCustom(14);
            ((v0) business(v0.class)).v6((FinderJumpInfo) zy2Var2.getCustom(20));
            ((g2) business(g2.class)).f443794p = (FinderJumpInfo) zy2Var2.getCustom(19);
            StringBuilder sb7 = new StringBuilder("gamelive creatorCenterEntrance:");
            FinderJumpInfo finderJumpInfo = (FinderJumpInfo) zy2Var2.getCustom(16);
            sb7.append(finderJumpInfo != null ? Integer.valueOf(finderJumpInfo.hashCode()) : null);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
            ((v0) business(v0.class)).M2 = (FinderJumpInfo) zy2Var2.getCustom(18);
            ((v0) business(v0.class)).N2 = zy2Var2.getBoolean(17);
            StringBuilder sb8 = new StringBuilder("canShow3d: ");
            sb8.append(((v0) business(v0.class)).N2);
            sb8.append(", data: ");
            sb8.append(((v0) business(v0.class)).M2 != null);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb8.toString(), null);
        }
    }

    public final void B3(boolean z16) {
        if (z16 != this.f443792n) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f443787f, "bindShop:from " + this.f443792n + " to " + z16 + '!', null);
            if (z16) {
                ((c6) business(c6.class)).S3(((v0) business(v0.class)).j4(), null);
            }
        }
        this.f443792n = z16;
    }

    public final void C3(FinderJumpInfo finderJumpInfo) {
        this.f443794p = finderJumpInfo;
    }

    public final void D3(boolean z16) {
        this.f443795q = z16;
    }

    public final void clear() {
        this.f443788g = 0;
        this.f443789h = new cs1();
        this.f443790i = 0;
        this.f443791m = new qb2.p();
        B3(false);
        this.f443793o = false;
        this.f443794p = null;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        clear();
    }
}
