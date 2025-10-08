package y92;

import android.content.Context;
import yc2.f4;

/* loaded from: classes3.dex */
public final class f2 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f433012a;

    /* renamed from: b, reason: collision with root package name */
    public final tb2.e f433013b;

    /* renamed from: c, reason: collision with root package name */
    public final wa2.o0 f433014c;

    /* renamed from: d, reason: collision with root package name */
    public l92.a f433015d;

    /* renamed from: e, reason: collision with root package name */
    public String f433016e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.ui.widget.dialog.i1 f433017f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f433018g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f433019h;

    public f2(Context context, tb2.e buContext, wa2.o0 server) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(server, "server");
        this.f433012a = context;
        this.f433013b = buContext;
        this.f433014c = server;
        this.f433016e = "";
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, true);
        this.f433017f = i1Var;
        this.f433018g = oh5.h.a(new e2(this));
        this.f433019h = oh5.h.a(new d2(this));
        i1Var.M1 = true;
        i1Var.f198461i = new a2(this);
        i1Var.f198469q = new b2(this);
    }

    public final void a() {
        String str;
        xd2.p pVar;
        qa2.s sVar = qa2.s.f334078a;
        f4 f4Var = f4.f433866g;
        l92.a aVar = this.f433015d;
        if (aVar == null || (pVar = aVar.f296806a) == null || (str = pVar.f422721c) == null) {
            str = "";
        }
        qa2.s.g(sVar, f4Var, str, 0, 0, 12, null);
        ((ya2.b) ((oh5.n) this.f433019h).getValue()).u();
    }
}
