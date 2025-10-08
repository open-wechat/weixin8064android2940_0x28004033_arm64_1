package z25;

import android.content.Intent;
import com.google.android.gms.common.Scopes;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import ph5.n0;
import x25.a0;
import x25.l0;

/* loaded from: classes.dex */
public final class a extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ c f441295d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar) {
        super(1);
        this.f441295d = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a0 a0Var;
        String str;
        l0 state = (l0) obj;
        o.g(state, "state");
        if (!state.e() && (a0Var = (a0) state.a(a0.class)) != null && (str = (String) n0.Y(a0Var.f419579b, 0)) != null) {
            Intent intent = new Intent();
            intent.putExtra("Contact_User", str);
            oq4.l.n(this.f441295d.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, 1);
        }
        return f0.f319900a;
    }
}
