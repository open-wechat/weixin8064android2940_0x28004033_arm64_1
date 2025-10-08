package y62;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.j76;
import wq4.py1;

/* loaded from: classes.dex */
public final class ya implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ za f432250d;

    public ya(za zaVar) {
        this.f432250d = zaVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        oh5.l lVar = (oh5.l) obj;
        Integer numValueOf = Integer.valueOf(((j76) lVar.f319907d).getInteger(1));
        za zaVar = this.f432250d;
        zaVar.f432324u = numValueOf;
        zaVar.f432325v = (String) lVar.f319908e;
        com.tencent.mm.sdk.platformtools.m2.j(zaVar.f432316m, "curTargetType:" + zaVar.f432324u + ", curTaskId:" + zaVar.f432325v, null);
        View view = zaVar.f432318o;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBubbleController$onViewMount$1$1", "onChanged", "(Lkotlin/Pair;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBubbleController$onViewMount$1$1", "onChanged", "(Lkotlin/Pair;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = zaVar.f432322s;
        if (textView != null) {
            py1 py1VarA = py1.a(((j76) lVar.f319907d).getInteger(1));
            kotlin.jvm.internal.o.f(py1VarA, "forNumber(...)");
            int iOrdinal = py1VarA.ordinal();
            String string = iOrdinal != 4 ? iOrdinal != 15 ? iOrdinal != 22 ? iOrdinal != 26 ? iOrdinal != 40 ? iOrdinal != 43 ? iOrdinal != 44 ? iOrdinal != 59 ? iOrdinal != 60 ? "" : zaVar.B3().getString(R.string.mpq) : zaVar.B3().getString(R.string.mpi) : zaVar.B3().getString(R.string.mpt) : zaVar.B3().getString(R.string.mpp) : zaVar.B3().getString(R.string.mpb) : zaVar.B3().getString(R.string.mq4) : zaVar.B3().getString(R.string.mph) : zaVar.B3().getString(R.string.mq7) : zaVar.B3().getString(R.string.mps);
            kotlin.jvm.internal.o.d(string);
            textView.setText(string);
        }
        View view2 = zaVar.f432318o;
        if (view2 != null) {
            view2.post(new xa(zaVar, lVar));
        }
    }
}
