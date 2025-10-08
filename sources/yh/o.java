package yh;

/* loaded from: classes10.dex */
public abstract class o {
    public static void a(long j16) {
        if (j16 < 300000) {
            return;
        }
        int i16 = j16 < 600000 ? 70 : j16 < 1800000 ? 71 : 72;
        if (i16 > 0) {
            ql3.f.INSTANCE.idkeyStat(1540L, i16, 1L, false);
        }
    }

    public static void b(boolean z16) {
        ql3.f.INSTANCE.idkeyStat(1540L, z16 ? 2L : 3L, 1L, false);
    }

    public static void c(boolean z16) {
        ql3.f.INSTANCE.idkeyStat(1540L, z16 ? 4L : 5L, 1L, false);
    }
}
