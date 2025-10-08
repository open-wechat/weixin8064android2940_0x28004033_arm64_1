package yh2;

import androidx.lifecycle.c1;
import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.protocal.protobuf.FinderObject;
import d05.u;
import dz0.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import sf2.j5;
import wq4.o22;
import wq4.p22;

/* loaded from: classes9.dex */
public final class c implements j5, vg2.a {

    /* renamed from: d */
    public final String f436941d;

    /* renamed from: e */
    public final p22 f436942e;

    /* renamed from: f */
    public ArrayList f436943f;

    /* renamed from: g */
    public final wh2.b f436944g;

    public c(String themeId, p22 container) {
        o.g(themeId, "themeId");
        o.g(container, "container");
        this.f436941d = themeId;
        this.f436942e = container;
        this.f436943f = new ArrayList();
        c1 c1VarA = u.f207372a.e(w6.class).a(wh2.b.class);
        o.f(c1VarA, "get(...)");
        this.f436944g = (wh2.b) c1VarA;
    }

    @Override // vg2.a
    public g a() {
        return this.f436942e.f407003n;
    }

    @Override // vg2.a
    public void b(int i16) {
        this.f436942e.f407001i = i16;
    }

    @Override // vg2.a
    public int c() {
        return this.f436943f.size();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        return ((obj instanceof c) && o.b(((c) obj).f436941d, this.f436941d)) ? 0 : -1;
    }

    @Override // vg2.a
    public void f(g gVar) {
        this.f436942e.f407003n = gVar;
    }

    @Override // vg2.a
    public List g() {
        ArrayList arrayList = new ArrayList();
        LinkedList card_list = this.f436942e.f407000h;
        o.f(card_list, "card_list");
        Iterator it = card_list.iterator();
        while (it.hasNext()) {
            FinderObject finderObject = (FinderObject) ((o22) it.next()).getCustom(2);
            if (finderObject != null) {
                arrayList.add(Long.valueOf(finderObject.getId()));
            }
        }
        return arrayList;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return -4999;
    }

    @Override // vg2.a
    public int i() {
        return this.f436942e.f406996d;
    }
}
