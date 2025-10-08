package yj5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kk5.z0;
import ph5.n0;
import ph5.p0;
import ti5.v0;

/* loaded from: classes14.dex */
public final class i {

    /* renamed from: a */
    public static final i f437459a = new i();

    public final b a(List list, v0 v0Var, qi5.r rVar) {
        List listQ0 = n0.Q0(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listQ0.iterator();
        while (it.hasNext()) {
            g gVarB = b(it.next(), null);
            if (gVarB != null) {
                arrayList.add(gVarB);
            }
        }
        if (v0Var == null) {
            return new b(arrayList, new h(rVar));
        }
        z0 z0VarR = v0Var.h().r(rVar);
        kotlin.jvm.internal.o.f(z0VarR, "getPrimitiveArrayKotlinType(...)");
        return new d0(arrayList, z0VarR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [yj5.i] */
    public final g b(Object obj, v0 v0Var) {
        if (obj instanceof Byte) {
            return new d(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new a0(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new o(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new y(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            return new e(((Character) obj).charValue());
        }
        if (obj instanceof Float) {
            return new n(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new j(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return new c(((Boolean) obj).booleanValue());
        }
        if (obj instanceof String) {
            return new b0((String) obj);
        }
        if (obj instanceof byte[]) {
            return a(ph5.z.q0((byte[]) obj), v0Var, qi5.r.f337508n);
        }
        boolean z16 = obj instanceof short[];
        int i16 = 0;
        ?? C = p0.f327427d;
        if (z16) {
            short[] sArr = (short[]) obj;
            kotlin.jvm.internal.o.g(sArr, "<this>");
            int length = sArr.length;
            if (length != 0) {
                if (length != 1) {
                    C = new ArrayList(sArr.length);
                    int length2 = sArr.length;
                    while (i16 < length2) {
                        C.add(Short.valueOf(sArr[i16]));
                        i16++;
                    }
                } else {
                    C = ph5.b0.c(Short.valueOf(sArr[0]));
                }
            }
            return a(C, v0Var, qi5.r.f337509o);
        }
        if (obj instanceof int[]) {
            return a(ph5.z.s0((int[]) obj), v0Var, qi5.r.f337510p);
        }
        if (obj instanceof long[]) {
            return a(ph5.z.t0((long[]) obj), v0Var, qi5.r.f337512r);
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            kotlin.jvm.internal.o.g(cArr, "<this>");
            int length3 = cArr.length;
            if (length3 != 0) {
                if (length3 != 1) {
                    C = new ArrayList(cArr.length);
                    int length4 = cArr.length;
                    while (i16 < length4) {
                        C.add(Character.valueOf(cArr[i16]));
                        i16++;
                    }
                } else {
                    C = ph5.b0.c(Character.valueOf(cArr[0]));
                }
            }
            return a(C, v0Var, qi5.r.f337507m);
        }
        if (obj instanceof float[]) {
            return a(ph5.z.r0((float[]) obj), v0Var, qi5.r.f337511q);
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            kotlin.jvm.internal.o.g(dArr, "<this>");
            int length5 = dArr.length;
            if (length5 != 0) {
                if (length5 != 1) {
                    C = new ArrayList(dArr.length);
                    int length6 = dArr.length;
                    while (i16 < length6) {
                        C.add(Double.valueOf(dArr[i16]));
                        i16++;
                    }
                } else {
                    C = ph5.b0.c(Double.valueOf(dArr[0]));
                }
            }
            return a(C, v0Var, qi5.r.f337513s);
        }
        if (!(obj instanceof boolean[])) {
            if (obj == null) {
                return new z();
            }
            return null;
        }
        boolean[] zArr = (boolean[]) obj;
        kotlin.jvm.internal.o.g(zArr, "<this>");
        int length7 = zArr.length;
        if (length7 != 0) {
            if (length7 != 1) {
                C = new ArrayList(zArr.length);
                int length8 = zArr.length;
                while (i16 < length8) {
                    C.add(Boolean.valueOf(zArr[i16]));
                    i16++;
                }
            } else {
                C = ph5.b0.c(Boolean.valueOf(zArr[0]));
            }
        }
        return a(C, v0Var, qi5.r.f337506i);
    }
}
