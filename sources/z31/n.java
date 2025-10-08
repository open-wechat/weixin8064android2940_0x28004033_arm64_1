package z31;

import android.content.Context;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import lb1.l0;

/* loaded from: classes6.dex */
public final class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p f441323d;

    public n(p pVar) {
        this.f441323d = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f441323d;
        Context context = pVar.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        pVar.f441342x = new l0("", context, pVar.f441344z);
        pVar.f441335q.setAdapter(pVar.f441342x);
        if (pVar.f441344z.size() == 0) {
            pVar.f441333o.setVisibility(8);
            return;
        }
        if (pVar.f441344z.size() == 1) {
            pVar.f441333o.setVisibility(0);
            c2 adapter = pVar.f441335q.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            pVar.f441336r.setText(pVar.getContext().getString(R.string.a3s));
            return;
        }
        pVar.f441333o.setVisibility(0);
        c2 adapter2 = pVar.f441335q.getAdapter();
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
        pVar.f441336r.setText(pVar.getContext().getString(R.string.a3r));
    }
}
