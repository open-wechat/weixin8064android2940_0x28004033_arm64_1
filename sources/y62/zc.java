package y62;

import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.thumbplayer.core.common.TPPixelFormat;
import wq4.kg1;
import wq4.th1;

/* loaded from: classes3.dex */
public final class zc implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ xd f432331d;

    /* renamed from: e */
    public final /* synthetic */ LiveRoomControllerStore f432332e;

    /* renamed from: f */
    public final /* synthetic */ yd2.c f432333f;

    /* renamed from: g */
    public final /* synthetic */ Context f432334g;

    public zc(xd xdVar, LiveRoomControllerStore liveRoomControllerStore, yd2.c cVar, Context context) {
        this.f432331d = xdVar;
        this.f432332e = liveRoomControllerStore;
        this.f432333f = cVar;
        this.f432334g = context;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        String string;
        int itemId = menuItem.getItemId();
        LiveRoomControllerStore liveRoomControllerStore = this.f432332e;
        Context context = this.f432334g;
        xd xdVar = this.f432331d;
        yd2.c cVar = this.f432333f;
        switch (itemId) {
            case 154:
                kg1 kg1Var = (kg1) ((zd2.e0) xdVar.business(zd2.e0.class)).f443734m.getValue();
                if (kg1Var == null || (string = kg1Var.getString(1)) == null) {
                    string = "";
                }
                ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
                boolean z16 = (com.tencent.mm.sdk.platformtools.x8.K0(string) || !com.tencent.mm.storage.d3.E4(string) || nt0.s1.x(string, false)) ? false : true;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveBoxUtil", "isNotInChatRoom " + string + ", " + z16, null);
                if (!z16) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("PARAM_IS_ENTERING_COMMENT", true);
                    th1 th1Var = (th1) cVar.f434884e.getCustom(13);
                    bundle.putByteArray("PARAM_ENTER_COMMENT_AT_NAME", th1Var != null ? th1Var.toByteArray() : null);
                    bundle.putLong("PARAM_ENTER_COMMENT_REPLY_MSG_SEQ", cVar.e());
                    bundle.putBoolean("PARAM_ENTER_COMMENT_HIDE_AT_ENTRANCE", true);
                    xdVar.L3(aj0.b.X, bundle);
                    break;
                } else {
                    tw4.u7.makeText(context, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.cyc), 0).show();
                    break;
                }
                break;
            case 155:
                Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("clipboard");
                kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService).setText(cVar.j());
                break;
            case 156:
                o62.u uVar = o62.u.f316865a;
                kotlin.jvm.internal.o.f(context, "$context");
                uVar.b(context, liveRoomControllerStore.getLiveRoomData(), cVar);
                break;
            default:
                switch (itemId) {
                    case 165:
                        o62.u.f316865a.h(xdVar.f432146m, liveRoomControllerStore.getLiveRoomData(), cVar);
                        break;
                    case 166:
                        o62.u.f316865a.d(xdVar.f432146m, liveRoomControllerStore.getLiveRoomData(), cVar);
                        break;
                    case TPPixelFormat.TP_PIX_FMT_MEDIACODEC /* 167 */:
                        o62.u uVar2 = o62.u.f316865a;
                        kotlin.jvm.internal.o.f(context, "$context");
                        uVar2.g(context, cVar.c());
                        break;
                }
        }
        com.tencent.mm.plugin.finder.view.nb.f124668a.a();
    }
}
