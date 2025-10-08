package z13;

import com.tencent.mm.plugin.luckymoney.hk.ui.LuckyMoneyHKBeforeDetailUI;
import com.tencent.mm.plugin.luckymoney.model.LuckyMoneyEmojiSwitch;
import com.tencent.mm.plugin.luckymoney.model.t4;
import com.tencent.mm.plugin.luckymoney.model.z0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.e1;
import wq4.nv2;

/* loaded from: classes10.dex */
public class d implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f441040a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyHKBeforeDetailUI f441041b;

    public d(LuckyMoneyHKBeforeDetailUI luckyMoneyHKBeforeDetailUI, String str) {
        this.f441041b = luckyMoneyHKBeforeDetailUI;
        this.f441040a = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar == null) {
            return null;
        }
        m2.j("MicroMsg.LuckyMoneyHKBeforeDetailUI", "do query detail: errtype: %s, errcode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        int i16 = fVar.f66520a;
        LuckyMoneyHKBeforeDetailUI luckyMoneyHKBeforeDetailUI = this.f441041b;
        if (i16 != 0 || fVar.f66521b != 0) {
            String str = LuckyMoneyHKBeforeDetailUI.f136469n;
            if (!x8.K0(fVar.f66522c)) {
                str = fVar.f66522c;
            }
            e1.S(luckyMoneyHKBeforeDetailUI.getContext(), str);
            luckyMoneyHKBeforeDetailUI.finish();
            return null;
        }
        nv2 nv2Var = (nv2) fVar.f66523d;
        m2.j("MicroMsg.LuckyMoneyHKBeforeDetailUI", "do query detail: retcode: %s, retmsg: %s", Integer.valueOf(nv2Var.f406042d), nv2Var.f406043e);
        if (nv2Var.f406042d != 0) {
            String str2 = LuckyMoneyHKBeforeDetailUI.f136469n;
            if (!x8.K0(nv2Var.f406043e)) {
                str2 = nv2Var.f406043e;
            }
            e1.S(luckyMoneyHKBeforeDetailUI.getContext(), str2);
            luckyMoneyHKBeforeDetailUI.finish();
            return null;
        }
        z0 z0VarE = t4.e(nv2Var);
        LuckyMoneyEmojiSwitch luckyMoneyEmojiSwitch = new LuckyMoneyEmojiSwitch();
        luckyMoneyEmojiSwitch.f136492g = nv2Var.I;
        luckyMoneyEmojiSwitch.f136491f = nv2Var.H;
        luckyMoneyHKBeforeDetailUI.getIntent().putExtra("key_emoji_switch", luckyMoneyEmojiSwitch);
        i13.g.b(this.f441040a, z0VarE);
        String str3 = LuckyMoneyHKBeforeDetailUI.f136469n;
        luckyMoneyHKBeforeDetailUI.M6(false);
        return null;
    }
}
