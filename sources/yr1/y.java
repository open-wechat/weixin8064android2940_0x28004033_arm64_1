package yr1;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.datareport.sample.ScrollSampleUI;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class y extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScrollSampleUI f438939d;

    public y(ScrollSampleUI scrollSampleUI, p pVar) {
        this.f438939d = scrollSampleUI;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) ScrollSampleUI.h).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        TextView textView;
        String str = (String) ((ArrayList) ScrollSampleUI.h).get(i16);
        if (str == null || (textView = (TextView) h3Var.itemView.findViewById(R.id.lq6)) == null) {
            return;
        }
        textView.setText(str);
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Wc(textView);
        if (i16 % 10 == 0) {
            h3Var.itemView.setOnLongClickListener(new w(this));
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).pe(textView, "view_id_" + i16);
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Wd(textView, "data", str);
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).le(textView, 100L);
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).ke(textView, 0.30000001192092896d);
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).ae(textView, 40, 24184);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new x(this, LayoutInflater.from(this.f438939d.getBaseContext()).inflate(R.layout.cgl, viewGroup, false));
    }
}
