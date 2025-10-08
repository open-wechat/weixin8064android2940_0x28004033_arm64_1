package yb4;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ph5.c1;
import ph5.h0;
import ph5.n0;
import tb4.n2;
import wk5.i0;

/* loaded from: classes10.dex */
public final class j extends ki3.a implements View.OnClickListener, n2 {

    /* renamed from: f, reason: collision with root package name */
    public final TimeEditorItemContainer f433642f;

    /* renamed from: g, reason: collision with root package name */
    public kj3.a f433643g;

    /* renamed from: h, reason: collision with root package name */
    public gk3.f f433644h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(TimeEditorItemContainer view, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(status, "status");
        this.f433642f = view;
        view.setDeleteStateListener(a.f433620d);
        view.setItemChangeListener(new b(status));
        view.setClickListener(new c(this, status));
        view.setTimeEditClickListener(new d(this));
        view.setShowCaptionDialogListener(new e(status));
        view.setReadTextListener(new f(this, status));
        view.setTimeEditMenuChangeListener(new g(status));
    }

    public static /* synthetic */ void A(j jVar, kj3.a aVar, i1 i1Var, String str, long j16, int i16, Object obj) {
        i1 i1Var2 = (i16 & 2) != 0 ? null : i1Var;
        String str2 = (i16 & 4) != 0 ? null : str;
        if ((i16 & 8) != 0) {
            j16 = -1;
        }
        jVar.z(aVar, i1Var2, str2, j16);
    }

    public static void B(j jVar, kj3.a aVar, mj3.d dVar, String str, long j16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            dVar = null;
        }
        if ((i16 & 4) != 0) {
            str = null;
        }
        if ((i16 & 8) != 0) {
            j16 = -1;
        }
        jVar.getClass();
        m2.j("MicroMsg.MultiEditItemContainerPlugin", "addTimeEditItemData " + aVar + ' ' + dVar + ' ' + str, null);
        if (aVar != null) {
            if (jVar.f433643g == null || !jVar.Q(aVar)) {
                if (dVar != null) {
                    mj3.d.a(aVar.f290587c, dVar, false, false, 6, null);
                }
                if (dVar == null && j16 >= 0) {
                    aVar.f290587c.d(j16, 10000 + j16);
                }
                if (str != null) {
                    aVar.f290588d = str;
                }
                jVar.f433642f.k(aVar);
            }
        }
    }

    public final oh5.l C(List list, List list2) {
        List listT0 = n0.T0(list2);
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((kj3.a) it.next()).f290587c);
        }
        long jB = 0;
        long jB2 = 0;
        for (mj3.d dVar : n0.D0(arrayList, h.f433640d)) {
            if (dVar.c() >= jB2) {
                jB += dVar.b() - dVar.c();
            } else if (dVar.b() > jB2) {
                jB += dVar.b() - jB2;
            }
            jB2 = dVar.b();
            h0.A(listT0, new i(dVar));
        }
        return new oh5.l(Integer.valueOf(list2.size() - ((ArrayList) listT0).size()), Long.valueOf(jB));
    }

    public final void D(boolean z16) {
        m2.j("MicroMsg.MultiEditItemContainerPlugin", "enableGif:" + z16, null);
        this.f433642f.f165898o = z16 ^ true;
    }

    public final ArrayList E() {
        return this.f433642f.getEditorDataList();
    }

    public final int F() {
        Iterator<T> it = this.f433642f.getAllItemViews().iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if (((kj3.n) it.next()) instanceof kj3.l) {
                i16++;
            }
        }
        return i16;
    }

    public final Bitmap G(String cacheId, int i16) {
        kotlin.jvm.internal.o.g(cacheId, "cacheId");
        TimeEditorItemContainer timeEditorItemContainer = this.f433642f;
        ArrayList arrayListL = timeEditorItemContainer.l(cacheId);
        if (arrayListL.isEmpty()) {
            return null;
        }
        gk3.f fVar = new gk3.f(new float[]{timeEditorItemContainer.getLeft(), timeEditorItemContainer.getTop(), timeEditorItemContainer.getRight(), timeEditorItemContainer.getBottom()}, I(), arrayListL, i16, (timeEditorItemContainer.getHeight() * i16) / timeEditorItemContainer.getWidth());
        this.f433644h = fVar;
        fVar.e();
        gk3.f fVar2 = this.f433644h;
        Bitmap bitmapD = fVar2 != null ? fVar2.d(1L) : null;
        gk3.f fVar3 = this.f433644h;
        if (fVar3 != null) {
            fVar3.a();
        }
        this.f433644h = null;
        return bitmapD;
    }

    public final int H() {
        Iterator<T> it = this.f433642f.getAllItemViews().iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if (((kj3.n) it.next()) instanceof kj3.b0) {
                i16++;
            }
        }
        return i16;
    }

    public final float[] I() {
        xh3.n nVar = xh3.n.f423880a;
        Rect rect = xh3.n.f423883d;
        return new float[]{rect.left, rect.top, rect.right, rect.bottom};
    }

    public final void J(float f16, float f17) {
        this.f433642f.getClass();
        Rect rect = xh3.n.f423882c;
        int i16 = (int) f17;
        rect.top = i16;
        rect.bottom = i16 + ((int) f16);
        m2.j("MicroMsg.TimeEditorItemContainer", "initHeightSafeArea safeAreaRect:" + rect, null);
    }

    public final void K(float f16, float f17) {
        this.f433642f.getClass();
        Rect rect = xh3.n.f423882c;
        int i16 = (int) f17;
        rect.left = i16;
        rect.right = i16 + ((int) f16);
        m2.j("MicroMsg.TimeEditorItemContainer", "initWidthSafeArea safeAreaRect:" + rect, null);
    }

    public final String L(List trackList, boolean z16) {
        Object next;
        kotlin.jvm.internal.o.g(trackList, "trackList");
        Iterator it = trackList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long j16 = ((i1) next).f165556l.f296190e;
                do {
                    Object next2 = it.next();
                    long j17 = ((i1) next2).f165556l.f296190e;
                    if (j16 < j17) {
                        next = next2;
                        j16 = j17;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        i1 i1Var = (i1) next;
        long j18 = i1Var != null ? i1Var.f165556l.f296190e : Database.DictDefaultMatchValue;
        List<kj3.a> allEditorData = this.f433642f.getAllEditorData();
        ArrayList<kj3.j> arrayList = new ArrayList();
        for (kj3.a aVar : allEditorData) {
            kj3.j jVar = aVar instanceof kj3.j ? (kj3.j) aVar : null;
            mj3.d dVar = aVar.f290587c;
            dVar.d(dVar.c(), Math.min(aVar.f290587c.b(), j18));
            if (jVar != null) {
                arrayList.add(jVar);
            }
        }
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        for (kj3.j jVar2 : arrayList) {
            arrayList2.add(Long.valueOf(z16 ? 0L : jVar2.f290587c.b() - jVar2.f290587c.c()));
        }
        Map mapK = c1.k(new oh5.l("emojiCount", Integer.valueOf(size)), new oh5.l("emojiStatus", n0.e0(arrayList2, "|", null, null, 0, null, null, 62, null)));
        if (z16) {
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                arrayList3.add(((kj3.j) it5.next()).f290588d);
            }
            mapK.put("useEmojiTrackCount", Integer.valueOf(n0.V0(arrayList3).size()));
            mapK.put("totalDurationMs", 0);
        } else {
            oh5.l lVarC = C(arrayList, trackList);
            mapK.put("useEmojiTrackCount", lVarC.f319907d);
            mapK.put("totalDurationMs", lVarC.f319908e);
        }
        String string = new lf0.g(mapK).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return i0.r(string, ",", ";", false);
    }

    public final String M(List trackList, boolean z16) {
        Object next;
        long jB;
        kotlin.jvm.internal.o.g(trackList, "trackList");
        Iterator it = trackList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long j16 = ((i1) next).f165556l.f296190e;
                do {
                    Object next2 = it.next();
                    long j17 = ((i1) next2).f165556l.f296190e;
                    if (j16 < j17) {
                        next = next2;
                        j16 = j17;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        i1 i1Var = (i1) next;
        long j18 = i1Var != null ? i1Var.f165556l.f296190e : Database.DictDefaultMatchValue;
        List<kj3.a> allEditorData = this.f433642f.getAllEditorData();
        ArrayList<kj3.a0> arrayList = new ArrayList();
        for (kj3.a aVar : allEditorData) {
            kj3.a0 a0Var = aVar instanceof kj3.a0 ? (kj3.a0) aVar : null;
            if (a0Var != null) {
                mj3.d dVar = aVar.f290587c;
                dVar.d(dVar.c(), Math.min(aVar.f290587c.b(), j18));
            } else {
                a0Var = null;
            }
            if (a0Var != null) {
                arrayList.add(a0Var);
            }
        }
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        for (kj3.a0 a0Var2 : arrayList) {
            oh5.l[] lVarArr = new oh5.l[3];
            lVarArr[0] = new oh5.l("font", com.tencent.mm.plugin.vlog.model.x.b(a0Var2.f290595k));
            if (z16) {
                jB = 0;
            } else {
                mj3.d dVar2 = a0Var2.f290587c;
                jB = dVar2.b() - dVar2.c();
            }
            lVarArr[1] = new oh5.l("durationMs", Long.valueOf(jB));
            lVarArr[2] = new oh5.l("isRead", Integer.valueOf(a0Var2.a() ? 1 : 0));
            arrayList2.add(c1.j(lVarArr));
        }
        Map mapK = c1.k(new oh5.l("textCount", Integer.valueOf(size)), new oh5.l("textStatus", arrayList2));
        if (z16) {
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                arrayList3.add(((kj3.a0) it5.next()).f290588d);
            }
            mapK.put("useTextTrackCount", Integer.valueOf(n0.V0(arrayList3).size()));
            mapK.put("totalDurationMs", 0);
        } else {
            oh5.l lVarC = C(arrayList, trackList);
            mapK.put("useTextTrackCount", lVarC.f319907d);
            mapK.put("totalDurationMs", lVarC.f319908e);
        }
        String string = new lf0.g(mapK).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return i0.r(string, ",", ";", false);
    }

    public final void N(boolean z16) {
        TimeEditorItemContainer timeEditorItemContainer = this.f433642f;
        View view = timeEditorItemContainer.f165906w;
        if (view != null) {
            timeEditorItemContainer.p(view, z16);
        }
        if (z16) {
            return;
        }
        this.f433643g = null;
    }

    public final void O(boolean z16) {
        m2.j("MicroMsg.MultiEditItemContainerPlugin", "setFullScreen:" + z16, null);
    }

    public final void P() {
        this.f433642f.t();
    }

    public final boolean Q(kj3.a aVar) {
        kj3.a aVar2 = this.f433643g;
        if (!(aVar2 instanceof kj3.a0) || !(aVar instanceof kj3.a0)) {
            return false;
        }
        kotlin.jvm.internal.o.e(aVar2, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.ui.editor.item.TextItem");
        kj3.a0 a0Var = (kj3.a0) aVar2;
        kj3.a0 item = (kj3.a0) aVar;
        kotlin.jvm.internal.o.g(item, "item");
        a0Var.f290591g = item.f290591g;
        a0Var.f290592h = item.f290592h;
        a0Var.f290593i = item.f290593i;
        a0Var.f290594j = item.f290594j;
        a0Var.f290590f.set(item.f290590f);
        a0Var.f290595k = item.f290595k;
        m2.j("MicroMsg.TextItem", a0Var.toString(), null);
        kj3.a aVar3 = this.f433643g;
        kotlin.jvm.internal.o.d(aVar3);
        this.f433642f.u(aVar3);
        this.f433643g = null;
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/timeedit/MultiEditItemContainerPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/timeedit/MultiEditItemContainerPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void onPause() {
        this.f433642f.m();
    }

    @Override // ki3.r2
    public void onResume() {
        this.f433642f.q();
    }

    @Override // tb4.n2
    public void onVideoPause() {
    }

    @Override // tb4.n2
    public void onVideoPlay() {
        TimeEditorItemContainer timeEditorItemContainer = this.f433642f;
        View view = timeEditorItemContainer.f165906w;
        if (view != null) {
            timeEditorItemContainer.p(view, false);
        }
    }

    @Override // ki3.r2
    public void release() {
        this.f433642f.reset();
    }

    @Override // ki3.r2
    public void reset() {
        this.f433642f.reset();
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f433642f.setVisibility(i16);
    }

    public final void z(kj3.a aVar, i1 i1Var, String str, long j16) {
        StringBuilder sb6 = new StringBuilder("addTimeEditItemData ");
        sb6.append(aVar);
        sb6.append(' ');
        sb6.append(i1Var != null ? i1Var.f165549e : null);
        sb6.append(' ');
        sb6.append(str);
        m2.j("MicroMsg.MultiEditItemContainerPlugin", sb6.toString(), null);
        if (aVar != null) {
            if (this.f433643g == null || !Q(aVar)) {
                if (i1Var != null) {
                    mj3.d.a(aVar.f290587c, i1Var.f165549e, false, false, 6, null);
                }
                if (i1Var == null && j16 >= 0) {
                    aVar.f290587c.d(j16, 10000 + j16);
                }
                if (str != null) {
                    aVar.f290588d = str;
                }
                this.f433642f.k(aVar);
            }
        }
    }
}
