package z13;

import android.content.Intent;
import com.tencent.mm.plugin.luckymoney.hk.ui.LuckyMoneyHKBeforeDetailUI;
import com.tencent.mm.plugin.luckymoney.hk.ui.LuckyMoneyHKReceiveUI;
import com.tencent.mm.plugin.luckymoney.model.LuckyMoneyEmojiSwitch;
import com.tencent.mm.plugin.luckymoney.model.t4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import tw4.e1;
import wq4.nv2;

/* loaded from: classes10.dex */
public class f implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ LuckyMoneyHKReceiveUI f441043a;

    public f(LuckyMoneyHKReceiveUI luckyMoneyHKReceiveUI) {
        this.f441043a = luckyMoneyHKReceiveUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        LuckyMoneyHKReceiveUI luckyMoneyHKReceiveUI = this.f441043a;
        if (i16 == 0 && fVar.f66521b == 0) {
            nv2 nv2Var = (nv2) fVar.f66523d;
            if (nv2Var.f406042d == 0) {
                i13.g.b(luckyMoneyHKReceiveUI.f136486x, t4.e(nv2Var));
                m2.j("MicroMsg.LuckyMoneyHKReceiveUI", "go to before detail ui", null);
                Intent intent = new Intent();
                intent.setClass(luckyMoneyHKReceiveUI.getContext(), LuckyMoneyHKBeforeDetailUI.class);
                intent.putExtra("key_lucky_money_can_received", true);
                intent.putExtra("key_jump_from", 2);
                intent.putExtra("key_native_url", luckyMoneyHKReceiveUI.f136487y);
                intent.putExtra("key_sendid", luckyMoneyHKReceiveUI.f136486x);
                intent.putExtra("key_anim_slide", true);
                intent.putExtra("key_username", luckyMoneyHKReceiveUI.getIntent().getStringExtra("key_username"));
                intent.putExtra("key_way", luckyMoneyHKReceiveUI.f136488z);
                intent.putExtra("key_msgid", luckyMoneyHKReceiveUI.A);
                intent.putExtra("key_hk_scene", luckyMoneyHKReceiveUI.getIntent().getIntExtra("key_hk_scene", 0));
                LuckyMoneyEmojiSwitch luckyMoneyEmojiSwitch = new LuckyMoneyEmojiSwitch();
                luckyMoneyEmojiSwitch.f136491f = nv2Var.H;
                luckyMoneyEmojiSwitch.f136492g = nv2Var.I;
                intent.putExtra("key_emoji_switch", luckyMoneyEmojiSwitch);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(luckyMoneyHKReceiveUI, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKReceiveUI", "gotoBeforeDetailUI", "(Lcom/tencent/mm/protocal/protobuf/ForeignHbDetailResp;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                luckyMoneyHKReceiveUI.startActivity((Intent) arrayList.get(0));
                ie0.a.f(luckyMoneyHKReceiveUI, "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKReceiveUI", "gotoBeforeDetailUI", "(Lcom/tencent/mm/protocal/protobuf/ForeignHbDetailResp;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else {
                String str = LuckyMoneyHKReceiveUI.C;
                if (!x8.K0(nv2Var.f406043e)) {
                    str = nv2Var.f406043e;
                }
                e1.S(luckyMoneyHKReceiveUI.getContext(), str);
            }
        } else {
            String str2 = LuckyMoneyHKReceiveUI.C;
            if (!x8.K0(fVar.f66522c)) {
                str2 = fVar.f66522c;
            }
            e1.S(luckyMoneyHKReceiveUI.getContext(), str2);
        }
        luckyMoneyHKReceiveUI.finish();
        return null;
    }
}
