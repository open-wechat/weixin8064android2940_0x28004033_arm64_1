package yr2;

/* loaded from: classes7.dex */
public abstract class r extends c {

    /* renamed from: h, reason: collision with root package name */
    public final String f438990h;

    /* renamed from: i, reason: collision with root package name */
    public final String f438991i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(String id6, String title, String msg, long j16) {
        super(id6, j16);
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f438990h = title;
        this.f438991i = msg;
    }

    @Override // yr2.c
    public String c() {
        return this.f438990h;
    }

    @Override // c75.c
    public int h() {
        return 5;
    }
}
