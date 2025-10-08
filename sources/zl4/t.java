package zl4;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.o1;
import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.plugin.wenote.ui.nativenote.view.MediaGroupItemCoverView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import tl4.n0;

/* loaded from: classes13.dex */
public final class t extends u {
    public final LinkedList A;

    /* renamed from: y */
    public final oh5.g f446238y;

    /* renamed from: z */
    public final LinkedList f446239z;

    public t(View view, n0 n0Var, tl4.d dVar) {
        super(view, n0Var, dVar);
        this.f446238y = oh5.h.a(new s(this));
        this.f446239z = new LinkedList();
        this.A = new LinkedList();
        is4.a.h(this.itemView.getContext(), R.dimen.dv);
        for (int i16 = 0; i16 < 3; i16++) {
            View viewInflate = LayoutInflater.from(this.itemView.getContext()).inflate(R.layout.c8a, (ViewGroup) o(), false);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.nqi);
            kotlin.jvm.internal.o.d(imageView);
            r rVar = new r(this, imageView, viewInflate);
            this.f446239z.add(rVar);
            LinearLayout linearLayout = this.f446254u;
            MediaGroupItemCoverView mediaGroupItemCoverView = linearLayout instanceof MediaGroupItemCoverView ? (MediaGroupItemCoverView) linearLayout : null;
            if (mediaGroupItemCoverView != null) {
                View view2 = rVar.f446230c;
                kotlin.jvm.internal.o.f(view2, "<get-subCoverView>(...)");
                LinkedList linkedList = mediaGroupItemCoverView.f178066d;
                if (!linkedList.contains(view2)) {
                    linkedList.add(view2);
                }
            }
            o().addView(viewInflate);
            if (i16 != 2) {
                View viewInflate2 = LayoutInflater.from(this.itemView.getContext()).inflate(R.layout.c89, (ViewGroup) o(), false);
                kotlin.jvm.internal.o.e(viewInflate2, "null cannot be cast to non-null type android.widget.LinearLayout");
                LinearLayout linearLayout2 = (LinearLayout) viewInflate2;
                o().addView(linearLayout2);
                LinkedList linkedList2 = this.A;
                linkedList2.add(new m(this, linearLayout2, linkedList2.size() + 1));
            }
            int i17 = 0;
            for (Object obj : this.f446239z) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                r rVar2 = (r) obj;
                WXRTEditText wXRTEditText = i17 == 0 ? this.f446243g : ((m) this.A.get(i17 - 1)).f446219a;
                WXRTEditText wXRTEditText2 = i17 == this.f446239z.size() + (-1) ? this.f446244h : ((m) this.A.get(i17)).f446219a;
                kotlin.jvm.internal.o.d(wXRTEditText);
                kotlin.jvm.internal.o.d(wXRTEditText2);
                rVar2.getClass();
                rVar2.f446233f = wXRTEditText;
                rVar2.f446234g = wXRTEditText2;
                i17 = i18;
            }
        }
        this.f446244h.f177919p1 = this.A.size() + 1;
    }

    @Override // zl4.a
    public int h() {
        return 7;
    }

    @Override // zl4.u, zl4.a
    public void i(pl4.c cVar, int i16, int i17) {
        List list;
        if (cVar != null && (list = cVar.f328361g) != null) {
            ((LinkedList) list).clear();
        }
        Iterator it = this.A.iterator();
        while (it.hasNext()) {
            WXRTEditText wXRTEditText = ((m) it.next()).f446219a;
            wXRTEditText.setPosInDataList(i16);
            if (cVar != null) {
                ((LinkedList) cVar.f328361g).add(wXRTEditText);
            }
        }
        LinkedList<r> linkedList = this.f446239z;
        for (r rVar : linkedList) {
            rVar.f446235h = false;
            View view = rVar.f446232e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteMediaGroupItemHolder$SubItemHolder", "clear", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteMediaGroupItemHolder$SubItemHolder", "clear", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ImageView imageView = rVar.f446228a;
            imageView.setImageDrawable(null);
            imageView.setOnClickListener(new p(rVar));
            imageView.setOnLongClickListener(null);
            rVar.a().setProcessClickListener(new q(rVar));
        }
        pl4.p pVar = cVar instanceof pl4.p ? (pl4.p) cVar : null;
        if (pVar == null) {
            return;
        }
        int i18 = 0;
        for (Object obj : pVar.f328387s) {
            int i19 = i18 + 1;
            if (i18 < 0) {
                ph5.c0.p();
                throw null;
            }
            pl4.c item = (pl4.c) obj;
            Object obj2 = linkedList.get(i18);
            kotlin.jvm.internal.o.f(obj2, "get(...)");
            r rVar2 = (r) obj2;
            kotlin.jvm.internal.o.g(item, "item");
            item.c();
            boolean z16 = item instanceof pl4.f;
            t tVar = rVar2.f446236i;
            ImageView imageView2 = rVar2.f446228a;
            if (z16) {
                pl4.f fVar = (pl4.f) item;
                String str = fVar.f328386r;
                String str2 = fVar.f328389s;
                if (!w6.k(str)) {
                    str = w6.k(str2) ? str2 : null;
                }
                if (tVar.f446193d.f365683q == 3) {
                    if (!w6.k(str2)) {
                        str2 = str;
                    }
                    str = str2;
                }
                imageView2.setImageBitmap(x8.K0(str) ? null : xl4.c.f(str, null));
            } else if (item instanceof pl4.k) {
                pl4.k kVar = (pl4.k) item;
                Bitmap bitmapF = xl4.c.f(kVar.f328369s, null);
                if (bitmapF == null && w6.k(kVar.f328386r) && (bitmapF = o1.b(kVar.f328386r)) != null) {
                    try {
                        if (w6.k(kVar.f328369s)) {
                            w6.h(kVar.f328369s);
                        }
                        wp4.g.a(bitmapF, 60, Bitmap.CompressFormat.JPEG, kVar.f328369s, false);
                    } catch (Exception unused) {
                    }
                }
                imageView2.setImageBitmap(bitmapF);
                View view2 = rVar2.f446232e;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteMediaGroupItemHolder$SubItemHolder", "bindItemForVideoData", "(Lcom/tencent/mm/plugin/wenote/model/datamodel/VideoDataItem;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteMediaGroupItemHolder$SubItemHolder", "bindItemForVideoData", "(Lcom/tencent/mm/plugin/wenote/model/datamodel/VideoDataItem;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            rVar2.a().setProcessClickListener(null);
            imageView2.setOnClickListener(new n(tVar, i16, i18, item));
            imageView2.setOnLongClickListener(new o(i18, i16));
            rVar2.f446235h = true;
            i18 = i19;
        }
        pVar.f328388t = this;
        super.i(pVar, i16, i17);
        if (!pVar.f328363i) {
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                ((r) it5.next()).b(false);
            }
            return;
        }
        int i26 = 0;
        for (Object obj3 : linkedList) {
            int i27 = i26 + 1;
            if (i26 < 0) {
                ph5.c0.p();
                throw null;
            }
            ((r) obj3).b(ul4.u.h().l().f374084d - 1 == i26);
            i26 = i27;
        }
    }

    @Override // zl4.u
    public ul4.d l(View view) {
        return q();
    }

    @Override // zl4.u
    public void n(pl4.c cVar) {
        boolean z16 = false;
        if (cVar != null && cVar.f328356b) {
            z16 = true;
        }
        if (!z16) {
            super.n(cVar);
        } else {
            if (r()) {
                return;
            }
            super.n(cVar);
            r();
        }
    }

    public final LinearLayout o() {
        Object value = this.f446238y.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public final ul4.d p(int i16) {
        LinkedList linkedList = this.f446239z;
        if (i16 == 0) {
            View view = ((r) linkedList.get(0)).f446230c;
            ul4.d dVar = new ul4.d();
            dVar.f374078d = this.f446243g;
            dVar.f374079e = i16;
            dVar.f374080f = view;
            return dVar;
        }
        LinkedList linkedList2 = this.A;
        if (i16 == linkedList2.size() + 1) {
            View view2 = ((r) linkedList.get(linkedList.size() - 1)).f446230c;
            ul4.d dVar2 = new ul4.d();
            dVar2.f374078d = this.f446244h;
            dVar2.f374079e = i16;
            dVar2.f374080f = view2;
            return dVar2;
        }
        int i17 = i16 - 1;
        WXRTEditText wXRTEditText = ((m) linkedList2.get(i17)).f446219a;
        View view3 = ((r) linkedList.get(i17)).f446230c;
        ul4.d dVar3 = new ul4.d();
        dVar3.f374078d = wXRTEditText;
        dVar3.f374079e = i16;
        dVar3.f374080f = view3;
        return dVar3;
    }

    public final ul4.d q() {
        ul4.u uVarH = ul4.u.h();
        if (uVarH.m() == 0) {
            return null;
        }
        int posInDataList = this.f446243g.getPosInDataList();
        ul4.e eVarL = uVarH.l();
        if (eVarL.f374081a == posInDataList && eVarL.f374083c == posInDataList) {
            return p(eVarL.f374084d);
        }
        return null;
    }

    public final boolean r() {
        LinkedList linkedList = this.f446239z;
        boolean z16 = false;
        for (int size = linkedList.size() - 1; -1 < size; size--) {
            Object obj = linkedList.get(size);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            r rVar = (r) obj;
            if (rVar.a().isFocused()) {
                if (rVar.f446235h) {
                    return true;
                }
                z16 = true;
            } else if (z16 && rVar.f446235h) {
                rVar.a().requestFocus();
                return true;
            }
        }
        return false;
    }
}
