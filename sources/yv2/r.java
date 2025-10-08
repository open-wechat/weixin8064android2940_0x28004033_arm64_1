package yv2;

import android.content.Context;
import bu2.y;
import com.tencent.mm.app.x;
import com.tencent.mm.plugin.game.autogen.chatroom.HalfScreen;
import com.tencent.mm.plugin.game.autogen.chatroom.WeappJumpInfo;
import com.tencent.mm.plugin.game.model.r0;
import com.tencent.mm.plugin.game.ui.tab.RichGameTabWidget$OpenUrlData;
import com.tencent.mm.sdk.platformtools.a3;
import java.lang.ref.WeakReference;
import vv2.c6;
import vv2.f3;
import vv2.p3;

/* loaded from: classes6.dex */
public class r implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        RichGameTabWidget$OpenUrlData richGameTabWidget$OpenUrlData = (RichGameTabWidget$OpenUrlData) obj;
        WeakReference weakReferenceJ = x.INSTANCE.j();
        Context context = weakReferenceJ != null ? (Context) weakReferenceJ.get() : null;
        if (context == null) {
            context = a3.f181960a;
        }
        p3 p3Var = richGameTabWidget$OpenUrlData.f133321d;
        boolean z16 = aw2.f.f10092a;
        r0 r0Var = new r0();
        String str = p3Var.f386676e;
        r0Var.jump_url = str;
        r0Var.f131993e = str;
        int i16 = p3Var.f386675d;
        r0Var.f131992d = i16;
        r0Var.jump_type = i16;
        HalfScreen halfScreen = new HalfScreen();
        f3 f3Var = p3Var.f386678g;
        if (f3Var != null) {
            halfScreen.type = f3Var.f386389d;
            halfScreen.screen_height_dp = f3Var.f386390e;
            halfScreen.screen_height_percent = f3Var.f386391f;
        }
        r0Var.half_screen = halfScreen;
        WeappJumpInfo weappJumpInfo = new WeappJumpInfo();
        c6 c6Var = p3Var.f386677f;
        if (c6Var != null) {
            weappJumpInfo.appid = c6Var.f386320d;
            weappJumpInfo.path = c6Var.f386321e;
        }
        r0Var.weapp_jump_info = weappJumpInfo;
        y.h(context, r0Var);
    }
}
