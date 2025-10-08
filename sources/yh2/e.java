package yh2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import sf2.j5;
import wq4.n52;
import wq4.p22;

/* loaded from: classes9.dex */
public final class e implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final n52 f436945d;

    public e(n52 themeTag, p22 container, boolean z16, int i16, i iVar) {
        o.g(themeTag, "themeTag");
        o.g(container, "container");
        this.f436945d = themeTag;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 12;
    }
}
