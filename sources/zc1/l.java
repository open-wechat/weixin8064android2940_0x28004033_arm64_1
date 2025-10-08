package zc1;

import java.util.function.Predicate;

/* loaded from: classes8.dex */
public final class l implements Predicate {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f443508a;

    public l(k kVar) {
        this.f443508a = kVar;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return this.f443508a.invoke(obj);
    }
}
