package yu;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.feature.brandecs.timeline.ui.EcsTLTestUI;
import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.sdk.platformtools.b0;
import com.tencent.mm.ui.widget.dialog.g0;
import kotlin.jvm.internal.q;
import oh5.f0;
import oh5.n;

/* loaded from: classes6.dex */
public final class j extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ EcsTLTestUI f439707d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(EcsTLTestUI ecsTLTestUI) {
        super(0);
        this.f439707d = ecsTLTestUI;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        ih4.i iVar = ih4.i.f270105a;
        oh5.g gVar = ih4.i.f270108d;
        int i16 = ((Number) ((n) gVar).getValue()).intValue() == 1 ? 2 : 0;
        EcsTLTestUI ecsTLTestUI = this.f439707d;
        g0 g0Var = new g0(ecsTLTestUI);
        boolean z16 = ((Number) ((n) gVar).getValue()).intValue() == 1;
        String str = "";
        g0Var.setTitle("Pkg Info".concat(z16 ? "(preview)" : ""));
        w8 w8VarA = iVar.a("wxfedb0854e2b1820d", i16);
        if (w8VarA != null) {
            str = "BasePkg:md5=" + w8VarA.field_versionMd5 + "\tversion=" + w8VarA.field_version + '\n';
        }
        w8 w8VarA2 = iVar.a("wxf337cbaa27790d8e", i16);
        if (w8VarA2 != null) {
            str = str + "BizPkg:md5=" + w8VarA2.field_versionMd5 + " \tversion=" + w8VarA2.field_version + '\n';
        }
        w8 w8VarA3 = iVar.a("wx97b7aebac2183fd2", i16);
        if (w8VarA3 != null) {
            str = str + "PrefetchBasePkg:md5=" + w8VarA3.field_versionMd5 + " \tversion=" + w8VarA3.field_version + '\n';
        }
        w8 w8VarA4 = iVar.a("wxa06c02b5c00ff39b", i16);
        if (w8VarA4 != null) {
            str = str + "PrefetchBizPkg:md5=" + w8VarA4.field_versionMd5 + " \tversion=" + w8VarA4.field_version + '\n';
        }
        w8 w8VarA5 = iVar.a("wx4456404b7b80670e", i16);
        if (w8VarA5 != null) {
            str = str + "PrefetchBizPkg:md5=" + w8VarA5.field_versionMd5 + " \tversion=" + w8VarA5.field_version + '\n';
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
