package zz1;

import wk5.n0;

/* loaded from: classes9.dex */
public final class b extends Exception {

    /* renamed from: d, reason: collision with root package name */
    public final String f448327d;

    /* renamed from: e, reason: collision with root package name */
    public final int f448328e;

    /* renamed from: f, reason: collision with root package name */
    public final int f448329f;

    /* renamed from: g, reason: collision with root package name */
    public final String f448330g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String uri, int i16, int i17, String str) {
        super("NetSceneFavSync[" + n0.l0(uri, "/", "") + "] returns error: errorType=" + i16 + ", errorCode=" + i17 + ", errorMsg=" + str);
        kotlin.jvm.internal.o.g(uri, "uri");
        this.f448327d = uri;
        this.f448328e = i16;
        this.f448329f = i17;
        this.f448330g = str;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "uri:" + this.f448327d + ", errorType: " + this.f448328e + " errorCode: " + this.f448329f + " msg: " + this.f448330g;
    }
}
