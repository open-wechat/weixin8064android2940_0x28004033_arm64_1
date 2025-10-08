package z75;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes10.dex */
public final class v0 implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r1 f442668a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.voipmp.platform.f f442669b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f442670c;

    public v0(r1 r1Var, com.tencent.mm.plugin.voipmp.platform.f fVar, long j16) {
        this.f442668a = r1Var;
        this.f442669b = fVar;
        this.f442670c = j16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        this.f442668a.e(u0.f442666d);
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context = a3.f181960a;
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        com.tencent.mm.plugin.voipmp.platform.f fVar = this.f442669b;
        if (fVar != null) {
            fVar.v(this.f442670c, false);
        }
    }
}
