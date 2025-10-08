package yq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.FaceEffectView;
import java.util.List;

/* loaded from: classes6.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ FaceEffectView f438473d;

    /* renamed from: e */
    public final /* synthetic */ q1 f438474e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(FaceEffectView faceEffectView, q1 q1Var) {
        super(2);
        this.f438473d = faceEffectView;
        this.f438474e = q1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        r1 itemData = (r1) obj2;
        kotlin.jvm.internal.o.g(itemData, "itemData");
        FaceEffectView faceEffectView = this.f438473d;
        if (!kotlin.jvm.internal.o.b(itemData, faceEffectView.f65508f)) {
            q1 q1Var = this.f438474e;
            int i16 = 0;
            for (Object obj3 : q1Var.f438604d) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                r1 r1Var = (r1) obj3;
                if (r1Var.f438615d) {
                    r1Var.f438615d = false;
                    q1Var.notifyItemChanged(i16);
                }
                i16 = i17;
            }
            faceEffectView.f65508f = itemData;
            boolean z16 = itemData.f438617f;
            List list = q1Var.f438604d;
            if (z16) {
                ((r1) list.get(iIntValue)).f438615d = true;
                q1Var.notifyItemChanged(iIntValue);
            } else {
                ((r1) list.get(iIntValue)).f438615d = true;
                ((r1) list.get(iIntValue)).f438616e = true;
                q1Var.notifyItemChanged(iIntValue);
            }
            a2 a2Var = new a2(itemData, q1Var, iIntValue);
            kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new c2(faceEffectView, a2Var, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
