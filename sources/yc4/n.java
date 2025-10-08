package yc4;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f434764d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f434765e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f434766f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f434767g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(kotlin.jvm.internal.c0 c0Var, h0 h0Var, Context context, Continuation continuation) {
        super(2, continuation);
        this.f434765e = c0Var;
        this.f434766f = h0Var;
        this.f434767g = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f434765e, this.f434766f, this.f434767g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f434764d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f434764d = 1;
            if (j1.b(200L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (!this.f434765e.f292771d) {
            m2.s("MicroMsg.ILinkVoIP.ILinkSdkKtHelper", "checkUseNew: show dialog", null);
            Context context = this.f434767g;
            this.f434766f.f292782d = r3.g(context, context.getString(R.string.ggc), false, 0, null);
        }
        return f0.f319900a;
    }
}
