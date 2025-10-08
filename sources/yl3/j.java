package yl3;

import java.util.List;

/* loaded from: classes2.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final List f437678a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f437679b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f437680c;

    public j(List data, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f437678a = data;
        this.f437679b = z16;
        this.f437680c = z17;
    }

    public /* synthetic */ j(List list, boolean z16, boolean z17, int i16, kotlin.jvm.internal.i iVar) {
        this(list, (i16 & 2) != 0 ? true : z16, (i16 & 4) != 0 ? true : z17);
    }
}
