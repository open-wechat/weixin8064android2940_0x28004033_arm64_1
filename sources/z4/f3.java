package z4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public final class f3 {

    /* renamed from: e, reason: collision with root package name */
    public static final f3 f441493e = new f3(i1.f441569f);

    /* renamed from: a, reason: collision with root package name */
    public final List f441494a;

    /* renamed from: b, reason: collision with root package name */
    public int f441495b;

    /* renamed from: c, reason: collision with root package name */
    public int f441496c;

    /* renamed from: d, reason: collision with root package name */
    public int f441497d;

    public f3(i1 insertEvent) {
        kotlin.jvm.internal.o.g(insertEvent, "insertEvent");
        List list = insertEvent.f441572b;
        this.f441494a = ph5.n0.T0(list);
        Iterator it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((x4) it.next()).f441822b.size();
        }
        this.f441495b = size;
        this.f441496c = insertEvent.f441573c;
        this.f441497d = insertEvent.f441574d;
    }

    public final z4 a(int i16) {
        List list;
        ArrayList arrayList;
        int iIntValue = i16 - this.f441496c;
        int i17 = 0;
        while (true) {
            list = this.f441494a;
            arrayList = (ArrayList) list;
            if (iIntValue < ((x4) arrayList.get(i17)).f441822b.size() || i17 >= ph5.c0.h(list)) {
                break;
            }
            iIntValue -= ((x4) ((ArrayList) list).get(i17)).f441822b.size();
            i17++;
        }
        x4 x4Var = (x4) arrayList.get(i17);
        int i18 = i16 - this.f441496c;
        int iD = ((d() - i16) - this.f441497d) - 1;
        Integer numE0 = ph5.z.e0(((x4) ph5.n0.V(list)).f441821a);
        kotlin.jvm.internal.o.d(numE0);
        int iIntValue2 = numE0.intValue();
        Integer numC0 = ph5.z.c0(((x4) ph5.n0.g0(list)).f441821a);
        kotlin.jvm.internal.o.d(numC0);
        int iIntValue3 = numC0.intValue();
        int i19 = x4Var.f441823c;
        List list2 = x4Var.f441824d;
        if (list2 != null && ph5.c0.g(list2).k(iIntValue)) {
            iIntValue = ((Number) list2.get(iIntValue)).intValue();
        }
        return new z4(i19, iIntValue, i18, iD, iIntValue2, iIntValue3);
    }

    public final int b(ji5.k kVar) {
        boolean z16;
        Iterator it = ((ArrayList) this.f441494a).iterator();
        int size = 0;
        while (it.hasNext()) {
            x4 x4Var = (x4) it.next();
            int[] iArr = x4Var.f441821a;
            int length = iArr.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    z16 = false;
                    break;
                }
                if (kVar.k(iArr[i16])) {
                    z16 = true;
                    break;
                }
                i16++;
            }
            if (z16) {
                size += x4Var.f441822b.size();
                it.remove();
            }
        }
        return size;
    }

    public Object c(int i16) {
        List list = this.f441494a;
        int size = ((ArrayList) list).size();
        int i17 = 0;
        while (i17 < size) {
            int size2 = ((x4) ((ArrayList) list).get(i17)).f441822b.size();
            if (size2 > i16) {
                break;
            }
            i16 -= size2;
            i17++;
        }
        return ((x4) ((ArrayList) list).get(i17)).f441822b.get(i16);
    }

    public int d() {
        return this.f441496c + this.f441495b + this.f441497d;
    }

    public String toString() {
        int i16 = this.f441495b;
        ArrayList arrayList = new ArrayList(i16);
        for (int i17 = 0; i17 < i16; i17++) {
            arrayList.add(c(i17));
        }
        return "[(" + this.f441496c + " placeholders), " + ph5.n0.e0(arrayList, null, null, null, 0, null, null, 63, null) + ", (" + this.f441497d + " placeholders)]";
    }
}
