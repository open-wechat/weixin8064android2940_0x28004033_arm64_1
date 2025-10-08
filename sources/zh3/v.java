package zh3;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class v extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ a0 f444920d;

    /* renamed from: e */
    public final /* synthetic */ hm0.d f444921e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(a0 a0Var, hm0.d dVar) {
        super(2);
        this.f444920d = a0Var;
        this.f444921e = dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k $receiver = (k) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        kotlin.jvm.internal.o.g($receiver, "$this$$receiver");
        if (!zBooleanValue) {
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxGLInitFailed", null);
            g0.INSTANCE.B(986L, 18L, 1L);
        }
        a0 a0Var = this.f444920d;
        t tVar = new t(a0Var);
        u uVar = new u(a0Var);
        $receiver.f270881h = tVar;
        $receiver.f270882i = uVar;
        $receiver.f270892s = true;
        $receiver.H = a0Var.A;
        $receiver.I = new s(a0Var, this.f444921e);
        a0Var.f444843y = true;
        if (a0Var.f444844z) {
            a0Var.b();
        }
        return oh5.f0.f319900a;
    }
}
