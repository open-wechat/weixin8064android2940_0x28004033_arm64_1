package zx;

import com.tencent.mm.feature.ecs.jsapi.SelectContactEcsActionHandler$IPCSelectConvParams;
import java.util.Iterator;
import kotlin.Metadata;
import nt0.b2;
import nt0.w1;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lzx/b0;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "Lcom/tencent/mm/feature/ecs/jsapi/SelectContactEcsActionHandler$IPCSelectConvParams;", "<init>", "()V", "plugin-ecs_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class b0 implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(w1.s());
        sb6.append(",");
        Iterator it = b2.g().iterator();
        while (it.hasNext()) {
            sb6.append((String) it.next());
            sb6.append(",");
        }
        return new SelectContactEcsActionHandler$IPCSelectConvParams(sb6.toString());
    }
}
