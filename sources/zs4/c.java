package zs4;

import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class c extends WeakReference {
    /* JADX WARN: Multi-variable type inference failed */
    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (cVar.get() == 0 && get() == 0) {
            return hashCode() == cVar.hashCode();
        }
        T t16 = get();
        return t16 != 0 && t16.equals(cVar.get());
    }

    public int hashCode() {
        T t16 = get();
        return t16 != 0 ? t16.hashCode() : super.hashCode();
    }
}
