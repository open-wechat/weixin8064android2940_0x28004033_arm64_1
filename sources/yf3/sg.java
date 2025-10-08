package yf3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaEntryInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import wt0.a;

/* loaded from: classes8.dex */
public class sg extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final List f435949d;

    /* renamed from: e, reason: collision with root package name */
    public final LayoutInflater f435950e;

    public sg(LayoutInflater layoutInflater, List list) {
        this.f435950e = layoutInflater;
        LinkedList linkedList = new LinkedList();
        this.f435949d = linkedList;
        if (list != null) {
            linkedList.addAll(list);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((LinkedList) this.f435949d).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (WxaAttributes$WxaEntryInfo) ((LinkedList) this.f435949d).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        rg rgVar;
        View viewInflate;
        if (view == null) {
            viewInflate = this.f435950e.inflate(R.layout.f44174g8, viewGroup, false);
            rgVar = new rg(null);
            rgVar.f435912a = (ImageView) viewInflate.findViewById(R.id.h5n);
            rgVar.f435913b = (TextView) viewInflate.findViewById(R.id.l5_);
            rgVar.f435914c = (TextView) viewInflate.findViewById(R.id.mgb);
            rgVar.f435915d = viewInflate.findViewById(R.id.d0v);
            viewInflate.setAccessibilityDelegate(rgVar.f435916e);
            viewInflate.setTag(rgVar);
        } else {
            rgVar = (rg) view.getTag();
            viewInflate = view;
        }
        List list = this.f435949d;
        WxaAttributes$WxaEntryInfo wxaAttributes$WxaEntryInfo = (WxaAttributes$WxaEntryInfo) ((LinkedList) list).get(i16);
        wt0.d0.f417016a.b(rgVar.f435912a, wxaAttributes$WxaEntryInfo.f73011g, a.h(), wt0.q0.f417042d);
        String str = wxaAttributes$WxaEntryInfo.f73009e;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        rgVar.f435913b.setText(str);
        String str2 = wxaAttributes$WxaEntryInfo.f73010f;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            rgVar.f435914c.setVisibility(8);
        } else {
            rgVar.f435914c.setVisibility(0);
            rgVar.f435914c.setText(str2);
            str = str + ", " + str2;
        }
        if (list != null) {
            View view2 = rgVar.f435915d;
            int i17 = ((LinkedList) list).size() + (-1) != i16 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/WxaBindBizInfoUI$AdapterImpl", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/WxaBindBizInfoUI$AdapterImpl", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        rgVar.f435916e.f435882a = str;
        return viewInflate;
    }
}
