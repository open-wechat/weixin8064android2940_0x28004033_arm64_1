package yg4;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.app.x;
import com.tencent.mm.autogen.events.WalletLockProtectEvent;
import com.tencent.mm.plugin.walletlock.model.n;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f436636d;

    public h(g gVar, Intent intent) {
        this.f436636d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = this.f436636d;
        if (intent.getIntExtra("retCode", -1) != 1) {
            n.INSTANCE.h();
            WalletLockProtectEvent walletLockProtectEvent = new WalletLockProtectEvent();
            walletLockProtectEvent.f52301g.f213567a = 5;
            walletLockProtectEvent.e();
            return;
        }
        Intent intent2 = (Intent) intent.getParcelableExtra("page_intent");
        if (intent2 == null) {
            n.INSTANCE.h();
            WalletLockProtectEvent walletLockProtectEvent2 = new WalletLockProtectEvent();
            walletLockProtectEvent2.f52301g.f213567a = 5;
            walletLockProtectEvent2.e();
            return;
        }
        n nVar = n.INSTANCE;
        nVar.j(true);
        nVar.k(true);
        Context contextN = x.INSTANCE.n();
        if (contextN != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(contextN, arrayList.toArray(), "com/tencent/mm/plugin/walletlock/gesture/model/GestureImpl$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            contextN.startActivity((Intent) arrayList.get(0));
            ie0.a.f(contextN, "com/tencent/mm/plugin/walletlock/gesture/model/GestureImpl$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
