package yh;

import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final /* synthetic */ class p$$i implements f4.a {
    @Override // f4.a
    public final void accept(Object obj) {
        Map map = (Map) obj;
        List list = nh.p.f311292c;
        for (int i16 = 0; i16 < list.size(); i16++) {
            List list2 = (List) list.get(i16);
            for (int i17 = 0; i17 < list2.size(); i17++) {
                f4.d dVar = (f4.d) list2.get(i17);
                map.put("net-info-type-" + i16 + "-" + i17, dVar.f225778a);
                map.put("net-info-name-" + i16 + "-" + i17, dVar.f225779b);
            }
        }
    }
}
