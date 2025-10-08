package zl1;

import bv4.n0;
import com.tencent.mm.ipcinvoker.wx_extension.x;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.r;
import wq4.df5;
import wq4.yf5;

/* loaded from: classes8.dex */
public abstract class c {

    /* renamed from: a */
    public final df5 f446010a;

    /* renamed from: b */
    public final yf5 f446011b;

    public c(df5 request, yf5 response) {
        o.g(request, "request");
        o.g(response, "response");
        this.f446010a = request;
        this.f446011b = response;
    }

    public abstract int a();

    public abstract String b();

    public abstract String c();

    public final void d(String msg) {
        o.g(msg, "msg");
        m2.j(b() + "[CarLicensePlateCgiBase][" + hashCode() + ']', msg, null);
    }

    public Object e(Continuation continuation) {
        l lVar = new l();
        lVar.f66576c = c();
        lVar.f66577d = a();
        lVar.f66574a = this.f446010a;
        lVar.f66575b = this.f446011b;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        c65.c cVar = new c65.c();
        r rVar = new r(uh5.f.b(continuation), 1);
        rVar.j();
        ((z30.i) ((x) n0.c(x.class))).da(oVarA, new a(this, rVar, cVar), cVar);
        rVar.l(new b(cVar));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }
}
