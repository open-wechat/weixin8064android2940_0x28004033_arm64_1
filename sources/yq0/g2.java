package yq0;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.util.List;

/* loaded from: classes6.dex */
public final class g2 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f438519d;

    /* renamed from: e, reason: collision with root package name */
    public final ij0.i f438520e;

    /* renamed from: f, reason: collision with root package name */
    public di5.p f438521f;

    public g2(List itemDataList) {
        kotlin.jvm.internal.o.g(itemDataList, "itemDataList");
        this.f438519d = itemDataList;
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        this.f438520e = fVar.a();
        this.f438521f = f2.f438507d;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f438519d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) throws Resources.NotFoundException {
        d2 holder = (d2) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        i2 i2Var = (i2) this.f438519d.get(i16);
        boolean zA = i2Var.a();
        String str = i2Var.f438534b;
        String string = zA ? holder.itemView.getResources().getString(R.string.mcn) : str;
        kotlin.jvm.internal.o.d(string);
        View view = holder.itemView;
        if (i2Var.f438536d) {
            string = view.getResources().getString(R.string.mck, string);
        }
        view.setContentDescription(string);
        holder.f438493d.setBackground(i2Var.f438536d ? h0.a.a(holder.itemView.getContext(), R.drawable.ckg) : null);
        MMRoundCornerImageView mMRoundCornerImageView = holder.f438494e;
        if (zA) {
            mMRoundCornerImageView.setImageResource(R.drawable.cl8);
        } else {
            fj0.e.f229622b.c(i2Var.f438535c, mMRoundCornerImageView, this.f438520e);
        }
        holder.f438495f.setText(str);
        holder.itemView.setOnClickListener(new e2(this, i16, i2Var));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.dwn, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new d2(this, viewInflate);
    }
}
