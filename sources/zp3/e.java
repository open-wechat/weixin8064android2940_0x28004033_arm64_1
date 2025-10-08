package zp3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import ph5.c0;

/* loaded from: classes.dex */
public final class e extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.clj;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        boolean z17;
        d item = (d) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        item.f446757f = itemView;
        m2.j("MicroMsg.GroupListControl", item + " onBindView", null);
        LinearLayout linearLayout = (LinearLayout) itemView.findViewById(R.id.gu_);
        linearLayout.removeAllViews();
        List list2 = item.f446758g;
        if ((list2 instanceof Collection) && ((ArrayList) list2).isEmpty()) {
            z17 = true;
        } else {
            Iterator it = ((ArrayList) list2).iterator();
            while (it.hasNext()) {
                if (!((l) it.next()).f446772d) {
                    z17 = false;
                    break;
                }
            }
            z17 = true;
        }
        if (z17) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(itemView, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/widget/GroupItem", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            itemView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(itemView, "com/tencent/mm/plugin/setting/ui/widget/GroupItem", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (kotlin.jvm.internal.o.b(itemView.getLayoutParams(), item.f446761m)) {
                return;
            }
            item.f446761m = new ViewGroup.LayoutParams(0, 0);
            item.f446760i = itemView.getLayoutParams();
            itemView.setLayoutParams(item.f446761m);
            return;
        }
        ViewGroup.LayoutParams layoutParams = item.f446760i;
        if (layoutParams != null) {
            itemView.setLayoutParams(layoutParams);
            item.f446760i = null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(itemView, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/widget/GroupItem", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        itemView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(itemView, "com/tencent/mm/plugin/setting/ui/widget/GroupItem", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Iterator it5 = ((ArrayList) list2).iterator();
        int i18 = 0;
        while (it5.hasNext()) {
            Object next = it5.next();
            int i19 = i18 + 1;
            if (i18 < 0) {
                c0.p();
                throw null;
            }
            l lVar = (l) next;
            if (!lVar.f446772d) {
                if (i18 != 0) {
                    Context context = itemView.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    View viewInflate = ad.b(context).inflate(R.layout.cli, (ViewGroup) null, false);
                    kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
                    linearLayout.addView(viewInflate);
                }
                Context context2 = itemView.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                View viewA = lVar.a(context2);
                ViewParent parent = viewA.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(viewA);
                }
                Context context3 = itemView.getContext();
                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                linearLayout.addView(lVar.a(context3));
            }
            i18 = i19;
        }
    }
}
