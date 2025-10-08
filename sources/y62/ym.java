package y62;

import android.view.ViewGroup;
import com.tencent.mm.autogen.mmdata.rpt.LiveRoomPlayStatusStruct;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes13.dex */
public final class ym extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public xh0.w f432263m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f432264n;

    /* renamed from: o, reason: collision with root package name */
    public int f432265o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ym(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        if (this.f432264n) {
            return;
        }
        ld2.u.p(this, null, null, new xm(this, null), 3, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        String str;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        if (!this.f432264n) {
            if (this.f432265o == 0 && this.f432263m != null) {
                this.f432265o = 1;
            }
            LiveRoomPlayStatusStruct liveRoomPlayStatusStruct = new LiveRoomPlayStatusStruct();
            int i16 = this.f432265o;
            xh0.w wVar = this.f432263m;
            if (wVar == null || (str = ((xh0.t) wVar).f423681m) == null) {
                str = "";
            }
            long j16 = wVar != null ? ((xh0.t) wVar).j() : 0L;
            String strValueOf = String.valueOf(((zd2.x0) business(zd2.x0.class)).f444317q.getLong(0));
            b32.s1 s1VarB = b32.h.f11556a.b(((zd2.v0) business(zd2.v0.class)).f444185n);
            String strG0 = s1VarB != null ? s1VarB.G0() : null;
            if (strG0 == null) {
                strG0 = "";
            }
            zm.a(liveRoomPlayStatusStruct, 1L, i16, str, j16, strValueOf, strG0);
            this.f432264n = true;
        }
        this.f432263m = null;
    }
}
