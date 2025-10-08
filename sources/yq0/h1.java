package yq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautyView;
import java.util.List;

/* loaded from: classes6.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BeautyView f438525d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f438526e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(BeautyView beautyView, u uVar) {
        super(2);
        this.f438525d = beautyView;
        this.f438526e = uVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        x beautyItem = (x) obj2;
        kotlin.jvm.internal.o.g(beautyItem, "beautyItem");
        boolean z16 = beautyItem instanceof w;
        u uVar = this.f438526e;
        BeautyView beautyView = this.f438525d;
        if (z16) {
            beautyView.f65497o = null;
            beautyView.f65498p = -1;
            uVar.x();
            beautyView.getSeekBar().setVisibility(4);
            if (!kotlin.jvm.internal.o.b(beautyView.f65494i, beautyItem)) {
                List list = uVar.f438634d;
                int i16 = 0;
                for (Object obj3 : list) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    x xVar = (x) obj3;
                    if ((xVar instanceof w) && xVar.f438660a) {
                        xVar.f438660a = false;
                        uVar.notifyItemChanged(i16);
                    }
                    i16 = i17;
                }
                w wVar = (w) beautyItem;
                beautyView.f65494i = wVar;
                beautyView.f65495m = iIntValue;
                if (wVar.f438655f) {
                    ((x) list.get(iIntValue)).f438660a = true;
                    uVar.notifyItemChanged(iIntValue);
                } else {
                    Object obj4 = list.get(iIntValue);
                    w wVar2 = obj4 instanceof w ? (w) obj4 : null;
                    if (wVar2 != null) {
                        wVar2.f438660a = true;
                        wVar2.f438654e = true;
                    }
                    uVar.notifyItemChanged(iIntValue);
                }
                g1 g1Var = new g1(beautyItem, uVar, iIntValue);
                w wVar3 = beautyView.f65494i;
                if (wVar3 != null) {
                    beautyView.f65500r.invoke(wVar3, new j1(beautyView, wVar3, g1Var));
                }
            }
        } else if ((beautyItem instanceof v) && !kotlin.jvm.internal.o.b(beautyView.f65497o, beautyItem)) {
            uVar.x();
            v vVar = (v) beautyItem;
            beautyView.f65497o = vVar;
            beautyView.f65498p = iIntValue;
            ((x) uVar.f438634d.get(iIntValue)).f438660a = true;
            uVar.notifyItemChanged(iIntValue);
            beautyView.getSeekBar().setProgress(fi5.d.b(vVar.f438645e * 100));
            beautyView.getSeekBar().setVisibility(0);
        }
        or0.f.b(beautyView.getRecyclerView(), iIntValue, false, 2, null);
        int i18 = uVar.f438636f;
        uVar.f438636f = iIntValue;
        if (i18 >= 0 && i18 < uVar.f438634d.size()) {
            uVar.notifyItemChanged(i18);
        }
        uVar.notifyItemChanged(uVar.f438636f);
        return oh5.f0.f319900a;
    }
}
