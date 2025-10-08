package yj1;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.conversation.ui.BizFansBlackListUI;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;

/* loaded from: classes3.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BizFansBlackListUI f437232d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(BizFansBlackListUI bizFansBlackListUI) {
        super(0);
        this.f437232d = bizFansBlackListUI;
    }

    @Override // di5.a
    public Object invoke() {
        BizFansBlackListUI bizFansBlackListUI = this.f437232d;
        AppCompatActivity context = bizFansBlackListUI.getContext();
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198353c = bizFansBlackListUI.getContext().getText(R.string.n3w);
        b4Var.b(R.raw.icons_filled_info);
        b4Var.c();
        return oh5.f0.f319900a;
    }
}
