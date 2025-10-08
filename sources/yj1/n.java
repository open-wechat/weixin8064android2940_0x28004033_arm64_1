package yj1;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.conversation.ui.BizFansBlackListUI;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.ArrayList;
import wq4.zp3;

/* loaded from: classes3.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BizFansBlackListUI f437228d;

    /* renamed from: e */
    public final /* synthetic */ zp3 f437229e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(BizFansBlackListUI bizFansBlackListUI, zp3 zp3Var) {
        super(0);
        this.f437228d = bizFansBlackListUI;
        this.f437229e = zp3Var;
    }

    @Override // di5.a
    public Object invoke() {
        BizFansBlackListUI bizFansBlackListUI = this.f437228d;
        bizFansBlackListUI.f88516h.remove(this.f437229e);
        ArrayList infoList = bizFansBlackListUI.f88516h;
        bizFansBlackListUI.M6();
        d dVar = bizFansBlackListUI.f88515g;
        dVar.getClass();
        kotlin.jvm.internal.o.g(infoList, "infoList");
        ArrayList arrayList = dVar.f437184e;
        arrayList.clear();
        arrayList.addAll(infoList);
        dVar.notifyDataSetChanged();
        AppCompatActivity context = bizFansBlackListUI.getContext();
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198353c = bizFansBlackListUI.getContext().getText(R.string.n3x);
        b4Var.b(R.raw.check_mark_regular);
        b4Var.c();
        return oh5.f0.f319900a;
    }
}
