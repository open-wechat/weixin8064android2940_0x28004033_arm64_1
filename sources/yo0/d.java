package yo0;

import java.util.ArrayList;
import kotlin.jvm.internal.o;
import ph5.q;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f438116a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final q f438117b = new q();

    public final void a(f change) {
        o.g(change, "change");
        ArrayList arrayList = this.f438116a;
        if (arrayList.contains(change)) {
            return;
        }
        arrayList.add(change);
    }
}
