package zc2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.p1;
import ld2.u;
import wq4.z12;

/* loaded from: classes3.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g f443523d;

    public b(g gVar) {
        this.f443523d = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.f443523d;
        z12 z12Var = gVar.f443534n;
        if (z12Var != null ? z12Var.getBoolean(2) : false) {
            u.d(gVar, p1.f293216c, null, new a(gVar, null), 2, null);
        } else {
            m2.j("FinderLiveShortcutWordingController", "disable getShortcutWording, ignore", null);
        }
    }
}
