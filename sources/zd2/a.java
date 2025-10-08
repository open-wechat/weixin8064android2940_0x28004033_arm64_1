package zd2;

import nt0.kc;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a */
    public final String f443560a;

    /* renamed from: b */
    public long f443561b;

    /* renamed from: c */
    public long f443562c;

    public a(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        this.f443560a = "ActionDurationModel_".concat(source);
    }

    public static /* synthetic */ void b(a aVar, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        aVar.a(z16);
    }

    public final void a(boolean z16) {
        boolean z17 = this.f443562c > 0;
        String str = this.f443560a;
        if (!z17) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "tickEnd startTime: " + this.f443562c, null);
        } else {
            if (z16) {
                this.f443561b = 0L;
                return;
            }
            long jC = kc.c() - this.f443562c;
            this.f443561b += jC;
            this.f443562c = 0L;
            com.tencent.mm.sdk.platformtools.m2.j(str, "tickEnd duration: " + jC + " totalDuration: " + this.f443561b, null);
        }
    }

    public final void c() {
        this.f443562c = kc.c();
        com.tencent.mm.sdk.platformtools.m2.j(this.f443560a, "tickStart totalDuration: " + this.f443561b, null);
    }
}
