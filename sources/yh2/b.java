package yh2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import sf2.j5;
import wq4.o22;
import wq4.p22;
import wq4.zq2;

/* loaded from: classes9.dex */
public class b implements j5, vg2.a {

    /* renamed from: d, reason: collision with root package name */
    public final p22 f436939d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f436940e;

    public b(zq2 themeInfo, p22 container) {
        o.g(themeInfo, "themeInfo");
        o.g(container, "container");
        this.f436939d = container;
        this.f436940e = new ArrayList();
    }

    @Override // vg2.a
    public g a() {
        return this.f436939d.f407003n;
    }

    @Override // vg2.a
    public void b(int i16) {
        this.f436939d.f407001i = i16;
    }

    @Override // vg2.a
    public int c() {
        return this.f436940e.size();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        return ((obj instanceof b) && ((b) obj).f436939d.f406996d == this.f436939d.f406996d) ? 0 : -1;
    }

    @Override // vg2.a
    public void f(g gVar) {
        this.f436939d.f407003n = gVar;
    }

    @Override // vg2.a
    public List g() {
        ArrayList arrayList = new ArrayList();
        LinkedList card_list = this.f436939d.f407000h;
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
        return this.f436939d.f406996d;
    }

    @Override // c75.c
    public int h() {
        return 4;
    }

    @Override // vg2.a
    public int i() {
        return this.f436939d.f406996d;
    }
}
