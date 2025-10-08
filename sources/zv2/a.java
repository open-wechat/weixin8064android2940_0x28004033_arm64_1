package zv2;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.game.luggage.page.l;
import com.tencent.mm.plugin.game.luggage.page.x0;
import com.tencent.mm.plugin.game.ui.chat_tab.ChatRoomTabUI;
import com.tencent.mm.plugin.webview.luggage.y1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class a extends l {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:175:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0176  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a(zc.x r17, zc.o0 r18, android.os.Bundle r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zv2.a.<init>(zc.x, zc.o0, android.os.Bundle, java.lang.String):void");
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.l
    public void W(String str) throws JSONException {
        if (x8.K0(str)) {
            return;
        }
        super.W(str);
        x0 x0Var = (x0) ((ConcurrentHashMap) this.f131494c2).get(str);
        y1 y1Var = x0Var != null ? x0Var.f172155t : null;
        if (y1Var == null || !(y1Var instanceof f)) {
            return;
        }
        f fVar = (f) y1Var;
        if (o.b(str, fVar.f447643u1)) {
            fVar.f447641s1 = true;
            if (fVar.f447636l1 || !fVar.f447642t1) {
                return;
            }
            fVar.f447636l1 = true;
            fVar.o(false, str);
        }
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.l
    public void a0(String str, String str2, boolean z16) {
        if (x8.K0(str) || x8.K0(str2)) {
            return;
        }
        Map mTabPageMap = this.f131494c2;
        if (((ConcurrentHashMap) mTabPageMap).containsKey(str) || this.f131497f2 == null) {
            return;
        }
        m2.j("GameTabSettingWebPage", "insertTabHomeWeb, tabKey:%s, url:%s", str, str2);
        Bundle bundle = new Bundle();
        bundle.putAll(this.f443453n);
        bundle.putString("rawUrl", str2);
        a aVar = new a(this.f443408f, null, bundle, str);
        y1 y1Var = aVar.f172155t;
        if (y1Var != null) {
            y1Var.b();
        }
        aVar.O1 = this;
        aVar.P1 = z16;
        MMActivity mMActivity = this.f131502k2;
        if (mMActivity != null && mMActivity.isPaused() && z16) {
            aVar.R1 = true;
            m2.j("GameTabSettingWebPage", "mockFetchFcp, url:%s", str2);
        }
        c0(aVar, str);
        this.f131497f2.addView(aVar.f443450h, 0, new FrameLayout.LayoutParams(-1, -1));
        aVar.b(str2, bundle);
        o.f(mTabPageMap, "mTabPageMap");
        ((ConcurrentHashMap) mTabPageMap).put(str, aVar);
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.l
    public void b0() {
        Context context = this.f443406d;
        Intent intent = new Intent(context, (Class<?>) ChatRoomTabUI.class);
        intent.putExtra("game_need_bottom_tab", false);
        m2.j("GameTabSettingWebPage", "jumpToChat chatClassName = " + ChatRoomTabUI.class, null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/web/GameTabSettingWebPage", "jumpToChat", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/game/ui/web/GameTabSettingWebPage", "jumpToChat", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.x0, com.tencent.mm.plugin.webview.luggage.e0
    public View m() {
        Bundle bundle = this.f443453n;
        o.f(bundle, "getParams(...)");
        this.f172155t = new f(this, bundle);
        m2.j("GameTabSettingWebPage", "createActionBar GameWebSettingActionBar", null);
        y1 mActionBar = this.f172155t;
        o.f(mActionBar, "mActionBar");
        return mActionBar;
    }
}
