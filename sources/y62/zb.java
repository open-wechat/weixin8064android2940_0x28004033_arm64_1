package y62;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes.dex */
public final class zb extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public final String f432326m;

    /* renamed from: n, reason: collision with root package name */
    public Integer f432327n;

    /* renamed from: o, reason: collision with root package name */
    public Boolean f432328o;

    /* renamed from: p, reason: collision with root package name */
    public Boolean f432329p;

    /* renamed from: q, reason: collision with root package name */
    public Boolean f432330q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f432326m = "Micro.LiveCheckRoleAndPrivacyController";
    }

    public final boolean N3() {
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        return (rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_USER_INFO_FINDER_SETTING_LONG_SYNC, 0L) & 32) != 0;
    }

    public final boolean O3() {
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        return (rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_USER_INFO_FINDER_SETTING_LONG_SYNC, 0L) & 16) != 0;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onFloatMode() {
        super.onFloatMode();
        this.f432327n = Integer.valueOf(((zd2.v0) business(zd2.v0.class)).x4().getInteger(2));
        this.f432328o = Boolean.valueOf(O3());
        this.f432329p = Boolean.valueOf(N3());
        this.f432330q = Boolean.valueOf((O3() || N3()) ? false : true);
        com.tencent.mm.sdk.platformtools.m2.j(this.f432326m, "save on Float: roleTypeOnFloatMode=" + this.f432327n + ", chooseInvisibleVip=" + this.f432328o + ", chooseHideIdentity=" + this.f432329p + ", chooseNormal=" + this.f432330q, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        this.f432327n = null;
        this.f432328o = null;
        this.f432329p = null;
        this.f432330q = null;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onNormalMode() {
        super.onNormalMode();
        Integer num = ((zd2.v0) business(zd2.v0.class)).N3;
        String str = this.f432326m;
        if (num != null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "special live room, do nothing", null);
            return;
        }
        Integer num2 = this.f432327n;
        Boolean bool = this.f432328o;
        Boolean bool2 = this.f432329p;
        Boolean bool3 = this.f432330q;
        if (num2 != null && bool != null && bool2 != null && bool3 != null) {
            boolean zBooleanValue = bool3.booleanValue();
            boolean zBooleanValue2 = bool2.booleanValue();
            boolean zBooleanValue3 = bool.booleanValue();
            int iIntValue = num2.intValue();
            k12.b bVar = k12.b.f285577e;
            boolean z16 = iIntValue != bVar.u1().getInteger(4);
            boolean z17 = (zBooleanValue == (!O3() && !N3()) && zBooleanValue3 == O3() && zBooleanValue2 == N3()) ? false : true;
            if (z16 || z17) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "[checkRestartLive] reJoinLive!!!", null);
                StringBuilder sb6 = new StringBuilder("role:");
                sb6.append(iIntValue);
                sb6.append('-');
                sb6.append(bVar.u1().getInteger(4));
                sb6.append(", ifNormal:");
                sb6.append(zBooleanValue);
                sb6.append('-');
                sb6.append((O3() || N3()) ? false : true);
                sb6.append(", ifInvisible:");
                sb6.append(zBooleanValue3);
                sb6.append('-');
                sb6.append(O3());
                sb6.append(", ifHideId:");
                sb6.append(zBooleanValue2);
                sb6.append('-');
                sb6.append(N3());
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
                long j16 = ((zd2.x0) business(zd2.x0.class)).f444317q.getLong(0);
                dl.ka kaVar = feedUpdateEvent.f51600g;
                kaVar.f213389a = j16;
                kaVar.f213390b = 14;
                kaVar.f213401m = z16;
                feedUpdateEvent.e();
                if (md2.j4.f304079a.E()) {
                    ah0.v.T(1000L, new yb(this));
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(str, "[checkRestartLive] do nothing", null);
            }
        }
        this.f432327n = null;
        this.f432328o = null;
        this.f432329p = null;
        this.f432330q = null;
    }
}
