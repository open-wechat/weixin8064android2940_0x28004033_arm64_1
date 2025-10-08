package z75;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes10.dex */
public final class p0 implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r1 f442633a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.voipmp.platform.f f442634b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f442635c;

    public p0(r1 r1Var, com.tencent.mm.plugin.voipmp.platform.f fVar, long j16) {
        this.f442633a = r1Var;
        this.f442634b = fVar;
        this.f442635c = j16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        this.f442633a.e(o0.f442631d);
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context = a3.f181960a;
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        com.tencent.mm.plugin.voipmp.platform.f fVar = this.f442634b;
        if (fVar != null) {
            fVar.v(this.f442635c, false);
        }
    }
}
