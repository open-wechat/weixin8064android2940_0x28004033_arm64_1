package yu1;

import ah0.v;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import ph5.c0;
import ph5.d0;
import wq4.dw3;

/* loaded from: classes10.dex */
public final class r {

    /* renamed from: p, reason: collision with root package name */
    public static final l f439752p = new l(null);

    /* renamed from: q, reason: collision with root package name */
    public static final dw3 f439753q = new dw3();

    /* renamed from: r, reason: collision with root package name */
    public static final dw3 f439754r = new dw3();

    /* renamed from: s, reason: collision with root package name */
    public static final dw3 f439755s = new dw3();

    /* renamed from: t, reason: collision with root package name */
    public static final dw3 f439756t = new dw3();

    /* renamed from: u, reason: collision with root package name */
    public static final dw3 f439757u = new dw3();

    /* renamed from: v, reason: collision with root package name */
    public static final dw3 f439758v = new dw3();

    /* renamed from: a, reason: collision with root package name */
    public final c65.b f439759a;

    /* renamed from: b, reason: collision with root package name */
    public final d f439760b;

    /* renamed from: c, reason: collision with root package name */
    public final int f439761c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f439762d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f439763e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f439764f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f439765g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f439766h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f439767i;

    /* renamed from: j, reason: collision with root package name */
    public byte[] f439768j;

    /* renamed from: k, reason: collision with root package name */
    public int f439769k;

    /* renamed from: l, reason: collision with root package name */
    public final LinkedList f439770l;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f439771m;

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f439772n;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f439773o;

    public r(c65.b lifeCycleKeeper, d callback) {
        kotlin.jvm.internal.o.g(lifeCycleKeeper, "lifeCycleKeeper");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f439759a = lifeCycleKeeper;
        this.f439760b = callback;
        this.f439761c = 2;
        this.f439763e = true;
        this.f439765g = true;
        this.f439769k = 1;
        this.f439770l = new LinkedList();
        this.f439771m = new LinkedList();
        this.f439772n = new LinkedList();
        this.f439773o = new LinkedList();
    }

    public final void a(dw3 info) {
        Object obj;
        Object next;
        kotlin.jvm.internal.o.g(info, "info");
        Iterator it = this.f439770l.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.o.b(((dw3) next).f397704d, info.f397704d)) {
                    break;
                }
            }
        }
        dw3 dw3Var = (dw3) next;
        LinkedList linkedList = this.f439771m;
        Iterator it5 = linkedList.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next2 = it5.next();
            if (kotlin.jvm.internal.o.b(((dw3) next2).f397704d, info.f397704d)) {
                obj = next2;
                break;
            }
        }
        dw3 dw3Var2 = (dw3) obj;
        if (dw3Var != null) {
            if (dw3Var2 == null) {
                linkedList.add(dw3Var);
            }
        } else if (dw3Var2 == null) {
            String str = info.f397704d;
            if (str == null || f439752p.a(info)) {
                linkedList.add(info);
            } else {
                m mVar = new m(this);
                boolean zQ = a3.q();
                c65.b bVar = this.f439759a;
                if (zQ) {
                    new su4.f(bVar, str, mVar);
                } else {
                    new su4.i(bVar, str, mVar);
                }
            }
        }
        d();
    }

    public final void b() {
        m2.j("MicroMsg.StickerPanelData", "loadMore: " + this.f439764f + ", " + this.f439763e, null);
        if (!this.f439763e || this.f439764f) {
            return;
        }
        this.f439764f = true;
        int i16 = this.f439769k;
        byte[] bArr = this.f439762d;
        byte[] bArr2 = this.f439768j;
        c65.b bVar = this.f439759a;
        o oVar = new o(this);
        if (!a3.q()) {
            new su4.n(i16, bArr, bArr2, bVar, oVar);
            return;
        }
        ma5.g gVarJ = new su4.b(i16, bArr, bArr2).j();
        gVarJ.H(new su4.l(oVar));
        if (bVar != null) {
            gVarJ.m(bVar);
        }
    }

    public final void c() {
        StringBuilder sb6 = new StringBuilder("processMore: ");
        LinkedList linkedList = this.f439772n;
        sb6.append(linkedList.size());
        sb6.append(", ");
        LinkedList linkedList2 = this.f439773o;
        sb6.append(linkedList2.size());
        m2.j("MicroMsg.StickerPanelData", sb6.toString(), null);
        LinkedList linkedList3 = new LinkedList();
        int i16 = 0;
        if (linkedList.size() > 0) {
            linkedList3.add(new ou4.d(f439756t, 0, 0, 6, null));
            ArrayList arrayList = new ArrayList(d0.q(linkedList, 10));
            int i17 = 0;
            for (Object obj : linkedList) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    c0.p();
                    throw null;
                }
                arrayList.add(new ou4.d((dw3) obj, i18, 2));
                i17 = i18;
            }
            linkedList3.addAll(arrayList);
            linkedList3.add(new ou4.d(f439757u, 0, 0, 6, null));
        }
        if (linkedList2.size() > 0) {
            linkedList3.add(new ou4.d(f439758v, 0, 0, 6, null));
            ArrayList arrayList2 = new ArrayList(d0.q(linkedList2, 10));
            for (Object obj2 : linkedList2) {
                int i19 = i16 + 1;
                if (i16 < 0) {
                    c0.p();
                    throw null;
                }
                arrayList2.add(new ou4.d((dw3) obj2, i19, 3));
                i16 = i19;
            }
            linkedList3.addAll(arrayList2);
        }
        k kVar = (k) this.f439760b;
        kVar.getClass();
        v.K("StickerPanelCallbackWrapper_onMore", true, new g(kVar, linkedList3));
    }

    public final void d() {
        v.V(new q(this));
    }

    public final void e() {
        LinkedList linkedList = this.f439772n;
        linkedList.clear();
        qu4.e eVar = qu4.e.f340413a;
        LinkedList lensInfoList = qu4.e.f340418f.f398555d;
        kotlin.jvm.internal.o.f(lensInfoList, "lensInfoList");
        linkedList.addAll(lensInfoList);
        m2.j("MicroMsg.StickerPanelData", "updateHistory: " + linkedList.size(), null);
        c();
    }
}
