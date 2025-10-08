package yl3;

import java.util.Comparator;
import java.util.List;

/* loaded from: classes3.dex */
public final class l implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f437681d;

    public l(List list) {
        this.f437681d = list;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        List list = this.f437681d;
        return rh5.a.b(Integer.valueOf(list.indexOf((vl3.g) obj)), Integer.valueOf(list.indexOf((vl3.g) obj2)));
    }
}
