package ye1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;

/* loaded from: classes6.dex */
public final class j extends c {

    /* renamed from: b, reason: collision with root package name */
    public static final j f435068b = new j();

    public final r6 b(r6 r6Var, r6 r6Var2) {
        r6 r6Var3 = new r6(r6Var, r6Var2.getName());
        r6Var2.toString();
        r6Var3.toString();
        l81.h hVar = l81.h.f296578a;
        if (hVar.a(r6Var3)) {
            return r6Var3;
        }
        if (!r6Var2.m()) {
            m2.s("MicroMsg.AppBrand.MakeupApplyAdapterCoreLogic", "copyImageIfNeed, originFile not exist", null);
            return null;
        }
        if (0 > w6.d(r6Var2.o(), r6Var3.o(), false)) {
            m2.s("MicroMsg.AppBrand.MakeupApplyAdapterCoreLogic", "copyImageIfNeed, copy fail", null);
            return null;
        }
        if (hVar.b(r6Var3)) {
            return r6Var3;
        }
        m2.s("MicroMsg.AppBrand.MakeupApplyAdapterCoreLogic", "copyImageIfNeed, record newFile fail", null);
        return null;
    }

    public final String c(ff.k kVar) {
        byte[] bytes = kVar.a().getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        return gg5.y.d(bytes);
    }
}
