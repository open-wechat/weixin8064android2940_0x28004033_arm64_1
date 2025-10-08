package zq;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes5.dex */
public enum f2 implements h {
    INSTANCE;


    /* renamed from: d */
    public final Map f446836d = new ConcurrentHashMap(4120);

    f2() {
    }

    public i a(Class cls) {
        Map map = this.f446836d;
        i iVarA = (i) ((ConcurrentHashMap) map).get(cls);
        if (iVarA == null) {
            iVarA = a.INSTANCE;
            r[] rVarArr = {s.INSTANCE};
            while (true) {
                r rVar = rVarArr[0];
                if (rVar == null) {
                    break;
                }
                iVarA = rVar.a(cls, rVarArr);
            }
            ((ConcurrentHashMap) map).put(cls, iVarA);
        }
        return iVarA;
    }
}
