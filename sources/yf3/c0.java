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
public class c0 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final List f435438d;

    /* renamed from: e, reason: collision with root package name */
    public final LayoutInflater f435439e;

    public c0(LayoutInflater layoutInflater, List list) {
        this.f435439e = layoutInflater;
        LinkedList linkedList = new LinkedList();
        this.f435438d = linkedList;
        if (list != null) {
            linkedList.addAll(list);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((LinkedList) this.f435438d).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (WxaAttributes$WxaEntryInfo) ((LinkedList) this.f435438d).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        b0 b0Var;
        if (view == null) {
            view = this.f435439e.inflate(R.layout.f44146fg, viewGroup, false);
            b0Var = new b0(null);
            b0Var.f435387a = (ImageView) view.findViewById(R.id.h5n);
            b0Var.f435388b = (TextView) view.findViewById(R.id.l5_);
            b0Var.f435389c = view.findViewById(R.id.d0v);
            view.setTag(b0Var);
        } else {
            b0Var = (b0) view.getTag();
        }
        List list = this.f435438d;
        WxaAttributes$WxaEntryInfo wxaAttributes$WxaEntryInfo = (WxaAttributes$WxaEntryInfo) ((LinkedList) list).get(i16);
        wt0.d0.f417016a.b(b0Var.f435387a, wxaAttributes$WxaEntryInfo.f73011g, a.h(), wt0.q0.f417042d);
        TextView textView = b0Var.f435388b;
        String str = wxaAttributes$WxaEntryInfo.f73009e;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        if (list != null) {
            View view2 = b0Var.f435389c;
            int i17 = ((LinkedList) list).size() + (-1) == i16 ? 8 : 0;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/BizBindWxaInfoUI$AdapterImpl", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/BizBindWxaInfoUI$AdapterImpl", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return view;
    }
}
