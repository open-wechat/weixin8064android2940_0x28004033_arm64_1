package yq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.MakeupView;
import java.util.List;

/* loaded from: classes6.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ MakeupView f438560d;

    /* renamed from: e */
    public final /* synthetic */ a3 f438561e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(MakeupView makeupView, a3 a3Var) {
        super(2);
        this.f438560d = makeupView;
        this.f438561e = a3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        b3 itemData = (b3) obj2;
        kotlin.jvm.internal.o.g(itemData, "itemData");
        MakeupView makeupView = this.f438560d;
        if (!kotlin.jvm.internal.o.b(itemData, makeupView.f65524f)) {
            a3 a3Var = this.f438561e;
            int i16 = 0;
            for (Object obj3 : a3Var.f438467d) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                b3 b3Var = (b3) obj3;
                if (b3Var.f438479d) {
                    b3Var.f438479d = false;
                    a3Var.notifyItemChanged(i16);
                }
                i16 = i17;
            }
            makeupView.f65524f = itemData;
            boolean z16 = itemData.f438481f;
            List list = a3Var.f438467d;
            if (z16) {
                ((b3) list.get(iIntValue)).f438479d = true;
                a3Var.notifyItemChanged(iIntValue);
            } else {
                ((b3) list.get(iIntValue)).f438479d = true;
                ((b3) list.get(iIntValue)).f438480e = true;
                a3Var.notifyItemChanged(iIntValue);
            }
            k3 k3Var = new k3(itemData, a3Var, iIntValue);
            kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new m3(makeupView, k3Var, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
