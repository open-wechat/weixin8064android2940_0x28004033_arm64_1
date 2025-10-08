package yq0;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.util.List;

/* loaded from: classes6.dex */
public final class a3 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f438467d;

    /* renamed from: e, reason: collision with root package name */
    public final ij0.i f438468e;

    /* renamed from: f, reason: collision with root package name */
    public di5.p f438469f;

    public a3(List itemDataList) {
        kotlin.jvm.internal.o.g(itemDataList, "itemDataList");
        this.f438467d = itemDataList;
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        this.f438468e = fVar.a();
        this.f438469f = z2.f438676d;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f438467d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) throws Resources.NotFoundException {
        x2 holder = (x2) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        b3 b3Var = (b3) this.f438467d.get(i16);
        b3Var.getClass();
        boolean z16 = b3Var == b3.f438475g;
        String str = b3Var.f438477b;
        String string = z16 ? holder.itemView.getResources().getString(R.string.n1v) : str;
        kotlin.jvm.internal.o.d(string);
        View view = holder.itemView;
        if (b3Var.f438479d) {
            string = view.getResources().getString(R.string.mck, string);
        }
        view.setContentDescription(string);
        holder.f438662d.setBackground(b3Var.f438479d ? h0.a.a(holder.itemView.getContext(), R.drawable.ckg) : null);
        MMRoundCornerImageView mMRoundCornerImageView = holder.f438663e;
        if (z16) {
            mMRoundCornerImageView.setImageResource(R.drawable.cl8);
        } else {
            fj0.e.f229622b.c(b3Var.f438478c, mMRoundCornerImageView, this.f438468e);
        }
        holder.f438664f.setText(str);
        holder.f438665g.setVisibility(b3Var.f438480e ? 0 : 8);
        holder.itemView.setOnClickListener(new y2(this, i16, b3Var));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.dwp, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new x2(this, viewInflate);
    }
}
