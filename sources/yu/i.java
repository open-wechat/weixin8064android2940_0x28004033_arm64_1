package yu;

import bv4.n0;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.feature.brandecs.timeline.ui.EcsTLTestUI;
import com.tencent.mm.plugin.magicbrush.j4;
import com.tencent.mm.plugin.magicbrush.t6;
import com.tencent.mm.vfs.w6;
import kh4.w;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ EcsTLTestUI f439706d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(EcsTLTestUI ecsTLTestUI) {
        super(0);
        this.f439706d = ecsTLTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        w6.f(w.A);
        w6.f(((t6) ((j4) n0.c(j4.class))).ga().concat("mbpkgs/"));
        ((w33.e) ((x33.i) n0.c(x33.i.class))).aa(FlattProperty.PROC_ALL);
        w6.f(vj0.b.D() + "webcompt_debug/jsapi");
        EcsTLTestUI.K6(this.f439706d);
        return f0.f319900a;
    }
}
