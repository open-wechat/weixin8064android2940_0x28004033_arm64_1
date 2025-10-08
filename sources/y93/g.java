package y93;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class g implements b {

    /* renamed from: f, reason: collision with root package name */
    public static long f433249f;

    /* renamed from: e, reason: collision with root package name */
    public final List f433250e;

    public g(List list) {
        ArrayList arrayList = new ArrayList(10);
        this.f433250e = arrayList;
        if (list == null || list.isEmpty()) {
            return;
        }
        arrayList.addAll(list);
    }
}
