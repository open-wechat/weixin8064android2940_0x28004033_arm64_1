package ye1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.b7;
import com.tencent.mm.vfs.r6;
import java.util.Arrays;
import java.util.List;
import wk5.h0;
import wk5.n0;

/* loaded from: classes6.dex */
public final class l implements b7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ji5.k f435070a;

    public l(ji5.k kVar) {
        this.f435070a = kVar;
    }

    @Override // com.tencent.mm.vfs.b7
    public final boolean a(r6 r6Var, String name) {
        kotlin.jvm.internal.o.g(name, "name");
        List listA0 = n0.a0(name, new char[]{'.'}, false, 0, 6, null);
        if (2 > listA0.size() || !kotlin.jvm.internal.o.b("png", ph5.n0.g0(listA0))) {
            m2.s("MicroMsg.AppBrand.StickerApplyAdapterCoreLogic", "copyStickerItemResourcesIfNeed, invalid res: ".concat(name), null);
            return false;
        }
        List listA02 = n0.a0((CharSequence) listA0.get(0), new char[]{'_'}, false, 0, 6, null);
        kotlin.jvm.internal.o.f(Arrays.toString(listA02.toArray(new String[0])), "toString(...)");
        if (2 > listA02.size()) {
            m2.s("MicroMsg.AppBrand.StickerApplyAdapterCoreLogic", "copyStickerItemResourcesIfNeed, invalid res: ".concat(name), null);
            return false;
        }
        Integer numG = h0.g((String) ph5.n0.g0(listA02));
        return numG != null && this.f435070a.k(numG.intValue());
    }
}
