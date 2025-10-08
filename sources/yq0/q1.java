package yq0;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.util.List;

/* loaded from: classes6.dex */
public final class q1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f438604d;

    /* renamed from: e, reason: collision with root package name */
    public final ij0.i f438605e;

    /* renamed from: f, reason: collision with root package name */
    public di5.p f438606f;

    public q1(List itemDataList) {
        kotlin.jvm.internal.o.g(itemDataList, "itemDataList");
        this.f438604d = itemDataList;
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        this.f438605e = fVar.a();
        this.f438606f = p1.f438600d;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f438604d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) throws Resources.NotFoundException {
        n1 holder = (n1) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        r1 r1Var = (r1) this.f438604d.get(i16);
        r1Var.getClass();
        boolean z16 = r1Var == r1.f438611g;
        String str = r1Var.f438613b;
        String string = z16 ? holder.itemView.getResources().getString(R.string.n1u) : str;
        kotlin.jvm.internal.o.d(string);
        View view = holder.itemView;
        if (r1Var.f438615d) {
            string = view.getResources().getString(R.string.mck, string);
        }
        view.setContentDescription(string);
        holder.f438577d.setBackground(r1Var.f438615d ? h0.a.a(holder.itemView.getContext(), R.drawable.ckg) : null);
        MMRoundCornerImageView mMRoundCornerImageView = holder.f438578e;
        if (z16) {
            mMRoundCornerImageView.setImageResource(R.drawable.cl8);
        } else {
            fj0.e.f229622b.c(r1Var.f438614c, mMRoundCornerImageView, this.f438605e);
        }
        holder.f438579f.setText(str);
        holder.f438580g.setVisibility(r1Var.f438616e ? 0 : 8);
        holder.itemView.setOnClickListener(new o1(this, i16, r1Var));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.dwl, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new n1(this, viewInflate);
    }
}
