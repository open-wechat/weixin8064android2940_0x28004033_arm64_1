package zf1;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes14.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public int f444539a = 100;

    /* renamed from: b, reason: collision with root package name */
    public int f444540b;

    /* renamed from: c, reason: collision with root package name */
    public int f444541c;

    /* renamed from: d, reason: collision with root package name */
    public int f444542d;

    /* renamed from: e, reason: collision with root package name */
    public long f444543e;

    /* renamed from: f, reason: collision with root package name */
    public long f444544f;

    /* renamed from: g, reason: collision with root package name */
    public long f444545g;

    /* renamed from: h, reason: collision with root package name */
    public long f444546h;

    /* renamed from: i, reason: collision with root package name */
    public long f444547i;

    /* renamed from: j, reason: collision with root package name */
    public long f444548j;

    /* renamed from: k, reason: collision with root package name */
    public long f444549k;

    /* renamed from: l, reason: collision with root package name */
    public long f444550l;

    public int a() {
        long j16 = this.f444546h;
        if (j16 == 0) {
            return 1;
        }
        double d16 = (this.f444543e * 100) / j16;
        return (int) (d16 <= 5.0d ? d16 * 4.0d : (((d16 - 5.0d) * 80.0d) / 95.0d) + 20.0d);
    }

    public void b(int i16, int i17, int i18) {
        this.f444539a = i16;
        boolean z16 = x8.f182599a;
        this.f444540b = i17;
        this.f444541c = i18;
    }

    public void c(int i16, int i17, int i18, long j16, long j17, long j18, long j19) {
        this.f444539a = i16;
        boolean z16 = x8.f182599a;
        this.f444540b = i17;
        this.f444541c = i18;
        this.f444543e = j16;
        this.f444546h = j17;
        this.f444544f = j18;
        this.f444545g = j19;
    }
}
