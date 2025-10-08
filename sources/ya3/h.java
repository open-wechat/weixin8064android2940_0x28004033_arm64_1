package ya3;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import at2.i;
import bv4.n0;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.vfs.r6;
import da3.i1;
import db3.d0;
import java.util.List;
import kotlin.jvm.internal.o;
import rj.k;
import y10.j0;

/* loaded from: classes10.dex */
public final class h extends r {

    /* renamed from: e, reason: collision with root package name */
    public final f f433468e;

    public h(f listener) {
        o.g(listener, "listener");
        this.f433468e = listener;
    }

    @Override // c75.r
    public int e() {
        return R.layout.c4t;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        c item = (c) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        MMRoundCornerImageView mMRoundCornerImageView = (MMRoundCornerImageView) holder.itemView.findViewById(R.id.f43475o70);
        mMRoundCornerImageView.setRadius(is4.a.b(holder.f20431e, 8));
        a aVar = item.f433459h;
        if (x8.K0(aVar != null ? aVar.f433449c : null)) {
            b bVar = item.f433460i;
            if (!x8.K0(bVar != null ? bVar.f433453a : null)) {
                b bVar2 = item.f433460i;
                String str = bVar2 != null ? bVar2.f433453a : null;
                o.d(str);
                i1 i1Var = i1.f209471a;
                StringBuilder sb6 = new StringBuilder("thumb_");
                byte[] bytes = str.getBytes(wk5.c.f393260a);
                o.f(bytes, "getBytes(...)");
                sb6.append(k.g(bytes));
                String strO = new r6(i1Var.b(sb6.toString())).o();
                o.f(strO, "getAbsolutePath(...)");
                wu0.f fVar = new wu0.f();
                fVar.f417281b = true;
                fVar.f417280a = true;
                fVar.f417285f = strO;
                Object[] objArr = new Object[1];
                b bVar3 = item.f433460i;
                objArr[0] = bVar3 != null ? bVar3.f433453a : null;
                fVar.f417304y = objArr;
                vu0.a aVarB = vu0.a.b();
                b bVar4 = item.f433460i;
                aVarB.h(bVar4 != null ? bVar4.f433453a : null, mMRoundCornerImageView, fVar.a());
            }
        } else {
            a aVar2 = item.f433459h;
            if (aVar2 != null) {
                long j16 = aVar2.f433447a;
                if (-1 == j16) {
                    wu0.f fVar2 = new wu0.f();
                    fVar2.f417280a = true;
                    fVar2.f417288i = 1;
                    vu0.a.b().h(aVar2.f433449c, mMRoundCornerImageView, fVar2.a());
                } else {
                    long j17 = aVar2.f433448b;
                    j0 j0Var = (j0) n0.c(j0.class);
                    String str2 = aVar2.f433449c;
                    if (str2 == null) {
                        str2 = "";
                    }
                    ((i) j0Var).da(mMRoundCornerImageView, 2, str2, "", j16, j17);
                }
            }
        }
        WeImageView weImageView = (WeImageView) holder.itemView.findViewById(R.id.crz);
        weImageView.setVisibility(8);
        if (item.f433456e != 0) {
            weImageView.setVisibility(0);
        }
        weImageView.setOnClickListener(new g(this, i16, item));
        TextView textView = (TextView) holder.itemView.findViewById(R.id.oyt);
        if (item.f433461m > 0) {
            textView.setVisibility(0);
            int i18 = item.f433461m;
            if (i18 < 0) {
                textView.setText("--:--");
            } else {
                int iA = d0.a(i18);
                String strValueOf = String.valueOf(iA % 60);
                if (strValueOf.length() < 2) {
                    strValueOf = "0".concat(strValueOf);
                }
                textView.setText((iA / 60) + ':' + strValueOf);
            }
        } else {
            textView.setVisibility(8);
        }
        int i19 = item.f433462n;
        if (i19 != -1) {
            holder.itemView.setBackgroundResource(i19);
        } else {
            holder.itemView.setBackground(null);
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
