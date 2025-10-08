package z0;

/* loaded from: classes12.dex */
public abstract class a3 {

    /* renamed from: a */
    public static final s0 f440728a = new s0(q0.Horizontal, 1.0f, new t2(1.0f));

    /* renamed from: b */
    public static final s0 f440729b = new s0(q0.Vertical, 1.0f, new r2(1.0f));

    /* renamed from: c */
    public static final s0 f440730c = new s0(q0.Both, 1.0f, new s2(1.0f));

    /* renamed from: d */
    public static final l3 f440731d = c(v1.a.f377759l, false);

    /* renamed from: e */
    public static final l3 f440732e = c(v1.a.f377758k, false);

    /* renamed from: f */
    public static final l3 f440733f = a(v1.a.f377757j, false);

    /* renamed from: g */
    public static final l3 f440734g = a(v1.a.f377756i, false);

    /* renamed from: h */
    public static final l3 f440735h = b(v1.a.f377751d, false);

    /* renamed from: i */
    public static final l3 f440736i = b(v1.a.f377748a, false);

    public static final l3 a(v1.c cVar, boolean z16) {
        return new l3(q0.Vertical, z16, new u2(cVar), cVar, new v2(cVar, z16));
    }

    public static final l3 b(v1.d dVar, boolean z16) {
        return new l3(q0.Both, z16, new w2(dVar), dVar, new x2(dVar, z16));
    }

    public static final l3 c(v1.b bVar, boolean z16) {
        return new l3(q0.Horizontal, z16, new y2(bVar), bVar, new z2(bVar, z16));
    }

    public static final v1.t d(v1.t defaultMinSize, float f16, float f17) {
        kotlin.jvm.internal.o.g(defaultMinSize, "$this$defaultMinSize");
        boolean z16 = androidx.compose.ui.platform.f3.f6243a;
        return defaultMinSize.p(new i3(f16, f17, androidx.compose.ui.platform.e3.f6234d, null));
    }

    public static v1.t e(v1.t tVar, float f16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            f16 = 1.0f;
        }
        kotlin.jvm.internal.o.g(tVar, "<this>");
        return tVar.p(f16 == 1.0f ? f440730c : new s0(q0.Both, f16, new s2(f16)));
    }

    public static v1.t f(v1.t tVar, float f16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            f16 = 1.0f;
        }
        kotlin.jvm.internal.o.g(tVar, "<this>");
        return tVar.p(f16 == 1.0f ? f440728a : new s0(q0.Horizontal, f16, new t2(f16)));
    }

    public static final v1.t g(v1.t height, float f16) {
        kotlin.jvm.internal.o.g(height, "$this$height");
        boolean z16 = androidx.compose.ui.platform.f3.f6243a;
        return height.p(new d3(0.0f, f16, 0.0f, f16, true, androidx.compose.ui.platform.e3.f6234d, 5, null));
    }

    public static final v1.t h(v1.t size, float f16) {
        kotlin.jvm.internal.o.g(size, "$this$size");
        boolean z16 = androidx.compose.ui.platform.f3.f6243a;
        return size.p(new d3(f16, f16, f16, f16, true, androidx.compose.ui.platform.e3.f6234d, null));
    }

    public static final v1.t i(v1.t size, float f16, float f17) {
        kotlin.jvm.internal.o.g(size, "$this$size");
        boolean z16 = androidx.compose.ui.platform.f3.f6243a;
        return size.p(new d3(f16, f17, f16, f17, true, androidx.compose.ui.platform.e3.f6234d, null));
    }

    public static final v1.t j(v1.t width, float f16) {
        kotlin.jvm.internal.o.g(width, "$this$width");
        boolean z16 = androidx.compose.ui.platform.f3.f6243a;
        return width.p(new d3(f16, 0.0f, f16, 0.0f, true, androidx.compose.ui.platform.e3.f6234d, 10, null));
    }

    public static v1.t k(v1.t tVar, v1.d align, boolean z16, int i16, Object obj) {
        int i17 = i16 & 1;
        v1.d dVar = v1.a.f377751d;
        if (i17 != 0) {
            int i18 = v1.d.f377760a;
            align = dVar;
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        kotlin.jvm.internal.o.g(tVar, "<this>");
        kotlin.jvm.internal.o.g(align, "align");
        int i19 = v1.d.f377760a;
        return tVar.p((!kotlin.jvm.internal.o.b(align, dVar) || z16) ? (!kotlin.jvm.internal.o.b(align, v1.a.f377748a) || z16) ? b(align, z16) : f440736i : f440735h);
    }
}
