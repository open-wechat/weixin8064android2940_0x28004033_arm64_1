package yj1;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.brandservice.conversation.ui.BizFansBlackListUI;
import com.tencent.mm.view.TouchableLayout;
import wq4.zp3;

/* loaded from: classes3.dex */
public final class h extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ BizFansBlackListUI f437206d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(BizFansBlackListUI bizFansBlackListUI) {
        super(2);
        this.f437206d = bizFansBlackListUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        View view = (View) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(view, "view");
        BizFansBlackListUI bizFansBlackListUI = this.f437206d;
        Object obj3 = bizFansBlackListUI.f88515g.f437184e.get(iIntValue);
        kotlin.jvm.internal.o.f(obj3, "get(...)");
        zp3 zp3Var = (zp3) obj3;
        o55.r rVar = bizFansBlackListUI.f88518m;
        if (rVar == null) {
            kotlin.jvm.internal.o.o("popupMenu");
            throw null;
        }
        rVar.a();
        o55.r rVar2 = bizFansBlackListUI.f88518m;
        if (rVar2 != null) {
            rVar2.h(view, new m(bizFansBlackListUI), new q(zp3Var, bizFansBlackListUI), TouchableLayout.f200170d, TouchableLayout.f200171e);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("popupMenu");
        throw null;
    }
}
