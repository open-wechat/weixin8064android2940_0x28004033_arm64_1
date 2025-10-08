package yq0;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public final class u extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f438634d;

    /* renamed from: e, reason: collision with root package name */
    public final ij0.i f438635e;

    /* renamed from: f, reason: collision with root package name */
    public int f438636f;

    /* renamed from: g, reason: collision with root package name */
    public di5.p f438637g;

    public u(List beautyItemList) {
        kotlin.jvm.internal.o.g(beautyItemList, "beautyItemList");
        this.f438634d = beautyItemList;
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        this.f438635e = fVar.a();
        this.f438636f = -1;
        this.f438637g = t.f438628d;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f438634d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        x xVar = (x) this.f438634d.get(i16);
        if (xVar instanceof w) {
            return 0;
        }
        if (xVar instanceof v) {
            return 1;
        }
        throw new oh5.j();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16) throws Resources.NotFoundException {
        String string;
        int i17;
        kotlin.jvm.internal.o.g(holder, "holder");
        x xVar = (x) this.f438634d.get(i16);
        if (xVar instanceof w) {
            w wVar = (w) xVar;
            string = wVar.a() ? holder.itemView.getResources().getString(R.string.mcm) : wVar.f438652c;
        } else {
            if (!(xVar instanceof v)) {
                throw new oh5.j();
            }
            string = holder.itemView.getResources().getString(((v) xVar).f438642b);
        }
        kotlin.jvm.internal.o.d(string);
        View view = holder.itemView;
        if (xVar.f438660a) {
            string = view.getResources().getString(R.string.mck, string);
        }
        view.setContentDescription(string);
        if (!(holder instanceof p)) {
            if (holder instanceof o) {
                o oVar = (o) holder;
                oVar.f438583e.setBackground(i16 == this.f438636f ? h0.a.a(holder.itemView.getContext(), R.drawable.ckg) : null);
                v vVar = (v) xVar;
                MMRoundCornerImageView mMRoundCornerImageView = oVar.f438584f;
                mMRoundCornerImageView.setBackgroundResource(R.drawable.ckf);
                mMRoundCornerImageView.setImageResource(vVar.f438643c);
                mMRoundCornerImageView.setOnClickListener(new s(this, i16, xVar));
                oVar.f438585g.setText(oVar.f438582d.getString(vVar.f438642b));
                View view2 = oVar.f438586h;
                i17 = (vVar.f438645e > vVar.f438644d ? 1 : (vVar.f438645e == vVar.f438644d ? 0 : -1)) == 0 ? 4 : 0;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i17));
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/BeautyAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/BeautyAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            return;
        }
        p pVar = (p) holder;
        pVar.f438594e.setBackground(i16 == this.f438636f ? h0.a.a(holder.itemView.getContext(), R.drawable.ckg) : null);
        w wVar2 = (w) xVar;
        pVar.f438596g.setText(wVar2.f438652c);
        boolean zA = wVar2.a();
        ProgressBar progressBar = pVar.f438598i;
        MMRoundCornerImageView mMRoundCornerImageView2 = pVar.f438595f;
        if (zA) {
            mMRoundCornerImageView2.setImageResource(R.drawable.cl8);
            progressBar.setVisibility(8);
        } else {
            fj0.e eVar = fj0.e.f229621a;
            fj0.e.f229622b.c(wVar2.f438653d, mMRoundCornerImageView2, this.f438635e);
            progressBar.setVisibility(wVar2.f438654e ? 0 : 8);
        }
        mMRoundCornerImageView2.setOnClickListener(new r(this, i16, xVar));
        View view3 = pVar.f438597h;
        i17 = wVar2.f438660a ? 0 : 4;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i17));
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/BeautyAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/BeautyAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.dwj, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new o(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.dwi, parent, false);
        kotlin.jvm.internal.o.d(viewInflate2);
        return new p(this, viewInflate2);
    }

    public final void v(boolean z16) {
        ArrayList arrayList = new ArrayList();
        List list = this.f438634d;
        for (Object obj : list) {
            if (((x) obj) instanceof w) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((x) obj2) instanceof v) {
                arrayList2.add(obj2);
            }
        }
        int size2 = arrayList2.size();
        ph5.h0.A(list, q.f438602d);
        if (z16) {
            notifyItemRangeRemoved(size, size2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean w() {
        /*
            r5 = this;
            java.util.List r0 = r5.f438634d
            boolean r1 = r0 instanceof java.util.Collection
            r2 = 0
            if (r1 == 0) goto Le
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Le
            goto L38
        Le:
            java.util.Iterator r0 = r0.iterator()
        L12:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L38
            java.lang.Object r1 = r0.next()
            yq0.x r1 = (yq0.x) r1
            boolean r3 = r1 instanceof yq0.v
            r4 = 1
            if (r3 == 0) goto L34
            yq0.v r1 = (yq0.v) r1
            float r3 = r1.f438645e
            float r1 = r1.f438644d
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L2f
            r1 = r4
            goto L30
        L2f:
            r1 = r2
        L30:
            if (r1 != 0) goto L34
            r1 = r4
            goto L35
        L34:
            r1 = r2
        L35:
            if (r1 == 0) goto L12
            r2 = r4
        L38:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: yq0.u.w():boolean");
    }

    public final void x() {
        int i16 = 0;
        for (Object obj : this.f438634d) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            x xVar = (x) obj;
            if ((xVar instanceof v) && xVar.f438660a) {
                xVar.f438660a = false;
                notifyItemChanged(i16);
            }
            i16 = i17;
        }
    }
}
