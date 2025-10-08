package yv2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.game.ui.tab.GameTabBridgeUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class g extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ GameTabBridgeUI f440021a;

    public g(GameTabBridgeUI gameTabBridgeUI) {
        this.f440021a = gameTabBridgeUI;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        GameTabBridgeUI gameTabBridgeUI;
        if (intent == null || !"com.tencent.mm.game.ACTION_EXIT".equals(intent.getAction()) || (gameTabBridgeUI = this.f440021a) == null || gameTabBridgeUI.isFinishing()) {
            return;
        }
        m2.j("MicroMsg.GameTabBridgeUI", "GameTabBridgeUI exit!", null);
        gameTabBridgeUI.finish();
    }
}
