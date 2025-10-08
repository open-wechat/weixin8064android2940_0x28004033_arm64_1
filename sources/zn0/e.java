package zn0;

import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class e extends g {

    /* renamed from: a, reason: collision with root package name */
    public final String f446353a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String outputPath) {
        super(null);
        o.g(outputPath, "outputPath");
        this.f446353a = outputPath;
    }

    @Override // zn0.g
    public String a() {
        return this.f446353a;
    }
}
