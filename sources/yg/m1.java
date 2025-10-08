package yg;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class m1 extends o2 {

    /* renamed from: e */
    public final /* synthetic */ n1 f436449e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(n1 n1Var, n1 n1Var2, d3 d3Var, d3 d3Var2) {
        super(d3Var, d3Var2);
        this.f436449e = n1Var2;
    }

    @Override // yg.o2
    public d3 a() {
        n1 n1Var = new n1(null);
        int i16 = 0;
        for (Object obj : ((n1) this.f436475b).b()) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                String str = (String) entry.getKey();
                long jLongValue = ((Number) entry.getValue()).longValue();
                n1 n1Var2 = this.f436449e;
                if (((Map) n1Var2.b().get(i16)).containsKey(str)) {
                    Object obj2 = ((Map) n1Var2.b().get(i16)).get(str);
                    kotlin.jvm.internal.o.d(obj2);
                    long jLongValue2 = jLongValue - ((Number) obj2).longValue();
                    if (jLongValue2 < 0) {
                        jLongValue2 = 0;
                    }
                    linkedHashMap.put(str, Long.valueOf(jLongValue2));
                }
            }
            n1Var.b().add(linkedHashMap);
            i16 = i17;
        }
        return n1Var;
    }
}
