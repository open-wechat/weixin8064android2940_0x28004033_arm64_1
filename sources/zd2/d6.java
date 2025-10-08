package zd2;

/* loaded from: classes.dex */
public final class d6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f443726d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(String str) {
        super(1);
        this.f443726d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(kotlin.jvm.internal.o.b(it, this.f443726d));
    }
}
