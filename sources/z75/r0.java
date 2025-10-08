package z75;

import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes10.dex */
public final class r0 implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r1 f442641a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.voipmp.platform.f f442642b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f442643c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f442644d;

    public r0(r1 r1Var, com.tencent.mm.plugin.voipmp.platform.f fVar, long j16, kotlin.jvm.internal.c0 c0Var) {
        this.f442641a = r1Var;
        this.f442642b = fVar;
        this.f442643c = j16;
        this.f442644d = c0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        this.f442641a.e(q0.f442637d);
        com.tencent.mm.plugin.voipmp.platform.f fVar = this.f442642b;
        if (fVar != null) {
            fVar.v(this.f442643c, this.f442644d.f292771d);
        }
    }
}
