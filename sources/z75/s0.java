package z75;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.r1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class s0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f442656d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.voipmp.platform.f f442657e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f442658f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f442659g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(Context context, com.tencent.mm.plugin.voipmp.platform.f fVar, long j16, kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        super(2, continuation);
        this.f442656d = context;
        this.f442657e = fVar;
        this.f442658f = j16;
        this.f442659g = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s0(this.f442656d, this.f442657e, this.f442658f, this.f442659g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s0 s0Var = (s0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        r1 r1Var = new r1(this.f442656d);
        Resources resources = a3.f181964e;
        r1Var.g(resources.getString(R.string.hh8));
        r1Var.t(resources.getString(R.string.f46760aq2));
        r1Var.n(resources.getString(R.string.kct));
        r1Var.j(resources.getString(R.string.f46425vi));
        r1Var.a(false);
        r1Var.l(new p0(r1Var, this.f442657e, this.f442658f));
        r1Var.i(new r0(r1Var, this.f442657e, this.f442658f, this.f442659g));
        r1Var.o();
        return oh5.f0.f319900a;
    }
}
