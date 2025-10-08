package zo1;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import xo1.g;
import yo1.e;

/* loaded from: classes13.dex */
public final class c extends po1.b {

    /* renamed from: b, reason: collision with root package name */
    public final g f446506b;

    /* renamed from: c, reason: collision with root package name */
    public final e f446507c;

    /* JADX WARN: Illegal instructions before constructor call */
    public c(boolean z16, g renderInfo, e yuvTextureGroupWrapper, String str, int i16, i iVar) {
        str = (i16 & 8) != 0 ? null : str;
        o.g(renderInfo, "renderInfo");
        o.g(yuvTextureGroupWrapper, "yuvTextureGroupWrapper");
        super(z16, str);
        this.f446506b = renderInfo;
        this.f446507c = yuvTextureGroupWrapper;
    }
}
