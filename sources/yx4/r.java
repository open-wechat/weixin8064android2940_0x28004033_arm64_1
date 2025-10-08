package yx4;

import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class r extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f440315d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f440316e;

    public r(ArrayList sugList, di5.l callback) {
        kotlin.jvm.internal.o.g(sugList, "sugList");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f440315d = sugList;
        this.f440316e = callback;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f440315d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        p holder = (p) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f440315d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        holder.f440312d.setText((CharSequence) ((Pair) obj).first);
        holder.itemView.setOnClickListener(new q(this, i16));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.bme, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new p(viewInflate);
    }
}
