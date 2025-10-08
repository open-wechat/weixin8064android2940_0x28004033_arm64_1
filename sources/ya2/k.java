package ya2;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final k f433406d = new k();

    public k() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        xd2.p user = (xd2.p) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(user, "user");
        boolean z16 = false;
        if (!user.f422726h && !ah0.v.y((int) user.f422735q, iIntValue)) {
            int i16 = user.f422730l;
            if (!(i16 == 3 || i16 == 4)) {
                z16 = true;
            }
        }
        return Boolean.valueOf(z16);
    }
}
