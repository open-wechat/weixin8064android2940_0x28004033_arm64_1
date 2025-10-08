package yp1;

import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f438303d;

    /* renamed from: e */
    public final /* synthetic */ q f438304e;

    public d(q qVar, int i16) {
        this.f438304e = qVar;
        this.f438303d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        q qVar = this.f438304e;
        ImageButton imageButton = (ImageButton) qVar.f438329b.findViewById(R.id.d8a);
        View viewFindViewById = qVar.f438329b.findViewById(R.id.gu1);
        LinearLayout linearLayout = qVar.f438331d;
        int i16 = this.f438303d;
        if (i16 == 0) {
            linearLayout.setVisibility(8);
            if (qVar.f438336i) {
                View view = qVar.f438329b;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$12", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$12", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            View view2 = qVar.f438329b;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$12", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$12", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (i16 == 1) {
            imageButton.setImageResource(R.raw.editor_style_unpress);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$12", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$12", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = qVar.f438329b;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$12", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$12", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            linearLayout.setVisibility(8);
            return;
        }
        if (i16 == 2) {
            View view4 = qVar.f438329b;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view4, arrayList5.toArray(), "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$12", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$12", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            linearLayout.setVisibility(8);
            return;
        }
        if (i16 != 3) {
            return;
        }
        imageButton.setImageResource(R.raw.editor_style_press);
        ArrayList arrayList6 = new ArrayList();
        ThreadLocal threadLocal5 = je0.c.f279565a;
        arrayList6.add(0);
        Collections.reverse(arrayList6);
        ie0.a.d(viewFindViewById, arrayList6.toArray(), "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$12", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$12", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = qVar.f438329b;
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(0);
        Collections.reverse(arrayList7);
        ie0.a.d(view5, arrayList7.toArray(), "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$12", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$12", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        linearLayout.setVisibility(0);
    }
}
