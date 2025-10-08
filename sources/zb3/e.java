package zb3;

import com.tencent.mm.autogen.events.AlbumSelectImageChangeEvent;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import java.util.Map;
import kotlin.jvm.internal.o;
import rg0.j1;
import us4.i;

/* loaded from: classes4.dex */
public final class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        AlbumSelectImageChangeEvent event = (AlbumSelectImageChangeEvent) iEvent;
        o.g(event, "event");
        dl.n nVar = event.f51320g;
        if (nVar.f213634b != 36) {
            return false;
        }
        Map map = ic3.b.f269268a;
        String imagePath = nVar.f213633a;
        o.f(imagePath, "imagePath");
        LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
        if (lifecycleScope == null) {
            return true;
        }
        i.d(lifecycleScope, null, new ic3.a(imagePath, null), 1, null);
        return true;
    }
}
