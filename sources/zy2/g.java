package zy2;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class g extends a {

    /* renamed from: b */
    public long f448223b;

    /* renamed from: c */
    public long f448224c;

    /* renamed from: d */
    public long f448225d = 0;

    /* renamed from: e */
    public long f448226e = 0;

    /* renamed from: f */
    public long f448227f = 0;

    @Override // zy2.a
    public void a() {
        g0.INSTANCE.c(12931, Long.valueOf(this.f448223b), Long.valueOf(this.f448224c), 0L, Long.valueOf(this.f448225d), Long.valueOf(this.f448226e), Long.valueOf(this.f448227f));
    }

    @Override // zy2.a
    public void c() {
        this.f448223b = 0L;
        this.f448224c = 0L;
        this.f448225d = 0L;
        this.f448226e = 0L;
        this.f448227f = 0L;
    }

    @Override // zy2.a
    public void d() {
        super.d();
        boolean z16 = x8.f182599a;
        this.f448223b = System.currentTimeMillis();
    }
}
