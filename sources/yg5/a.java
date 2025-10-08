package yg5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f436643a;

    /* renamed from: b, reason: collision with root package name */
    public int f436644b;

    /* renamed from: c, reason: collision with root package name */
    public int f436645c;

    /* renamed from: d, reason: collision with root package name */
    public int f436646d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f436647e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f436648f = new ArrayList();

    public final HashMap a() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f436648f.iterator();
        while (it.hasNext()) {
            arrayList.add(((a) it.next()).a());
        }
        HashMap map = new HashMap();
        map.put("left", Integer.valueOf(this.f436643a));
        map.put("top", Integer.valueOf(this.f436644b));
        map.put("width", Integer.valueOf(this.f436645c));
        map.put("height", Integer.valueOf(this.f436646d));
        map.put("datas", this.f436647e);
        map.put("childs", arrayList);
        return map;
    }
}
