package yy0;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class c extends q3 {
    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (rg0.j1.a()) {
            eo.j jVar = new eo.j();
            HashSet hashSet = e.f440396a;
            int size = hashSet.size();
            boolean z16 = Boolean.parseBoolean(message.obj.toString());
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((yz0.f) it.next()).a(z16);
            }
            e.f440396a.clear();
            m2.j("MicroMsg.AddrBookSyncHelper", "callBackHandler setSize:%d time:%d", Integer.valueOf(size), Long.valueOf(jVar.a()));
        }
    }
}
