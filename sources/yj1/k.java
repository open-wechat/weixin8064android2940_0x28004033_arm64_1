package yj1;

import com.tencent.mm.plugin.brandservice.conversation.ui.BizFansBlackListUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.r23;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BizFansBlackListUI f437218d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f437219e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(BizFansBlackListUI bizFansBlackListUI, com.tencent.mm.modelbase.n1 n1Var) {
        super(0);
        this.f437218d = bizFansBlackListUI;
        this.f437219e = n1Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.protobuf.f fVar = ((tj1.j) this.f437219e).f364965d.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.GetBlackListResp");
        LinkedList linkedList = ((r23) fVar).f408654d;
        int i16 = BizFansBlackListUI.f88512t;
        BizFansBlackListUI bizFansBlackListUI = this.f437218d;
        bizFansBlackListUI.getClass();
        StringBuilder sb6 = new StringBuilder("black contact ");
        sb6.append(linkedList != null ? Integer.valueOf(linkedList.size()) : null);
        m2.j("BizFans.BizFansBlackListUI", sb6.toString(), null);
        if (linkedList != null) {
            ArrayList arrayList = bizFansBlackListUI.f88516h;
            arrayList.addAll(linkedList);
            bizFansBlackListUI.M6();
            d dVar = bizFansBlackListUI.f88515g;
            dVar.getClass();
            ArrayList arrayList2 = dVar.f437184e;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            dVar.notifyDataSetChanged();
        } else {
            bizFansBlackListUI.M6();
        }
        return oh5.f0.f319900a;
    }
}
