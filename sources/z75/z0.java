package z75;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class z0 implements pp4.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a1 f442697a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f442698b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f442699c;

    public z0(a1 a1Var, long j16, Context context) {
        this.f442697a = a1Var;
        this.f442698b = j16;
        this.f442699c = context;
    }

    @Override // pp4.b0
    public final void onRequestPermissionsResult(int i16, String[] strArr, int[] grantResults) {
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
            c0Var.f292771d = true;
        }
        boolean z16 = c0Var.f292771d;
        a1 a1Var = this.f442697a;
        if (!z16) {
            com.tencent.mm.plugin.voipmp.platform.f fVar = a1Var.f442571a;
            if (((s95.o) bv4.n0.c(s95.o.class)).E8()) {
                m2.j("voipmp.systemauth", "requestAsync it microPhone", null);
                kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new y0(this.f442699c, fVar, this.f442698b, c0Var, null), 3, null);
            }
        } else if (((s95.o) bv4.n0.c(s95.o.class)).E8()) {
            m2.j("voipmp.systemauth", "callback is " + a1Var.f442571a, null);
            com.tencent.mm.plugin.voipmp.platform.f fVar2 = a1Var.f442571a;
            if (fVar2 != null) {
                fVar2.v(this.f442698b, true);
            }
        }
        m2.j("voipmp.systemauth", "after request microphone (isAuthorized=" + c0Var.f292771d + ')', null);
    }
}
