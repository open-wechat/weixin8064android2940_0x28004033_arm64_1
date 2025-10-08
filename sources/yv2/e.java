package yv2;

import android.content.Intent;
import com.tencent.mm.plugin.game.ui.tab.GameTabBridgeUI;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes6.dex */
public class e implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ long f440017d;

    /* renamed from: e */
    public final /* synthetic */ Intent f440018e;

    /* renamed from: f */
    public final /* synthetic */ GameTabBridgeUI f440019f;

    public e(GameTabBridgeUI gameTabBridgeUI, long j16, Intent intent) {
        this.f440019f = gameTabBridgeUI;
        this.f440017d = j16;
        this.f440018e = intent;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        x3.h(new d(this));
    }
}
