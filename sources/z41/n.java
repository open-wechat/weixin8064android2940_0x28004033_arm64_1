package z41;

/* loaded from: classes8.dex */
public final class n extends Exception {

    /* renamed from: d, reason: collision with root package name */
    public final f51.d f441891d;

    public n(f51.d errorInfo) {
        kotlin.jvm.internal.o.g(errorInfo, "errorInfo");
        this.f441891d = errorInfo;
    }

    public n(int i16, String str) {
        this(new f51.d(i16, str));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(f51.d errorInfo, String errMsg) {
        this(new f51.d(errorInfo.f225937a, errMsg));
        kotlin.jvm.internal.o.g(errorInfo, "errorInfo");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
    }
}
