package ye4;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;
import tw4.h4;
import tw4.t4;

/* loaded from: classes10.dex */
public class a implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f435229d;

    public a(d dVar) {
        this.f435229d = dVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/ui/BankCardListBottomSheetUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        d dVar = this.f435229d;
        if (i16 >= dVar.f435245f.size() + dVar.f435246g.size()) {
            ie0.a.h(this, "com/tencent/mm/plugin/wallet/ui/BankCardListBottomSheetUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (i16 < dVar.f435245f.size()) {
            h4 h4Var = (h4) ((ArrayList) dVar.f435245f.f367632d).get(i16);
            if (h4Var != null && h4Var.f367662r) {
                ie0.a.h(this, "com/tencent/mm/plugin/wallet/ui/BankCardListBottomSheetUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            }
            t4 t4Var = dVar.f435243d;
            if (t4Var != null) {
                t4Var.onMMMenuItemSelected(h4Var, i16);
            } else {
                h4Var.c();
            }
            dVar.f435252m = i16;
        } else if (dVar.f435246g.size() > 0 && i16 < dVar.f435245f.size() + dVar.f435246g.size()) {
            h4 h4Var2 = (h4) ((ArrayList) dVar.f435246g.f367632d).get(i16 - dVar.f435245f.size());
            if (h4Var2 != null && h4Var2.f367662r) {
                ie0.a.h(this, "com/tencent/mm/plugin/wallet/ui/BankCardListBottomSheetUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            } else {
                t4 t4Var2 = dVar.f435244e;
                if (t4Var2 != null) {
                    t4Var2.onMMMenuItemSelected(h4Var2, i16);
                }
            }
        }
        dVar.f435247h.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/ui/BankCardListBottomSheetUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
