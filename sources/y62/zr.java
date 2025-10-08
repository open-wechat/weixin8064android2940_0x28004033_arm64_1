package y62;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class zr extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f432369d;

    /* renamed from: e */
    public final /* synthetic */ cs f432370e;

    /* renamed from: f */
    public final /* synthetic */ String f432371f;

    /* renamed from: g */
    public final /* synthetic */ long f432372g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zr(cs csVar, String str, long j16, Continuation continuation) {
        super(2, continuation);
        this.f432370e = csVar;
        this.f432371f = str;
        this.f432372g = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new zr(this.f432370e, this.f432371f, this.f432372g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((zr) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f432369d;
        cs csVar = this.f432370e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            TextView textViewP3 = cs.P3(csVar);
            if (textViewP3 != null) {
                textViewP3.setText(this.f432371f);
            }
            TextView textViewP32 = cs.P3(csVar);
            if (textViewP32 != null) {
                textViewP32.setMaxWidth((csVar.I3() ? com.tencent.mm.plugin.appbrand.ui.t5.a(csVar.B3(), 88) : com.tencent.mm.plugin.appbrand.ui.t5.a(csVar.B3(), 108)) * 2);
            }
            d72.c0 c0Var = csVar.f430396m;
            if (c0Var != null) {
                c0Var.c(4);
            }
            this.f432369d = 1;
            if (kotlinx.coroutines.j1.b(10L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                csVar.R3();
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        View viewO3 = cs.O3(csVar);
        if (viewO3 != null) {
            viewO3.post(new wr(csVar));
        }
        TextView textViewP33 = cs.P3(csVar);
        if (textViewP33 != null) {
            textViewP33.setOnClickListener(new xr(csVar));
        }
        ViewGroup viewGroupQ3 = csVar.Q3();
        if (viewGroupQ3 != null) {
            viewGroupQ3.setOnClickListener(new yr(csVar));
        }
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).ef(1, 1);
        this.f432369d = 2;
        if (kotlinx.coroutines.j1.b(this.f432372g, this) == aVar) {
            return aVar;
        }
        csVar.R3();
        return oh5.f0.f319900a;
    }
}
