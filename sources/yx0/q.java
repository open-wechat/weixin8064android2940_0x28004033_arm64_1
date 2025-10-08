package yx0;

import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.dialog.v1;
import oh5.f0;

/* loaded from: classes4.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f440217d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v1 f440218e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r3 r3Var, v1 v1Var) {
        super(1);
        this.f440217d = r3Var;
        this.f440218e = v1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.f440217d.hide();
        u.a(u.f440226a, zBooleanValue, this.f440218e);
        return f0.f319900a;
    }
}
