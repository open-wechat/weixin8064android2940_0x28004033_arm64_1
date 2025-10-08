package yh4;

import java.util.List;

/* loaded from: classes.dex */
public class c extends a {

    /* renamed from: c, reason: collision with root package name */
    public boolean f436961c;

    public c(String str) {
        super(str, Integer.MAX_VALUE);
        this.f436961c = false;
    }

    @Override // yh4.a
    public void a(List list) {
        this.f436961c = !list.isEmpty();
    }
}
