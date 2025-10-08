package zk2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import dz0.p7;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class m5 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s5 f445677d;

    public m5(s5 s5Var) {
        this.f445677d = s5Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f445677d.f445787o).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        l5 holder = (l5) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        s5 s5Var = this.f445677d;
        qd2.m0 m0Var = s5Var.f445788p;
        qd2.m0 productInfo = (qd2.m0) ((ArrayList) s5Var.f445787o).get(i16);
        kotlin.jvm.internal.o.g(productInfo, "productInfo");
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.f42748l74);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.l7a);
        TextView textView2 = (TextView) holder.itemView.findViewById(R.id.rfn);
        TextView textView3 = (TextView) holder.itemView.findViewById(R.id.l58);
        TextView textView4 = (TextView) holder.itemView.findViewById(R.id.l7n);
        oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue());
        v52.d5 d5Var = (v52.d5) bv4.n0.c(v52.d5.class);
        LinkedList linkedList = productInfo.f335609y;
        kotlin.jvm.internal.o.f(linkedList, "<get-img_urls>(...)");
        gj0.c cVarA = m1Var.a(((p7) d5Var).aa((String) ph5.n0.X(linkedList), f40.f119622f));
        kotlin.jvm.internal.o.d(imageView);
        ((gj0.b) cVarA).c(imageView);
        textView.setText(productInfo.f335608x);
        kotlin.jvm.internal.o.d(textView3);
        j42.n.c(textView3);
        textView3.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eef, ((p7) ((v52.d5) bv4.n0.c(v52.d5.class))).sa(productInfo.B)));
        textView2.setVisibility(m0Var != null && (productInfo.f335607w > m0Var.f335607w ? 1 : (productInfo.f335607w == m0Var.f335607w ? 0 : -1)) == 0 ? 0 : 8);
        textView4.setText(String.valueOf(productInfo.I));
        holder.itemView.setOnClickListener(new k5(holder.f445643d.f445677d, productInfo));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f45057dt3, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new l5(this, viewInflate);
    }
}
