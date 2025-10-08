package y92;

import android.content.Context;

/* loaded from: classes3.dex */
public final class k2 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f433085a;

    /* renamed from: b, reason: collision with root package name */
    public final tb2.e f433086b;

    /* renamed from: c, reason: collision with root package name */
    public final wa2.o0 f433087c;

    /* renamed from: d, reason: collision with root package name */
    public l92.a f433088d;

    /* renamed from: e, reason: collision with root package name */
    public String f433089e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.ui.widget.dialog.i1 f433090f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f433091g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f433092h;

    public k2(Context context, tb2.e buContext, wa2.o0 server) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(server, "server");
        this.f433085a = context;
        this.f433086b = buContext;
        this.f433087c = server;
        this.f433089e = "";
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, true);
        this.f433090f = i1Var;
        this.f433091g = oh5.h.a(new j2(this));
        this.f433092h = oh5.h.a(new i2(this));
        i1Var.M1 = true;
        i1Var.f198461i = new g2(this);
        i1Var.f198469q = new h2(this);
    }
}
