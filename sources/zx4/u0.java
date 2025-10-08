package zx4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public final class u0 {

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f448135e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public static final ConcurrentHashMap f448136f = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final o0 f448137a = new o0();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f448138b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f448139c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final xm3.q f448140d;

    public u0() {
        m2.j("MicroMsg.ImageSearchPreviewManager", "ImageSearchPreviewManager init cache size: %d", Integer.valueOf(f448135e.size()));
        this.f448140d = new s0(this);
    }

    public final String a(a aVar) {
        xm3.o oVar;
        xm3.o oVar2;
        xm3.o oVar3;
        StringBuilder sb6 = new StringBuilder();
        String str = null;
        sb6.append((aVar == null || (oVar3 = aVar.f448026a) == null) ? null : Long.valueOf(oVar3.f425342c));
        sb6.append(',');
        sb6.append((aVar == null || (oVar2 = aVar.f448026a) == null) ? null : oVar2.f425343d);
        sb6.append(',');
        if (aVar != null && (oVar = aVar.f448026a) != null) {
            str = oVar.f425344e;
        }
        sb6.append(str);
        return sb6.toString();
    }

    public final void b() {
        HashMap map = this.f448139c;
        map.size();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) ((Map.Entry) it.next()).getKey()).longValue();
            m2.j("MicroMsg.ImageSearchPreviewManager", "cancelPreviewImage session: %d", Long.valueOf(jLongValue));
            ((bo3.p) ((xm3.j) bv4.n0.c(xm3.j.class))).da().a(jLongValue);
        }
        this.f448138b.clear();
    }
}
