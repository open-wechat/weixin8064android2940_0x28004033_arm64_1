package zq1;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final List f446966a;

    /* renamed from: b, reason: collision with root package name */
    public final tq1.b f446967b;

    /* renamed from: c, reason: collision with root package name */
    public final fr1.b f446968c;

    public c(b bVar, a aVar) {
        ArrayList arrayList = new ArrayList();
        this.f446966a = arrayList;
        this.f446968c = new fr1.a();
        if (bVar != null) {
            List list = bVar.f446963a;
            if (list != null && ((ArrayList) list).size() > 0) {
                arrayList.addAll(list);
            }
            fr1.b bVar2 = bVar.f446965c;
            if (bVar2 != null) {
                this.f446968c = bVar2;
            }
            this.f446967b = bVar.f446964b;
        }
    }
}
