package z74;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObjectDef;

/* loaded from: classes9.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f442557d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(b0 b0Var) {
        super(0);
        this.f442557d = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = this.f442557d;
        if (b0Var.f442424n) {
            m2.j("MicroMsg.TingPlatformPlayer", "TingAudioFocusController " + b0Var.r0() + '-' + b0Var.f442417d + " onResume failed for too frequent.", null);
        } else {
            BaseObjectDef baseObjectDefJ0 = b0Var.j0();
            if (baseObjectDefJ0 != null) {
                ((do5.n) baseObjectDefJ0).Z0();
            }
        }
        return oh5.f0.f319900a;
    }
}
