package zr1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public class c extends e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f447205a;

    public c(Object obj) {
        this.f447205a = obj;
    }

    @Override // zr1.d
    public boolean a(Map map) {
        Object next;
        if (map == null) {
            return false;
        }
        Iterator it = map.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (this.f447205a == map.get(next)) {
                break;
            }
        }
        if (next == null) {
            return false;
        }
        map.put(next, "err_long");
        m2.e("Amoeba.ParamsUtils", "[replaceParams] removeKey : " + next, null);
        return true;
    }
}
