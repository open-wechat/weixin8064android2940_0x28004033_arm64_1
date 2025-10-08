package z7;

import android.content.Context;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes14.dex */
public class o implements a {

    /* renamed from: a, reason: collision with root package name */
    public final Context f442272a;

    /* renamed from: b, reason: collision with root package name */
    public final List f442273b = new LinkedList();

    /* renamed from: c, reason: collision with root package name */
    public b f442274c;

    public o(Context context) {
        this.f442272a = context;
    }

    @Override // z7.a
    public void a(h hVar) {
        this.f442274c.b();
        this.f442274c = null;
        List list = this.f442273b;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(hVar);
        }
        ((LinkedList) list).clear();
    }
}
