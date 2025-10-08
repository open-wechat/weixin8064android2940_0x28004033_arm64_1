package zi5;

/* loaded from: classes10.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final u f445149d = new u();

    public u() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String simpleName = ((Class) obj).getSimpleName();
        if (!sj5.g.l(simpleName)) {
            simpleName = null;
        }
        if (simpleName != null) {
            return sj5.g.k(simpleName);
        }
        return null;
    }
}
