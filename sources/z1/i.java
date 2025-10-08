package z1;

import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class i {

    /* renamed from: a */
    public final float f441017a;

    /* renamed from: b */
    public final float f441018b;

    /* renamed from: c */
    public final float f441019c;

    /* renamed from: d */
    public final float f441020d;

    /* renamed from: e */
    public final long f441021e;

    /* renamed from: f */
    public final long f441022f;

    /* renamed from: g */
    public final long f441023g;

    /* renamed from: h */
    public final long f441024h;

    static {
        int i16 = a.f441002b;
        j.a(0.0f, 0.0f, 0.0f, 0.0f, a.f441001a);
    }

    public i(float f16, float f17, float f18, float f19, long j16, long j17, long j18, long j19, kotlin.jvm.internal.i iVar) {
        this.f441017a = f16;
        this.f441018b = f17;
        this.f441019c = f18;
        this.f441020d = f19;
        this.f441021e = j16;
        this.f441022f = j17;
        this.f441023g = j18;
        this.f441024h = j19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return o.b(Float.valueOf(this.f441017a), Float.valueOf(iVar.f441017a)) && o.b(Float.valueOf(this.f441018b), Float.valueOf(iVar.f441018b)) && o.b(Float.valueOf(this.f441019c), Float.valueOf(iVar.f441019c)) && o.b(Float.valueOf(this.f441020d), Float.valueOf(iVar.f441020d)) && a.a(this.f441021e, iVar.f441021e) && a.a(this.f441022f, iVar.f441022f) && a.a(this.f441023g, iVar.f441023g) && a.a(this.f441024h, iVar.f441024h);
    }

    public int hashCode() {
        int iHashCode = ((((((Float.hashCode(this.f441017a) * 31) + Float.hashCode(this.f441018b)) * 31) + Float.hashCode(this.f441019c)) * 31) + Float.hashCode(this.f441020d)) * 31;
        int i16 = a.f441002b;
        return ((((((iHashCode + Long.hashCode(this.f441021e)) * 31) + Long.hashCode(this.f441022f)) * 31) + Long.hashCode(this.f441023g)) * 31) + Long.hashCode(this.f441024h);
    }

    public String toString() {
        String str = c.a(this.f441017a, 1) + ", " + c.a(this.f441018b, 1) + ", " + c.a(this.f441019c, 1) + ", " + c.a(this.f441020d, 1);
        long j16 = this.f441021e;
        long j17 = this.f441022f;
        boolean zA = a.a(j16, j17);
        long j18 = this.f441023g;
        long j19 = this.f441024h;
        if (!zA || !a.a(j17, j18) || !a.a(j18, j19)) {
            return "RoundRect(rect=" + str + ", topLeft=" + ((Object) a.d(j16)) + ", topRight=" + ((Object) a.d(j17)) + ", bottomRight=" + ((Object) a.d(j18)) + ", bottomLeft=" + ((Object) a.d(j19)) + ')';
        }
        if (a.b(j16) == a.c(j16)) {
            return "RoundRect(rect=" + str + ", radius=" + c.a(a.b(j16), 1) + ')';
        }
        return "RoundRect(rect=" + str + ", x=" + c.a(a.b(j16), 1) + ", y=" + c.a(a.c(j16), 1) + ')';
    }
}
