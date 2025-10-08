package zy2;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class i extends a {

    /* renamed from: b, reason: collision with root package name */
    public long f448228b;

    /* renamed from: c, reason: collision with root package name */
    public long f448229c;

    /* renamed from: d, reason: collision with root package name */
    public long f448230d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f448231e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f448232f = 0;

    @Override // zy2.a
    public void a() {
        g0.INSTANCE.c(12934, Long.valueOf(this.f448228b), Long.valueOf(this.f448229c), Long.valueOf(this.f448230d), Long.valueOf(this.f448231e), Long.valueOf(this.f448232f));
    }

    @Override // zy2.a
    public void c() {
        this.f448228b = 0L;
        this.f448229c = 0L;
        this.f448230d = 0L;
        this.f448231e = 0L;
        this.f448232f = 0L;
    }

    @Override // zy2.a
    public void d() {
        super.d();
        boolean z16 = x8.f182599a;
        this.f448228b = System.currentTimeMillis();
    }
}
