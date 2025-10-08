package z75;

import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes10.dex */
public final class x0 implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r1 f442680a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.voipmp.platform.f f442681b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f442682c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f442683d;

    public x0(r1 r1Var, com.tencent.mm.plugin.voipmp.platform.f fVar, long j16, kotlin.jvm.internal.c0 c0Var) {
        this.f442680a = r1Var;
        this.f442681b = fVar;
        this.f442682c = j16;
        this.f442683d = c0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        this.f442680a.e(w0.f442676d);
        com.tencent.mm.plugin.voipmp.platform.f fVar = this.f442681b;
        if (fVar != null) {
            fVar.v(this.f442682c, this.f442683d.f292771d);
        }
    }
}
