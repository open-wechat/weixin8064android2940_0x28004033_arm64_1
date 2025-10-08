package zl3;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.k0;
import d05.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class d implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f446169d;

    public d(m mVar) {
        this.f446169d = mVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        List list = (List) obj;
        m mVar = this.f446169d;
        AppCompatActivity activity = mVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        if (((b) z.f207384a.a(activity).a(b.class)).f446163e) {
            mVar.B3().f(true);
        } else {
            mVar.B3().h();
        }
        mVar.B3().k(true);
        mVar.B3().getCommonConfig().f236601c = false;
        if (list == null) {
            mVar.D3();
            return;
        }
        Object value = ((oh5.n) mVar.f446181d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ringtone/history/RingtoneHistoryInfo", "showResultView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/ringtone/history/RingtoneHistoryInfo", "showResultView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        mVar.C3().setVisibility(0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            kotlinx.coroutines.l.d(mVar.getMainScope(), null, null, new c(mVar, (vl3.g) it.next(), null), 3, null);
        }
    }
}
