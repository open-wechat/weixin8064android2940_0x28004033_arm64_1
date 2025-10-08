package yr;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public interface b {
    boolean a();

    void b();

    default List c() {
        LinkedList linkedList = new LinkedList();
        Iterator it = g().iterator();
        while (it.hasNext()) {
            linkedList.add(((c) it.next()).b());
        }
        return linkedList;
    }

    d d();

    void e();

    String f();

    List g();

    boolean h();
}
