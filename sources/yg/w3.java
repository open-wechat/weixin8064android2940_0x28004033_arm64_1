package yg;

import android.os.SystemClock;

/* loaded from: classes11.dex */
public class w3 {

    /* renamed from: a, reason: collision with root package name */
    public final int f436529a;

    /* renamed from: b, reason: collision with root package name */
    public final String f436530b;

    /* renamed from: c, reason: collision with root package name */
    public final String f436531c;

    /* renamed from: d, reason: collision with root package name */
    public final String f436532d;

    /* renamed from: f, reason: collision with root package name */
    public long f436534f = 0;

    /* renamed from: e, reason: collision with root package name */
    public final long f436533e = SystemClock.uptimeMillis();

    public w3(String str, int i16, String str2, String str3) {
        this.f436529a = i16;
        this.f436530b = str;
        this.f436531c = str2;
        this.f436532d = str3;
    }

    public long a() {
        long jUptimeMillis = this.f436534f;
        long j16 = this.f436533e;
        if (!(jUptimeMillis >= j16)) {
            jUptimeMillis = SystemClock.uptimeMillis();
        }
        long j17 = jUptimeMillis - j16;
        if (j17 > 0) {
            return j17;
        }
        return 0L;
    }

    public String toString() {
        return "WakeLockRecord{flags=" + this.f436529a + ", tag='" + this.f436530b + "', packageName='" + this.f436531c + "', stack='" + this.f436532d + "', timeBgn=" + this.f436533e + ", timeEnd=" + this.f436534f + '}';
    }
}
