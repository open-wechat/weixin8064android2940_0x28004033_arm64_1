package z74;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObjectDef;
import urgen.ur_2BA9.UR_C8FE;

/* loaded from: classes9.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f442553d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(b0 b0Var) {
        super(0);
        this.f442553d = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = this.f442553d;
        if (b0Var.f442424n) {
            BaseObjectDef baseObjectDefJ0 = b0Var.j0();
            if (baseObjectDefJ0 != null) {
                UR_C8FE.UR_9D26(((do5.n) baseObjectDefJ0).getCppPointer());
            }
        } else {
            m2.j("MicroMsg.TingPlatformPlayer", "TingAudioFocusController " + b0Var.r0() + '-' + b0Var.f442417d + " onPause failed for too frequent.", null);
        }
        return oh5.f0.f319900a;
    }
}
