package y92;

import android.content.Context;

/* loaded from: classes3.dex */
public final class l1 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f433095a;

    /* renamed from: b, reason: collision with root package name */
    public final aj0.c f433096b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f433097c;

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.ui.widget.dialog.i1 f433098d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f433099e;

    public l1(Context context, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f433095a = context;
        this.f433096b = statusMonitor;
        this.f433097c = basePlugin;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, true);
        this.f433098d = i1Var;
        this.f433099e = oh5.h.a(new k1(this));
        i1Var.M1 = true;
        i1Var.f198461i = new g1(this);
        i1Var.f198469q = new h1(this);
        i1Var.p(new i1(this));
    }
}
