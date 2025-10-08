package zd2;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class m2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p2 f443941d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(p2 p2Var) {
        super(2);
        this.f443941d = p2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean z16;
        HashMap map = (HashMap) obj;
        HashMap map2 = (HashMap) obj2;
        this.f443941d.getClass();
        if (map == null || map2 == null) {
            if ((map == null && map2 != null) || (map != null && map2 == null)) {
                z16 = true;
                break;
            }
            z16 = false;
        } else {
            Set<Map.Entry> setEntrySet = map.entrySet();
            kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
            for (Map.Entry entry : setEntrySet) {
                if (!kotlin.jvm.internal.o.b(entry.getValue(), map2.get(entry.getKey()))) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        }
        return Boolean.valueOf(!z16);
    }
}
