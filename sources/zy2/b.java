package zy2;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class b extends a {

    /* renamed from: b */
    public long f448199b;

    /* renamed from: c */
    public long f448200c;

    /* renamed from: d */
    public long f448201d = 0;

    /* renamed from: e */
    public long f448202e = 0;

    /* renamed from: f */
    public long f448203f = 0;

    @Override // zy2.a
    public void a() {
        g0.INSTANCE.c(12930, Long.valueOf(this.f448199b), Long.valueOf(this.f448200c), Long.valueOf(this.f448201d), Long.valueOf(this.f448202e), Long.valueOf(this.f448203f));
    }

    @Override // zy2.a
    public void c() {
        this.f448199b = 0L;
        this.f448200c = 0L;
        this.f448201d = 0L;
        this.f448202e = 0L;
        this.f448203f = 0L;
    }

    @Override // zy2.a
    public void d() {
        super.d();
        boolean z16 = x8.f182599a;
        this.f448199b = System.currentTimeMillis();
    }
}
