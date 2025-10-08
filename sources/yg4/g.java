package yg4;

import android.app.Activity;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.autogen.events.WalletLockProtectEvent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.walletlock.gesture.ui.GestureGuardLogicUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.m10;
import java.util.ArrayList;
import java.util.Collections;
import mq4.p;
import rd5.t0;

/* loaded from: classes10.dex */
public class g extends com.tencent.mm.plugin.walletlock.model.a {
    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public boolean b() {
        return j.f();
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public boolean c(Activity activity, tg4.f fVar) {
        if (fVar != null && !((com.tencent.mm.plugin.walletlock.model.i) fVar).a(activity)) {
            return false;
        }
        WalletLockProtectEvent walletLockProtectEvent = new WalletLockProtectEvent();
        m10 m10Var = walletLockProtectEvent.f52301g;
        m10Var.f213567a = 0;
        m10Var.f213568b = activity;
        walletLockProtectEvent.e();
        if (((Integer) walletLockProtectEvent.f52302h.f213642a).intValue() != 17) {
            return false;
        }
        if (((sg4.i) ((tg4.k) n0.c(tg4.k.class))).da()) {
            ((p) n0.c(p.class)).startPatternLockUseCase(activity.getIntent(), true, new mq4.i() { // from class: yg4.g$$a
                @Override // mq4.i
                public final void onKindaBusinessCallback(Intent intent) {
                    g gVar = this.f436635a;
                    gVar.getClass();
                    ((t0) t0.f344539d).B(new h(gVar, intent));
                }
            });
            if (!((p) n0.c(p.class)).isKindaActivity(activity)) {
                activity.finish();
            }
        } else {
            Intent intent = new Intent(activity, (Class<?>) GestureGuardLogicUI.class);
            intent.addFlags(131072);
            intent.putExtra("action", "action.verify_pattern");
            intent.putExtra("next_action", "next_action.goto_protected_page");
            intent.putExtra("page_intent", activity.getIntent());
            intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, m(activity));
            intent.setPackage(a3.f181961b);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/walletlock/gesture/model/GestureImpl", "protectMeOnCreate", "(Landroid/app/Activity;Lcom/tencent/mm/plugin/walletlock/api/IWalletLock$GuardFilter;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/walletlock/gesture/model/GestureImpl", "protectMeOnCreate", "(Landroid/app/Activity;Lcom/tencent/mm/plugin/walletlock/api/IWalletLock$GuardFilter;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.finish();
        }
        g0.INSTANCE.c(12097, 8, 0, Long.valueOf(System.currentTimeMillis()));
        return true;
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public void d(Activity activity, int i16) {
        if (f.a()) {
            Intent intent = new Intent(activity, (Class<?>) GestureGuardLogicUI.class);
            intent.addFlags(131072);
            intent.putExtra("action", "action.verify_pattern");
            intent.putExtra("next_action", "next_action.switch_off_pattern");
            intent.setPackage(a3.f181961b);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/walletlock/gesture/model/GestureImpl", "enterCloseWalletLockProcess", "(Landroid/app/Activity;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/walletlock/gesture/model/GestureImpl", "enterCloseWalletLockProcess", "(Landroid/app/Activity;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public void e(Activity activity, int i16, int i17) {
        if (i16 != 1) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("action", "action.verify_paypwd");
        intent.putExtra("next_action", "next_action.switch_on_pattern");
        intent.putExtra("key_wallet_lock_type", 1);
        oq4.l.n(activity, "wallet", ".pwd.ui.WalletLockCheckPwdUI", intent, i17);
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public boolean f() {
        return f.a();
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public void g(Activity activity) {
        if (f.a()) {
            Intent intent = new Intent(activity, (Class<?>) GestureGuardLogicUI.class);
            intent.addFlags(131072);
            intent.putExtra("action", "action.verify_pattern");
            intent.putExtra("next_action", "next_action.modify_pattern");
            intent.setPackage(a3.f181961b);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/walletlock/gesture/model/GestureImpl", "enterModifyWalletLockProcess", "(Landroid/app/Activity;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/walletlock/gesture/model/GestureImpl", "enterModifyWalletLockProcess", "(Landroid/app/Activity;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public void h(Activity activity, tg4.f fVar, tg4.e eVar) {
        WalletLockProtectEvent walletLockProtectEvent = new WalletLockProtectEvent();
        m10 m10Var = walletLockProtectEvent.f52301g;
        m10Var.f213567a = 1;
        m10Var.f213568b = activity;
        walletLockProtectEvent.e();
        int iIntValue = ((Integer) walletLockProtectEvent.f52302h.f213642a).intValue();
        if (iIntValue != 17) {
            if (iIntValue == 18 && eVar != null) {
                eVar.a();
                return;
            }
            return;
        }
        if (fVar == null || ((com.tencent.mm.plugin.walletlock.model.i) fVar).a(activity)) {
            if (eVar != null) {
                eVar.b();
            }
            Intent intent = new Intent(activity, (Class<?>) GestureGuardLogicUI.class);
            intent.addFlags(131072);
            intent.putExtra("action", "action.verify_pattern");
            intent.putExtra("next_action", "next_action.goto_protected_page");
            intent.putExtra("page_intent", activity.getIntent());
            intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, m(activity));
            intent.setPackage(a3.f181961b);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/walletlock/gesture/model/GestureImpl", "protectMeOnResume", "(Landroid/app/Activity;Lcom/tencent/mm/plugin/walletlock/api/IWalletLock$GuardFilter;Lcom/tencent/mm/plugin/walletlock/api/IWalletLock$GestureGuardCallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/walletlock/gesture/model/GestureImpl", "protectMeOnResume", "(Landroid/app/Activity;Lcom/tencent/mm/plugin/walletlock/api/IWalletLock$GuardFilter;Lcom/tencent/mm/plugin/walletlock/api/IWalletLock$GestureGuardCallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public void i(Activity activity, int i16) {
        if (i16 != 1) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("action", "action.verify_paypwd");
        intent.putExtra("next_action", "next_action.switch_on_pattern");
        intent.putExtra("key_wallet_lock_type", 1);
        oq4.l.j(activity, "wallet", ".pwd.ui.WalletLockCheckPwdUI", intent, null);
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public void init() {
        m2.e("MicroMsg.GestureImpl", "gestureimpl init", null);
        f.b(true);
        com.tencent.mm.plugin.walletlock.model.l.instance.m(1);
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public tg4.f j() {
        if (com.tencent.mm.plugin.walletlock.model.i.f171332a == null) {
            com.tencent.mm.plugin.walletlock.model.i.f171332a = new com.tencent.mm.plugin.walletlock.model.i();
        }
        return com.tencent.mm.plugin.walletlock.model.i.f171332a;
    }
}
