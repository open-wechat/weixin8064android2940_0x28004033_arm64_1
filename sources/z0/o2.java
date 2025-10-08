package z0;

/* loaded from: classes12.dex */
public abstract class o2 {
    public static v1.t a(p2 p2Var, v1.t tVar, float f16, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: weight");
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        ((q2) p2Var).getClass();
        kotlin.jvm.internal.o.g(tVar, "<this>");
        if (((double) f16) > 0.0d) {
            boolean z17 = androidx.compose.ui.platform.f3.f6243a;
            return tVar.p(new u1(f16, z16, androidx.compose.ui.platform.e3.f6234d));
        }
        throw new IllegalArgumentException(("invalid weight " + f16 + "; must be greater than zero").toString());
    }
}
