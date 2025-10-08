package ym2;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.q0;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.view.FinderBaseMediaBanner;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import oh5.f0;
import ph5.n0;
import sf2.j5;
import wq4.q04;

/* loaded from: classes2.dex */
public final class b extends n {

    /* renamed from: u */
    public boolean f437787u;

    /* renamed from: v */
    public WeakReference f437788v;

    /* renamed from: w */
    public WeakReference f437789w;

    public b() {
        String str = "FinderColumnFeedSelectorAdapter@" + hashCode();
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.f437811a = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:265:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x03f5 A[LOOP:2: B:312:0x01cb->B:414:0x03f5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:449:0x040d A[EDGE_INSN: B:449:0x040d->B:416:0x040d BREAK  A[LOOP:2: B:312:0x01cb->B:414:0x03f5], SYNTHETIC] */
    @Override // ym2.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(java.util.Set r38, boolean r39, java.lang.String r40) {
        /*
            Method dump skipped, instructions count: 1290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ym2.b.e(java.util.Set, boolean, java.lang.String):void");
    }

    @Override // ym2.n
    public q0 j(int i16, s0 s0Var) {
        s0 s0Var2;
        f0 f0Var;
        LinkedList<q04> mediaList;
        q04 q04Var;
        if (s0Var == null) {
            RecyclerView recyclerView = this.f437813c;
            h3 h3VarP0 = recyclerView != null ? recyclerView.p0(0, false) : null;
            s0Var2 = h3VarP0 instanceof s0 ? (s0) h3VarP0 : null;
        } else {
            s0Var2 = s0Var;
        }
        if (s0Var2 == null) {
            m2.s(this.f437811a, "handleOnPageSelected return for holder:" + s0Var2 + " position:0", null);
            return null;
        }
        Object obj = s0Var2.f20435i;
        j5 j5Var = obj instanceof j5 ? (j5) obj : null;
        if (j5Var == null) {
            m2.s(this.f437811a, "handleOnPageSelected return for item:" + j5Var + " position:0", null);
            return null;
        }
        FeedData feedDataO = o(j5Var);
        q0 q0Var = new q0(false, 0L, null, null, 0, 0, null, null, 255, null);
        q0Var.f97004e = j5Var.h();
        q0Var.f97005f = 0;
        q0Var.f97006g = s0Var2;
        q0Var.f97001b = j5Var.getItemId();
        q0Var.f97003d = feedDataO;
        q0Var.f97007h = j5Var;
        View viewN = s0Var2.n(R.id.fs3);
        LinkedList<q04> mediaList2 = feedDataO != null ? feedDataO.getMediaList() : null;
        if (viewN == null || mediaList2 == null) {
            f0Var = null;
        } else {
            FinderBaseMediaBanner finderBaseMediaBanner = (FinderBaseMediaBanner) viewN;
            if (finderBaseMediaBanner.getFocusPosition() >= 0 && finderBaseMediaBanner.getFocusPosition() < mediaList2.size()) {
                q04 q04Var2 = (q04) n0.Y(mediaList2, finderBaseMediaBanner.getFocusPosition());
                String string = q04Var2 != null ? q04Var2.getString(9) : null;
                if (string == null) {
                    string = "";
                }
                q0Var.f97002c = string;
            }
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            String string2 = (feedDataO == null || (mediaList = feedDataO.getMediaList()) == null || (q04Var = (q04) n0.Y(mediaList, 0)) == null) ? null : q04Var.getString(9);
            q0Var.f97002c = string2 != null ? string2 : "";
        }
        return q0Var;
    }
}
