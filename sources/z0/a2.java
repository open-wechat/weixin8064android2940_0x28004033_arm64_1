package z0;

/* loaded from: classes12.dex */
public abstract class a2 {
    public static final d2 a(float f16) {
        return new e2(f16, f16, f16, f16, null);
    }

    public static d2 b(float f16, float f17, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            f16 = 0;
        }
        float f18 = f16;
        if ((i16 & 2) != 0) {
            f17 = 0;
        }
        float f19 = f17;
        return new e2(f18, f19, f18, f19, null);
    }

    public static final float c(d2 d2Var, i3.s layoutDirection) {
        kotlin.jvm.internal.o.g(d2Var, "<this>");
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        return layoutDirection == i3.s.Ltr ? ((e2) d2Var).b(layoutDirection) : ((e2) d2Var).a(layoutDirection);
    }

    public static final float d(d2 d2Var, i3.s layoutDirection) {
        kotlin.jvm.internal.o.g(d2Var, "<this>");
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        return layoutDirection == i3.s.Ltr ? ((e2) d2Var).a(layoutDirection) : ((e2) d2Var).b(layoutDirection);
    }

    public static final v1.t e(v1.t padding, float f16) {
        kotlin.jvm.internal.o.g(padding, "$this$padding");
        boolean z16 = androidx.compose.ui.platform.f3.f6243a;
        return padding.p(new c2(f16, f16, f16, f16, true, androidx.compose.ui.platform.e3.f6234d, null));
    }

    public static final v1.t f(v1.t padding, float f16, float f17) {
        kotlin.jvm.internal.o.g(padding, "$this$padding");
        boolean z16 = androidx.compose.ui.platform.f3.f6243a;
        return padding.p(new c2(f16, f17, f16, f17, true, androidx.compose.ui.platform.e3.f6234d, null));
    }

    public static v1.t g(v1.t tVar, float f16, float f17, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            f16 = 0;
        }
        if ((i16 & 2) != 0) {
            f17 = 0;
        }
        return f(tVar, f16, f17);
    }

    public static final v1.t h(v1.t padding, float f16, float f17, float f18, float f19) {
        kotlin.jvm.internal.o.g(padding, "$this$padding");
        boolean z16 = androidx.compose.ui.platform.f3.f6243a;
        return padding.p(new c2(f16, f17, f18, f19, true, androidx.compose.ui.platform.e3.f6234d, null));
    }

    public static v1.t i(v1.t tVar, float f16, float f17, float f18, float f19, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            f16 = 0;
        }
        if ((i16 & 2) != 0) {
            f17 = 0;
        }
        if ((i16 & 4) != 0) {
            f18 = 0;
        }
        if ((i16 & 8) != 0) {
            f19 = 0;
        }
        return h(tVar, f16, f17, f18, f19);
    }
}
