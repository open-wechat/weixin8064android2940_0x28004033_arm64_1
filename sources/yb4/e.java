package yb4;

import android.os.Bundle;
import wq4.vp;

/* loaded from: classes10.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ui3.z f433629d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ui3.z zVar) {
        super(1);
        this.f433629d = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        hj3.h it = (hj3.h) obj;
        kotlin.jvm.internal.o.g(it, "it");
        vp currentCaption = it.getCurrentCaption();
        if (currentCaption != null) {
            it.setVisibility(4);
            Bundle bundle = new Bundle();
            bundle.putByteArray("PARAM_1_BYTEARRAY", currentCaption.toByteArray());
            this.f433629d.l(ui3.y.f373221j2, bundle);
        }
        return oh5.f0.f319900a;
    }
}
