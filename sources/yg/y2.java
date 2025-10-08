package yg;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class y2 extends z2 {

    /* renamed from: a, reason: collision with root package name */
    public List f436550a;

    public static y2 a(long[] jArr) {
        ArrayList arrayList = new ArrayList();
        for (long j16 : jArr) {
            arrayList.add(x2.b(Long.valueOf(j16)));
        }
        y2 y2Var = new y2();
        y2Var.f436550a = arrayList;
        return y2Var;
    }

    public static y2 b() {
        y2 y2Var = new y2();
        y2Var.f436550a = new ArrayList();
        return y2Var;
    }
}
