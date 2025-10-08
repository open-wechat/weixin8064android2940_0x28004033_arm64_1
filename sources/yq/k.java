package yq;

import android.view.View;
import com.tencent.mm.ext.ui.SwipeBackActivity;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import y45.p2;

/* loaded from: classes12.dex */
public abstract class k {

    /* renamed from: a */
    public static j f438418a;

    /* renamed from: b */
    public static final LinkedList f438419b = new LinkedList();

    public static void a(boolean z16, int i16) {
        j jVar = f438418a;
        if (jVar != null) {
            ((com.tencent.mm.plugin.lite.n) jVar).getClass();
            p2.a(z16, i16, true);
        }
        LinkedList linkedList = f438419b;
        if (linkedList.size() <= 0) {
            rc.c.e("MicroMsg.LiteAppSwipeBackHelper", "notifySettle callback stack empty!, open:%B, speed:%d", Boolean.valueOf(z16), Integer.valueOf(i16));
            return;
        }
        i iVar = (i) ((WeakReference) linkedList.get(0)).get();
        if (iVar == null) {
            rc.c.e("MicroMsg.LiteAppSwipeBackHelper", "notifySettle null, open:%B, speed:%d", Boolean.valueOf(z16), Integer.valueOf(i16));
            return;
        }
        SwipeBackActivity swipeBackActivity = (SwipeBackActivity) iVar;
        if (swipeBackActivity.f61855f == null) {
            swipeBackActivity.f61855f = u.a(swipeBackActivity.getWindow(), swipeBackActivity.getSupportActionBar().j());
        }
        View view = swipeBackActivity.f61855f;
        if (z16) {
            g.a(view, i16 <= 0 ? 260L : 130L, 0.0f, 0.0f, null);
        } else {
            g.a(view, i16 <= 0 ? 260L : 130L, (view.getWidth() * (-1)) / 3.5f, 0.0f, null);
        }
        rc.c.d("MicroMsg.LiteAppSwipeBackHelper", "notifySettle, open:%B speed:%d callback:%s", Boolean.valueOf(z16), Integer.valueOf(i16), iVar);
    }

    public static void b(float f16) {
        j jVar = f438418a;
        if (jVar != null) {
            ((com.tencent.mm.plugin.lite.n) jVar).getClass();
            p2.b(f16);
        }
        LinkedList linkedList = f438419b;
        if (linkedList.size() <= 0) {
            rc.c.e("MicroMsg.LiteAppSwipeBackHelper", "notifySwipe callback stack empty!, scrollParent:%f", Float.valueOf(f16));
            return;
        }
        i iVar = (i) ((WeakReference) linkedList.get(0)).get();
        if (iVar == null) {
            rc.c.e("MicroMsg.LiteAppSwipeBackHelper", "notifySwipe null, scrollParent:%f", Float.valueOf(f16));
            return;
        }
        SwipeBackActivity swipeBackActivity = (SwipeBackActivity) iVar;
        swipeBackActivity.onSwipe(f16);
        rc.c.d("MicroMsg.LiteAppSwipeBackHelper", "notifySwipe scrollParent:%f, callback:%s ", Float.valueOf(f16), swipeBackActivity);
    }
}
