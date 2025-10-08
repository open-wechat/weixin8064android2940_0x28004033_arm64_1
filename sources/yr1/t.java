package yr1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import bv4.n0;
import com.tencent.mm.plugin.datareport.sample.ScrollSampleUI;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class t extends ArrayAdapter {
    public t(ScrollSampleUI scrollSampleUI, Context context, int i16, int i17, List list) {
        super(context, i16, i17, list);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i16, view, viewGroup);
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Wc(view2);
        if (i16 % 10 == 0) {
            viewGroup.setOnTouchListener(new s(this));
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).pe(view2, "view_id_" + i16);
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Wd(view2, "data", ((ArrayList) ScrollSampleUI.h).get(i16));
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).ae(view2, 40, 24184);
        }
        return view2;
    }
}
