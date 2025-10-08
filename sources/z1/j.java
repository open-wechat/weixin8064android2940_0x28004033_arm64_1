package z1;

import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public abstract class j {
    public static final i a(float f16, float f17, float f18, float f19, long j16) {
        long jA = b.a(a.b(j16), a.c(j16));
        return new i(f16, f17, f18, f19, jA, jA, jA, jA, null);
    }

    public static final boolean b(i iVar) {
        o.g(iVar, "<this>");
        long j16 = iVar.f441021e;
        if (a.b(j16) == a.c(j16)) {
            float fB = a.b(j16);
            long j17 = iVar.f441022f;
            if (fB == a.b(j17)) {
                if (a.b(j16) == a.c(j17)) {
                    float fB2 = a.b(j16);
                    long j18 = iVar.f441023g;
                    if (fB2 == a.b(j18)) {
                        if (a.b(j16) == a.c(j18)) {
                            float fB3 = a.b(j16);
                            long j19 = iVar.f441024h;
                            if (fB3 == a.b(j19)) {
                                if (a.b(j16) == a.c(j19)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}
