package y62;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class z9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f432312d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ aa f432313e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f432314f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f432315g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z9(aa aaVar, String str, long j16, Continuation continuation) {
        super(2, continuation);
        this.f432313e = aaVar;
        this.f432314f = str;
        this.f432315g = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z9(this.f432313e, this.f432314f, this.f432315g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f432312d;
        aa aaVar = this.f432313e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ViewGroup viewGroupN3 = aaVar.N3();
            View view = null;
            TextView textView = viewGroupN3 != null ? (TextView) viewGroupN3.findViewById(R.id.f41340fl2) : null;
            if (textView != null) {
                textView.setText(wk5.i0.t(this.f432314f, "\uff0c", "\uff0c\n", false, 4, null));
            }
            View viewF3 = aaVar.F3(R.id.eqg);
            if (viewF3 != null && viewF3.isShown()) {
                view = viewF3;
            }
            ViewGroup viewGroupN32 = aaVar.N3();
            if (viewGroupN32 != null) {
                viewGroupN32.postDelayed(new y9(view, aaVar), 1000L);
            }
            this.f432312d = 1;
            if (kotlinx.coroutines.j1.b(this.f432315g, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        d72.c0 c0Var = aaVar.f430215m;
        if (c0Var != null) {
            c0Var.c(8);
        }
        return oh5.f0.f319900a;
    }
}
