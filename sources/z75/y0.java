package z75;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.r1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class y0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f442688d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.voipmp.platform.f f442689e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f442690f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f442691g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(Context context, com.tencent.mm.plugin.voipmp.platform.f fVar, long j16, kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        super(2, continuation);
        this.f442688d = context;
        this.f442689e = fVar;
        this.f442690f = j16;
        this.f442691g = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y0(this.f442688d, this.f442689e, this.f442690f, this.f442691g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y0 y0Var = (y0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        r1 r1Var = new r1(this.f442688d);
        Resources resources = a3.f181964e;
        r1Var.g(resources.getString(R.string.hhn));
        r1Var.t(resources.getString(R.string.gv_));
        r1Var.n(resources.getString(R.string.kct));
        r1Var.j(resources.getString(R.string.f46425vi));
        r1Var.a(false);
        r1Var.l(new v0(r1Var, this.f442689e, this.f442690f));
        r1Var.i(new x0(r1Var, this.f442689e, this.f442690f, this.f442691g));
        r1Var.o();
        return oh5.f0.f319900a;
    }
}
