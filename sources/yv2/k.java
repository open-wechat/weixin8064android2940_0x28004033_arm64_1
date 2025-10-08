package yv2;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.game.ui.tab.GameTabWebUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class k extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ GameTabWebUI f440025a;

    public k(GameTabWebUI gameTabWebUI) {
        this.f440025a = gameTabWebUI;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        GameTabWebUI gameTabWebUI;
        Activity activity;
        if (intent == null || !"com.tencent.mm.game.ACTION_EXIT".equals(intent.getAction()) || (activity = (gameTabWebUI = this.f440025a).J3) == null || activity.isFinishing()) {
            return;
        }
        m2.j("MicroMsg.GameTabWebUI", "%s exit!", gameTabWebUI.J3.getClass().getSimpleName());
        gameTabWebUI.J3.finish();
    }
}
