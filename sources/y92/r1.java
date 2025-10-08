package y92;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class r1 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f433171a;

    /* renamed from: b, reason: collision with root package name */
    public final tb2.e f433172b;

    /* renamed from: c, reason: collision with root package name */
    public final wa2.o0 f433173c;

    /* renamed from: d, reason: collision with root package name */
    public l92.a f433174d;

    /* renamed from: e, reason: collision with root package name */
    public String f433175e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.ui.widget.dialog.i1 f433176f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f433177g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f433178h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f433179i;

    public r1(Context context, tb2.e buContext, wa2.o0 server) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(server, "server");
        this.f433171a = context;
        this.f433172b = buContext;
        this.f433173c = server;
        this.f433175e = "";
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, true);
        this.f433176f = i1Var;
        this.f433177g = oh5.h.a(new q1(this));
        this.f433178h = oh5.h.a(new p1(this));
        this.f433179i = true;
        i1Var.M1 = true;
        i1Var.f198461i = new m1(this);
        i1Var.f198469q = new n1(this);
    }

    public final void a(l92.a micCoverData) {
        kotlin.jvm.internal.o.g(micCoverData, "micCoverData");
        if (micCoverData.f296806a == null) {
            this.f433179i = true;
        } else {
            this.f433179i = false;
        }
        this.f433174d = micCoverData;
        this.f433175e = ((zd2.p2) this.f433172b.a(zd2.p2.class)).G3(micCoverData.f296807b.f296835e);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f433176f;
        i1Var.q(this.f433171a.getResources().getString(R.string.lzl, Integer.valueOf(micCoverData.f296807b.f296835e)), 17, 0);
        i1Var.u();
    }
}
