package z23;

import hx.o1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h0;

/* loaded from: classes.dex */
public final class d implements o1 {

    /* renamed from: a */
    public final /* synthetic */ e f441254a;

    /* renamed from: b */
    public final /* synthetic */ f0 f441255b;

    /* renamed from: c */
    public final /* synthetic */ h0 f441256c;

    public d(e eVar, f0 f0Var, h0 h0Var) {
        this.f441254a = eVar;
        this.f441255b = f0Var;
        this.f441256c = h0Var;
    }

    @Override // hx.o1
    public final void d(int i16, String str) {
        e eVar = this.f441254a;
        if (i16 == 0) {
            eVar.a(eVar.e());
            return;
        }
        this.f441255b.f292775d = i16;
        if (str == null) {
            str = "";
        }
        this.f441256c.f292782d = str;
        eVar.a(eVar.d(i16, str));
    }
}
