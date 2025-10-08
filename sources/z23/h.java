package z23;

import hx.o1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h0;

/* loaded from: classes.dex */
public final class h implements o1 {

    /* renamed from: a */
    public final /* synthetic */ i f441258a;

    /* renamed from: b */
    public final /* synthetic */ f0 f441259b;

    /* renamed from: c */
    public final /* synthetic */ h0 f441260c;

    public h(i iVar, f0 f0Var, h0 h0Var) {
        this.f441258a = iVar;
        this.f441259b = f0Var;
        this.f441260c = h0Var;
    }

    @Override // hx.o1
    public final void d(int i16, String str) {
        i iVar = this.f441258a;
        if (i16 == 0) {
            iVar.a(iVar.e());
            return;
        }
        this.f441259b.f292775d = i16;
        if (str == null) {
            str = "";
        }
        this.f441260c.f292782d = str;
        iVar.a(iVar.d(i16, str));
    }
}
