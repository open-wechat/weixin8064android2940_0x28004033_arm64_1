package z6;

import bm5.m;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public abstract class b {
    public static final Object a(k6.c cVar, Object data) {
        o.g(cVar, "<this>");
        o.g(data, "data");
        List list = cVar.f286534b;
        int size = list.size() - 1;
        if (size >= 0) {
            int i16 = 0;
            while (true) {
                int i17 = i16 + 1;
                oh5.l lVar = (oh5.l) list.get(i16);
                s6.b bVar = (s6.b) lVar.f319907d;
                if (((Class) lVar.f319908e).isAssignableFrom(data.getClass()) && bVar.a(data)) {
                    data = bVar.d(data);
                }
                if (i17 > size) {
                    break;
                }
                i16 = i17;
            }
        }
        return data;
    }

    public static final o6.g b(k6.c cVar, Object data, m source, String str) {
        Object obj;
        o.g(cVar, "<this>");
        o.g(data, "data");
        o.g(source, "source");
        List list = cVar.f286536d;
        int size = list.size() - 1;
        if (size >= 0) {
            int i16 = 0;
            while (true) {
                int i17 = i16 + 1;
                obj = list.get(i16);
                if (((o6.g) obj).a(source, str)) {
                    break;
                }
                if (i17 > size) {
                    break;
                }
                i16 = i17;
            }
            obj = null;
        } else {
            obj = null;
        }
        o6.g gVar = (o6.g) obj;
        if (gVar != null) {
            return gVar;
        }
        throw new IllegalStateException(o.m("Unable to decode data. No decoder supports: ", data).toString());
    }

    public static final q6.g c(k6.c cVar, Object data) {
        Object obj;
        o.g(cVar, "<this>");
        o.g(data, "data");
        List list = cVar.f286535c;
        int size = list.size() - 1;
        if (size >= 0) {
            int i16 = 0;
            while (true) {
                int i17 = i16 + 1;
                obj = list.get(i16);
                oh5.l lVar = (oh5.l) obj;
                if (((Class) lVar.f319908e).isAssignableFrom(data.getClass()) && ((q6.g) lVar.f319907d).a(data)) {
                    break;
                }
                if (i17 > size) {
                    break;
                }
                i16 = i17;
            }
            obj = null;
        } else {
            obj = null;
        }
        oh5.l lVar2 = (oh5.l) obj;
        if (lVar2 != null) {
            return (q6.g) lVar2.f319907d;
        }
        throw new IllegalStateException(o.m("Unable to fetch data. No fetcher supports: ", data).toString());
    }
}
