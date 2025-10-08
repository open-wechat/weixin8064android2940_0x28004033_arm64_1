package yu;

import android.content.res.Resources;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.brandecs.timeline.ui.EcsTLTestUI;
import com.tencent.mm.sdk.platformtools.b0;
import com.tencent.mm.ui.widget.dialog.g0;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class k extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ EcsTLTestUI f439708d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(EcsTLTestUI ecsTLTestUI) {
        super(0);
        this.f439708d = ecsTLTestUI;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        EcsTLTestUI ecsTLTestUI = this.f439708d;
        g0 g0Var = new g0(ecsTLTestUI);
        g0Var.setTitle("Pkg Info");
        ((w33.e) ((x33.i) n0.c(x33.i.class))).getClass();
        String str = "";
        for (String str2 : w33.e.f388808d) {
            str = str + str2 + " is: " + ((w33.e) ((x33.i) n0.c(x33.i.class))).Ia(str2) + "  \t\n";
        }
        g0Var.s(str);
        g0Var.o(3);
        g0Var.z(3);
        g0Var.x(ecsTLTestUI.getString(R.string.fz1), true, null);
        g0Var.show();
        b0.d(ecsTLTestUI.getContext(), null, str, null);
        return f0.f319900a;
    }
}
