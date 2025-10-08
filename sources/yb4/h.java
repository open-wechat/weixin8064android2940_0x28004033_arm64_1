package yb4;

import java.util.Comparator;

/* loaded from: classes10.dex */
public final class h implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final h f433640d = new h();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        mj3.d dVar = (mj3.d) obj;
        mj3.d dVar2 = (mj3.d) obj2;
        if (dVar.c() == dVar2.c()) {
            return 0;
        }
        return (dVar.c() >= dVar2.c() && (dVar.c() != dVar2.c() || dVar.b() >= dVar2.b())) ? 1 : -1;
    }
}
