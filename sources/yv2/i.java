package yv2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.game.ui.tab.GameTabHomeUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class i extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ GameTabHomeUI f440023a;

    public i(GameTabHomeUI gameTabHomeUI) {
        this.f440023a = gameTabHomeUI;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        GameTabHomeUI gameTabHomeUI;
        if (intent == null || !"com.tencent.mm.game.ACTION_EXIT".equals(intent.getAction()) || (gameTabHomeUI = this.f440023a) == null || gameTabHomeUI.isFinishing()) {
            return;
        }
        m2.j("MicroMsg.GameTabHomeUI", "GameTabHomeUI exit!", null);
        gameTabHomeUI.finish();
    }
}
