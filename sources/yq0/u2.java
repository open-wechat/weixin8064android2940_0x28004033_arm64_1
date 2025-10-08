package yq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.FilterView;

/* loaded from: classes6.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FilterView f438640d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g2 f438641e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(FilterView filterView, g2 g2Var) {
        super(2);
        this.f438640d = filterView;
        this.f438641e = g2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        i2 itemData = (i2) obj2;
        kotlin.jvm.internal.o.g(itemData, "itemData");
        FilterView filterView = this.f438640d;
        if (!kotlin.jvm.internal.o.b(itemData, filterView.f65516g)) {
            g2 g2Var = this.f438641e;
            int i16 = 0;
            for (Object obj3 : g2Var.f438519d) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                i2 i2Var = (i2) obj3;
                if (i2Var.f438536d) {
                    i2Var.f438536d = false;
                    g2Var.notifyItemChanged(i16);
                }
                i16 = i17;
            }
            filterView.f65516g = itemData;
            if (itemData.a()) {
                filterView.getSeekBar().setVisibility(4);
            } else {
                filterView.getSeekBar().setVisibility(0);
                itemData.f438537e = 0.6f;
                filterView.getSeekBar().setProgress(fi5.d.b(itemData.f438537e * 100));
            }
            kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new v2(filterView, null), 2, null);
            ((i2) g2Var.f438519d.get(iIntValue)).f438536d = true;
            g2Var.notifyItemChanged(iIntValue);
        }
        return oh5.f0.f319900a;
    }
}
