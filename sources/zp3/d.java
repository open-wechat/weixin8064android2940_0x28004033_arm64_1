package zp3;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.c0;

/* loaded from: classes.dex */
public final class d extends pb3.a {

    /* renamed from: n, reason: collision with root package name */
    public static int f446754n;

    /* renamed from: d, reason: collision with root package name */
    public final String f446755d;

    /* renamed from: e, reason: collision with root package name */
    public final String f446756e;

    /* renamed from: f, reason: collision with root package name */
    public View f446757f;

    /* renamed from: g, reason: collision with root package name */
    public final List f446758g;

    /* renamed from: h, reason: collision with root package name */
    public di5.l f446759h;

    /* renamed from: i, reason: collision with root package name */
    public ViewGroup.LayoutParams f446760i;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup.LayoutParams f446761m;

    public d(String key, int i16, kotlin.jvm.internal.i iVar) {
        key = (i16 & 1) != 0 ? "" : key;
        kotlin.jvm.internal.o.g(key, "key");
        this.f446755d = key;
        String str = "GroupItem@UniqueId_" + f446754n;
        f446754n++;
        this.f446756e = str;
        this.f446758g = new ArrayList();
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        d other = (d) obj;
        kotlin.jvm.internal.o.g(other, "other");
        ArrayList arrayList = (ArrayList) other.f446758g;
        if (arrayList.size() != ((ArrayList) this.f446758g).size()) {
            return false;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            if (!kotlin.jvm.internal.o.b((l) next, r1.get(i16))) {
                arrayList2.add(next);
            }
            i16 = i17;
        }
        return arrayList2.isEmpty();
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        d other = (d) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return 0;
    }

    public final void k(l item) {
        kotlin.jvm.internal.o.g(item, "item");
        m2.j("MicroMsg.GroupListControl", this + ' ' + this.f446755d + " switch addItem: " + item.f446769a, null);
        if (item.f446770b != null) {
            throw new IllegalArgumentException("parent is not null! this item has attach parent: " + item.f446770b);
        }
        item.f446770b = this;
        di5.l lVar = this.f446759h;
        if (lVar != null) {
            lVar.invoke(this);
        }
        ((ArrayList) this.f446758g).add(item);
    }

    public final void m(di5.l notifyCallback) {
        kotlin.jvm.internal.o.g(notifyCallback, "notifyCallback");
        m2.j("MicroMsg.GroupListControl", this + ' ' + this.f446755d + " bindNotifyCallback", null);
        this.f446759h = notifyCallback;
    }

    public final l o(String key) {
        Object next;
        kotlin.jvm.internal.o.g(key, "key");
        Iterator it = this.f446758g.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((l) next).f446769a, key)) {
                break;
            }
        }
        return (l) next;
    }

    @Override // pb3.d
    public String v() {
        String str = this.f446755d;
        return str.length() == 0 ? this.f446756e : str;
    }
}
